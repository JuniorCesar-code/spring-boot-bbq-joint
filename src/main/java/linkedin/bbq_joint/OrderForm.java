package linkedin.bbq_joint;

import java.util.UUID;

public class OrderForm {

    private String name;
    private UUID drinkId;
    private UUID foodId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getDrinkId() {
        return drinkId;
    }

    public void setDrinkId(UUID drinkId) {
        this.drinkId = drinkId;
    }

    public UUID getFoodId() {
        return foodId;
    }

    public void setFoodId(UUID foodId) {
        this.foodId = foodId;
    }
}