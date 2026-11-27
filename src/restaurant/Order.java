
package restaurant;

import java.util.ArrayList;

public class Order {

    private static int nextOrderNumber = 1001;

    private int orderNumber;
    private Customer customer;
    private ArrayList<OrderItem> items;
    private Payment payment;

    public Order(Customer customer, ArrayList<OrderItem> cart,
                 Payment payment) {

        this.orderNumber = nextOrderNumber++;
        this.customer = customer;
        this.payment = payment;

        // Save a separate copy of the cart --------------------------------------------------------------------------------------------------------------------------------------------------------
        this.items = new ArrayList<OrderItem>();

        for (OrderItem item : cart) {

            OrderItem copy = new OrderItem(
                item.getItem(),
                item.getQuantity()
            );

            this.items.add(copy);
        }
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<OrderItem> getItems() {
        return new ArrayList<OrderItem>(items);
    }

    public Payment getPayment() {
        return payment;
    }

    public double getTotal() {

        double total = 0;

        for (OrderItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }
}
