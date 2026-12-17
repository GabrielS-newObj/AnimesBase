package mvc.model.forStudio.exceptions;

public class StudioNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;


    public StudioNotFoundException(int id) {
        super("Studio id not found: " + id);
    }

}
