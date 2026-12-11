package io.ktor.http;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ApplicationResponsePropertiesKt {
    public static final void etag(HeadersBuilder headersBuilder, String str) {
        headersBuilder.getClass();
        str.getClass();
        headersBuilder.set(HttpHeaders.INSTANCE.getETag(), str);
    }
}
