import ActionListeners.*;
import Objects.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

    JFrame frame = new JFrame("Calendar");
    frame.setBounds(100, 100, 800, 600);
    frame.setLocationRelativeTo(null);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    CardLayout cardLayout = new CardLayout();

    JPanel mainpanel = new JPanel(cardLayout);


    DefaultTableModel dtm = new DefaultTableModel(
            new Object[]{"Action", "Month", "Day"}, 0);
        LocalDate date = LocalDate.of(2026, 1, 1);
        LocalDate end  = LocalDate.of(2026, 12, 31);

        while (!date.isAfter(end)) {

            String month = date.getMonth().toString(); // JANUARY
            int day = date.getDayOfMonth();

            dtm.addRow(new Object[]{
                    "Choose",
                    month,
                    day
            });

            date = date.plusDays(1);
        }

    JTable table = new JTable(dtm);
    table.setModel(dtm);

        table.getColumn("Action").setCellRenderer(
                (tbl, value, isSelected, hasFocus, row, col) -> {
                    JButton btn = new JButton(value.toString());
                    return btn;
                }
        );

        table.getColumn("Action").setCellEditor(
                new DefaultCellEditor(new JCheckBox()) {

                    JButton button = new JButton();
                    int row;

                    {
                        button.addActionListener(new ChooseActionButtonListener(cardLayout, mainpanel, table));
                    }

                    @Override
                    public Component getTableCellEditorComponent(
                            JTable table, Object value, boolean isSelected, int row, int column) {
                        this.row = row;
                        button.setText(value.toString());
                        return button;
                    }

                    @Override
                    public Object getCellEditorValue() {
                        return button.getText();
                    }
                }
        );

        JScrollPane scrollPane = new JScrollPane(table);
    scrollPane.setBounds(0, 0, 800, 600);

    mainpanel.add(scrollPane, "MAIN");
    frame.setContentPane(mainpanel);
    frame.setVisible(true);

    }
}
