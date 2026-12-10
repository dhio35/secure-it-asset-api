
package id.co.bni.secure_it_asset_api.service;

import id.co.bni.secure_it_asset_api.entity.ItAsset;
import id.co.bni.secure_it_asset_api.repository.ItAssetRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

@Service
public class ItAssetService {

    private final ItAssetRepository repository;

    public ItAssetService(ItAssetRepository repository) {
        this.repository = repository;
    }

    public List<ItAsset> getAllAssets() {
        return repository.findAll();
    }

    public ItAsset getAssetById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Asset not found"
                ));
    }

    public ItAsset createAsset(ItAsset asset) {

        LocalDateTime now = LocalDateTime.now();

        asset.setCreatedAt(now);
        asset.setUpdatedAt(now);

        return repository.save(asset);
    }

    public ItAsset updateAsset(Long id, ItAsset asset) {

        ItAsset existingAsset = getAssetById(id);

        existingAsset.setAssetCode(asset.getAssetCode());
        existingAsset.setAssetName(asset.getAssetName());
        existingAsset.setCategory(asset.getCategory());
        existingAsset.setBrand(asset.getBrand());
        existingAsset.setSerialNumber(asset.getSerialNumber());
        existingAsset.setLocation(asset.getLocation());
        existingAsset.setStatus(asset.getStatus());
        existingAsset.setUpdatedAt(LocalDateTime.now());

        return repository.save(existingAsset);
    }

    public void deleteAsset(Long id) {
        ItAsset asset = getAssetById(id);
        repository.delete(asset);
    }

    public Map<String, Long> getAssetSummary() {
        List<ItAsset> assets = repository.findAll();

        Map<String, Long> summary = new HashMap<>();

        summary.put("totalServers", (long) assets.stream()
                .filter(asset -> "SERVER".equals(asset.getCategory()))
                .count());

        summary.put("up", assets.stream()
                .filter(asset -> "SERVER".equals(asset.getCategory()))
                .filter(asset -> "UP".equals(asset.getStatus()))
                .count());

        summary.put("down", assets.stream()
                .filter(asset -> "SERVER".equals(asset.getCategory()))
                .filter(asset -> "DOWN".equals(asset.getStatus()))
                .count());

        return summary;
    }
}
