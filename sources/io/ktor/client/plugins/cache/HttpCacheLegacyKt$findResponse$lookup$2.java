package io.ktor.client.plugins.cache;

import io.ktor.http.HeadersBuilder;
import java.util.List;
import p000.n91;
import p000.oa1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public /* synthetic */ class HttpCacheLegacyKt$findResponse$lookup$2 extends oa1 implements n91 {
    public HttpCacheLegacyKt$findResponse$lookup$2(Object obj) {
        super(1, obj, HeadersBuilder.class, "getAll", "getAll(Ljava/lang/String;)Ljava/util/List;", 0);
    }

    @Override // p000.n91
    public final List<String> invoke(String str) {
        str.getClass();
        return ((HeadersBuilder) this.receiver).getAll(str);
    }
}
