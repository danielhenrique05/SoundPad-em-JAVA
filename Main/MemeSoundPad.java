package Main;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class MemeSoundPad  extends JFrame {
    private JPanel painel;
    private SoundPlayer player =  new SoundPlayer();

    public MemeSoundPad() {
        setTitle("Meme Sound Pad");
        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);


        painel = new JPanel(new GridLayout(3, 3, 10, 10));
        painel.setBackground(Color.lightGray);
        painel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));


        adicionarBotaoMeme("ErrorSound","src/resources/Images/ErrorMemeIMG.png","src/resources/sounds/ErrorMeme.wav");
        adicionarBotaoMeme("AnimeWow","src/resources/Images/AnimeWow.png","src/resources/sounds/AnimeWow.wav");
        adicionarBotaoMeme("GalinhaGritando","src/resources/Images/galinhaScream.png","src/resources/sounds/galinhaScream.wav");
        adicionarBotaoMeme("Mibombo","src/resources/Images/mibombo.png","src/resources/sounds/mibombo.wav");
        adicionarBotaoMeme("Faah","src/resources/Images/faaah.png","src/resources/sounds/Faaah.wav");
        adicionarBotaoMeme("MetalPipe","src/resources/Images/metalpipe.png","src/resources/sounds/metalPipe.wav");
        adicionarBotaoMeme("Romance","src/resources/Images/lover.png","src/resources/sounds/romance.wav");
        adicionarBotaoMeme("Bruh","src/resources/Images/bruh.png","src/resources/sounds/Bruh.wav");
        adicionarBotaoMeme("TomeRodrigoFaro","src/resources/Images/tomerodrigofaro.png","src/resources/sounds/TomeRodrigoFaro.wav");

        add(painel);
        setVisible(true);

    }

    private void adicionarBotaoMeme(String nome, String imagem, String som) {

        MemeButton botao = new MemeButton(nome, imagem, som);

        botao.addActionListener(e -> {
            new Thread(() -> player.Tocar(botao.getCaminhoSom())).start();
            System.out.println("clicou");
        });

        painel.add(botao);
    }


    public static void main(String[] args) {
        new MemeSoundPad();

        System.out.println(new File("src/resources/images/ErrorMemeIMG.png").exists());
    }

}
