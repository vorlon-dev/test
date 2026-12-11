package com.google.firebase.firestore;

import com.google.firebase.firestore.util.Assert;
import com.google.firebase.firestore.util.Preconditions;
import java.util.Objects;
import p000.C0522cg;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseFirestoreSettings {
    public static final long CACHE_SIZE_UNLIMITED = -1;
    static final long DEFAULT_CACHE_SIZE_BYTES = 104857600;
    public static final int DEFAULT_GRPC_FLOW_CONTROL_WINDOW = 262144;
    public static final String DEFAULT_HOST = "firestore.googleapis.com";
    static final long MINIMUM_CACHE_BYTES = 1048576;
    private LocalCacheSettings cacheSettings;
    private final long cacheSizeBytes;
    private final int grpcFlowControlWindow;
    private final String host;
    private final boolean persistenceEnabled;
    private final boolean sslEnabled;

    private FirebaseFirestoreSettings(Builder builder) {
        this.host = builder.host;
        this.sslEnabled = builder.sslEnabled;
        this.persistenceEnabled = builder.persistenceEnabled;
        this.cacheSizeBytes = builder.cacheSizeBytes;
        this.cacheSettings = builder.cacheSettings;
        this.grpcFlowControlWindow = builder.grpcFlowControlWindow;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || FirebaseFirestoreSettings.class != obj.getClass()) {
            return false;
        }
        FirebaseFirestoreSettings firebaseFirestoreSettings = (FirebaseFirestoreSettings) obj;
        if (this.sslEnabled == firebaseFirestoreSettings.sslEnabled && this.persistenceEnabled == firebaseFirestoreSettings.persistenceEnabled && this.cacheSizeBytes == firebaseFirestoreSettings.cacheSizeBytes && this.grpcFlowControlWindow == firebaseFirestoreSettings.grpcFlowControlWindow && this.host.equals(firebaseFirestoreSettings.host)) {
            return Objects.equals(this.cacheSettings, firebaseFirestoreSettings.cacheSettings);
        }
        return false;
    }

    public LocalCacheSettings getCacheSettings() {
        return this.cacheSettings;
    }

    @Deprecated
    public long getCacheSizeBytes() {
        LocalCacheSettings localCacheSettings = this.cacheSettings;
        if (localCacheSettings == null) {
            return this.cacheSizeBytes;
        }
        if (localCacheSettings instanceof PersistentCacheSettings) {
            return ((PersistentCacheSettings) localCacheSettings).getSizeBytes();
        }
        MemoryCacheSettings memoryCacheSettings = (MemoryCacheSettings) localCacheSettings;
        if (memoryCacheSettings.getGarbageCollectorSettings() instanceof MemoryLruGcSettings) {
            return ((MemoryLruGcSettings) memoryCacheSettings.getGarbageCollectorSettings()).getSizeBytes();
        }
        return -1L;
    }

    public int getGrpcFlowControlWindow() {
        return this.grpcFlowControlWindow;
    }

    public String getHost() {
        return this.host;
    }

    public int hashCode() {
        int iHashCode = ((((this.host.hashCode() * 31) + (this.sslEnabled ? 1 : 0)) * 31) + (this.persistenceEnabled ? 1 : 0)) * 31;
        long j = this.cacheSizeBytes;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.grpcFlowControlWindow) * 31;
        LocalCacheSettings localCacheSettings = this.cacheSettings;
        return i + (localCacheSettings != null ? localCacheSettings.hashCode() : 0);
    }

    @Deprecated
    public boolean isPersistenceEnabled() {
        LocalCacheSettings localCacheSettings = this.cacheSettings;
        return localCacheSettings != null ? localCacheSettings instanceof PersistentCacheSettings : this.persistenceEnabled;
    }

    public boolean isSslEnabled() {
        return this.sslEnabled;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FirebaseFirestoreSettings{host=");
        sb.append(this.host);
        sb.append(", sslEnabled=");
        sb.append(this.sslEnabled);
        sb.append(", persistenceEnabled=");
        sb.append(this.persistenceEnabled);
        sb.append(", cacheSizeBytes=");
        sb.append(this.cacheSizeBytes);
        sb.append(", grpcFlowControlWindow=");
        sb.append(this.grpcFlowControlWindow);
        sb.append(", cacheSettings=");
        LocalCacheSettings localCacheSettings = this.cacheSettings;
        return vc4.m10665r(sb, localCacheSettings == null ? "null" : localCacheSettings.toString(), "}");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {
        private LocalCacheSettings cacheSettings;
        private long cacheSizeBytes;
        private int grpcFlowControlWindow;
        private String host;
        private boolean persistenceEnabled;
        private boolean sslEnabled;
        private boolean usedLegacyCacheSettings;

        public Builder(FirebaseFirestoreSettings firebaseFirestoreSettings) {
            this.usedLegacyCacheSettings = false;
            Preconditions.checkNotNull(firebaseFirestoreSettings, "Provided settings must not be null.");
            this.host = firebaseFirestoreSettings.host;
            this.sslEnabled = firebaseFirestoreSettings.sslEnabled;
            this.persistenceEnabled = firebaseFirestoreSettings.persistenceEnabled;
            this.cacheSizeBytes = firebaseFirestoreSettings.cacheSizeBytes;
            this.grpcFlowControlWindow = firebaseFirestoreSettings.grpcFlowControlWindow;
            if (!this.persistenceEnabled || this.cacheSizeBytes != FirebaseFirestoreSettings.DEFAULT_CACHE_SIZE_BYTES) {
                this.usedLegacyCacheSettings = true;
            }
            if (this.usedLegacyCacheSettings) {
                Assert.hardAssert(firebaseFirestoreSettings.cacheSettings == null, "Given settings object mixes both cache config APIs, which is impossible.", new Object[0]);
            } else {
                this.cacheSettings = firebaseFirestoreSettings.cacheSettings;
            }
        }

        public FirebaseFirestoreSettings build() {
            if (this.sslEnabled || !this.host.equals(FirebaseFirestoreSettings.DEFAULT_HOST)) {
                return new FirebaseFirestoreSettings(this);
            }
            C0522cg.m1953m("You can't set the 'sslEnabled' setting unless you also set a non-default 'host'.");
            return null;
        }

        @Deprecated
        public long getCacheSizeBytes() {
            return this.cacheSizeBytes;
        }

        public int getGrpcFlowControlWindow() {
            return this.grpcFlowControlWindow;
        }

        public String getHost() {
            return this.host;
        }

        @Deprecated
        public boolean isPersistenceEnabled() {
            return this.persistenceEnabled;
        }

        public boolean isSslEnabled() {
            return this.sslEnabled;
        }

        @Deprecated
        public Builder setCacheSizeBytes(long j) {
            if (this.cacheSettings != null) {
                C0522cg.m1953m("New cache config API setLocalCacheSettings() is already used.");
                return null;
            }
            if (j != -1 && j < 1048576) {
                C0522cg.m1952l("Cache size must be set to at least 1048576 bytes");
                return null;
            }
            this.cacheSizeBytes = j;
            this.usedLegacyCacheSettings = true;
            return this;
        }

        public Builder setGrpcFlowControlWindow(int i) {
            if (i >= 0) {
                this.grpcFlowControlWindow = i;
                return this;
            }
            C0522cg.m1952l("flow control window size must be non-negative");
            return null;
        }

        public Builder setHost(String str) {
            this.host = (String) Preconditions.checkNotNull(str, "Provided host must not be null.");
            return this;
        }

        public Builder setLocalCacheSettings(LocalCacheSettings localCacheSettings) {
            if (this.usedLegacyCacheSettings) {
                C0522cg.m1953m("Deprecated setPersistenceEnabled() or setCacheSizeBytes() is already used, remove those first.");
                return null;
            }
            if ((localCacheSettings instanceof MemoryCacheSettings) || (localCacheSettings instanceof PersistentCacheSettings)) {
                this.cacheSettings = localCacheSettings;
                return this;
            }
            C0522cg.m1952l("Only MemoryCacheSettings and PersistentCacheSettings are accepted");
            return null;
        }

        @Deprecated
        public Builder setPersistenceEnabled(boolean z) {
            if (this.cacheSettings != null) {
                C0522cg.m1953m("New cache config API setLocalCacheSettings() is already used.");
                return null;
            }
            this.persistenceEnabled = z;
            this.usedLegacyCacheSettings = true;
            return this;
        }

        public Builder setSslEnabled(boolean z) {
            this.sslEnabled = z;
            return this;
        }

        public Builder() {
            this.usedLegacyCacheSettings = false;
            this.host = FirebaseFirestoreSettings.DEFAULT_HOST;
            this.sslEnabled = true;
            this.persistenceEnabled = true;
            this.cacheSizeBytes = FirebaseFirestoreSettings.DEFAULT_CACHE_SIZE_BYTES;
            this.grpcFlowControlWindow = FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW;
        }
    }
}
