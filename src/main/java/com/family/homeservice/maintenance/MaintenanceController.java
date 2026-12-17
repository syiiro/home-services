package com.family.homeservice.maintenance;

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
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;
    private final StepUpAdminService stepUpAdminService;

    public MaintenanceController(MaintenanceService maintenanceService, StepUpAdminService stepUpAdminService) {
        this.maintenanceService = maintenanceService;
        this.stepUpAdminService = stepUpAdminService;
    }

    @GetMapping
    public String viewMaintenance(@AuthenticationPrincipal FamilyUserDetails user,
                                  HttpSession session,
                                  Model model) {
        model.addAttribute("currentUser", user);
        model.addAttribute("adminModeActive", stepUpAdminService.isAdminModeActive(user, session));
        model.addAttribute("tasks", maintenanceService.listTasks());
        if (!model.containsAttribute("maintenanceForm")) {
            model.addAttribute("maintenanceForm", new MaintenanceCreateRequest());
        }
        return "maintenance";
    }

    @PostMapping
    public String addTask(@AuthenticationPrincipal FamilyUserDetails user,
                          HttpSession session,
                          @Valid @ModelAttribute("maintenanceForm") MaintenanceCreateRequest form,
                          BindingResult bindingResult,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("currentUser", user);
            model.addAttribute("adminModeActive", stepUpAdminService.isAdminModeActive(user, session));
            model.addAttribute("tasks", maintenanceService.listTasks());
            model.addAttribute("errorMessage", "Please fix the highlighted maintenance fields.");
            return "maintenance";
        }
        maintenanceService.createTask(form, user.getUsername());
        redirectAttributes.addFlashAttribute("successMessage", "Maintenance record added.");
        return "redirect:/maintenance";
    }

    @PostMapping("/{id}/serviced")
    public String markServiced(@PathVariable Long id,
                               @AuthenticationPrincipal FamilyUserDetails user,
                               RedirectAttributes redirectAttributes) {
        if (!maintenanceService.markServicedToday(id, user.getUsername())) {
            redirectAttributes.addFlashAttribute("errorMessage", "Maintenance record not found.");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Marked as serviced today.");
        }
        return "redirect:/maintenance";
    }

    @PostMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id,
                             @AuthenticationPrincipal FamilyUserDetails user,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        if (!stepUpAdminService.isAdminModeActive(user, session)) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Deleting maintenance records requires active Admin Mode.");
            return "redirect:/maintenance";
        }
        if (!maintenanceService.deleteTask(id)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Maintenance record not found.");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Maintenance record deleted.");
        }
        return "redirect:/maintenance";
    }
}