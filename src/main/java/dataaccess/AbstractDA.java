package dataaccess;

import connection.ConnectionFactory;
import java.beans.Introspector;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * dataaccess class - does operations using reflection
 * add, edit, delete, findID, findALL
 * @param <T>
 */

public class AbstractDA<T> {

    private final Class<T> type;

    @SuppressWarnings("unchecked")
    public AbstractDA() {
        this.type = (Class<T>) ((Class<?>) ((java.lang.reflect.ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0]);
    }

    private String createSelectQuery(String field) {
        return "SELECT * FROM " + type.getSimpleName() + " WHERE " + field + " = ?";
    }

    /**
     * finds object by id
     * @param id
     * @return
     */
    public T findById(int id) {
        String query = createSelectQuery("id");
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            List<T> results = createObjects(rs);
            return results.isEmpty() ? null : results.get(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * returns all objects
     * @return
     */
    public List<T> findAll() {
        String query = "SELECT * FROM " + type.getSimpleName();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            return createObjects(rs);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    // reflection
    /**
     * adds a new object in db
     * @param t
     */
    public void insert(T t) {
        StringBuilder query = new StringBuilder("INSERT INTO ");
        query.append(type.getSimpleName()).append(" (");

        Field[] fields = type.getDeclaredFields();
        for (int i = 1; i < fields.length; i++) {
            query.append(fields[i].getName());
            if (i < fields.length - 1) query.append(", ");
        }

        query.append(") VALUES (");
        for (int i = 1; i < fields.length; i++) {
            query.append("?");
            if (i < fields.length - 1) query.append(", ");
        }
        query.append(")");

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query.toString())) {
            for (int i = 1; i < fields.length; i++) {
                Field field = fields[i];
                field.setAccessible(true);
                stmt.setObject(i, field.get(t)); // use reflection to read values
            }
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * edits an object in db
     * @param t
     */
    public void update(T t) {
        StringBuilder query = new StringBuilder(" UPDATE ");
        query.append(type.getSimpleName()).append(" SET ");

        Field[] fields = type.getDeclaredFields();
        for (int i = 1; i < fields.length; i++) {
            query.append(fields[i].getName()).append(" = ?");
            if (i < fields.length - 1) query.append(", ");
        }

        query.append(" WHERE id = ?");

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query.toString())) {
            for (int i = 1; i < fields.length; i++) {
                Field field = fields[i];
                field.setAccessible(true);
                stmt.setObject(i, field.get(t));
            }

            Field idField = fields[0];
            idField.setAccessible(true);
            stmt.setObject(fields.length, idField.get(t));

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * deletes an object from db
     * @param id
     */
    public void delete(int id) {
        String query = "DELETE FROM " + type.getSimpleName() + " WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private List<T> createObjects(ResultSet rs) {
        List<T> list = new ArrayList<>();
        try {
            while (rs.next()) {
                T instance = type.getDeclaredConstructor().newInstance();
                for (Field field : type.getDeclaredFields()) {
                    Object value = rs.getObject(field.getName());
                    String setterName = "set" + Introspector.decapitalize(field.getName());
                    for (Method method : type.getMethods()) {
                        if (method.getName().equalsIgnoreCase(setterName)) {
                            method.invoke(instance, value);
                            break;
                        }
                    }
                }
                list.add(instance);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
