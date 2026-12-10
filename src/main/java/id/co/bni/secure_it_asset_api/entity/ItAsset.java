
package id.co.bni.secure_it_asset_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "IT_ASSET")
public class ItAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Asset code is required")
    @Size(max = 30, message = "Asset code maximum 30 characters")
    @Column(name = "ASSET_CODE", nullable = false, unique = true, length = 30)
    private String assetCode;

    @NotBlank(message = "Asset name is required")
    @Size(max = 100, message = "Asset name maximum 100 characters")
    @Column(name = "ASSET_NAME", nullable = false, length = 100)
    private String assetName;

    @NotBlank(message = "Category is required")
    @Size(max = 50, message = "Category maximum 50 characters")
    @Column(name = "CATEGORY", nullable = false, length = 50)
    private String category;

    @Size(max = 50, message = "Brand maximum 50 characters")
    @Column(name = "BRAND", length = 50)
    private String brand;

    @Size(max = 100, message = "Serial number maximum 100 characters")
    @Column(name = "SERIAL_NUMBER", length = 100)
    private String serialNumber;

    @Size(max = 100, message = "Location maximum 100 characters")
    @Column(name = "LOCATION", length = 100)
    private String location;

    @NotBlank(message = "Status is required")
    @Pattern(
            regexp = "UP|DOWN",
            message = "Status must be UP or DOWN"
    )
    @Column(name = "STATUS", nullable = false, length = 20)
    private String status = "UP";

    @Column(name = "CREATED_AT", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT", nullable = false)
    private LocalDateTime updatedAt;

    public ItAsset() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
