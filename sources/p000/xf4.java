package p000;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xf4 extends yf4 {
    @Override // p000.yf4, p000.ag4
    /* JADX INFO: renamed from: m */
    public final yf4 mo367f() {
        super.mo367f();
        this.f19647g = null;
        return this;
    }

    public final String toString() {
        String str = this.f19646f ? "/>" : ">";
        C2998xf c2998xf = this.f19647g;
        if (c2998xf == null || c2998xf.size() <= 0) {
            return "<" + m11601n() + str;
        }
        return "<" + m11601n() + ServerSentEventKt.SPACE + this.f19647g.toString() + str;
    }
}
