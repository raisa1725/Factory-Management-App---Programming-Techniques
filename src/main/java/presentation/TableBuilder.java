package presentation;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.lang.reflect.Field;
import java.util.List;

/**
 * class for building jtables using reflection
 */

public class TableBuilder {
    /**
     * builds jtable from a list of obj using reflection
     * column headers are generated
     * @param objects
     * @return
     * @param <T>
     */
    public static <T> JTable buildTable(List<T> objects) {
        if (objects == null || objects.isEmpty()) {
            return new JTable(new DefaultTableModel());
        }

        Class<?> clazz = objects.get(0).getClass();
        Field[] fields = clazz.getDeclaredFields();
        DefaultTableModel model = new DefaultTableModel();

        // reflection-table=creates jtable dynamically
        // column
        for (Field field : fields) {
            model.addColumn(field.getName());
        }

        // row
        for (T obj : objects) {
            Object[] rowData = new Object[fields.length];
            for (int i = 0; i < fields.length; i++) {
                try {
                    fields[i].setAccessible(true);
                    rowData[i] = fields[i].get(obj);
                } catch (IllegalAccessException e) {
                    rowData[i] = "Error";
                }
            }
            model.addRow(rowData);
        }

        return new JTable(model);
    }
}
