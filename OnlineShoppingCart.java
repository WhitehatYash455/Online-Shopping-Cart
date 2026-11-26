import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class OnlineShoppingCart extends JFrame implements ActionListener {

    JComboBox<String> productBox;
    JComboBox<Integer> quantityBox;

    JTextArea cartArea;
    JLabel totalLabel;

    JButton addButton;
    JButton removeButton;
    JButton checkoutButton;

    double total = 0;

    String[] products = {"Laptop", "Mobile", "Headphones", "Keyboard"};
    int[] prices = {50000, 20000, 3000, 1500};

    public OnlineShoppingCart() {

        setTitle("Online Shopping Cart");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(3, 2));

        topPanel.add(new JLabel("Select Product:"));

        productBox = new JComboBox<>(products);
        topPanel.add(productBox);

        topPanel.add(new JLabel("Quantity:"));

        Integer[] qty = {1, 2, 3, 4, 5};
        quantityBox = new JComboBox<>(qty);
        topPanel.add(quantityBox);

        addButton = new JButton("Add To Cart");
        addButton.addActionListener(this);
        topPanel.add(addButton);

        add(topPanel, BorderLayout.NORTH);

        cartArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(cartArea);

        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(3, 1));

        totalLabel = new JLabel("Total Amount: ₹0");
        bottomPanel.add(totalLabel);

        removeButton = new JButton("Remove Last Item");
        removeButton.addActionListener(this);
        bottomPanel.add(removeButton);

        checkoutButton = new JButton("Checkout");
        checkoutButton.addActionListener(this);
        bottomPanel.add(checkoutButton);

        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            int index = productBox.getSelectedIndex();
            int quantity = (Integer) quantityBox.getSelectedItem();

            int cost = prices[index] * quantity;

            cartArea.append(products[index] + " x "
                    + quantity + " = ₹" + cost + "\n");

            total += cost;

            totalLabel.setText("Total Amount: ₹" + total);
        }

        if (e.getSource() == removeButton) {

            cartArea.setText("");
            total = 0;

            totalLabel.setText("Total Amount: ₹0");
        }

        if (e.getSource() == checkoutButton) {

            JOptionPane.showMessageDialog(
                    this,
                    "Order Placed Successfully!\nTotal Amount: ₹" + total
            );
        }
    }

    public static void main(String[] args) {
        new OnlineShoppingCart();
    }
}