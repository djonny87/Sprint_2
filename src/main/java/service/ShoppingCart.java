package service;

import model.Discountable;
import model.Food;

public class ShoppingCart {
    private Food[] products ;
    public ShoppingCart(Food[] products) {
        this.products = products;
    }
    public double TotalPriceWithoutDiscount() {
        double totalPrice = 0;
        for (Food product : products) {
            totalPrice += product.price * product.amount;
        }
        return totalPrice;
    }
    public double TotalPriceWithDiscount() {
        double total = 0;
        for (Food product : products) {
            double discount = 0;
            if (product instanceof Discountable) {
                discount = ((Discountable) product).getDiscount();
            }
            total += product.price * product.amount * (1 - discount / 100);
        }
        return total;
    }
        public double getVegetarianTotalPrice() {
            double total = 0;
            for (Food product : products) {
                // Используем геттер isVegetarian(), потому что поле protected
                if (product.isVegetarian()) {
                    total += product.getTotalPrice();
                }
            }
            return total;
        }
}
