package mvc.model.forStudio.exceptions;

public class DuplicateStudioException extends RuntimeException {
    private static final long serialVersionUID = 1L;


    public DuplicateStudioException(String name) {
        super("Studio name: " + name + " already exists");
    }
}
