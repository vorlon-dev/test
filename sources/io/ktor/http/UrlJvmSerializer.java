package io.ktor.http;

import io.ktor.utils.p007io.JvmSerializer;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UrlJvmSerializer implements JvmSerializer<Url> {
    public static final UrlJvmSerializer INSTANCE = new UrlJvmSerializer();

    private UrlJvmSerializer() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.ktor.utils.p007io.JvmSerializer
    public Url jvmDeserialize(byte[] bArr) {
        bArr.getClass();
        return URLUtilsKt.Url(v74.m10595I0(bArr));
    }

    @Override // io.ktor.utils.p007io.JvmSerializer
    public byte[] jvmSerialize(Url url) {
        url.getClass();
        return v74.m10597K0(url.toString());
    }
}
