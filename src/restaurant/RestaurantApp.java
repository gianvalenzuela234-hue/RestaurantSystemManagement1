
package restaurant;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class RestaurantApp extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTable cartTable;
    private DefaultTableModel tableModel;
    private JLabel totalLabel;

    private ArrayList<Order> orderHistory;

    private ArrayList<OrderItem> cart;

    public RestaurantApp() {

        cart = new ArrayList<OrderItem>();
        orderHistory = new ArrayList<Order>();

        setTitle("RESTAUNUT 4U <3");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Restaurant Title --------------------------------------------------------------------------------------------------------------------------------------------------------
        JLabel title = new JLabel(
            "RESTAUNUT 4U <3",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        add(title, BorderLayout.NORTH);

        // Available Menu
        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));

        leftPanel.setBorder(
            BorderFactory.createTitledBorder("Available Menu")
        );

        leftPanel.setPreferredSize(new Dimension(270, 0));

        // Product Buttons Panel --------------------------------------------------------------------------------------------------------------------------------------------------------
        JPanel menuGrid = new JPanel(new GridLayout(0, 2, 8, 8));

        menuGrid.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        // Create Products --------------------------------------------------------------------------------------------------------------------------------------------------------
        ArrayList<MenuItem> menuItems = new ArrayList<MenuItem>();

        menuItems.add(new Food("Burger", 99.00));
        menuItems.add(new Food("Chicken Meal", 150.00));
        menuItems.add(new Food("Spaghetti", 120.00));
        menuItems.add(new Food("Pizza", 199.00));
        menuItems.add(new Food("French Fries", 75.00));

        menuItems.add(new Drink("Iced Tea", 35.00));
        menuItems.add(new Drink("Coke", 40.00));
        menuItems.add(new Drink("Milk Tea", 89.00));

        // Generate Individual Product Buttons --------------------------------------------------------------------------------------------------------------------------------------------------------
        for (MenuItem item : menuItems) {

            JButton productButton = new JButton(
                "<html><center>" +
                item.getName() +
                "<br>PHP " +
                String.format("%.2f", item.getPrice()) +
                "</center></html>"
            );

            productButton.setFont(
                new Font("Arial", Font.BOLD, 13)
            );

            productButton.setFocusPainted(false);

            productButton.addActionListener(e -> {
                addToCart(item);
            });

            menuGrid.add(productButton);
        }

        // Scrollable Menu --------------------------------------------------------------------------------------------------------------------------------------------------------
        leftPanel.add(menuGrid, BorderLayout.CENTER);

        add(leftPanel, BorderLayout.WEST);

        // Shopping Cart Table --------------------------------------------------------------------------------------------------------------------------------------------------------
        String[] columns = {
            "Item", "Category", "Price",
            "Quantity", "Subtotal"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        cartTable = new JTable(tableModel);
        cartTable.setRowHeight(28);

        JScrollPane cartScroll = new JScrollPane(cartTable);

        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.setBorder(
            BorderFactory.createTitledBorder("Shopping Cart")
        );

        centerPanel.add(cartScroll, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom Panel -----------------------------------------------------------------------------------------------------------------------------------------------------
        JPanel bottomPanel = new JPanel(new BorderLayout());
        
        JPanel buttonPanel = new JPanel();
        
        JButton removeButton = new JButton("Remove 1");
        JButton clearButton = new JButton("Clear Cart");
        JButton checkoutButton = new JButton("Checkout");
        JButton historyButton = new JButton("Order History");
       
        buttonPanel.add(historyButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(checkoutButton);

        totalLabel = new JLabel("Total: PHP 0.00");

        totalLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        bottomPanel.add(totalLabel, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        bottomPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 15, 15)
        );

        add(bottomPanel, BorderLayout.SOUTH);

        // Button Actions ------------------------------------------------------------------------------------------------------------------------------------------------------
        removeButton.addActionListener(e -> removeFromCart());

        clearButton.addActionListener(e -> clearCart());

        checkoutButton.addActionListener(e -> checkout());
        
        historyButton.addActionListener(e -> viewOrderHistory());
    }

	// Add Product to Cart --------------------------------------------------------------------------------------------------------------------------------------------------------
    private void addToCart(MenuItem selectedItem) {

        if (selectedItem == null) {
            return;
        }

        boolean found = false;

        for (OrderItem order : cart) {

            if (order.getItem() == selectedItem) {

                order.increaseQuantity();

                found = true;

                break;
            }
        }

        if (!found) {

            cart.add(new OrderItem(selectedItem, 1));

        }

        refreshCart();
    }

    // Remove One Quantity --------------------------------------------------------------------------------------------------------------------------------------------------------
    private void removeFromCart() {

        int selectedRow = cartTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select an item first."
            );

            return;
        }

        OrderItem selectedOrder = cart.get(selectedRow);

        selectedOrder.decreaseQuantity();

        if (selectedOrder.getQuantity() == 0) {

            cart.remove(selectedRow);

        }

        refreshCart();
    }
 
    // Clear Shopping Cart --------------------------------------------------------------------------------------------------------------------------------------------------------
    private void clearCart() {

        cart.clear();

        refreshCart();
    }

    // Update Cart Table and Total --------------------------------------------------------------------------------------------------------------------------------------------------------
    private void refreshCart() {

        tableModel.setRowCount(0);

        double total = 0;

        for (OrderItem order : cart) {

            MenuItem item = order.getItem();

            double subtotal = order.getSubtotal();

            tableModel.addRow(new Object[] {

                item.getName(),

                item.getCategory(),

                String.format("PHP %.2f", item.getPrice()),

                order.getQuantity(),

                String.format("PHP %.2f", subtotal)

            });

            total += subtotal;
        }

        totalLabel.setText(
            String.format("Total: PHP %.2f", total)
        );
    }

    // Checkout and Payment --------------------------------------------------------------------------------------------------------------------------------------------------------

