package com.jidnyasatoday.backend.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;

/**
 * Initializes Firebase Admin SDK using the service account key.
 * Firebase is now used ONLY for verifying OTP ID tokens at login.
 * All data storage has moved to PostgreSQL.
 */
@Configuration
public class FirebaseConfig {

    private static final Logger log = LoggerFactory.getLogger(FirebaseConfig.class);

    @Value("${firebase.service-account-path}")
    private String serviceAccountPath;

    @PostConstruct
    public void initFirebase() {
        try {
            if (FirebaseApp.getApps().isEmpty()) {
                InputStream serviceAccount = new ClassPathResource(serviceAccountPath).getInputStream();

                FirebaseOptions options = FirebaseOptions.builder()
                        .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                        .build();

                FirebaseApp.initializeApp(options);
                log.info("✅ Firebase Admin SDK initialized (OTP verification only)");
            }
        } catch (IOException e) {
            log.error("❌ Failed to initialize Firebase Admin SDK", e);
            throw new RuntimeException("Could not initialize Firebase. " +
                    "Make sure serviceAccountKey.json is in src/main/resources/", e);
        }
    }

    // NOTE: Firestore bean REMOVED — all data storage now uses PostgreSQL via JPA
}
