package jp.co.sss.cytech.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.sss.cytech.entity.Product;
import jp.co.sss.cytech.service.ProductService;

@Controller
public class PurchaseController {

    private final ProductService productService;

    public PurchaseController(ProductService productService) {
        this.productService = productService;
    }

    // 商品詳細画面 → 単品購入ボタンで遷移
    @GetMapping("/order/detail")
    public String purchaseDetail(
            @RequestParam(value = "id", required = false) Integer productId,
            @RequestParam(name = "quantity", defaultValue = "1") Integer quantity,
            Model model) {

        if (productId == null) {
            // id が無い場合の遷移先（トップなど）
            return "redirect:/top";
        }

        Product product = productService.findById(productId);

        model.addAttribute("product", product);
        model.addAttribute("quantity", quantity);

        return "order/purchase_detail";
    }
}