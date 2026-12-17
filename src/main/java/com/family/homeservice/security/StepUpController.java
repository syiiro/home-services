package com.family.homeservice.security;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StepUpController {

    private final StepUpAdminService stepUpAdminService;

    public StepUpController(StepUpAdminService stepUpAdminService) {
        this.stepUpAdminService = stepUpAdminService;
    }

    @PostMapping("/step-up/unlock")
    public String unlock(@AuthenticationPrincipal FamilyUserDetails user,
                         @RequestParam("password") String password,
                         HttpSession session,
                         RedirectAttributes redirectAttributes) {
        if (!stepUpAdminService.tryUnlockAdminMode(user, password, session)) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Could not unlock Admin Mode. Check your password or admin eligibility.");
        } else {
            redirectAttributes.addFlashAttribute("successMessage",
                    "Admin Mode unlocked temporarily. Remember to exit or let it lock when done.");
        }
        return "redirect:/chores";
    }

    @PostMapping("/step-up/lock")
    public String lock(HttpSession session, RedirectAttributes redirectAttributes) {
        stepUpAdminService.lockAdminMode(session);
        redirectAttributes.addFlashAttribute("successMessage", "Returned to standard family view.");
        return "redirect:/chores";
    }
}