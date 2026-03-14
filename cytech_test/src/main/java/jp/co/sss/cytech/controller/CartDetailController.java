package jp.co.sss.cytech.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jp.co.sss.cytech.service.CartService;

@Controller
public class CartDetailController {

    private final CartService cartService;

    public CartDetailController(CartService cartService) {
        this.cartService = cartService;
    }

    /**
     * カート内詳細画面表示
     */
    @GetMapping("/cart/detail")
    public String cartDetail(Model model) {

        // カート一覧取得
        var cartList = cartService.findAll();

        // 合計金額（税込）計算
        int total = cartService.calculateTotal(cartList);

        // 画面へ渡す
        model.addAttribute("cartList", cartList);
        model.addAttribute("total", total);

        return "cart/cart_detail";
    }
}