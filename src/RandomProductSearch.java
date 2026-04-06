import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.RandomAccessFile;

public class RandomProductSearch extends JFrame {

    private JTextField searchField = new JTextField(15);
    private JTextArea outputArea = new JTextArea(10, 30);

    public RandomProductSearch() {
        setTitle("Search Products");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Search Name:"));
        top.add(searchField);

        JButton searchBtn = new JButton("Search");
        JButton quitBtn = new JButton("Quit");

        top.add(searchBtn);
        top.add(quitBtn);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        searchBtn.addActionListener(this::search);
        quitBtn.addActionListener(e -> System.exit(0));
    }

    private void search(ActionEvent e) {
        outputArea.setText("");

        try {
            RandomAccessFile file = new RandomAccessFile("products.dat", "r");
            Product p = new Product();

            String search = searchField.getText().toLowerCase();

            while (file.getFilePointer() < file.length()) {
                p.readFromFile(file);

                if (p.getName().toLowerCase().contains(search)) {
                    outputArea.append(p.toString() + "\n");
                }
            }

            file.close();

        } catch (Exception ex) {
            outputArea.setText("Error reading file");
        }
    }

    public static void main(String[] args) {
        new RandomProductSearch().setVisible(true);
    }
}