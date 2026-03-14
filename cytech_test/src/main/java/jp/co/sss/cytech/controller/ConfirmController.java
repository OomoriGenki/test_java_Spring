package jp.co.sss.cytech.controller;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;

import jp.co.sss.cytech.entity.Product;
import jp.co.sss.cytech.form.OrderForm;
import jp.co.sss.cytech.service.ProductService;

@Controller
public class ConfirmController {

    private final ProductService productService;

    public ConfirmController(ProductService productService) {
        this.productService = productService;
    }

    // 購入品詳細画面 → 確認画面
    @PostMapping("/order/confirm")
    public String confirm(
            @Valid OrderForm form,
            BindingResult result,
            Model model) {

        // ★ バリデーションエラーがあれば入力画面に戻す
        if (result.hasErrors()) {
            Product product = productService.findById(form.getProductId());
            model.addAttribute("product", product);
            model.addAttribute("quantity", form.getQuantity());
            return "order/purchase_detail";
        }

        Product product = productService.findById(form.getProductId());

        model.addAttribute("form", form);
        model.addAttribute("product", product);

        return "order/order_confirm";
    }
}