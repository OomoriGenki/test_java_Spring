package jp.co.sss.cytech.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.sss.cytech.service.CartService;

@Controller
public class CartDeleteController {

    private final CartService cartService;

    public CartDeleteController(CartService cartService) {
        this.cartService = cartService;
    }

    /**
     * カート削除
     */
    @PostMapping("/cart/delete")
    public String delete(
            @RequestParam("cartId") Integer cartId) {

        cartService.delete(cartId);

        // カート内詳細画面へリダイレクト
        return "redirect:/cart/detail";
    }
}