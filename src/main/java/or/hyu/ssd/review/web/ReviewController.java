package or.hyu.ssd.review.web;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/reviews")
public class ReviewController {

    @GetMapping("/sample")
    public Map<String, Object> sample() {
        return Map.of(
                "service", "ssd-review-service",
                "documentId", 1L,
                "score", 87);
    }
}
