package id.co.bni.secure_it_asset_api.controller;

import id.co.bni.secure_it_asset_api.entity.ItAsset;
import id.co.bni.secure_it_asset_api.service.ItAssetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
public class ItAssetController {

    private final ItAssetService service;

    public ItAssetController(ItAssetService service) {
        this.service = service;
    }

    @GetMapping
    public List<ItAsset> getAllAssets() {
        return service.getAllAssets();
    }

    @GetMapping("/summary")
    public Map<String, Long> getAssetSummary() {
        return service.getAssetSummary();
    }

    @GetMapping("/{id}")
    public ItAsset getAssetById(@PathVariable Long id) {
        return service.getAssetById(id);
    }

    @PostMapping
    public ResponseEntity<ItAsset> createAsset(
            @Valid @RequestBody ItAsset asset) {
        ItAsset createdAsset = service.createAsset(asset);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAsset);
    }

    @PutMapping("/{id}")
    public ItAsset updateAsset(
            @PathVariable Long id,
            @Valid @RequestBody ItAsset asset) {
        return service.updateAsset(id, asset);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAsset(@PathVariable Long id) {
        service.deleteAsset(id);
        return ResponseEntity.noContent().build();
    }
}
