package uri_levy_and_eden_lavi;

import java.io.Serializable;

public class CustomException extends Exception implements Serializable {
    public CustomException(String message) {
        super(message);
    }
}