package jp.co.sss.cytech.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jp.co.sss.cytech.entity.SalesItem;

@Repository
public interface SalesItemRepository extends JpaRepository<SalesItem, Integer> {

    // 現在開催中のセール品を取得（TOP画面用）
    @Query("SELECT s FROM SalesItem s " +
           "WHERE s.startMonth <= CURRENT_TIMESTAMP " +
           "AND s.endMonth >= CURRENT_TIMESTAMP")
    List<SalesItem> findCurrentSales();

    // 商品IDからセール情報を取得（商品詳細画面で使う可能性あり）
    List<SalesItem> findByProductId(Integer productId);
}