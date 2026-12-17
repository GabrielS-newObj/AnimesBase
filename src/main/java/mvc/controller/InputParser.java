package mvc.controller;

public final class InputParser {

    private InputParser() {
    }

    public static int parseId(String txt) {
        try {
            return Integer.parseInt(txt.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("id must be an integer!");
        }
    }
}