private void checkout() {

    if (cart.isEmpty()) {

        JOptionPane.showMessageDialog(
            this, "Your cart is empty!"
        );

        return;
    }

    // Get Customer Name --------------------------------------------------------------------------------------------------------------------------------------------------------
    String customerName = JOptionPane.showInputDialog(
        this,
        "Enter customer name:",
        "Customer Information",
        JOptionPane.QUESTION_MESSAGE
    );

    if (customerName == null) {
        return;
    }

    customerName = customerName.trim();

    if (customerName.isEmpty()) {

        JOptionPane.showMessageDialog(
            this, "Customer name cannot be empty."
        );

        return;
    }

    // Calculate Total --------------------------------------------------------------------------------------------------------------------------------------------------------
    double total = 0;

    for (OrderItem item : cart) {
        total += item.getSubtotal();
    }

    // Get Payment --------------------------------------------------------------------------------------------------------------------------------------------------------
    String input = JOptionPane.showInputDialog(
        this,
        String.format(
            "Customer: %s\nTotal: PHP %.2f\nEnter cash received:",
            customerName, total
        ),
        "Checkout",
        JOptionPane.QUESTION_MESSAGE
    );

    if (input == null) {
        return;
    }

    try {

        double cash = Double.parseDouble(input.trim());

        Payment payment = new Payment(total, cash);

        if (!payment.isSuccessful()) {

            JOptionPane.showMessageDialog(
                this, "Insufficient payment!"
            );

            return;
        }

        // Create Customer --------------------------------------------------------------------------------------------------------------------------------------------------------
        Customer customer = new Customer(customerName);

        // Create Order --------------------------------------------------------------------------------------------------------------------------------------------------------
        Order newOrder = new Order(
            customer, cart, payment
        );

        // Save Completed Order --------------------------------------------------------------------------------------------------------------------------------------------------------
        orderHistory.add(newOrder);

        // Generate Receipt --------------------------------------------------------------------------------------------------------------------------------------------------------
        StringBuilder receipt = new StringBuilder();

        receipt.append("===== RESTAURANT RECEIPT =====\n\n");

        receipt.append(
            "Order Number: " + newOrder.getOrderNumber() + "\n"
        );

        receipt.append(
            "Customer: " + customer.getName() + "\n\n"
        );

        for (OrderItem item : newOrder.getItems()) {

            receipt.append(item.getItem().getName())
                   .append(" x ")
                   .append(item.getQuantity())
                   .append(" = PHP ")
                   .append(String.format(
                       "%.2f", item.getSubtotal()
                   ))
                   .append("\n");
        }

        receipt.append("\n-----------------------------\n");

        receipt.append(String.format(
            "TOTAL: PHP %.2f\n", payment.getTotalAmount()
        ));

        receipt.append(String.format(
            "CASH: PHP %.2f\n", payment.getAmountPaid()
        ));

        receipt.append(String.format(
            "CHANGE: PHP %.2f\n", payment.getChange()
        ));

        receipt.append("\nThank you for ordering!");

        JOptionPane.showMessageDialog(
            this,
            receipt.toString(),
            "Payment Successful",
            JOptionPane.INFORMATION_MESSAGE
        );

        // Clear Cart After Successful Payment --------------------------------------------------------------------------------------------------------------------------------------------------------
        cart.clear();

        refreshCart();

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(
            this, "Please enter a valid amount."
        );
    }
}

private void viewOrderHistory() {

    if (orderHistory.isEmpty()) {

        JOptionPane.showMessageDialog(
            this, "No completed orders yet."
        );

        return;
    }

    StringBuilder history = new StringBuilder();

    history.append("===== ORDER HISTORY =====\n\n");

    for (Order order : orderHistory) {

        history.append(
            "Order Number: " + order.getOrderNumber() + "\n"
        );

        history.append(
            "Customer: " + order.getCustomer().getName() + "\n"
        );

        history.append(
            String.format(
                "Total: PHP %.2f\n", order.getTotal()
            )
        );

        history.append(
            String.format(
                "Paid: PHP %.2f\n",
                order.getPayment().getAmountPaid()
            )
        );

        history.append(
            String.format(
                "Change: PHP %.2f\n",
                order.getPayment().getChange()
            )
        );

        history.append("-----------------------------\n");
    }

    JTextArea textArea = new JTextArea(
        history.toString()
    );

    textArea.setEditable(false);
    textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

    JScrollPane scrollPane = new JScrollPane(textArea);

    scrollPane.setPreferredSize(new Dimension(450, 350));

    JOptionPane.showMessageDialog(
        this,
        scrollPane,
        "Order History",
        JOptionPane.INFORMATION_MESSAGE
    );
}


    // Main Method --------------------------------------------------------------------------------------------------------------------------------------------------------
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            RestaurantApp app = new RestaurantApp();

            app.setVisible(true);

        });
    }
}
