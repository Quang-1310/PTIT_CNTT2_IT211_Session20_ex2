package ra.edu.ptit_cntt2_it211_session20_ex2.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response.ArtworkDTOResponse;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.entity.Artwork;
import ra.edu.ptit_cntt2_it211_session20_ex2.repository.ArtworkRepository;
import ra.edu.ptit_cntt2_it211_session20_ex2.security.principal.CustomUserDetails;
import ra.edu.ptit_cntt2_it211_session20_ex2.service.ArtworkService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtworkServiceImpl implements ArtworkService {
    private final ArtworkRepository artworkRepository;
    @Override
    public List<ArtworkDTOResponse> getAllArtworksForCurrentUser() {
        CustomUserDetails currentUser = (CustomUserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();

        boolean isAdmin = currentUser.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        List<Artwork> allArtworks = artworkRepository.findAll();

        return allArtworks.stream()
                .filter(artwork -> {
                    if (isAdmin) {
                        return true;
                    }
                    return artwork.getIsPublished() || artwork.getOwner().getId().equals(currentUser.getId());
                })
                .map(artwork -> ArtworkDTOResponse.builder()
                        .id(artwork.getId())
                        .title(artwork.getTitle())
                        .description(artwork.getDescription())
                        .isPublished(artwork.getIsPublished())
                        .ownerName(artwork.getOwner().getUsername())
                        .build())
                .toList();
    }
}
