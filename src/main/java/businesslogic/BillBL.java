package businesslogic;

import dataaccess.BillDA;
import dataaccess.OrderDA;
import dataaccess.ProductDA;
import model.Bill;
import model.Order;
import model.Product;
import java.util.List;

/**
 * businesslogic class - manages orders & generates bills
 * place order, update stocks, bills
 */

public class BillBL {
    private final BillDA billDA = new BillDA();
    private final OrderDA orderDA = new OrderDA();
    private final ProductDA productDA = new ProductDA();

    /**
     * creates a new order if the product exists in stock
     * @param order
     * @return
     */
    public String createOrder(Order order) {
        Product product = productDA.findById(order.getProductId());

        if (product == null) {
            return "Product not found.";
        }

        if (product.getStock() < order.getQuantity()) {
            return "Not enough stock.";
        }

        // create order
        orderDA.insert(order);

        // update stock
        product.setStock(product.getStock() - order.getQuantity());
        productDA.update(product);

        // create bill and save it
        double total = order.getQuantity() * product.getPrice();
        Bill bill = new Bill("Client " + order.getClientId(), product.getName(), order.getQuantity(), total);
        billDA.insert(bill);

        return "Order placed successfully.";
    }

    /**
     * returns all bills from log table
     * @return
     */
    public List<String> getAllBills() {
        return billDA.findAll();
    }
}
