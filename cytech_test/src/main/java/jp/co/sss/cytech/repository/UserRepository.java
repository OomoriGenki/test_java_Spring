package jp.co.sss.cytech.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.cytech.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    // ログイン用（メールアドレスで検索）
    User findByEmail(String email);

    // ユーザー名で検索したい場合（必要なら）
    User findByUserName(String userName);

    // カナで検索したい場合（必要なら）
    User findByUserNameKana(String userNameKana);
}