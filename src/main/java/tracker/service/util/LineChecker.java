package tracker.service.util;

import tracker.exceptions.InputException;

public class LineChecker {

    public void checkLines(String... lines) {
        boolean flag = true;
        for (String line : lines) {
            if (line.isBlank()) {
                throw new InputException("Fields must not be empty");
            }
        }
    }
}
