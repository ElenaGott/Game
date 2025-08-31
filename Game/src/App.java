import java.awt.Color;

import javax.swing.JFrame;

public class App {

    
    
    public static void main(String[] args) throws Exception{
        JFrame screen = new JFrame("game");
        screen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE );
        screen.setBackground(Color.CYAN);
        screen.setSize(1216, 608);
        screen.setLocationRelativeTo(null);
        screen.setResizable(false);
    }
    

}
