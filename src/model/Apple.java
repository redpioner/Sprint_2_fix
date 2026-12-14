package model;

import model.constants.Discount;
import model.constants.Colour;

public class Apple extends Food {
    private final String colour;
   public Apple(int amount, double price, String colour) {
        super(amount, price,true);
        this.colour = colour;
    }

    @Override
    public double getDiscount() {
       if (colour.equals(Colour.Red)) {
           return Discount.DISCOUNT;
        } else {
            return 0;
       }
    }
}
