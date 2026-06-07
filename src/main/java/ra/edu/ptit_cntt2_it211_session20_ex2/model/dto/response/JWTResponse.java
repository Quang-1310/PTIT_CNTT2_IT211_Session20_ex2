package ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
@Builder
public class JWTResponse {
    private String accessToken;
    private String refreshToken;
    private String username;
    private List<String> roles;
}
