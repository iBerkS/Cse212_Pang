//?
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class HistoryDialog extends JDialog
{
    public HistoryDialog(JFrame parent , List<String[]> historyData){
        super(parent , "Game History" , true);
        setSize(400 , 300);
        setLocationRelativeTo(parent);

        String[] columns = { "Date", "Time", "Score" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (String[] row : historyData){model.addRow(row);}

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        add(closeBtn, BorderLayout.SOUTH);
    }

}
