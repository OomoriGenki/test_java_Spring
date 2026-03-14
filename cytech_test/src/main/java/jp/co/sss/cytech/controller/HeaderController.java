package jp.co.sss.cytech.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;

import jp.co.sss.cytech.entity.User;
import jp.co.sss.cytech.repository.UserRepository;

@Controller
public class HeaderController {

    private final UserRepository userRepository;

    public HeaderController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 全ての画面に loginUserName を渡す
    @ModelAttribute
    public void addLoginUserName(Model model, Authentication auth) {

        if (auth != null) {
            // ログイン中のユーザーの email を取得
            String email = auth.getName();

            // email からユーザー情報を取得
            User user = userRepository.findByEmail(email);

            // user_name をモデルにセット
            if (user != null) {
                model.addAttribute("loginUserName", user.getUserName());
            }
        }
    }
}