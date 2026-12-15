package service;

import model.Food;

public class ShoppingCart {
  private final Food[] food;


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

