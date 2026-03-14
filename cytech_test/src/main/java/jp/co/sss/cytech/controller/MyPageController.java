package jp.co.sss.cytech.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jp.co.sss.cytech.entity.User;

@Controller
public class MyPageController {

    @GetMapping("/mypage")
    public String myPage(Authentication auth, Model model) {

        // ログイン中のユーザー情報を取得
        User loginUser = (User) auth.getPrincipal();

        model.addAttribute("user", loginUser);

        return "mypage/mypage";
    }
}