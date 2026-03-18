package in.sb.main.exception;



import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(Exception.class)
    public String handle(Exception e) {

        return "Error: " + e.getMessage();

    }
}
