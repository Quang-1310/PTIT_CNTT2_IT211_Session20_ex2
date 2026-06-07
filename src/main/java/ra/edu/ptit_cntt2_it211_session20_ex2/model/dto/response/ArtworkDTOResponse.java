package ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ArtworkDTOResponse {
    private Long id;
    private String title;
    private String description;
    private Boolean isPublished;
    private String ownerName;
}
