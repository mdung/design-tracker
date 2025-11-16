package com.designtracker.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TimeEntryRequest {
    @NotNull
    private Long projectId;
    
    private Long taskId;
    
    @NotNull
    @Positive
    private BigDecimal hours;
    
    private String description;
    
    @NotNull
    private LocalDate date;
}

