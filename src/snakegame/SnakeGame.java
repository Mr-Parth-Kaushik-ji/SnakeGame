package snakegame;


import javax.swing.*;

public class SnakeGame extends JFrame {
    
    SnakeGame() {
        super("Snake Game"); // call parent class constructor and also uses as heading
        add(new Board());  // used to call this class to Board constructor
        pack(); // bacically refresh your frame to keep changes updated
//        setSize(400,400);  // first set size then centre location
        setLocationRelativeTo(null); // this is used to set centre at screen
        setResizable(false); 
//        setVisible(true); // to set frame
    }

    public static void main(String[] args) {
        new SnakeGame().setVisible(true);
    }
}
