package io.ktor.client.request;

import io.ktor.utils.p007io.InternalAPI;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@InternalAPI
public final class SSEClientResponseAdapter implements ResponseAdapter {
    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (r2.equals(r1.getNoContent()) != false) goto L19;
     */
    @Override // io.ktor.client.request.ResponseAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object adapt(io.ktor.client.request.HttpRequestData r1, io.ktor.http.HttpStatusCode r2, io.ktor.http.Headers r3, io.ktor.utils.p007io.ByteReadChannel r4, io.ktor.http.content.OutgoingContent r5, p000.fa0 r6) {
        /*
            r0 = this;
            r1.getClass()
            r2.getClass()
            r3.getClass()
            r4.getClass()
            r5.getClass()
            r6.getClass()
            io.ktor.http.HttpHeaders r0 = io.ktor.http.HttpHeaders.INSTANCE
            java.lang.String r0 = r0.getContentType()
            java.lang.String r0 = r3.get(r0)
            r3 = 0
            if (r0 == 0) goto L26
            io.ktor.http.ContentType$Companion r6 = io.ktor.http.ContentType.Companion
            io.ktor.http.ContentType r0 = r6.parse(r0)
            goto L27
        L26:
            r0 = r3
        L27:
            boolean r6 = io.ktor.client.request.HttpRequestKt.isSseRequest(r1)
            if (r6 == 0) goto L65
            boolean r1 = io.ktor.client.request.HttpRequestKt.isSseReconnectionRequest(r1)
            if (r1 != 0) goto L65
            io.ktor.http.HttpStatusCode$Companion r1 = io.ktor.http.HttpStatusCode.Companion
            io.ktor.http.HttpStatusCode r6 = r1.getOK()
            boolean r6 = r2.equals(r6)
            if (r6 == 0) goto L53
            if (r0 == 0) goto L46
            io.ktor.http.ContentType r0 = r0.withoutParameters()
            goto L47
        L46:
            r0 = r3
        L47:
            io.ktor.http.ContentType$Text r6 = io.ktor.http.ContentType.Text.INSTANCE
            io.ktor.http.ContentType r6 = r6.getEventStream()
            boolean r0 = p000.nz1.m7903b(r0, r6)
            if (r0 != 0) goto L5d
        L53:
            io.ktor.http.HttpStatusCode r0 = r1.getNoContent()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L65
        L5d:
            io.ktor.client.plugins.sse.SSEClientContent r5 = (io.ktor.client.plugins.sse.SSEClientContent) r5
            io.ktor.client.plugins.sse.DefaultClientSSESession r0 = new io.ktor.client.plugins.sse.DefaultClientSSESession
            r0.<init>(r5, r4)
            return r0
        L65:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.request.SSEClientResponseAdapter.adapt(io.ktor.client.request.HttpRequestData, io.ktor.http.HttpStatusCode, io.ktor.http.Headers, io.ktor.utils.io.ByteReadChannel, io.ktor.http.content.OutgoingContent, fa0):java.lang.Object");
    }
}
