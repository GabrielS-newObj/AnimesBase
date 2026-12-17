package mvc.model.forStudio.exceptions;

public class StudioNotSavedException extends RuntimeException {
    private static final long serialVersionUID = 1L;


    public StudioNotSavedException() {
        super("Studio Not Saved");
    }

}
