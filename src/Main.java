import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

import static model.constants.constants.Colour.GREEN;
import static model.constants.constants.Colour.RED;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Meat meat = new Meat(5, 100);
    Apple apple = new Apple(10, 50, RED);
    Apple greenApple = new Apple(8, 60, GREEN);

        Food[] food = {meat, apple, greenApple};

        ShoppingCart shoppingCart = new ShoppingCart(food);

        System.out.printf("%.2f%n", shoppingCart.getTotalPrice());
        System.out.printf("%.2f%n", shoppingCart.getTotalPriceWithDiscount());
        System.out.printf("%.2f%n", shoppingCart.calculateTotalPriceVegatarianFood());
    }

}