package Main;

import javax.swing.*;

public class MemeButton extends JButton {
    private String caminhoSom;

    public MemeButton(String nome, String Imagem, String som){
        setText(nome);
        setIcon(new ImageIcon(Imagem));

        this.caminhoSom = som;
    }

    public String getCaminhoSom(){
        return caminhoSom;
    }

}
