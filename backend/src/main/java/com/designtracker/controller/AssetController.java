package com.designtracker.controller;

import com.designtracker.dto.response.AssetResponse;
import com.designtracker.security.SecurityUser;
import com.designtracker.service.AssetService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/assets")
@CrossOrigin(origins = "*")
public class AssetController {

    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<AssetResponse>> getAssetsByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(assetService.getAssetsByProject(projectId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssetResponse> getAssetById(@PathVariable Long id) {
        return ResponseEntity.ok(assetService.getAssetById(id));
    }

    @PostMapping("/upload")
    public ResponseEntity<AssetResponse> uploadAsset(
            @RequestParam("projectId") Long projectId,
            @RequestParam("file") MultipartFile file,
            @AuthenticationPrincipal SecurityUser user) throws IOException {
        return new ResponseEntity<>(
                assetService.uploadAsset(projectId, file, user.getId()),
                HttpStatus.CREATED);
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadAsset(@PathVariable Long id) throws IOException {
        byte[] fileData = assetService.downloadAsset(id);
        AssetResponse asset = assetService.getAssetById(id);

        ByteArrayResource resource = new ByteArrayResource(fileData);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + asset.getName() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAsset(@PathVariable Long id) throws IOException {
        assetService.deleteAsset(id);
        return ResponseEntity.noContent().build();
    }
}

