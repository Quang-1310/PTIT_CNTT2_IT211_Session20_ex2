package ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
@AllArgsConstructor
public class ApiDataResponse<T> {
    private boolean status;
    private String message;
    private T data;
    private Object errors;
    private HttpStatus httpStatus;
}
