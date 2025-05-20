package businesslogic;

import dataaccess.ClientDA;
import model.Client;
import java.util.List;

/**
 * businesslogic class - manages clients
 * findID, findALL, add, edit, delete
 */

public class ClientBL {
    private final ClientDA clientDA = new ClientDA();

    /**
     * finds the client by id
     * @param id
     * @return
     */
    public Client findClientById(int id) {
        return clientDA.findById(id);
    }

    /**
     * returns all clients from db
     * @return
     */
    public List<Client> findAllClients() {
        return clientDA.findAll();
    }

    /**
     * adds a client in db
     * @param client
     */
    public void insertClient(Client client) {
        clientDA.insert(client);
    }

    /**
     * edits a client in db
     * @param client
     */
    public void updateClient(Client client) {
        clientDA.update(client);
    }

    /**
     * deletes a client from db
     * @param id
     */
    public void deleteClient(int id) {
        clientDA.delete(id);
    }
}
