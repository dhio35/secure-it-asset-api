package id.co.bni.secure_it_asset_api.repository;

import id.co.bni.secure_it_asset_api.entity.ItAsset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItAssetRepository extends JpaRepository<ItAsset, Long> {

}
