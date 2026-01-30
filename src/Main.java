import audios.MusicaAlura;
import audios.PodcastAlura;

public class Main {
    static void main() {

        //Podcast
        PodcastAlura audio = new PodcastAlura();
        audio.setNome();
        audio.setDuracao();
        audio.setResposta();
        audio.setLikes();
        audio.setReproducoes();

        if(audio.getClassificacoes() == true){
            audio.setTema();
            audio.setParticipantes();
            audio.mostrar();
        }
    }
}
