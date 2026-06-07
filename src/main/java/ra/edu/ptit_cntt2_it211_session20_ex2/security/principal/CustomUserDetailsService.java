package ra.edu.ptit_cntt2_it211_session20_ex2.security.principal;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.entity.Account;
import ra.edu.ptit_cntt2_it211_session20_ex2.repository.AccountRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account = accountRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tồn tại tài khoản: " + username));

        return CustomUserDetails.builder()
                .id(account.getId())
                .username(account.getUsername())
                .password(account.getPassword())
                .enabled(account.getIsActive())
                .authorities(account.getRoles().stream()
                        .map(r -> new SimpleGrantedAuthority(r.getRoleName()))
                        .toList())
                .build();
    }
}
