package jp.co.sss.cytech.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.sss.cytech.service.CartService;

@Controller
public class CartUpdateController {

    private final CartService cartService;

    public CartUpdateController(CartService cartService) {
        this.cartService = cartService;
    }

    /**
     * カート数量変更
     */
    @PostMapping("/cart/update")
    public String updateQuantity(
            @RequestParam("cartId") Integer cartId,
            @RequestParam("quantity") Integer quantity) {

        cartService.updateQuantity(cartId, quantity);

        // カート内詳細画面へリダイレクト
        return "redirect:/cart/detail";
    }
}