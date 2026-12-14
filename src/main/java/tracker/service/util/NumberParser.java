package tracker.service.util;

public class NumberParser {

    public int parseToInt(String line) {
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Field must be a number");
        }
    }

    public double parseToDouble(String line) {
        try {
            String rawLine = line.replace(",", ".");
            return Double.parseDouble(rawLine);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Field must be a number");
        }
    }
}
