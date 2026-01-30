package audios;


public class PodcastAlura extends AudioAlura {
    private String tema;
    private int participantes;

    public void setTema() {
        System.out.println("Qual o tema do podcast?");
        tema = read.nextLine();
    }

    public void setParticipantes() {
        System.out.println("Haviam quantos participantes?");
        participantes = read.nextInt();
    }

    public void mostrar(){
        getNome();
        System.out.println("O podcast tem um total de "+ getReproducoes());
        System.out.println("Com um total de "+ getLikes() + " Likes");
    }
}
