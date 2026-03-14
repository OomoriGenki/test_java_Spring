package jp.co.sss.cytech.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import jp.co.sss.cytech.entity.Company;
import jp.co.sss.cytech.entity.Product;
import jp.co.sss.cytech.repository.CategoryRepository;
import jp.co.sss.cytech.repository.CompanyRepository;
import jp.co.sss.cytech.service.ProductService;

@Controller
public class CategoryController {

    private final ProductService productService;
    private final CompanyRepository companyRepository;
    private final CategoryRepository categoryRepository; // ★ 追加

    public CategoryController(ProductService productService,
                              CompanyRepository companyRepository,
                              CategoryRepository categoryRepository) { // ★ 追加
        this.productService = productService;
        this.companyRepository = companyRepository;
        this.categoryRepository = categoryRepository; // ★ 追加
    }

    @GetMapping("/category/{id}")
    public String showCategory(@PathVariable Integer id, Model model) {

        // 商品一覧を取得
        List<Product> products = productService.findByCategory(id);
        model.addAttribute("products", products);

        // メーカー名マップを作成
        Map<Integer, String> companyNameMap = new HashMap<>();
        for (Product p : products) {
            Company c = companyRepository.findById(p.getCompanyId()).orElse(null);
            if (c != null) {
                companyNameMap.put(p.getCompanyId(), c.getCompanyName());
            }
        }
        model.addAttribute("companyNameMap", companyNameMap);

        // ★ カテゴリ一覧（セレクトボックス用）
        model.addAttribute("categories", categoryRepository.findAll());

        // カテゴリID
        model.addAttribute("categoryId", id);

        return "product/list";
    }
}