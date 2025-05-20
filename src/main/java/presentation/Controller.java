package presentation;

import businesslogic.ClientBL;
import businesslogic.ProductBL;
import businesslogic.BillBL;
import model.Client;
import model.Order;
import model.Product;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 * handles the interaction between view and businesslogic
 */

public class Controller {
    private final View view;
    private final ClientBL clientBL;
    private final ProductBL productBL;
    private final BillBL billBL;

    /**
     * constructs the controller and wires all handlers
     * @param view
     */
    public Controller(View view) {
        this.view = view;
        this.clientBL = new ClientBL();
        this.productBL = new ProductBL();
        this.billBL = new BillBL();

        wireClientTabButtons();
        wireProductTabButtons();
        wireOrderTabActions();
        wirePropertyChanges();
        wireBillLogButton();
    }

    // client tab
    /**
     * wires buttons in client tab
     */
    private void wireClientTabButtons() {
        view.openAddClientTabButton.addActionListener(e -> view.addAddClientTab());
        view.openEditClientTabButton.addActionListener(e -> view.addEditClientTab());
        view.openDeleteClientTabButton.addActionListener(e -> view.addDeleteClientTab());
        view.viewClientsButton.addActionListener(e -> refreshClientTable());
    }

    /**
     * refresh client table
     */
    private void refreshClientTable() {
        List<Client> clients = clientBL.findAllClients();
        view.clientTable.setModel(TableBuilder.buildTable(clients).getModel());
    }

    // product tab
    /**
     * wires buttons in product tab
     */
    private void wireProductTabButtons() {
        view.openAddProductTabButton.addActionListener(e -> view.addAddProductTab());
        view.openEditProductTabButton.addActionListener(e -> view.addEditProductTab());
        view.openDeleteProductTabButton.addActionListener(e -> view.addDeleteProductTab());
        view.viewProductsButton.addActionListener(e -> refreshProductTable());
    }

    /**
     * refresh product table
     */
    private void refreshProductTable() {
        List<Product> products = productBL.findAllProducts();
        view.productTable.setModel(TableBuilder.buildTable(products).getModel());
    }

    // order tab
    /**
     * wires actions for making orders
     */
    private void wireOrderTabActions() {
        refreshComboBoxes();

        view.placeOrderButton.addActionListener(e -> {
            try {
                int clientId = extractIdFromCombo(view.clientComboBox);
                int productId = extractIdFromCombo(view.productComboBox);
                int quantity = Integer.parseInt(view.orderQuantityField.getText());

                Order order = new Order(0, clientId, productId, quantity);
                String msg = billBL.createOrder(order);
                JOptionPane.showMessageDialog(view, msg);
                refreshProductTable(); // update stock
                refreshBillTable(); // update bill log
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Error placing order.");
            }
        });
    }

    /**
     * extract id from combo box client/product
     * @param comboBox
     * @return
     */
    private int extractIdFromCombo(JComboBox<String> comboBox) {
        String selected = (String) comboBox.getSelectedItem();
        return Integer.parseInt(selected.split(" - ")[0]);
    }

    /**
     * refresh combo boxes for selecting clients/products
     */
    private void refreshComboBoxes() {
        view.clientComboBox.removeAllItems();
        //lambda here
        clientBL.findAllClients()
                .forEach(c -> view.clientComboBox.addItem(c.getId() + " - " + c.getName()));

        view.productComboBox.removeAllItems();
        //lambda here
        productBL.findAllProducts().forEach(
                p -> view.productComboBox.addItem(p.getId() + " - " + p.getName())
        );
    }

    // change events
    /**
     * wires the action buttons for add/edit/delete tabs
     */
    private void wirePropertyChanges() {
        // client
        view.addPropertyChangeListener("addClientConfirmed", evt -> {
            String name = (String) evt.getNewValue();
            if (!name.isBlank()) {
                clientBL.insertClient(new Client(0, name));
                refreshClientTable();
                refreshComboBoxes();
            }
        });

        view.addPropertyChangeListener("editClientConfirmed", evt -> {
            String[] data = (String[]) evt.getNewValue();
            int id = Integer.parseInt(data[0]);
            String name = data[1];
            clientBL.updateClient(new Client(id, name));
            refreshClientTable();
            refreshComboBoxes();
        });

        view.addPropertyChangeListener("deleteClientConfirmed", evt -> {
            String idStr = (String) evt.getNewValue();
            int id = Integer.parseInt(idStr);
            clientBL.deleteClient(id);
            refreshClientTable();
            refreshComboBoxes();
        });


        // product
        view.addPropertyChangeListener("addProductConfirmed", evt -> {
            String[] data = (String[]) evt.getNewValue();
            try {
                String name = data[0];
                int stock = Integer.parseInt(data[1]);
                double price = Double.parseDouble(data[2]);
                productBL.insertProduct(new Product(0, name, stock, price));
                refreshProductTable();
                refreshComboBoxes();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Invalid product input!");
            }
        });


        view.addPropertyChangeListener("editProductConfirmed", evt -> {
            String[] data = (String[]) evt.getNewValue();
            int id = Integer.parseInt(data[0]);
            String name = data[1];
            int stock = Integer.parseInt(data[2]);
            double price = Double.parseDouble(data[3]);
            productBL.updateProduct(new Product(id, name, stock, price));
            refreshProductTable();
            refreshComboBoxes();
        });

        view.addPropertyChangeListener("deleteProductConfirmed", evt -> {
            String idStr = (String) evt.getNewValue();
            int id = Integer.parseInt(idStr);
            productBL.deleteProduct(id);
            refreshProductTable();
            refreshComboBoxes();
        });
    }

    // bill log tab
    /**
     * wires view bill button
     */
    private void wireBillLogButton() {
        view.viewBillsButton.addActionListener(e -> refreshBillTable());
    }

    /**
     * refresh bill log table
     */
    private void refreshBillTable() {
        List<String> bills = billBL.getAllBills();
        String[][] data = new String[bills.size()][1];
        for (int i = 0; i < bills.size(); i++) {
            data[i][0] = bills.get(i);
        }
        String[] column = {"Bill"};
        DefaultTableModel model = new DefaultTableModel(data, column);
        view.billTable.setModel(model);
    }
}
