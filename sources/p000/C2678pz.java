package p000;

import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: renamed from: pz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2678pz extends AbstractRunnableC0521cf {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f13767c = 1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f13768d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f13769e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2678pz(lx4 lx4Var, fl2 fl2Var) {
        super(((C2854tz) lx4Var.f10257d).f16617e, 2);
        this.f13769e = lx4Var;
        this.f13768d = fl2Var;
    }

    @Override // p000.AbstractRunnableC0521cf
    /* JADX INFO: renamed from: c */
    public final void mo1939c() {
        int i = this.f13767c;
        Object obj = this.f13768d;
        Object obj2 = this.f13769e;
        switch (i) {
            case 0:
                ((AbstractC2583nz) obj).onClose(j64.f8226n.m6334h("Unable to find compressor by name " + ((String) obj2)), new fl2());
                return;
            case 1:
                lx4 lx4Var = (lx4) obj2;
                ha3.m4460c();
                try {
                    ha3.m4458a();
                    ha3.f6472a.getClass();
                    if (((j64) lx4Var.f10256c) == null) {
                        try {
                            ((AbstractC2583nz) lx4Var.f10255b).onHeaders((fl2) obj);
                        } catch (Throwable th) {
                            j64 j64VarM6334h = j64.f8218f.m6333g(th).m6334h("Failed to read headers");
                            lx4Var.f10256c = j64VarM6334h;
                            ((C2854tz) lx4Var.f10257d).f16621i.mo1517f(j64VarM6334h);
                        }
                        break;
                    }
                    ha3.f6472a.getClass();
                    return;
                } catch (Throwable th2) {
                    try {
                        ha3.f6472a.getClass();
                        break;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            default:
                ha3.m4460c();
                try {
                    ha3.m4458a();
                    ds1 ds1Var = ha3.f6472a;
                    ds1Var.getClass();
                    m9014f();
                    ds1Var.getClass();
                    return;
                } catch (Throwable th4) {
                    try {
                        ha3.f6472a.getClass();
                        break;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m9014f() {
        kl5 kl5Var = (kl5) this.f13768d;
        lx4 lx4Var = (lx4) this.f13769e;
        C2854tz c2854tz = (C2854tz) lx4Var.f10257d;
        if (((j64) lx4Var.f10256c) != null) {
            Logger logger = kf1.f9158a;
            while (true) {
                InputStream inputStreamM6877w = kl5Var.m6877w();
                if (inputStreamM6877w == null) {
                    return;
                } else {
                    kf1.m6754b(inputStreamM6877w);
                }
            }
        } else {
            while (true) {
                try {
                    InputStream inputStreamM6877w2 = kl5Var.m6877w();
                    if (inputStreamM6877w2 == null) {
                        return;
                    }
                    try {
                        ((AbstractC2583nz) lx4Var.f10255b).onMessage(c2854tz.f16613a.m9861c(inputStreamM6877w2));
                        inputStreamM6877w2.close();
                    } catch (Throwable th) {
                        kf1.m6754b(inputStreamM6877w2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    Logger logger2 = kf1.f9158a;
                    while (true) {
                        InputStream inputStreamM6877w3 = kl5Var.m6877w();
                        if (inputStreamM6877w3 == null) {
                            j64 j64VarM6334h = j64.f8218f.m6333g(th2).m6334h("Failed to read message.");
                            lx4Var.f10256c = j64VarM6334h;
                            c2854tz.f16621i.mo1517f(j64VarM6334h);
                            return;
                        }
                        kf1.m6754b(inputStreamM6877w3);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2678pz(C2854tz c2854tz, AbstractC2583nz abstractC2583nz, String str) {
        super(c2854tz.f16617e, 2);
        this.f13768d = abstractC2583nz;
        this.f13769e = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2678pz(lx4 lx4Var, kl5 kl5Var) {
        super(((C2854tz) lx4Var.f10257d).f16617e, 2);
        this.f13769e = lx4Var;
        this.f13768d = kl5Var;
    }
}
