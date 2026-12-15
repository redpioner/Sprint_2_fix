package model;

public abstract class Food  implements Discountable { //абстрактный класс

    protected int amount; // переменная
    protected double price; // переменная
    protected boolean isVegetarian; // переменная

    protected Food(int amount, double price, boolean b) { // конструктор
       this.amount = amount; // сохраняет кол-во в поле amount
       this.price = price; // сохраняет кол-во в поле
       this.isVegetarian = b; // сохранение признака
    }

    public abstract double getDiscount();

    public int getAmount() {

        return amount;
    }

    public double getPrice() {

        return  price;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }
}
