package io.ktor.client.plugins.cache;

import io.ktor.http.HeadersBuilder;
import p000.n91;
import p000.oa1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public /* synthetic */ class HttpCacheLegacyKt$findResponse$lookup$1 extends oa1 implements n91 {
    public HttpCacheLegacyKt$findResponse$lookup$1(Object obj) {
        super(1, obj, HeadersBuilder.class, "get", "get(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // p000.n91
    public final String invoke(String str) {
        str.getClass();
        return ((HeadersBuilder) this.receiver).get(str);
    }
}
