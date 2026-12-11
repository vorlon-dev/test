package okhttp3.internal;

import okhttp3.MediaType;
import okhttp3.ResponseBody;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.h44;
import p000.ll3;
import p000.ze4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UnreadableResponseBody extends ResponseBody implements h44 {

    /* JADX INFO: renamed from: b */
    public final MediaType f12189b;

    /* JADX INFO: renamed from: c */
    public final long f12190c;

    public UnreadableResponseBody(MediaType mediaType, long j) {
        this.f12189b = mediaType;
        this.f12190c = j;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: b */
    public final long mo8168b() {
        return this.f12190c;
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: c */
    public final ze4 mo4418c() {
        return ze4.f20463d;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: i */
    public final MediaType mo8169i() {
        return this.f12189b;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: o */
    public final InterfaceC0444at mo8170o() {
        return new ll3(this);
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: u */
    public final long mo4419u(long j, C2714qs c2714qs) {
        c2714qs.getClass();
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
