package io.ktor.http;

import p000.nh0;
import p000.r42;
import p000.t93;
import p000.tr0;
import p000.ww3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UrlSerializer implements r42 {
    public static final UrlSerializer INSTANCE = new UrlSerializer();
    private static final ww3 descriptor = t93.m9966a("io.ktor.http.Url");

    private UrlSerializer() {
    }

    @Override // p000.r42
    public Url deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        return URLUtilsKt.Url(nh0Var.mo3036y());
    }

    @Override // p000.r42
    public ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public void serialize(tr0 tr0Var, Url url) {
        tr0Var.getClass();
        url.getClass();
        tr0Var.mo10120r(url.toString());
    }
}
