package com.stockroom.web;

import com.stockroom.repo.CategoryRepository;
import com.stockroom.repo.ProductRepository;
import com.stockroom.service.ProductRatingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StorePageController {
    private final ProductRepository products;
    private final CategoryRepository categories;
    private final ProductRatingService ratings;

    public StorePageController(
            ProductRepository products,
            CategoryRepository categories,
            ProductRatingService ratings) {
        this.products = products;
        this.categories = categories;
        this.ratings = ratings;
    }

    @GetMapping("/")
    public String home(Model model) {
        return renderPage(model, "home");
    }

    @GetMapping("/shop")
    public String shop(Model model) {
        return renderPage(model, "shop");
    }

    @GetMapping("/about")
    public String about(Model model) {
        return renderPage(model, "about");
    }

    @GetMapping("/favicon.ico")
    public String favicon() {
        return "redirect:/favicon.svg";
    }

    private String renderPage(Model model, String page) {
        var activeProducts = products.findByActiveTrue();
        model.addAttribute("products", activeProducts);
        model.addAttribute(
                "radarProducts",
                activeProducts.stream().filter(product -> product.featured).toList());
        model.addAttribute(
                "ratingSummaries",
                ratings.summariesFor(activeProducts.stream().map(product -> product.id).toList()));
        model.addAttribute("categories", categories.findAll());
        model.addAttribute("page", page);
        return "store";
    }
}
