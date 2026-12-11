package okhttp3;

import p000.InterfaceC3105zs;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FormBody extends RequestBody {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public static final MediaType f12016a;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    static {
        MediaType.Companion.getClass();
        f12016a = MediaType.Companion.m8228a("application/x-www-form-urlencoded");
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        throw null;
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return f12016a;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(InterfaceC3105zs interfaceC3105zs) {
        throw null;
    }
}
