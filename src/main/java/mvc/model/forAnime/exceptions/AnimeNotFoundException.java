package mvc.model.forAnime.exceptions;

public class AnimeNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;


    public AnimeNotFoundException(String name) {
        super("Anime name not found: " + name);
    }

    public AnimeNotFoundException(int id) {
        super("Anime id not found: " + id);
    }

}
