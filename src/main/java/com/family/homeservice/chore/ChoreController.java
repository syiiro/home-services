package com.family.homeservice.chore;

import com.family.homeservice.security.FamilyUserDetails;
import com.family.homeservice.security.StepUpAdminService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/chores")
public class ChoreController {

    private final ChoreService choreService;
    private final StepUpAdminService stepUpAdminService;

    public ChoreController(ChoreService choreService, StepUpAdminService stepUpAdminService) {
        this.choreService = choreService;
        this.stepUpAdminService = stepUpAdminService;
    }

    @GetMapping
    public String viewChores(@AuthenticationPrincipal FamilyUserDetails user,
                             HttpSession session,
                             Model model) {
        boolean adminMode = stepUpAdminService.isAdminModeActive(user, session);
        model.addAttribute("currentUser", user);
        model.addAttribute("adminModeActive", adminMode);
        model.addAttribute("chores", choreService.listChores());
        if (!model.containsAttribute("choreForm")) {
            model.addAttribute("choreForm", new ChoreCreateRequest());
        }
        return "chores";
    }

    @PostMapping
    public String addChore(@AuthenticationPrincipal FamilyUserDetails user,
                           HttpSession session,
                           @Valid @ModelAttribute("choreForm") ChoreCreateRequest form,
                           BindingResult bindingResult,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("currentUser", user);
            model.addAttribute("adminModeActive", stepUpAdminService.isAdminModeActive(user, session));
            model.addAttribute("chores", choreService.listChores());
            model.addAttribute("errorMessage", "Please fix the highlighted chore fields.");
            return "chores";
        }
        choreService.createChore(form, user.getUsername());
        redirectAttributes.addFlashAttribute("successMessage", "Chore added for " + form.getAssigneeLabel() + ".");
        return "redirect:/chores";
    }

    @PostMapping("/{id}/toggle")
    public String toggleChore(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (!choreService.toggleChoreStatus(id)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Chore not found.");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Chore status updated.");
        }
        return "redirect:/chores";
    }

    @PostMapping("/{id}/delete")
    public String deleteChore(@PathVariable Long id,
                              @AuthenticationPrincipal FamilyUserDetails user,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        // Destructive action requires step-up Admin Mode verified on the server
        if (!stepUpAdminService.isAdminModeActive(user, session)) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Deleting chores requires active Admin Mode. Unlock Admin Mode first.");
            return "redirect:/chores";
        }
        if (!choreService.deleteChore(id)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Chore not found.");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Chore deleted.");
        }
        return "redirect:/chores";
    }
}