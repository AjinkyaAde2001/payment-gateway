package com.razorpay.merchant.entity;

import com.razorpay.common.enums.Environment;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "api_key")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiKey {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "merchant_id", nullable = false)
    private Merchant merchant;

    @Column(nullable = false, length = 50, unique = true)
    private String keyId;

    @Column(nullable = false, length = 200)
    private String keySecretHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Environment environment;

    @Column(nullable = false)
    @Builder.Default
    private boolean enabled = true;


    private java.time.LocalDateTime lastUsedAt;
    private java.time.LocalDateTime rotatedAt;
    private java.time.LocalDateTime gracePeriodExpiresAt;
	public UUID getId() {
		return id;
	}
	public void setId(UUID id) {
		this.id = id;
	}
	public Merchant getMerchant() {
		return merchant;
	}
	public void setMerchant(Merchant merchant) {
		this.merchant = merchant;
	}
	public String getKeyId() {
		return keyId;
	}
	public void setKeyId(String keyId) {
		this.keyId = keyId;
	}
	public String getKeySecretHash() {
		return keySecretHash;
	}
	public void setKeySecretHash(String keySecretHash) {
		this.keySecretHash = keySecretHash;
	}
	public Environment getEnvironment() {
		return environment;
	}
	public void setEnvironment(Environment environment) {
		this.environment = environment;
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	public java.time.LocalDateTime getLastUsedAt() {
		return lastUsedAt;
	}
	public void setLastUsedAt(java.time.LocalDateTime lastUsedAt) {
		this.lastUsedAt = lastUsedAt;
	}
	public java.time.LocalDateTime getRotatedAt() {
		return rotatedAt;
	}
	public void setRotatedAt(java.time.LocalDateTime rotatedAt) {
		this.rotatedAt = rotatedAt;
	}
	public java.time.LocalDateTime getGracePeriodExpiresAt() {
		return gracePeriodExpiresAt;
	}
	public void setGracePeriodExpiresAt(java.time.LocalDateTime gracePeriodExpiresAt) {
		this.gracePeriodExpiresAt = gracePeriodExpiresAt;
	}
    
}
