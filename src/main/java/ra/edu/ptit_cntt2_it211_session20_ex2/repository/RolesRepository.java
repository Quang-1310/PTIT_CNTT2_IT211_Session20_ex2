package ra.edu.ptit_cntt2_it211_session20_ex2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.entity.Role;

@Repository
public interface RolesRepository extends JpaRepository<Role, Long> {
}
