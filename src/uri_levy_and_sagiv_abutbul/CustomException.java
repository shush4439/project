package uri_levy_and_sagiv_abutbul;

import java.io.Serializable;
@SuppressWarnings("all")
public class CustomException extends Exception implements Serializable {
    public CustomException(String message) {
        super(message);
    }
}