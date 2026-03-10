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

        adicionarBotaoMeme();
        adicionarBotaoMeme();
        adicionarBotaoMeme();
        adicionarBotaoMeme();
        adicionarBotaoMeme();
        adicionarBotaoMeme();


        add(painel);
        setVisible(true);

    }

    private void adicionarBotaoMeme(String nome, String imagem, String som) {

        MemeButton botao = new MemeButton(nome, imagem, som);

        botao.addActionListener(e -> {
            new Thread(() -> player.tocar(botao.getCaminhoSom())).start();
        });

        painel.add(botao);
    }


    public static void main(String[] args) {
        new MemeSoundPad();
    }

}
