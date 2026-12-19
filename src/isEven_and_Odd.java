
import javax.swing.*;
import java.awt.*;

public class isEven_and_Odd {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Hello Swing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Welcome to Java GUI!", SwingConstants.CENTER);
        frame.add(label);

        Button bt = new Button("Click Me!");
        bt.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bt.setLabel("Click Here!");

        frame.add(bt);

        frame.setVisible(true);
    }
}
