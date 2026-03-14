package jp.co.sss.cytech.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.sss.cytech.entity.Cart;
import jp.co.sss.cytech.repository.CartRepository;

@Service
@Transactional
public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    /**
     * カート一覧取得
     */
    public List<Cart> findAll() {
        return cartRepository.findAll();
    }

    /**
     * カート内合計（税込）を計算
     */
    public int calculateTotal(List<Cart> cartList) {
        return cartList.stream()
                .mapToInt(c -> c.getProduct().getIncludeTax() * c.getQuantity())
                .sum();
    }

    /**
     * カート保存
     */
    public void save(Cart cart) {
        cartRepository.save(cart);
    }

    /**
     * 数量変更
     */
    public void updateQuantity(Integer cartId, Integer quantity) {
        Cart cart = cartRepository.findById(cartId).orElse(null);
        if (cart != null) {
            cart.setQuantity(quantity);
            cartRepository.save(cart);
        }
    }

    /**
     * カート削除
     */
    public void delete(Integer cartId) {
        cartRepository.deleteById(cartId);
    }

    /**
     * ★ カートを空にする（購入完了時に使用）
     */
    public void clear() {
        cartRepository.deleteAll();
    }
}