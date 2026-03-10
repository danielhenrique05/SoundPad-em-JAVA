package Main;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;

public class SoundPlayer {
    public void Tocar(String caminhoSom){
        try{
            File arquivo = new File(caminhoSom);
            AudioInputStream  audioStream = AudioSystem.getAudioInputStream(arquivo);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();


        } catch (Exception e) {
            System.out.println("Erro ao tocar o som:" + caminhoSom);
            e.printStackTrace();
        }
    }

}
