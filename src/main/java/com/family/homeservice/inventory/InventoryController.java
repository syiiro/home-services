package com.family.homeservice.inventory;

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
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;
    private final StepUpAdminService stepUpAdminService;

    public InventoryController(InventoryService inventoryService, StepUpAdminService stepUpAdminService) {
        this.inventoryService = inventoryService;
        this.stepUpAdminService = stepUpAdminService;
    }

    @GetMapping
    public String viewInventory(@AuthenticationPrincipal FamilyUserDetails user,
                                HttpSession session,
                                @RequestParam(value = "zone", required = false) StorageZone zone,
                                Model model) {
        model.addAttribute("currentUser", user);
        model.addAttribute("adminModeActive", stepUpAdminService.isAdminModeActive(user, session));
        model.addAttribute("zones", StorageZone.values());
        model.addAttribute("activeZone", zone);
        model.addAttribute("items", inventoryService.listItems(zone));
        if (!model.containsAttribute("inventoryForm")) {
            model.addAttribute("inventoryForm", new InventoryCreateRequest());
        }
        return "inventory";
    }

    @PostMapping
    public String addItem(@AuthenticationPrincipal FamilyUserDetails user,
                          HttpSession session,
                          @Valid @ModelAttribute("inventoryForm") InventoryCreateRequest form,
                          BindingResult bindingResult,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("currentUser", user);
            model.addAttribute("adminModeActive", stepUpAdminService.isAdminModeActive(user, session));
            model.addAttribute("zones", StorageZone.values());
            model.addAttribute("items", inventoryService.listItems(null));
            model.addAttribute("errorMessage", "Please fix the highlighted inventory fields.");
            return "inventory";
        }
        inventoryService.createItem(form, user.getUsername());
        redirectAttributes.addFlashAttribute("successMessage",
                "Added " + form.getName() + " to " + form.getStorageZone().getLabel() + ".");
        return "redirect:/inventory";
    }

    @PostMapping("/{id}/adjust")
    public String adjustQuantity(@PathVariable Long id,
                                 @RequestParam("delta") int delta,
                                 @AuthenticationPrincipal FamilyUserDetails user,
                                 RedirectAttributes redirectAttributes) {
        if (!inventoryService.adjustQuantity(id, delta, user.getUsername())) {
            redirectAttributes.addFlashAttribute("errorMessage", "Could not update quantity.");
        }
        return "redirect:/inventory";
    }

    @PostMapping("/{id}/delete")
    public String deleteItem(@PathVariable Long id,
                             @AuthenticationPrincipal FamilyUserDetails user,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        if (!stepUpAdminService.isAdminModeActive(user, session)) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Deleting inventory items requires active Admin Mode.");
            return "redirect:/inventory";
        }
        if (!inventoryService.deleteItem(id)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Inventory item not found.");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Inventory item deleted.");
        }
        return "redirect:/inventory";
    }
}