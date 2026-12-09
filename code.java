//import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.*;

public class code {

    public static String filePath;

    public static void main(String[] args){
        JFrame frame = new JFrame();
        frame.setTitle("Chinese Vocabulary Study Tool - V0.0");

        JFilePicker filePicker = new JFilePicker("Choose a file","browse");
        filePicker.setMode(JFilePicker.MODE_OPEN);
        filePicker.addFileTypeFilter(".csv", "Spreadsheets");

        JButton confirm = new JButton("confirm");
        JLabel text = new JLabel("");

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JPanel pickerPanel = new JPanel();
        //pickerPanel.setLayout(new BoxLayout(pickerPanel, BoxLayout.Y_AXIS));
        pickerPanel.add(filePicker);

        JPanel body = new JPanel();
        body.setLayout(new GridBagLayout());
        GridBagConstraints bodyC = new GridBagConstraints();
        bodyC.insets = new Insets(5,5,5,5);
        body.add(confirm);
        bodyC.gridy = 0;
        body.add(text);
        bodyC.gridy = 1;

        mainPanel.add(pickerPanel);
        mainPanel.add(body);

        frame.add(mainPanel);
        frame.setSize(600,400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        confirm.addActionListener(c -> {
            filePath = filePicker.getSelectedFilePath();
            if (filePath.substring(filePath.length()-4).contains(".csv")) {
                text.setText(filePath);
            } else {
                text.setText("that's not a csv!");
            }
        });
    }
}