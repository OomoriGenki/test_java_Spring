package jp.co.sss.cytech.controller;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.sss.cytech.entity.User;
import jp.co.sss.cytech.service.UserService;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login() {
        return "user/login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "user/register";
    }

    @PostMapping("/register/submit")
    public String registerSubmit(
            @RequestParam String userName,
            @RequestParam String userNameKana,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model) {

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "パスワードが一致しません");
            return "user/register";
        }

        User user = new User();
        user.setUserName(userName);
        user.setUserNameKana(userNameKana);
        user.setEmail(email);
        user.setPasswords(password);

        // 登録処理
        userService.register(user);

        // ★ 新規登録後に自動ログイン
        UsernamePasswordAuthenticationToken authToken =
        		new UsernamePasswordAuthenticationToken(
                        user.getEmail(),
                        null,
                        user.getAuthorities()
                );

        SecurityContextHolder.getContext().setAuthentication(authToken);

        return "redirect:/top";
    }
}