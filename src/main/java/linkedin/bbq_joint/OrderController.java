package linkedin.bbq_joint;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Controller
@RequestMapping("/orders")
public class OrderController {

  private final MenuItemRepository menuRepository;
  private final OrderRepository orderRepository;

  public OrderController(
          MenuItemRepository menuRepository,
          OrderRepository orderRepository) {

    this.menuRepository = menuRepository;
    this.orderRepository = orderRepository;
  }

  // Display the order form
  @GetMapping
  public String showForm(Model model) {

    model.addAttribute("orderForm", new OrderForm());

    model.addAttribute("drinks",
            menuRepository.findByDrinkOrderByNameDesc(true));

    model.addAttribute("foods",
            menuRepository.findByDrinkOrderByNameDesc(false));

    return "order-form";
  }

  // Process the submitted order
  @PostMapping("/place")
  public String placeOrder(
          @ModelAttribute OrderForm orderForm,
          Model model) {

    MenuItem drink = menuRepository
            .findById(orderForm.getDrinkId())
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid drink"));

    MenuItem food = menuRepository
            .findById(orderForm.getFoodId())
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid food"));

    if (!drink.isDrink() || food.isDrink()) {
      throw new ResponseStatusException(
              HttpStatus.BAD_REQUEST, "Invalid selection");
    }

    Order order = new Order();

    order.setName(orderForm.getName());
    order.setDrink(drink);
    order.setFood(food);

    int total = drink.getPrice() + food.getPrice();

    orderRepository.save(order);

    model.addAttribute("order", order);
    model.addAttribute("total", total);

    return "order-placed";
  }
}
