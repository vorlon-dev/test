package io.ktor.client.call;

import io.ktor.http.HttpMethod;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UtilsKt {
    public static final void checkContentLength(Long l, long j, HttpMethod httpMethod) {
        httpMethod.getClass();
        if (l == null || l.longValue() < 0 || httpMethod.equals(HttpMethod.Companion.getHead()) || l.longValue() == j) {
            return;
        }
        throw new IllegalStateException("Content-Length mismatch: expected " + l + " bytes, but received " + j + " bytes");
    }
}
