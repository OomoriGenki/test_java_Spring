package jp.co.sss.cytech.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jp.co.sss.cytech.entity.Product;
import jp.co.sss.cytech.entity.Review;
import jp.co.sss.cytech.entity.User;
import jp.co.sss.cytech.service.ProductService;
import jp.co.sss.cytech.service.ReviewService;

@Controller
public class ReviewController {

    private final ProductService productService;
    private final ReviewService reviewService;

    // 画像保存先（static/img/review/）
    private static final String UPLOAD_DIR = "src/main/resources/static/img/review/";

    public ReviewController(ProductService productService, ReviewService reviewService) {
        this.productService = productService;
        this.reviewService = reviewService;
    }

    /**
     * 口コミ投稿画面表示
     */
    @GetMapping("/review/write/{id}")
    public String showReviewForm(@PathVariable("id") Integer productId, Model model) {

        Product product = productService.findById(productId);

        model.addAttribute("productId", productId);
        model.addAttribute("product", product);

        return "review/review_write";
    }

    /**
     * 口コミ投稿処理
     */
    @PostMapping("/review/write")
    public String writeReview(
            @RequestParam("productId") Integer productId,
            @RequestParam("dummyUserName") String dummyUserName,
            @RequestParam("email") String email,
            @RequestParam("rating") Integer rating,
            @RequestParam("comment") String comment,
            @RequestParam(value = "reviewImg", required = false) MultipartFile reviewImg
    ) {

        Review review = new Review();

        // ★ ログイン中のユーザーIDを取得してセット
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User loginUser = (User) auth.getPrincipal();
        review.setUserId(loginUser.getUserId());

        review.setProductId(productId);
        review.setDummyUserName(dummyUserName);
        review.setEmail(email);
        review.setRating(rating);
        review.setComment(comment);

        // ★ 画像アップロード処理
        if (reviewImg != null && !reviewImg.isEmpty()) {
            try {
                Path uploadPath = Paths.get(UPLOAD_DIR);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                String fileName = System.currentTimeMillis() + "_" + reviewImg.getOriginalFilename();
                Path filePath = uploadPath.resolve(fileName);

                Files.write(filePath, reviewImg.getBytes());

                review.setReviewImgPath("review/" + fileName);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // DB 保存
        reviewService.save(review);

        // 投稿後は商品詳細画面へ戻る
        return "redirect:/product/detail/" + productId;
    }
}