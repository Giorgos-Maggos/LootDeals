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
     * Serves the home page (index.html) and loads deals from the database.
     */
    @GetMapping("/")
    public String showHomePage(Model model) {
        // Add saved deals to the Thymeleaf model
        model.addAttribute("deals", dealService.getAllDeals());
        return "index";
    }

    /**
     * Serves the Privacy Policy page (privacy.html).
     */
    @GetMapping("/privacy")
    public String showPrivacyPage() {
        return "privacy";
    }

    /**
     * Serves the Terms of Service page (terms.html).
     */
    @GetMapping("/terms")
    public String showTermsPage() {
        return "terms";
    }
}