import java.io.File;
import javax.swing.*;

public class code {
    public static void main(String[] args){
        JFrame frame = new JFrame();
        frame.setTitle("Chinese Vocabulary Study Tool - V0.0");

        JFilePicker filePicker = new JFilePicker("Choose a file","browse");
        filePicker.setMode(JFilePicker.MODE_OPEN);
        filePicker.addFileTypeFilter(".csv", "Spreadsheets");

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        mainPanel.add(filePicker);
        
        frame.add(mainPanel);
        frame.setSize(400,400);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}