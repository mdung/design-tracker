package com.designtracker.service;

import com.designtracker.dto.response.AssetResponse;
import com.designtracker.exception.ResourceNotFoundException;
import com.designtracker.model.Asset;
import com.designtracker.model.Project;
import com.designtracker.model.User;
import com.designtracker.repository.AssetRepository;
import com.designtracker.repository.ProjectRepository;
import com.designtracker.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AssetService {

    private final AssetRepository assetRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final String uploadDir = "./uploads";

    public AssetService(AssetRepository assetRepository, ProjectRepository projectRepository,
                       UserRepository userRepository) {
        this.assetRepository = assetRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
        
        // Create upload directory if it doesn't exist
        try {
            Files.createDirectories(Paths.get(uploadDir));
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory", e);
        }
    }

    @Transactional
    public AssetResponse uploadAsset(Long projectId, MultipartFile file, Long uploadedById) throws IOException {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        User uploadedBy = userRepository.findById(uploadedById)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String originalFilename = file.getOriginalFilename();
        String fileExtension = originalFilename != null && originalFilename.contains(".")
                ? originalFilename.substring(originalFilename.lastIndexOf("."))
                : "";

        String uniqueFilename = UUID.randomUUID().toString() + fileExtension;
        Path filePath = Paths.get(uploadDir, uniqueFilename);

        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        Asset asset = new Asset();
        asset.setProject(project);
        asset.setName(originalFilename != null ? originalFilename : "unnamed");
        asset.setFilePath(filePath.toString());
        asset.setFileType(file.getContentType());
        asset.setFileSize(file.getSize());
        asset.setVersion(1);
        asset.setUploadedBy(uploadedBy);

        asset = assetRepository.save(asset);
        return mapToResponse(asset);
    }

    public List<AssetResponse> getAssetsByProject(Long projectId) {
        return assetRepository.findByProjectId(projectId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public AssetResponse getAssetById(Long id) {
        Asset asset = assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));
        return mapToResponse(asset);
    }

    @Transactional
    public void deleteAsset(Long id) throws IOException {
        Asset asset = assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));

        // Delete file from filesystem
        Path filePath = Paths.get(asset.getFilePath());
        if (Files.exists(filePath)) {
            Files.delete(filePath);
        }

        assetRepository.delete(asset);
    }

    public byte[] downloadAsset(Long id) throws IOException {
        Asset asset = assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));

        Path filePath = Paths.get(asset.getFilePath());
        if (!Files.exists(filePath)) {
            throw new ResourceNotFoundException("File not found on disk");
        }

        return Files.readAllBytes(filePath);
    }

    private AssetResponse mapToResponse(Asset asset) {
        AssetResponse response = new AssetResponse();
        response.setId(asset.getId());
        response.setProjectId(asset.getProject().getId());
        response.setProjectName(asset.getProject().getName());
        response.setName(asset.getName());
        response.setFileType(asset.getFileType());
        response.setFileSize(asset.getFileSize());
        response.setVersion(asset.getVersion());
        response.setCreatedAt(asset.getCreatedAt());
        
        if (asset.getUploadedBy() != null) {
            response.setUploadedById(asset.getUploadedBy().getId());
            response.setUploadedByName(asset.getUploadedBy().getName());
        }

        return response;
    }
}

