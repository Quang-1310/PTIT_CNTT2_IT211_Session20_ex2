package ra.edu.ptit_cntt2_it211_session20_ex2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.entity.Artwork;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
}
