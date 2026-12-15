package model;

import model.constants.constants.Colour;
import model.constants.constants.Discount;

public class Apple extends Food {
    private final String colour;
   public Apple(int amount, double price, String colour) {
        super(amount, price,true);
        this.colour = colour;
    }

    @Override
    public double getDiscount() {
            return colour.equals(Colour.GREEN) ? Discount.DISCOUNT : Discount.DISCOUNT*0.1;
       }
}
