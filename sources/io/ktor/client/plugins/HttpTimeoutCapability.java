package io.ktor.client.plugins;

import io.ktor.client.engine.HttpClientEngineCapability;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpTimeoutCapability implements HttpClientEngineCapability<HttpTimeoutConfig> {
    public static final HttpTimeoutCapability INSTANCE = new HttpTimeoutCapability();

    private HttpTimeoutCapability() {
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof HttpTimeoutCapability);
    }

    public int hashCode() {
        return 2058496954;
    }

    public String toString() {
        return "HttpTimeoutCapability";
    }
}
