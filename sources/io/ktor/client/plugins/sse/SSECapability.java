package io.ktor.client.plugins.sse;

import io.ktor.client.engine.HttpClientEngineCapability;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SSECapability implements HttpClientEngineCapability<Unit> {
    public static final SSECapability INSTANCE = new SSECapability();

    private SSECapability() {
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof SSECapability);
    }

    public int hashCode() {
        return -177755299;
    }

    public String toString() {
        return "SSECapability";
    }
}
