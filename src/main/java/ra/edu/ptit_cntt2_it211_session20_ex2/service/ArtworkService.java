package ra.edu.ptit_cntt2_it211_session20_ex2.service;

import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response.ArtworkDTOResponse;

import java.util.List;

public interface ArtworkService {
    List<ArtworkDTOResponse> getAllArtworksForCurrentUser();
}
