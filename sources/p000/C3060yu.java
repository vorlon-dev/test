package p000;

import java.net.SocketAddress;

/* JADX INFO: renamed from: yu */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3060yu implements p00 {

    /* JADX INFO: renamed from: a */
    public final d23 f20011a;

    /* JADX INFO: renamed from: b */
    public final wf2 f20012b;

    public C3060yu(d23 d23Var, wf2 wf2Var) {
        this.f20011a = d23Var;
        this.f20012b = wf2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f20011a.close();
    }

    @Override // p000.p00
    /* JADX INFO: renamed from: x */
    public final l60 mo2862x(SocketAddress socketAddress, o00 o00Var, hz1 hz1Var) {
        return new C3016xu(this, this.f20011a.mo2862x(socketAddress, o00Var, hz1Var), o00Var.f11499a);
    }
}
