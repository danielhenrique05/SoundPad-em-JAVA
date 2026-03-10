package Main;

import javax.swing.*;
import java.awt.Image;


public class MemeButton extends JButton {
    private String caminhoSom;

    public MemeButton(String nome, String caminhoImagem, String som){
        setText(nome);

        ImageIcon icon = new ImageIcon(caminhoSom);
        Image img = icon.getImage();
        Image ImagemRedimensionada = img.getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        setIcon(new ImageIcon(ImagemRedimensionada));

        this.caminhoSom = som;
    }

    public String getCaminhoSom(){
        return caminhoSom;
    }

}
