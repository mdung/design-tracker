package com.designtracker.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssetResponse {
    private Long id;
    private Long projectId;
    private String projectName;
    private String name;
    private String fileType;
    private Long fileSize;
    private Integer version;
    private Long uploadedById;
    private String uploadedByName;
    private LocalDateTime createdAt;
}

