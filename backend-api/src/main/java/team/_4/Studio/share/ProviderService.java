
package team._4.Studio.share;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class ProviderService {

    private final ProviderRepository repository;
    private final org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder encoder =
            new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();

    public ProviderService(ProviderRepository repository) {
        this.repository = repository;
    }

    public List<Provider> getAllProviders() {
        return repository.findAll();
    }

    public Optional<Provider> getProviderById(Long id) {
        return repository.findById(id);
    }

    public Provider createProvider(Provider provider) {
        return repository.save(provider);
    }

    public Optional<Provider> updateProvider(Long id, Provider updatedProvider) {
        return repository.findById(id).map(provider -> {
            provider.setFirstName(updatedProvider.getFirstName());
            provider.setLastName(updatedProvider.getLastName());
            provider.setEmail(updatedProvider.getEmail());
            provider.setPhone(updatedProvider.getPhone());
            provider.setBio(updatedProvider.getBio());
            provider.setProfileImageUrl(updatedProvider.getProfileImageUrl());
            provider.setIsActive(updatedProvider.getIsActive());
            provider.setUpdatedAt(java.time.LocalDateTime.now());
            return repository.save(provider);
        });
    }

    public Provider register(Provider provider, String password) {
        if (password.length() < 8 || password.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("Use a password with at least 8 characters and at most 72 UTF-8 bytes.");
        }
        provider.setEmail(provider.getEmail().trim().toLowerCase(java.util.Locale.ROOT));
        if (repository.findByEmailIgnoreCase(provider.getEmail()).isPresent()) {
            throw new IllegalArgumentException("That provider email is already registered.");
        }
        provider.setPasswordHash(encoder.encode(password));
        provider.setCreatedAt(java.time.LocalDateTime.now());
        provider.setUpdatedAt(provider.getCreatedAt());
        return repository.save(provider);
    }

    public Optional<Provider> authenticate(String email, String password) {
        if (password.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            return Optional.empty();
        }
        return repository.findByEmailIgnoreCase(email.trim())
                .filter(provider -> Boolean.TRUE.equals(provider.getIsActive()))
                .filter(provider -> provider.getPasswordHash() != null
                        && encoder.matches(password, provider.getPasswordHash()));
    }

    @org.springframework.transaction.annotation.Transactional
    public void deactivate(Long id, ServiceRepository listings) {
        Provider provider = repository.findById(id).orElseThrow();
        provider.setIsActive(false);
        provider.setUpdatedAt(java.time.LocalDateTime.now());
        for (team._4.Studio.share.Service listing : listings.findByProvider_ProviderId(id)) {
            listing.setIsActive(false);
            listing.setUpdatedAt(provider.getUpdatedAt());
        }
    }
}