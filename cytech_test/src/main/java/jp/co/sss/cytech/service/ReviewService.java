package jp.co.sss.cytech.service;

import java.util.List;

import jp.co.sss.cytech.entity.Review;

public interface ReviewService {

    // 口コミ保存
    Review save(Review review);

    // 商品IDで口コミ一覧取得
    List<Review> findByProductId(Integer productId);

    // ユーザーIDで口コミ一覧取得
    List<Review> findByUserId(Integer userId);
}