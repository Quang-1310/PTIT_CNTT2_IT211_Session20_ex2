package ra.edu.ptit_cntt2_it211_session20_ex2.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.request.RefreshTokenRequest;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.request.UserLoginRequest;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response.JWTResponse;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.entity.Account;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.entity.TokenSession;
import ra.edu.ptit_cntt2_it211_session20_ex2.repository.AccountRepository;
import ra.edu.ptit_cntt2_it211_session20_ex2.repository.TokenSessionRepository;
import ra.edu.ptit_cntt2_it211_session20_ex2.security.jwt.JWTProvider;
import ra.edu.ptit_cntt2_it211_session20_ex2.security.principal.CustomUserDetails;
import ra.edu.ptit_cntt2_it211_session20_ex2.service.AuthService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final JWTProvider jwtProvider;
    private final AccountRepository accountRepository;
    private final TokenSessionRepository tokenSessionRepository;

    @Override
    public JWTResponse login(UserLoginRequest userLogin) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userLogin.getUsername(), userLogin.getPassword())
        );
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        String accessToken = jwtProvider.generateToken(userDetails);

        Account account = accountRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        TokenSession tokenSession = TokenSession.builder()
                .refreshTokenValue(UUID.randomUUID().toString())
                .isRevoked(false)
                .isExpired(false)
                .account(account)
                .build();
        tokenSessionRepository.save(tokenSession);

        return JWTResponse.builder()
                .accessToken(accessToken)
                .refreshToken(tokenSession.getRefreshTokenValue())
                .username(userDetails.getUsername())
                .roles(userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList())
                .build();
    }

    @Override
    public JWTResponse refreshToken(RefreshTokenRequest request) {
        TokenSession session = tokenSessionRepository.findByRefreshTokenValue(request.getRefreshToken())
                .orElseThrow(() -> new RuntimeException("Refresh Token không tồn tại"));

        if (session.getIsRevoked() || session.getIsExpired()) {
            throw new RuntimeException("Refresh Token đã hết hạn hoặc bị thu hồi");
        }

        Account account = session.getAccount();
        CustomUserDetails userDetails = CustomUserDetails.builder()
                .id(account.getId())
                .username(account.getUsername())
                .password(account.getPassword())
                .enabled(account.getIsActive())
                .authorities(account.getRoles().stream().map(r -> new SimpleGrantedAuthority(r.getRoleName())).toList())
                .build();

        String newAccessToken = jwtProvider.generateToken(userDetails);

        return JWTResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(session.getRefreshTokenValue())
                .username(account.getUsername())
                .roles(userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList())
                .build();
    }

    @Override
    public void logout(String username) {
        List<TokenSession> sessions = tokenSessionRepository.findAllByAccount_Username(username);
        sessions.stream().forEach(session -> session.setIsRevoked(true));
        tokenSessionRepository.saveAll(sessions);
    }
}
