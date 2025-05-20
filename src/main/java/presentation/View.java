package presentation;

import javax.swing.*;
import java.awt.*;

/**
 * gui class for the app
 * defines tabs and layout for managing clients, products, orders and bill log
 */

public class View extends JFrame {
    // client fields+buttons
    public JTextField clientNameField = new JTextField(15);
    public JButton addClientButton = new JButton("Add Client");
    public JButton editClientButton = new JButton("Edit Client");
    public JButton deleteClientButton = new JButton("Delete Client");
    public JButton viewClientsButton = new JButton("View Clients");
    public JTable clientTable = new JTable();
    public JScrollPane clientScroll = new JScrollPane(clientTable);
    public JButton openAddClientTabButton = new JButton("Add Client Tab");
    public JButton openEditClientTabButton = new JButton("Edit Client Tab");
    public JButton openDeleteClientTabButton = new JButton("Delete Client Tab");

    // product fields+buttons
    public JTextField productNameField = new JTextField(15);
    public JTextField productStockField = new JTextField(5);
    public JTextField productPriceField = new JTextField(5);
    public JButton addProductButton = new JButton("Add Product");
    public JButton editProductButton = new JButton("Edit Product");
    public JButton deleteProductButton = new JButton("Delete Product");
    public JButton viewProductsButton = new JButton("View Products");
    public JTable productTable = new JTable();
    public JScrollPane productScroll = new JScrollPane(productTable);
    public JButton openAddProductTabButton = new JButton("Add Product Tab");
    public JButton openEditProductTabButton = new JButton("Edit Product Tab");
    public JButton openDeleteProductTabButton = new JButton("Delete Product Tab");

    // order fields+buttons
    public JComboBox<String> clientComboBox = new JComboBox<>();
    public JComboBox<String> productComboBox = new JComboBox<>();
    public JTextField orderQuantityField = new JTextField(5);
    public JButton placeOrderButton = new JButton("Place Order");

    // bill log
    public JTable billTable = new JTable();
    public JButton viewBillsButton = new JButton("View Bill Log");

    public JTabbedPane tabs = new JTabbedPane();

    /**
     * creates the main window+tabs
     */
    public View() {
        setTitle("Orders Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        // client tab
        JPanel clientPanel = new JPanel(new BorderLayout());
        JPanel clientTop = new JPanel(new FlowLayout());
        clientTop.add(openAddClientTabButton);
        clientTop.add(openEditClientTabButton);
        clientTop.add(openDeleteClientTabButton);
        clientTop.add(viewClientsButton);
        clientPanel.add(clientTop, BorderLayout.NORTH);
        clientPanel.add(clientScroll, BorderLayout.CENTER);
        tabs.add("Clients", clientPanel);

        // product tab
        JPanel productPanel = new JPanel(new BorderLayout());
        JPanel productTop = new JPanel(new FlowLayout());
        productTop.add(openAddProductTabButton);
        productTop.add(openEditProductTabButton);
        productTop.add(openDeleteProductTabButton);
        productTop.add(viewProductsButton);
        productPanel.add(productTop, BorderLayout.NORTH);
        productPanel.add(productScroll, BorderLayout.CENTER);
        tabs.add("Products", productPanel);

        // order tab
        JPanel orderPanel = new JPanel(new FlowLayout());
        orderPanel.add(new JLabel("Client:"));
        orderPanel.add(clientComboBox);
        orderPanel.add(new JLabel("Product:"));
        orderPanel.add(productComboBox);
        orderPanel.add(new JLabel("Qty:"));
        orderPanel.add(orderQuantityField);
        orderPanel.add(placeOrderButton);
        tabs.add("Orders", orderPanel);

        // bill tab
        JPanel billPanel = new JPanel(new BorderLayout());
        billPanel.add(viewBillsButton, BorderLayout.NORTH);
        billPanel.add(new JScrollPane(billTable), BorderLayout.CENTER);
        tabs.add("Bill Log", billPanel);

        add(tabs);
        setVisible(true);
    }

    /**
     * adds a tab for adding a new client
     */
    public void addAddClientTab() {
        JPanel panel = new JPanel();
        JTextField nameField = new JTextField(15);
        JButton addButton = new JButton("Confirm Add");
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(addButton);
        tabs.add("Add Client", panel);
        tabs.setSelectedComponent(panel);

        addButton.addActionListener(e -> {
            firePropertyChange("addClientConfirmed", null, nameField.getText());
            tabs.remove(panel);
        });
    }

    /**
     * adds a tab for editing a client
     */
    public void addEditClientTab() {
        JPanel panel = new JPanel();
        JTextField idField = new JTextField(5);
        JTextField nameField = new JTextField(15);
        JButton editButton = new JButton("Confirm Edit");
        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(new JLabel("New Name:"));
        panel.add(nameField);
        panel.add(editButton);
        tabs.add("Edit Client", panel);
        tabs.setSelectedComponent(panel);

        editButton.addActionListener(e -> {
            firePropertyChange("editClientConfirmed", null, new String[]{idField.getText(), nameField.getText()});
            tabs.remove(panel);
        });
    }

    /**
     * adds a tab for deleting a client
     */
    public void addDeleteClientTab() {
        JPanel panel = new JPanel();
        JTextField idField = new JTextField(5);
        JButton deleteButton = new JButton("Confirm Delete");
        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(deleteButton);
        tabs.add("Delete Client", panel);
        tabs.setSelectedComponent(panel);

        deleteButton.addActionListener(e -> {
            firePropertyChange("deleteClientConfirmed", null, idField.getText());
            tabs.remove(panel);
        });
    }

    /**
     * adds a tab for adding a product
     */
    public void addAddProductTab() {
        JPanel panel = new JPanel();
        JTextField nameField = new JTextField(10);
        JTextField stockField = new JTextField(5);
        JTextField priceField = new JTextField(5);
        JButton confirm = new JButton("Confirm Add");
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Stock:"));
        panel.add(stockField);
        panel.add(new JLabel("Price:"));
        panel.add(priceField);
        panel.add(confirm);
        tabs.add("Add Product", panel);
        tabs.setSelectedComponent(panel);

        confirm.addActionListener(e -> {
            firePropertyChange("addProductConfirmed", null, new String[]{nameField.getText(), stockField.getText(), priceField.getText()});
            tabs.remove(panel);
        });
    }

    /**
     * adds a tab for editing a product
     */
    public void addEditProductTab() {
        JPanel panel = new JPanel();
        JTextField idField = new JTextField(5);
        JTextField nameField = new JTextField(10);
        JTextField stockField = new JTextField(5);
        JTextField priceField = new JTextField(5);
        JButton confirm = new JButton("Confirm Edit");
        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Stock:"));
        panel.add(stockField);
        panel.add(new JLabel("Price:"));
        panel.add(priceField);
        panel.add(confirm);
        tabs.add("Edit Product", panel);
        tabs.setSelectedComponent(panel);

        confirm.addActionListener(e -> {
            firePropertyChange("editProductConfirmed", null, new String[]{idField.getText(), nameField.getText(), stockField.getText(), priceField.getText()});
            tabs.remove(panel);
        });
    }

    /**
     * adds a tab for deleting a product
     */
    public void addDeleteProductTab() {
        JPanel panel = new JPanel();
        JTextField idField = new JTextField(5);
        JButton confirm = new JButton("Confirm Delete");
        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(confirm);
        tabs.add("Delete Product", panel);
        tabs.setSelectedComponent(panel);

        confirm.addActionListener(e -> {
            firePropertyChange("deleteProductConfirmed", null, idField.getText());
            tabs.remove(panel);
        });
    }
}
