package jp.co.sss.cytech.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jp.co.sss.cytech.form.PurchaseForm;
import jp.co.sss.cytech.service.CartService;
import jp.co.sss.cytech.service.OrderService;

@Controller
public class CartPurchaseController {

    private final CartService cartService;
    private final OrderService orderService;

    public CartPurchaseController(CartService cartService,
                                  OrderService orderService) {
        this.cartService = cartService;
        this.orderService = orderService;
    }

    /**
     * カート → 購入情報入力画面
     */
    @GetMapping("/order/cart/detail")
    public String purchaseDetailFromCart(Model model) {

        var cartList = cartService.findAll();

        // カートが空ならトップへ戻す
        if (cartList == null || cartList.isEmpty()) {
            return "redirect:/top";
        }

        int total = cartService.calculateTotal(cartList);

        model.addAttribute("cartList", cartList);
        model.addAttribute("total", total);
        model.addAttribute("form", new PurchaseForm());

        return "order/purchase_detail_cart";
    }

    /**
     * カート → 購入確認画面
     */
    @PostMapping("/order/cart/confirm")
    public String confirmCartPurchase(@ModelAttribute PurchaseForm form,
                                      Model model) {

        var cartList = cartService.findAll();
        int total = cartService.calculateTotal(cartList);

        model.addAttribute("cartList", cartList);
        model.addAttribute("total", total);
        model.addAttribute("form", form);

        return "order/order_confirm_cart";
    }

    /**
     * カート → 購入完了画面
     */
    @PostMapping("/order/cart/complete")
    public String completeCartPurchase(@ModelAttribute PurchaseForm form,
                                       Model model) {

        var cartList = cartService.findAll();
        int total = cartService.calculateTotal(cartList);

        // 注文登録（実装は OrderService に任せる）
        orderService.saveCartOrder(form, cartList, total);

        // カートを空にする
        cartService.clear();

        model.addAttribute("form", form);
        model.addAttribute("total", total);

        return "order/order_complete_cart";
    }
}