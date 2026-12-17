package com.family.homeservice.user;

import com.family.homeservice.security.FamilyUserDetails;
import com.family.homeservice.security.StepUpAdminService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/users")
public class FamilyUserController {

    private final FamilyUserService familyUserService;
    private final StepUpAdminService stepUpAdminService;

    public FamilyUserController(FamilyUserService familyUserService, StepUpAdminService stepUpAdminService) {
        this.familyUserService = familyUserService;
        this.stepUpAdminService = stepUpAdminService;
    }

    @GetMapping
    public String viewUsers(@AuthenticationPrincipal FamilyUserDetails user,
                            HttpSession session,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (!stepUpAdminService.isAdminModeActive(user, session)) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Managing family accounts requires active Admin Mode.");
            return "redirect:/chores";
        }
        model.addAttribute("currentUser", user);
        model.addAttribute("adminModeActive", true);
        model.addAttribute("titles", HouseholdTitle.values());
        model.addAttribute("members", familyUserService.listUsers());
        if (!model.containsAttribute("userForm")) {
            model.addAttribute("userForm", new CreateFamilyUserRequest());
        }
        return "users";
    }

    @PostMapping
    public String createMember(@AuthenticationPrincipal FamilyUserDetails user,
                               HttpSession session,
                               @Valid @ModelAttribute("userForm") CreateFamilyUserRequest form,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (!stepUpAdminService.isAdminModeActive(user, session)) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Creating family accounts requires active Admin Mode.");
            return "redirect:/chores";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("currentUser", user);
            model.addAttribute("adminModeActive", true);
            model.addAttribute("titles", HouseholdTitle.values());
            model.addAttribute("members", familyUserService.listUsers());
            model.addAttribute("errorMessage", "Please fix the highlighted account fields.");
            return "users";
        }
        try {
            familyUserService.createFamilyMember(form);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Created account for " + form.getDisplayName() + " (" + form.getHouseholdTitle().getLabel() + ").");
            return "redirect:/users";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("currentUser", user);
            model.addAttribute("adminModeActive", true);
            model.addAttribute("titles", HouseholdTitle.values());
            model.addAttribute("members", familyUserService.listUsers());
            model.addAttribute("errorMessage", ex.getMessage());
            return "users";
        }
    }
}