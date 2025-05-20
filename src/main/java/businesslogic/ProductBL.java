package businesslogic;

import dataaccess.ProductDA;
import model.Product;
import java.util.List;

/**
 * businesslogic class - manages products
 * findID, findALL, add, edit, delete
 */

public class ProductBL {
    private final ProductDA productDA = new ProductDA();

    /**
     * finds product by id
     * @param id
     * @return
     */
    public Product findProductById(int id) {
        return productDA.findById(id);
    }

    /**
     * returns all products
     * @return
     */
    public List<Product> findAllProducts() {
        return productDA.findAll();
    }

    /**
     * adds a new product in db
     * @param product
     */
    public void insertProduct(Product product) {
        productDA.insert(product);
    }

    /**
     * edits product from db
     * @param product
     */
    public void updateProduct(Product product) {
        productDA.update(product);
    }

    /**
     * deletes product from db
     * @param id
     */
    public void deleteProduct(int id) {
        productDA.delete(id);
    }
}
