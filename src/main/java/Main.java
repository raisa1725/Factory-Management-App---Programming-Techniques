import presentation.Controller;
import presentation.View;

/**
 * initialize the gui and wires the controller
 */

public class Main {
    /**
     * main method that starts the app
     * @param args
     */
    public static void main(String[] args) {
        View view = new View();
        new Controller(view);
    }
}
