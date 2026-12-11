package p000;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bg2 extends AbstractC2489lw {

    /* JADX INFO: renamed from: b */
    public final String f1517b;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ eg2 f1519d;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f1516a = new AtomicReference(eg2.f4316j0);

    /* JADX INFO: renamed from: c */
    public final h00 f1518c = new h00(this);

    public bg2(eg2 eg2Var, String str) {
        this.f1519d = eg2Var;
        jd1.m6448t(str, "authority");
        this.f1517b = str;
    }

    @Override // p000.AbstractC2489lw
    /* JADX INFO: renamed from: f */
    public final String mo1453f() {
        return this.f1517b;
    }

    @Override // p000.AbstractC2489lw
    /* JADX INFO: renamed from: g */
    public final AbstractC2634oz mo1454g(sl2 sl2Var, C0447av c0447av) {
        eg2 eg2Var = this.f1519d;
        dd0 dd0Var = eg2Var.f4359m;
        AtomicReference atomicReference = this.f1516a;
        Object obj = atomicReference.get();
        qf2 qf2Var = eg2.f4316j0;
        if (obj != qf2Var) {
            return m1455h(sl2Var, c0447av);
        }
        dd0Var.execute(new zf2(this, 2));
        if (atomicReference.get() != qf2Var) {
            return m1455h(sl2Var, c0447av);
        }
        if (eg2Var.f4324G.get()) {
            return new xk0(2);
        }
        ag2 ag2Var = new ag2(this, l80.m7109b(), sl2Var, c0447av);
        dd0Var.execute(new t45(28, this, ag2Var));
        return ag2Var;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC2634oz m1455h(sl2 sl2Var, C0447av c0447av) {
        qy1 qy1Var = (qy1) this.f1516a.get();
        h00 h00Var = this.f1518c;
        if (qy1Var == null) {
            return h00Var.mo1454g(sl2Var, c0447av);
        }
        if (!(qy1Var instanceof kg2)) {
            return new vf2(qy1Var, h00Var, this.f1519d.f4354h, sl2Var, c0447av);
        }
        lg2 lg2Var = ((kg2) qy1Var).f9193b;
        jg2 jg2Var = (jg2) lg2Var.f9891b.get(sl2Var.f15523b);
        if (jg2Var == null) {
            jg2Var = (jg2) lg2Var.f9892c.get(sl2Var.f15524c);
        }
        if (jg2Var == null) {
            jg2Var = lg2Var.f9890a;
        }
        if (jg2Var != null) {
            c0447av = c0447av.m1258e(jg2.f8432g, jg2Var);
        }
        return h00Var.mo1454g(sl2Var, c0447av);
    }

    /* JADX INFO: renamed from: i */
    public final void m1456i(qy1 qy1Var) {
        LinkedHashSet linkedHashSet;
        AtomicReference atomicReference = this.f1516a;
        qy1 qy1Var2 = (qy1) atomicReference.get();
        atomicReference.set(qy1Var);
        if (qy1Var2 != eg2.f4316j0 || (linkedHashSet = this.f1519d.f4319B) == null) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((ag2) it.next()).m361d();
        }
    }
}
