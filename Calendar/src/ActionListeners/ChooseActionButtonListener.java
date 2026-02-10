package ActionListeners;

import Objects.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;


public class ChooseActionButtonListener implements ActionListener {

    private final CardLayout cardLayout;
    private final JPanel mainpanel;
    private final JTable table;
    private  JPanel datepanel;
    private JTable dateTable;
    private JLabel dateTitleLabel;


    public ChooseActionButtonListener(CardLayout cardLayout, JPanel mainpanel, JTable table) {
        this.cardLayout = cardLayout;
        this.mainpanel = mainpanel;
        this.table = table;
    }

    @Override
    public void actionPerformed(ActionEvent e) {


        int row = table.getEditingRow();
        if (row == -1) return;

        String month = table.getValueAt(row, 1).toString();
        String day = table.getValueAt(row, 2).toString();

        List<Date> entries =
                Date.getResults(month, day);

        DefaultTableModel dtm = new DefaultTableModel(
                new Object[]{"Time", "Notes"}, 0);

        for (Date d : entries) {
            dtm.addRow(new Object[]{
                    d.getTime(),
                    d.getNotes()
            });
        }


        if (datepanel == null) {
            datepanel = new JPanel(new BorderLayout());

            dateTitleLabel = new JLabel("", SwingConstants.CENTER);
            dateTitleLabel.setFont(new Font("Arial", Font.BOLD, 18));
            dateTitleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
            datepanel.add(dateTitleLabel, BorderLayout.NORTH);
            dateTitleLabel.setText("Notes for " + month + " " + day);


            dateTable = new JTable();
            datepanel.add(new JScrollPane(dateTable), BorderLayout.CENTER);

            JPanel buttonPanel = new JPanel(new BorderLayout());

            JButton back = new JButton("Back");
            back.addActionListener(ev ->
                    cardLayout.show(mainpanel, "MAIN")
            );

            JButton add = new JButton("Add");
            add.addActionListener(new AddButtonActionListener());

            JButton exit = new JButton("Exit");
            exit.addActionListener(new ExitButtonActionListener());

            buttonPanel.add(back, BorderLayout.WEST);
            buttonPanel.add(exit, BorderLayout.EAST);
            buttonPanel.add(add, BorderLayout.CENTER);

            datepanel.add(buttonPanel, BorderLayout.SOUTH);

            mainpanel.add(datepanel, "DATE_PANEL");
        }

        dateTable.setModel(dtm);
        cardLayout.show(mainpanel, "DATE_PANEL");
    }


}
