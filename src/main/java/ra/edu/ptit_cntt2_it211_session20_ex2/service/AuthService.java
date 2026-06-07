package ra.edu.ptit_cntt2_it211_session20_ex2.service;

import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.request.RefreshTokenRequest;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.request.UserLoginRequest;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response.JWTResponse;

public interface AuthService {
    JWTResponse login(UserLoginRequest userLogin);
    JWTResponse refreshToken(RefreshTokenRequest request);
    void logout(String username);
}
