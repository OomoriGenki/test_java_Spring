package jp.co.sss.cytech.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.cytech.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Integer> {

    // 商品IDに紐づく口コミ一覧を取得（商品詳細画面で使用）
    List<Review> findByProductId(Integer productId);

    // ユーザーIDで口コミを検索（マイページなどで使える）
    List<Review> findByUserId(Integer userId);
}