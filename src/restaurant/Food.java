
package restaurant;

public class Food extends MenuItem {

    public Food(String name, double price) {
        super(name, price);
    }

    @Override
    public String getCategory() {
        return "Food";
    }
}
