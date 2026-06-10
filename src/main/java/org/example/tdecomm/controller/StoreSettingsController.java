package org.example.tdecomm.controller;

import org.example.tdecomm.model.StoreSettings;
import org.example.tdecomm.service.StoreSettingsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StoreSettingsController {

    private final StoreSettingsService storeSettingsService;

    public StoreSettingsController(StoreSettingsService storeSettingsService) {
        this.storeSettingsService = storeSettingsService;
    }

    @GetMapping("/settings")
    public ResponseEntity<StoreSettings> getSettings() {
        return ResponseEntity.ok(storeSettingsService.getSettings());
    }

    @PutMapping("/admin/settings")
    public ResponseEntity<StoreSettings> updateSettings(@RequestBody StoreSettings settings) {
        return ResponseEntity.ok(storeSettingsService.updateSettings(settings));
    }
}
