package linkedin.bbq_joint;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final MenuItemRepository repository;

    public HomeController(MenuItemRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("menuItems",
                repository.findByOrderByDrinkDescNameDesc());

        return "home";
    }
}
