package linkedin.bbq_joint;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/menu-items")
public class MenuItemController {

    private final MenuItemRepository repository;

    public MenuItemController(MenuItemRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public MenuItem post(@RequestBody MenuItem menuItem) {
        return repository.save(menuItem);
    }

    @GetMapping
    public Iterable<MenuItem> get(
            @RequestParam(required = false) Boolean drink) {

        if (drink == null) {
            return repository.findByOrderByDrinkDescNameDesc();
        }

        return repository.findByDrinkOrderByNameDesc(drink);
    }
}