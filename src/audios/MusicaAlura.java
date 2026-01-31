package audios;

public class MusicaAlura extends AudioAlura {
    private String artista;
    private String albumresposta;
    private String nomeAlbum;
    private boolean album;

    public String getArtista() {
        return artista;
    }

    public void setArtista() {
        this.artista = artista;
    }

    public boolean isAlbum() {
        return album;
    }

    public void setAlbum() {
        System.out.println("A musica faz parte de algum album? Responda com 'SIM' ou 'NÃO' ");
        albumresposta = read.nextLine();
        if (albumresposta.equals("SIM")){
            album = true;
        } else {
            album = false;
        }
    }

    public String getNomeAlbum() {
        return nomeAlbum;
    }

    public void setNomeAlbum() {
        nomeAlbum = read.nextLine();
    }
}
