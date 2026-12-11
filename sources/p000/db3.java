package p000;

import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class db3 implements n92 {

    /* JADX INFO: renamed from: a */
    public y60 f3568a = y60.m11493a(x60.f18736d);

    /* JADX INFO: renamed from: b */
    public gb3 f3569b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ hb3 f3570c;

    public db3(hb3 hb3Var) {
        this.f3570c = hb3Var;
    }

    @Override // p000.n92
    /* JADX INFO: renamed from: a */
    public final void mo1907a(y60 y60Var) {
        hb3.f6482o.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{y60Var, this.f3569b.f5744a});
        this.f3568a = y60Var;
        hb3 hb3Var = this.f3570c;
        if (hb3Var.f6485h.m3985c() && ((gb3) hb3Var.f6484g.get(hb3Var.f6485h.m3983a())).f5746c == this) {
            hb3Var.m4468j(this.f3569b);
        }
    }
}
