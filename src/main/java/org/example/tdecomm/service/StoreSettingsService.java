package org.example.tdecomm.service;

import org.example.tdecomm.model.StoreSettings;
import org.example.tdecomm.repository.StoreSettingsRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StoreSettingsService {

    private final StoreSettingsRepository storeSettingsRepository;
    private static final Long SETTINGS_ID = 1L;

    public StoreSettingsService(StoreSettingsRepository storeSettingsRepository) {
        this.storeSettingsRepository = storeSettingsRepository;
    }

    public StoreSettings getSettings() {
        Optional<StoreSettings> optionalSettings = storeSettingsRepository.findById(SETTINGS_ID);
        if (optionalSettings.isPresent()) {
            return optionalSettings.get();
        } else {
            // Create default settings if none exist
            StoreSettings defaultSettings = new StoreSettings(
                    SETTINGS_ID,
                    "TD E-Commerce",
                    "", // Default no logo, fallback to text
                    "Your premium destination for hand-tested, verified new and pre-owned smartphones and premium accessories.",
                    "+91 80740 29899",
                    "TD E-Commerce Store,\nMain Road Market,\nHyderabad, Telangana, India",
                    "918074029899"
            );
            return storeSettingsRepository.save(defaultSettings);
        }
    }

    public StoreSettings updateSettings(StoreSettings updatedSettings) {
        StoreSettings currentSettings = getSettings();
        
        if (updatedSettings.getWebsiteName() != null) {
            currentSettings.setWebsiteName(updatedSettings.getWebsiteName());
        }
        if (updatedSettings.getLogoUrl() != null) {
            currentSettings.setLogoUrl(updatedSettings.getLogoUrl());
        }
        if (updatedSettings.getFooterDescription() != null) {
            currentSettings.setFooterDescription(updatedSettings.getFooterDescription());
        }
        if (updatedSettings.getContactPhone() != null) {
            currentSettings.setContactPhone(updatedSettings.getContactPhone());
        }
        if (updatedSettings.getContactAddress() != null) {
            currentSettings.setContactAddress(updatedSettings.getContactAddress());
        }
        if (updatedSettings.getWhatsappNumber() != null) {
            currentSettings.setWhatsappNumber(updatedSettings.getWhatsappNumber());
        }

        return storeSettingsRepository.save(currentSettings);
    }
}
