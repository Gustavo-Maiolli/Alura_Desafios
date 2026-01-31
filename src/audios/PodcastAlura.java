package audios;


public class PodcastAlura extends AudioAlura {
    private String tema;
    private int participantes;

    public void setTema() {
        System.out.println("Qual o tema do podcast?");
        tema = read.nextLine();
    }

    private String getTema() {
        return tema;
    }

    public void setParticipantes() {
        System.out.println("Haviam quantos participantes?");
        participantes = read.nextInt();
    }

    private int getParticipantes() {
        return participantes;
    }

    public void mostrar(){
        System.out.println("O podcast "+ getNome() +" tem um total de "+ getReproducoes() + " reproduções");
        System.out.println("Com um total de "+ getLikes() + " Likes e "+ getParticipantes() + " participantes, sendo o tema alvo "+ getTema());
    }
}
