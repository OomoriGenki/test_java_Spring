package jp.co.sss.cytech.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.sss.cytech.entity.Cart;
import jp.co.sss.cytech.entity.Product;
import jp.co.sss.cytech.service.CartService;
import jp.co.sss.cytech.service.ProductService;

@Controller
public class CartController {

    private final ProductService productService;
    private final CartService cartService;

    public CartController(ProductService productService, CartService cartService) {
        this.productService = productService;
        this.cartService = cartService;
    }

    /**
     * カート追加処理（DB保存）
     */
    @PostMapping("/cart/add")
    public String addCart(
            @RequestParam("id") Integer productId,
            @RequestParam("quantity") Integer quantity) {

        // 商品取得
        Product product = productService.findById(productId);

        // Cart エンティティ生成
        Cart cart = new Cart();
        cart.setProduct(product);
        cart.setQuantity(quantity);

        // DB 保存
        cartService.save(cart);

        // カート内詳細画面へ
        return "redirect:/cart/detail";
    }
}