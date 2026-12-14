package service;

import model.Food;
import model.Meat;
import model.Apple;

import static model.constants.Colour.Red;

public class ShoppingCart {
  private Food[] food = {
            new Meat(5, 100), new Apple(10, 200, Red)
    };

    public ShoppingCart(Food[] food) { // конструктор
        this.food = food;
    }

    public double getTotalPrice() {
        double count = 0;
        for (Food food : this.food) {
            count += food.getAmount() * food.getPrice();
        }
        return count;
    }

    public double calculateTotalPriceVegatarianFood() {
        double count = 0;
        for (Food food : this.food) {
            if (food.isVegetarian()) {
                count += food.getAmount() * food.getPrice();
            }
        }
        return count;
    }
public double getTotalPriceWithDiscount() {
        double count = 0;
        for (Food food : this.food) {
            double total = food.getPrice() * food.getAmount() ;
            double discount = food.getDiscount() * total / 100;

            count += total - discount;
        }
        return count;
}

}

