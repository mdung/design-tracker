package com.designtracker.controller;

import com.designtracker.dto.request.TimeEntryRequest;
import com.designtracker.dto.response.TimeEntryResponse;
import com.designtracker.security.SecurityUser;
import com.designtracker.service.TimeEntryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/time-entries")
@CrossOrigin(origins = "*")
public class TimeEntryController {

    private final TimeEntryService timeEntryService;

    public TimeEntryController(TimeEntryService timeEntryService) {
        this.timeEntryService = timeEntryService;
    }

    @GetMapping
    public ResponseEntity<List<TimeEntryResponse>> getAllTimeEntries() {
        return ResponseEntity.ok(timeEntryService.getAllTimeEntries());
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<TimeEntryResponse>> getTimeEntriesByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(timeEntryService.getTimeEntriesByProject(projectId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TimeEntryResponse>> getTimeEntriesByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(timeEntryService.getTimeEntriesByUser(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TimeEntryResponse> getTimeEntryById(@PathVariable Long id) {
        return ResponseEntity.ok(timeEntryService.getTimeEntryById(id));
    }

    @PostMapping
    public ResponseEntity<TimeEntryResponse> createTimeEntry(
            @Valid @RequestBody TimeEntryRequest request,
            @AuthenticationPrincipal SecurityUser user) {
        return new ResponseEntity<>(
                timeEntryService.createTimeEntry(request, user.getId()),
                HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TimeEntryResponse> updateTimeEntry(
            @PathVariable Long id,
            @Valid @RequestBody TimeEntryRequest request) {
        return ResponseEntity.ok(timeEntryService.updateTimeEntry(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTimeEntry(@PathVariable Long id) {
        timeEntryService.deleteTimeEntry(id);
        return ResponseEntity.noContent().build();
    }
}

