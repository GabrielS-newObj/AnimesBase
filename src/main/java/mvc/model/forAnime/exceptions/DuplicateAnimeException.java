package mvc.model.forAnime.exceptions;

public class DuplicateAnimeException extends RuntimeException {
    private static final long serialVersionUID = 1L;


    public DuplicateAnimeException(String name) {
        super("Anime name: " + name + " already exists");
    }

}
