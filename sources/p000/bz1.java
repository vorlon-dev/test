package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bz1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1888a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ j64 f1889b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ iz1 f1890c;

    public /* synthetic */ bz1(iz1 iz1Var, j64 j64Var, int i) {
        this.f1888a = i;
        this.f1890c = iz1Var;
        this.f1889b = j64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1888a) {
            case 0:
                x60 x60Var = this.f1890c.f7666w.f19441a;
                x60 x60Var2 = x60.f18737e;
                if (x60Var != x60Var2) {
                    iz1 iz1Var = this.f1890c;
                    iz1Var.f7667x = this.f1889b;
                    ez1 ez1Var = iz1Var.f7665v;
                    iz1 iz1Var2 = this.f1890c;
                    ez1 ez1Var2 = iz1Var2.f7664u;
                    iz1Var2.f7665v = null;
                    iz1 iz1Var3 = this.f1890c;
                    iz1Var3.f7664u = null;
                    iz1.m5809f(iz1Var3, x60Var2);
                    this.f1890c.f7655l.m3986d();
                    if (this.f1890c.f7662s.isEmpty()) {
                        iz1 iz1Var4 = this.f1890c;
                        iz1Var4.f7654k.execute(new az1(iz1Var4, 2));
                    }
                    iz1 iz1Var5 = this.f1890c;
                    iz1Var5.f7654k.m3049f();
                    wx4 wx4Var = iz1Var5.f7659p;
                    if (wx4Var != null) {
                        wx4Var.m11116b();
                        iz1Var5.f7659p = null;
                        iz1Var5.f7657n = null;
                    }
                    wx4 wx4Var2 = this.f1890c.f7660q;
                    if (wx4Var2 != null) {
                        wx4Var2.m11116b();
                        this.f1890c.f7661r.mo1995b(this.f1889b);
                        iz1 iz1Var6 = this.f1890c;
                        iz1Var6.f7660q = null;
                        iz1Var6.f7661r = null;
                    }
                    if (ez1Var != null) {
                        ez1Var.mo1995b(this.f1889b);
                    }
                    if (ez1Var2 != null) {
                        ez1Var2.mo1995b(this.f1889b);
                    }
                    break;
                }
                break;
            default:
                Iterator it = new ArrayList(this.f1890c.f7662s).iterator();
                while (it.hasNext()) {
                    ((ng2) it.next()).mo1997d(this.f1889b);
                }
                break;
        }
    }
}
