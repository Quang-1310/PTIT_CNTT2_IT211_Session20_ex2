package ra.edu.ptit_cntt2_it211_session20_ex2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.request.RefreshTokenRequest;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.request.UserLoginRequest;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response.JWTResponse;
import ra.edu.ptit_cntt2_it211_session20_ex2.service.AuthService;


@RestController
@RequestMapping("/api/gallery/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiDataResponse<JWTResponse>> login(@RequestBody UserLoginRequest userLogin) {
        JWTResponse response = authService.login(userLogin);
        return ResponseEntity.ok(new ApiDataResponse<>(true, "Đăng nhập thành công", response, null, HttpStatus.OK));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiDataResponse<JWTResponse>> refresh(@RequestBody RefreshTokenRequest request) {
        JWTResponse response = authService.refreshToken(request);
        return ResponseEntity.ok(new ApiDataResponse<>(true, "Làm mới mã thành công", response, null, HttpStatus.OK));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiDataResponse<String>> logout() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        authService.logout(username);
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok(new ApiDataResponse<>(true, "Đăng xuất thành công", "Hủy phiên hoàn tất", null, HttpStatus.OK));
    }
}
