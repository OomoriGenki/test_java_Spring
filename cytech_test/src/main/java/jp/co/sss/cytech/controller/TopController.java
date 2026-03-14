package jp.co.sss.cytech.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jp.co.sss.cytech.entity.Category;
import jp.co.sss.cytech.entity.SalesItem;
import jp.co.sss.cytech.repository.CategoryRepository;
import jp.co.sss.cytech.repository.SalesItemRepository;

@Controller
public class TopController {

    private final SalesItemRepository salesItemRepository;
    private final CategoryRepository categoryRepository;

    public TopController(SalesItemRepository salesItemRepository,
                         CategoryRepository categoryRepository) {
        this.salesItemRepository = salesItemRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/top")
    public String top(Model model) {

        List<SalesItem> salesItems = salesItemRepository.findCurrentSales();
        model.addAttribute("salesItems", salesItems);

        List<Category> categories = categoryRepository.findAll();
        model.addAttribute("categories", categories);

        return "top";
    }
}