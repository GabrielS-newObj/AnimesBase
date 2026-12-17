package mvc.model.forAnime.exceptions;

public class AnimeNotSavedException extends RuntimeException {
    private static final long serialVersionUID = 1L;


    public AnimeNotSavedException() {
        super("Anime Not Saved");
    }

    public AnimeNotSavedException(String reason) {
        super("Anime Not Saved: " + reason);
    }
}
