package jp.co.sss.cytech.entity;

import java.util.Collection;
import java.util.Collections;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(name = "user_name_kana", nullable = false)
    private String userNameKana;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "passwords", nullable = false)
    private String passwords;

    // ===== Getter =====
    public Integer getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserNameKana() {
        return userNameKana;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswords() {
        return passwords;
    }

    // ===== Setter =====
    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setUserNameKana(String userNameKana) {
        this.userNameKana = userNameKana;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPasswords(String passwords) {
        this.passwords = passwords;
    }

    // ===== UserDetails の実装 =====

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList(); // 権限なし
    }

    @Override
    public String getPassword() {
        return passwords; // ログインに使うパスワード
    }

    @Override
    public String getUsername() {
        return email; // ログインIDは email
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}