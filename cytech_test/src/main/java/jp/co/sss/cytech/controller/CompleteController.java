package jp.co.sss.cytech.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import jp.co.sss.cytech.entity.Product;
import jp.co.sss.cytech.form.OrderForm;
import jp.co.sss.cytech.service.ProductService;

@Controller
public class CompleteController {

    private final ProductService productService;

    public CompleteController(ProductService productService) {
        this.productService = productService;
    }

    // 購入確認画面 → 完了画面
    @PostMapping("/order/complete")
    public String complete(OrderForm form, Model model) {

        Product product = productService.findById(form.getProductId());

        model.addAttribute("form", form);
        model.addAttribute("product", product);

        return "order/order_complete";
    }
}