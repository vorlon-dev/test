package io.ktor.client.plugins;

import io.ktor.client.statement.HttpResponse;
import p000.ba0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ResponseException extends IllegalStateException {
    private final transient HttpResponse response;

    public ResponseException(HttpResponse httpResponse, String str) {
        httpResponse.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder("Bad response: ");
        sb.append(httpResponse);
        sb.append(". Text: \"");
        super(ba0.m1379r(sb, str, '\"'));
        this.response = httpResponse;
    }

    public final HttpResponse getResponse() {
        return this.response;
    }
}
