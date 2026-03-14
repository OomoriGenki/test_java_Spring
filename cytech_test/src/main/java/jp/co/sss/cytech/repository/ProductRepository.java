package jp.co.sss.cytech.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.cytech.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // 商品名のあいまい検索（商品一覧画面）
    List<Product> findByProductNameContaining(String keyword);

    // 会社IDで検索（メーカー検索）
    List<Product> findByCompanyId(Integer companyId);

    // カテゴリIDで検索（カテゴリ検索）
    List<Product> findByCategoryId(Integer categoryId);
}