import model.Apple;
import model.Meat;
import service.ShoppingCart;
import model.Food;




public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(10, 100);
        Apple redApple = new Apple(10, 50, "red");
        Apple greenApple = new Apple(8, 60, "green");


        Food[] products = {meat, redApple, greenApple};
        ShoppingCart cart = new ShoppingCart(products);

        System.out.println(cart.TotalPriceWithoutDiscount());
        System.out.println(cart.TotalPriceWithDiscount());
        System.out.println(cart.getVegetarianTotalPrice());
    }
}
