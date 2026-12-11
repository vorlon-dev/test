package okhttp3;

import p000.C1545hu;
import p000.InterfaceC3105zs;
import p000.kl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RequestBody$Companion$toRequestBody$1 extends RequestBody {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaType f12136a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1545hu f12137b;

    public RequestBody$Companion$toRequestBody$1(MediaType mediaType, C1545hu c1545hu) {
        this.f12136a = mediaType;
        this.f12137b = c1545hu;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return this.f12137b.mo3213d();
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return this.f12136a;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(InterfaceC3105zs interfaceC3105zs) {
        ((kl3) interfaceC3105zs).mo6863w(this.f12137b);
    }
}
