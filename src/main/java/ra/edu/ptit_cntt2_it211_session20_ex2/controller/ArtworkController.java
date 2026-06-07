package ra.edu.ptit_cntt2_it211_session20_ex2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session20_ex2.model.dto.response.ArtworkDTOResponse;
import ra.edu.ptit_cntt2_it211_session20_ex2.service.ArtworkService;

import java.util.List;

@RestController
@RequestMapping("/api/gallery/artworks")
@RequiredArgsConstructor
public class ArtworkController {
    private final ArtworkService artworkService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<ArtworkDTOResponse>>> getArtworks() {
        List<ArtworkDTOResponse> list = artworkService.getAllArtworksForCurrentUser();
        return ResponseEntity.ok(new ApiDataResponse<>(true, "Tải danh sách tác phẩm thành công", list, null, HttpStatus.OK));
    }
}
