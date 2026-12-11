package io.ktor.client.request;

import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import p000.fa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpResponseData {
    private final Object body;
    private final fa0 callContext;
    private final Headers headers;
    private final GMTDate requestTime;
    private final GMTDate responseTime;
    private final HttpStatusCode statusCode;
    private final HttpProtocolVersion version;

    public HttpResponseData(HttpStatusCode httpStatusCode, GMTDate gMTDate, Headers headers, HttpProtocolVersion httpProtocolVersion, Object obj, fa0 fa0Var) {
        httpStatusCode.getClass();
        gMTDate.getClass();
        headers.getClass();
        httpProtocolVersion.getClass();
        obj.getClass();
        fa0Var.getClass();
        this.statusCode = httpStatusCode;
        this.requestTime = gMTDate;
        this.headers = headers;
        this.version = httpProtocolVersion;
        this.body = obj;
        this.callContext = fa0Var;
        this.responseTime = DateJvmKt.GMTDate$default(null, 1, null);
    }

    public final Object getBody() {
        return this.body;
    }

    public final fa0 getCallContext() {
        return this.callContext;
    }

    public final Headers getHeaders() {
        return this.headers;
    }

    public final GMTDate getRequestTime() {
        return this.requestTime;
    }

    public final GMTDate getResponseTime() {
        return this.responseTime;
    }

    public final HttpStatusCode getStatusCode() {
        return this.statusCode;
    }

    public final HttpProtocolVersion getVersion() {
        return this.version;
    }

    public String toString() {
        return "HttpResponseData=(statusCode=" + this.statusCode + ')';
    }
}
