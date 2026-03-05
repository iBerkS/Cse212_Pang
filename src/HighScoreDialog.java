import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HighScoreDialog extends JDialog {
    public HighScoreDialog(JFrame parent, List<String[]> highScoreData) {
        super(parent, "High Scores", true);
        setSize(450, 300);
        setLocationRelativeTo(parent);

        String[] columns = { "Username", "Date", "Time", "Score" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (String[] row : highScoreData){model.addRow(row);}

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JButton closeB = new JButton("Close");
        closeB.addActionListener(e -> dispose());
        add(closeB, BorderLayout.SOUTH);
    }
}
