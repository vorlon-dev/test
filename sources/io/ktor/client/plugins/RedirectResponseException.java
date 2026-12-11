package io.ktor.client.plugins;

import io.ktor.client.statement.HttpResponse;
import p000.ba0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RedirectResponseException extends ResponseException {
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedirectResponseException(HttpResponse httpResponse, String str) {
        super(httpResponse, str);
        httpResponse.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder("Unhandled redirect: ");
        sb.append(httpResponse.getCall().getRequest().getMethod().getValue());
        sb.append(' ');
        sb.append(httpResponse.getCall().getRequest().getUrl());
        sb.append(". Status: ");
        sb.append(httpResponse.getStatus());
        sb.append(". Text: \"");
        this.message = ba0.m1379r(sb, str, '\"');
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
