package ra.edu.ptit_cntt2_it211_session20_ex2.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.entity.Account;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.entity.Artwork;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.entity.Role;
import ra.edu.ptit_cntt2_it211_session20_ex2.repository.AccountRepository;
import ra.edu.ptit_cntt2_it211_session20_ex2.repository.ArtworkRepository;
import ra.edu.ptit_cntt2_it211_session20_ex2.repository.RolesRepository;


import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AccountRepository accountRepository;
    private final ArtworkRepository artworkRepository;
    private final PasswordEncoder passwordEncoder;
    private final RolesRepository rolesRepository;

    @Override
    public void run(String... args) throws Exception {
        if (accountRepository.count() > 0) {
            return;
        }

        Role adminRole = Role.builder().roleName("ROLE_ADMIN").build();
        Role artistRole = Role.builder().roleName("ROLE_ARTIST").build();
        rolesRepository.saveAll(List.of(adminRole, artistRole));

        Account admin = Account.builder()
                .username("admin_user")
                .password(passwordEncoder.encode("123456"))
                .isActive(true)
                .roles(List.of(adminRole))
                .build();

        Account artist1 = Account.builder()
                .username("artist1")
                .password(passwordEncoder.encode("123456"))
                .isActive(true)
                .roles(List.of(artistRole))
                .build();

        Account artist2 = Account.builder()
                .username("artist2")
                .password(passwordEncoder.encode("123456"))
                .isActive(true)
                .roles(List.of(artistRole))
                .build();

        accountRepository.saveAll(List.of(admin, artist1, artist2));

        Artwork artwork1 = Artwork.builder()
                .title("Bình Minh Trên Biển")
                .description("Tranh phong cảnh sơn dầu công khai")
                .isPublished(true)
                .owner(artist1)
                .build();

        Artwork artwork2 = Artwork.builder()
                .title("Ý Tưởng Bí Mật")
                .description("Bản phác thảo chưa công bố của nghệ sĩ 1")
                .isPublished(false)
                .owner(artist1)
                .build();

        Artwork artwork3 = Artwork.builder()
                .title("Mùa Thu Hà Nội")
                .description("Tranh nghệ thuật công khai của nghệ sĩ 2")
                .isPublished(true)
                .owner(artist2)
                .build();

        Artwork artwork4 = Artwork.builder()
                .title("Dự Án Độc Quyền")
                .description("Tác phẩm chưa xuất bản của nghệ sĩ 2")
                .isPublished(false)
                .owner(artist2)
                .build();

        artworkRepository.saveAll(List.of(artwork1, artwork2, artwork3, artwork4));

        System.out.println("=== KHỞI TẠO DỮ LIỆU MẪU THÀNH CÔNG ===");
    }
}
