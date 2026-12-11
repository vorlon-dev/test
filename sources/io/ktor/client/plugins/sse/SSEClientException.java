package io.ktor.client.plugins.sse;

import io.ktor.client.statement.HttpResponse;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SSEClientException extends IllegalStateException {
    private final Throwable cause;
    private final String message;
    private final HttpResponse response;

    public /* synthetic */ SSEClientException(HttpResponse httpResponse, Throwable th, String str, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : httpResponse, (i & 2) != 0 ? null : th, (i & 4) != 0 ? null : str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public final HttpResponse getResponse() {
        return this.response;
    }

    public SSEClientException() {
        this(null, null, null, 7, null);
    }

    public SSEClientException(HttpResponse httpResponse, Throwable th, String str) {
        this.response = httpResponse;
        this.cause = th;
        this.message = str;
    }
}
