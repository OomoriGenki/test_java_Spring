package jp.co.sss.cytech.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.sss.cytech.entity.Cart;
import jp.co.sss.cytech.form.PurchaseForm;

@Service
@Transactional
public class OrderService {

    /**
     * カート購入の注文登録
     */
    public void saveCartOrder(PurchaseForm form, List<Cart> cartList, int total) {

        System.out.println("注文登録処理（ダミー）");
        System.out.println("購入者：" + form.getUserName());
        System.out.println("合計金額：" + total);
    }
}