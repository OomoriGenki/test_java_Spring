package jp.co.sss.cytech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jp.co.sss.cytech.entity.Cart;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
}