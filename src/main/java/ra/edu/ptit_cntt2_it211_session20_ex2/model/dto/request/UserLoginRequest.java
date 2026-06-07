package ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.request;

import lombok.Data;

@Data
public class UserLoginRequest {
    private String username;
    private String password;
}
