package mylab.order.di.xml;

public class OrderService {
    private ShoppingCart shoppingCart;

    public ShoppingCart getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(ShoppingCart shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void placeOrder() {
        System.out.println("Order placed with items in shopping cart.");
        if (shoppingCart != null && shoppingCart.getProducts() != null) {
            for (Product product : shoppingCart.getProducts()) {
                System.out.println("- " + product.getName() + " (" + product.getPrice() + ")");
            }
        }
    }
}