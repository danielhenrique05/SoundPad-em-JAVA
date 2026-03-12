package Main;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.ExecutionException;


public class MemeButton extends JButton {
    private String caminhoSom;

    public MemeButton(String nome, String caminhoImagem, String som){
        setText(nome);

        try{
            ImageIcon icon = new ImageIcon(caminhoImagem);

            if(icon.getIconWidth()== -1){
                throw new Exception("Imagem nao encontrada!");
            }

            Image img = icon.getImage();
            Image ImagemRedimensionada = img.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            setIcon(new ImageIcon(ImagemRedimensionada));


        }catch ( Exception e){
            System.out.println("Error ao carregar imagem:" + caminhoImagem);
        }

        setHorizontalTextPosition(JButton.CENTER);
        setVerticalTextPosition(JButton.BOTTOM);

        setFont(new Font("Comic Sans MS", Font.BOLD,14));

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
