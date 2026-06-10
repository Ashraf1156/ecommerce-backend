package org.example.tdecomm.model;

import jakarta.persistence.*;

@Entity
@Table(name = "store_settings")
public class StoreSettings {

    @Id
    private Long id; // We will use a fixed ID like 1L for the singleton settings row

    private String websiteName;
    private String logoUrl;
    
    @Column(columnDefinition = "TEXT")
    private String footerDescription;
    
    private String contactPhone;
    
    @Column(columnDefinition = "TEXT")
    private String contactAddress;
    
    private String whatsappNumber;

    public StoreSettings() {
    }

    public StoreSettings(Long id, String websiteName, String logoUrl, String footerDescription, String contactPhone, String contactAddress, String whatsappNumber) {
        this.id = id;
        this.websiteName = websiteName;
        this.logoUrl = logoUrl;
        this.footerDescription = footerDescription;
        this.contactPhone = contactPhone;
        this.contactAddress = contactAddress;
        this.whatsappNumber = whatsappNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWebsiteName() {
        return websiteName;
    }

    public void setWebsiteName(String websiteName) {
        this.websiteName = websiteName;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getFooterDescription() {
        return footerDescription;
    }

    public void setFooterDescription(String footerDescription) {
        this.footerDescription = footerDescription;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getContactAddress() {
        return contactAddress;
    }

    public void setContactAddress(String contactAddress) {
        this.contactAddress = contactAddress;
    }

    public String getWhatsappNumber() {
        return whatsappNumber;
    }

    public void setWhatsappNumber(String whatsappNumber) {
        this.whatsappNumber = whatsappNumber;
    }
}
