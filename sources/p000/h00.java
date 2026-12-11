package p000;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h00 extends AbstractC2489lw {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6266a = 1;

    /* JADX INFO: renamed from: b */
    public final AbstractC2489lw f6267b;

    public h00(AbstractC2489lw abstractC2489lw) {
        this.f6267b = abstractC2489lw;
        jd1.m6448t(null, "interceptor");
    }

    @Override // p000.AbstractC2489lw
    /* JADX INFO: renamed from: f */
    public final String mo1453f() {
        int i = this.f6266a;
        AbstractC2489lw abstractC2489lw = this.f6267b;
        switch (i) {
            case 0:
                return abstractC2489lw.mo1453f();
            default:
                return ((bg2) abstractC2489lw).f1517b;
        }
    }

    @Override // p000.AbstractC2489lw
    /* JADX INFO: renamed from: g */
    public final AbstractC2634oz mo1454g(sl2 sl2Var, C0447av c0447av) {
        switch (this.f6266a) {
            case 0:
                throw null;
            default:
                eg2 eg2Var = ((bg2) this.f6267b).f1519d;
                Logger logger = eg2.f4310d0;
                Executor executor = c0447av.f1113b;
                if (executor == null) {
                    executor = eg2Var.f4354h;
                }
                C2854tz c2854tz = new C2854tz(sl2Var, executor, c0447av, eg2Var.f4345a0, eg2Var.f4327J ? null : ((bg2) this.f6267b).f1519d.f4352f.f20011a.f3399d, ((bg2) this.f6267b).f1519d.f4330M);
                eg2 eg2Var2 = ((bg2) this.f6267b).f1519d;
                c2854tz.f16627o = eg2Var2.f4360n;
                c2854tz.f16628p = eg2Var2.f4361o;
                return c2854tz;
        }
    }

    public h00(bg2 bg2Var) {
        this.f6267b = bg2Var;
    }
}
