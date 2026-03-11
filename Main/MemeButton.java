package Main;

import javax.swing.*;
import java.awt.*;


public class MemeButton extends JButton {
    private String caminhoSom;

    public MemeButton(String nome, String caminhoImagem, String som){
        setText(nome);

        ImageIcon icon = new ImageIcon(caminhoImagem);
        Image img = icon.getImage();
        Image ImagemRedimensionada = img.getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        setIcon(new ImageIcon(ImagemRedimensionada));

        setHorizontalTextPosition(JButton.CENTER);
        setVerticalTextPosition(JButton.BOTTOM);

        setFont(new Font("Comic Sans MS", Font.BOLD,14));

        setOpaque(false);
        setBackground(Color.white);
        setBorder(BorderFactory.createLineBorder(Color.BLUE, 2, true));
        setFocusPainted(false);
        setIconTextGap(10);

        this.caminhoSom = som;
    }

    public String getCaminhoSom(){
        return caminhoSom;
    }

}
