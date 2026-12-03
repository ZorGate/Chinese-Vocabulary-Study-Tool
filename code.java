import java.awt.*;
import javax.swing.*;

public class code {
    public static void main(String[] args){
        JFrame frame = new JFrame();
        JFileChooser fileChooser = new JFileChooser();

        JPanel mainPanel = new JPanel();
        
        mainPanel.add(fileChooser);
        
        frame.add(mainPanel);
        frame.setSize(400,400);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}