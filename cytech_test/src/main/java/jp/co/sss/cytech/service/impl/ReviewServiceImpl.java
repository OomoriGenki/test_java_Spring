package jp.co.sss.cytech.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.sss.cytech.entity.Review;
import jp.co.sss.cytech.repository.ReviewRepository;
import jp.co.sss.cytech.service.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Override
    public Review save(Review review) {
        return reviewRepository.save(review);
    }

    @Override
    public List<Review> findByProductId(Integer productId) {
        return reviewRepository.findByProductId(productId);
    }

    @Override
    public List<Review> findByUserId(Integer userId) {
        return reviewRepository.findByUserId(userId);
    }
}