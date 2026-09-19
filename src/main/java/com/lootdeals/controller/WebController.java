package com.lootdeals.controller;

import com.lootdeals.service.DealService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    private final DealService dealService;

    public WebController(DealService dealService) {
        this.dealService = dealService;
    }

    /**
     * Σερβίρει την αρχική σελίδα (index.html) και φορτώνει τα deals από τη βάση.
     */
    @GetMapping("/")
    public String showHomePage(Model model) {
        // Προσθήκη των αποθηκευμένων deals στο μοντέλο για το Thymeleaf
        model.addAttribute("deals", dealService.getAllDeals());
        return "index";
    }

    /**
     * Σερβίρει τη σελίδα Privacy Policy (privacy.html).
     */
    @GetMapping("/privacy")
    public String showPrivacyPage() {
        return "privacy";
    }

    /**
     * Σερβίρει τη σελίδα Terms of Service (terms.html).
     */
    @GetMapping("/terms")
    public String showTermsPage() {
        return "terms";
    }
}