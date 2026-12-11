package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vf2 extends x51 {

    /* JADX INFO: renamed from: a */
    public final qy1 f17644a;

    /* JADX INFO: renamed from: b */
    public final AbstractC2489lw f17645b;

    /* JADX INFO: renamed from: c */
    public final Executor f17646c;

    /* JADX INFO: renamed from: d */
    public final sl2 f17647d;

    /* JADX INFO: renamed from: e */
    public final l80 f17648e;

    /* JADX INFO: renamed from: f */
    public C0447av f17649f;

    /* JADX INFO: renamed from: g */
    public AbstractC2634oz f17650g;

    public vf2(qy1 qy1Var, h00 h00Var, Executor executor, sl2 sl2Var, C0447av c0447av) {
        this.f17644a = qy1Var;
        this.f17645b = h00Var;
        this.f17647d = sl2Var;
        Executor executor2 = c0447av.f1113b;
        executor = executor2 != null ? executor2 : executor;
        this.f17646c = executor;
        C2527ml c2527mlM1254b = C0447av.m1254b(c0447av);
        c2527mlM1254b.f10674e = executor;
        this.f17649f = new C0447av(c2527mlM1254b);
        this.f17648e = l80.m7109b();
    }

    @Override // p000.x51, p000.AbstractC2634oz
    public final void cancel(String str, Throwable th) {
        AbstractC2634oz abstractC2634oz = this.f17650g;
        if (abstractC2634oz != null) {
            abstractC2634oz.cancel(str, th);
        }
    }

    @Override // p000.x51
    public final AbstractC2634oz delegate() {
        return this.f17650g;
    }

    @Override // p000.x51, p000.AbstractC2634oz
    public final void start(AbstractC2583nz abstractC2583nz, fl2 fl2Var) {
        C0447av c0447av = this.f17649f;
        sl2 sl2Var = this.f17647d;
        jd1.m6448t(sl2Var, Constants.METHOD);
        jd1.m6448t(fl2Var, "headers");
        jd1.m6448t(c0447av, "callOptions");
        wx4 wx4VarMo6761a = this.f17644a.mo6761a();
        j64 j64Var = (j64) wx4VarMo6761a.f18595b;
        if (!j64Var.m6332f()) {
            this.f17646c.execute(new yk0(this, abstractC2583nz, kf1.m6760h(j64Var)));
            this.f17650g = eg2.f4317k0;
            return;
        }
        lg2 lg2Var = (lg2) wx4VarMo6761a.f18596c;
        jg2 jg2Var = (jg2) lg2Var.f9891b.get(sl2Var.f15523b);
        if (jg2Var == null) {
            jg2Var = (jg2) lg2Var.f9892c.get(sl2Var.f15524c);
        }
        if (jg2Var == null) {
            jg2Var = lg2Var.f9890a;
        }
        if (jg2Var != null) {
            this.f17649f = this.f17649f.m1258e(jg2.f8432g, jg2Var);
        }
        AbstractC2634oz abstractC2634ozMo1454g = this.f17645b.mo1454g(sl2Var, this.f17649f);
        this.f17650g = abstractC2634ozMo1454g;
        abstractC2634ozMo1454g.start(abstractC2583nz, fl2Var);
    }
}
