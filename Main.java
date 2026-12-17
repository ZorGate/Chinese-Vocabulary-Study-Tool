//import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.*;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import javax.swing.filechooser.FileFilter;

public class Main{

    public static String filePath;

    public static void main(String[] args){
        //set up the JFrame
        JFrame frame = new JFrame();
        frame.setTitle("Chinese Vocabulary Study Tool - V0.0");

        //set up the filepicker component
        JFilePicker filePicker = new JFilePicker("Choose a file","browse");
        filePicker.setMode(JFilePicker.MODE_OPEN);
        filePicker.addFileTypeFilter(".csv", "Spreadsheets");

        //confirm selection of the filepicker
        JButton confirm = new JButton("confirm");
        JLabel cText = new JLabel("");

        //ui buttons for the actual flashcards
        JButton flipButton = new JButton("flip");
        JButton rightButton = new JButton("right");
        JButton wrongButton = new JButton("wrong");
        JLabel flashcard = new JLabel("no card set selected");

        //the panel that everything else is in
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JPanel pickerPanel = new JPanel();
        pickerPanel.setLayout(new GridBagLayout());
        pickerPanel.add(filePicker);
        pickerPanel.add(confirm);

        //the panel for the file selection thingy
        JPanel selectionPanel = new JPanel();
        selectionPanel.setLayout(new GridBagLayout());
        GridBagConstraints selectionC = new GridBagConstraints();
        selectionC.insets = new Insets(5, 5, 5, 5);
        selectionC.gridy = 0;
        selectionPanel.add(pickerPanel,selectionC);
        selectionC.gridy = 1;
        pickerPanel.add(cText,selectionC);

        //the panel for the actual studying
        JPanel qzPanel = new JPanel();
        qzPanel.setLayout(new GridBagLayout());
        GridBagConstraints qzC = new GridBagConstraints();


        //add the other panels to mainpanel
        mainPanel.add(pickerPanel);
        //mainPanel.add(confirmFile);
        mainPanel.add(qzPanel);

        frame.add(mainPanel);
        frame.setSize(600,400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        //confirm button
        confirm.addActionListener(c -> {
            filePath = filePicker.getSelectedFilePath();
            if (filePath.substring(filePath.length()-4).contains(".csv")) {
                parseCsv(filePath);
                cText.setText(filePath);
            } else {
                cText.setText("that's not a csv!");
            };
        });
    }

    public static String[] parseCsv(String path) {
        String values[] = {"empty"};
        String line;
        String delimiter = ",";
        String csvArray[] = {"empty"};
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            while ((line = br.readLine()) != null) {
                values = line.split(delimiter);
                for (String value : values) {
                    System.out.println(value); //debug later-doesn't work..?
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return csvArray;
    }
}