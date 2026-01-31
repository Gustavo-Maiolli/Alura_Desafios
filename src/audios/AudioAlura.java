package audios;

import java.util.Scanner;

public class AudioAlura {

    Scanner read = new Scanner(System.in);

    private String nome;
    private String resposta;
    private boolean classificacoes;
    private double duracao;
    private int reproducoes;
    private int likes;

    public String getNome() {
        return nome;
    }

    public void setNome() {
        System.out.println("Qual o nome do podcast ou musica?");
        nome = read.nextLine();
    }

    public void setResposta() {
        System.out.println("Este audio é um podcast? Caso for responda 'SIM' ou 'Não' para prosseguir");
        resposta = read.nextLine();
        if (resposta.equals("SIM")){
            classificacoes = true;
        } else if (resposta.equals("NÃO")){
            classificacoes = false;
        } else {
            System.out.println("Resposta inválida, tente novamente");
            setResposta();
        }
    }

    private void Classificacoes() {
        if (classificacoes == true){
            System.out.println("Este é um podcast");
        } else {
            System.out.println("Este é uma música");
        }
    }

    public boolean getClassificacoes() {
        return classificacoes;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao() {
        System.out.println("Qual a duração?");
        duracao = read.nextDouble();
        read.nextLine();
    }

    public int getReproducoes() {
        return reproducoes;
    }

    public void setReproducoes() {
        System.out.println("Qual o total de reproduções?");
        reproducoes = read.nextInt();
        read.nextLine();
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes() {
        System.out.println("Qual o total de likes?");
        likes = read.nextInt();
    }


}
