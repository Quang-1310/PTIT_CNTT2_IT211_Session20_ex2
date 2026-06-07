package ra.edu.ptit_cntt2_it211_session20_ex2.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "artworks")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Artwork {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(name = "is_published")
    private Boolean isPublished;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "owner_id", nullable = false)
    private Account owner;
}
