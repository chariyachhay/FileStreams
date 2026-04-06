import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.RandomAccessFile;

public class RandomProductMaker extends JFrame {

    private JTextField nameField = new JTextField(15);
    private JTextField descField = new JTextField(15);
    private JTextField idField = new JTextField(10);
    private JTextField costField = new JTextField(10);
    private JTextField countField = new JTextField("0", 5);

    private int recordCount = 0;

    public RandomProductMaker() {
        setTitle("Product Entry");
        setSize(350, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2));

        add(new JLabel("Name:"));
        add(nameField);

        add(new JLabel("Description:"));
        add(descField);

        add(new JLabel("ID:"));
        add(idField);

        add(new JLabel("Cost:"));
        add(costField);

        add(new JLabel("Records:"));
        countField.setEditable(false);
        add(countField);

        JButton addBtn = new JButton("Add");
        JButton quitBtn = new JButton("Quit");

        add(addBtn);
        add(quitBtn);

        addBtn.addActionListener(this::addRecord);
        quitBtn.addActionListener(e -> System.exit(0));
    }

    private void addRecord(ActionEvent e) {
        try {
            String name = nameField.getText().trim();
            String desc = descField.getText().trim();
            String id = idField.getText().trim();
            double cost = Double.parseDouble(costField.getText().trim());

            if (name.equals("") || desc.equals("") || id.equals("")) {
                JOptionPane.showMessageDialog(this, "Fill all fields");
                return;
            }

            Product p = new Product(name, desc, id, cost);

            RandomAccessFile file = new RandomAccessFile("products.dat", "rw");
            file.seek(file.length()); // go to end
            p.writeToFile(file);
            file.close();

            recordCount++;
            countField.setText("" + recordCount);

            // clear fields
            nameField.setText("");
            descField.setText("");
            idField.setText("");
            costField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input");
        }
    }

    public static void main(String[] args) {
        new RandomProductMaker().setVisible(true);
    }
}