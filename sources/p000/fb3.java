package p000;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fb3 extends m92 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4927a = 0;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f4928b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final Object f4929c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ o92 f4930d;

    public fb3(kb3 kb3Var, rl5 rl5Var) {
        this.f4930d = kb3Var;
        jd1.m6448t(rl5Var, "subchannel");
        this.f4929c = rl5Var;
    }

    @Override // p000.m92
    /* JADX INFO: renamed from: a */
    public final k92 mo3351a(mb3 mb3Var) {
        int i = this.f4927a;
        o92 o92Var = this.f4930d;
        AtomicBoolean atomicBoolean = this.f4928b;
        switch (i) {
            case 0:
                if (atomicBoolean.compareAndSet(false, true)) {
                    dd0 dd0VarMo1849r = ((hb3) o92Var).f6483f.mo1849r();
                    hb3 hb3Var = (hb3) this.f4929c;
                    Objects.requireNonNull(hb3Var);
                    dd0VarMo1849r.execute(new vl2(hb3Var, 3));
                }
                break;
            default:
                if (atomicBoolean.compareAndSet(false, true)) {
                    ((kb3) o92Var).f9080f.mo1849r().execute(new RunnableC0022af(this, 18));
                }
                break;
        }
        return k92.f9029e;
    }

    public fb3(hb3 hb3Var, hb3 hb3Var2) {
        this.f4930d = hb3Var;
        this.f4929c = hb3Var2;
    }
}
