import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hotesl {

    @GetMapping("/hotesl")
    public String getData() {
        return "book 2 nigh and two day at 20% discount";
    }
}