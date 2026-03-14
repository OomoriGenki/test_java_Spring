package jp.co.sss.cytech.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.sss.cytech.entity.Category;
import jp.co.sss.cytech.entity.Company;
import jp.co.sss.cytech.entity.Product;
import jp.co.sss.cytech.repository.CategoryRepository;
import jp.co.sss.cytech.repository.CompanyRepository;
import jp.co.sss.cytech.service.ProductService;
import jp.co.sss.cytech.service.ReviewService;

@Controller
public class ProductController {

    private final ProductService productService;
    private final CompanyRepository companyRepository;
    private final CategoryRepository categoryRepository;
    private final ReviewService reviewService; // ★ 追加

    public ProductController(ProductService productService,
                             CompanyRepository companyRepository,
                             CategoryRepository categoryRepository,
                             ReviewService reviewService) { // ★ 追加
        this.productService = productService;
        this.companyRepository = companyRepository;
        this.categoryRepository = categoryRepository;
        this.reviewService = reviewService; // ★ 追加
    }

    // ============================
    // 商品一覧画面
    // ============================
    @GetMapping("/products")
    public String list(@RequestParam(name = "keyword", required = false) String keyword,
                       Model model) {

        if (keyword != null) {
            keyword = keyword.trim();
        }

        List<Product> products = productService.searchByKeyword(keyword);

        Map<Integer, String> companyNameMap = new HashMap<>();
        for (Product p : products) {
            Company c = companyRepository.findById(p.getCompanyId()).orElse(null);
            if (c != null) {
                companyNameMap.put(p.getCompanyId(), c.getCompanyName());
            }
        }

        model.addAttribute("products", products);
        model.addAttribute("companyNameMap", companyNameMap);
        model.addAttribute("keyword", keyword);

        return "product/list";
    }

    // ============================
    // 商品詳細画面
    // ============================
    @GetMapping("/product/detail/{id}")
    public String detail(@PathVariable("id") Integer id, Model model) {

        Product product = productService.findById(id);

        // メーカー名
        Company company = companyRepository.findById(product.getCompanyId()).orElse(null);
        String companyName = (company != null) ? company.getCompanyName() : "不明";

        // カテゴリ名
        Category category = categoryRepository.findById(product.getCategoryId()).orElse(null);
        String categoryName = (category != null) ? category.getCategoryName() : "不明";

        // ★ 口コミ一覧（ReviewService を使用）
        model.addAttribute("reviews", reviewService.findByProductId(id));

        model.addAttribute("product", product);
        model.addAttribute("companyName", companyName);
        model.addAttribute("categoryName", categoryName);

        return "product/detail";
    }
}