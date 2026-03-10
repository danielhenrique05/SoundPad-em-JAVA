package Main;

import javax.swing.*;
import java.awt.*;

public class MemeSoundPad  extends JFrame {
    private JPanel painel;

    public MemeSoundPad() {
        setTitle("Meme Sound Pad");
        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        painel = new JPanel(new GridLayout(3, 3, 10, 10));




        add(painel);
        setVisible(true);

    }


    public static void main(String[] args) {
        new MemeSoundPad();
    }

}
