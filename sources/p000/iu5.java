package p000;

import android.net.Uri;
import com.google.android.gms.measurement.internal.C0538b;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class iu5 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7545a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7546b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7547c;

    public iu5(C0538b c0538b, t56 t56Var) {
        this.f7545a = 2;
        this.f7547c = t56Var;
        Objects.requireNonNull(c0538b);
        this.f7546b = c0538b;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f7545a;
        Object obj = this.f7546b;
        Object obj2 = this.f7547c;
        switch (i) {
            case 0:
                iv5 iv5Var = (iv5) obj;
                iv5Var.f7556a.m2076W();
                qj5 qj5Var = iv5Var.f7556a.f2485c;
                C0538b.m2059U(qj5Var);
                return qj5Var.m9241L0((String) obj2);
            case 1:
                iv5 iv5Var2 = (iv5) obj;
                iv5Var2.f7556a.m2076W();
                return new ni5(iv5Var2.f7556a.m2113q0(((t56) obj2).f15895a));
            case 2:
                t56 t56Var = (t56) obj2;
                String str = t56Var.f15895a;
                lh0.m7228k(str);
                C0538b c0538b = (C0538b) obj;
                vv5 vv5VarM2090f = c0538b.m2090f(str);
                tv5 tv5Var = tv5.ANALYTICS_STORAGE;
                if (vv5VarM2090f.m10746i(tv5Var) && vv5.m10739c(100, t56Var.f15881H).m10746i(tv5Var)) {
                    return c0538b.m2087d0(t56Var).m8946F();
                }
                c0538b.mo2082b().f3244C.m12035a("Analytics storage consent denied. Returning null app instance id");
                return null;
            default:
                j56 j56Var = (j56) obj2;
                n56 n56Var = (n56) obj;
                ay5 ay5Var = j56Var.f8204a;
                kx4 kx4Var = new kx4();
                try {
                    l66 l66Var = (l66) ay5Var.f1221f.get();
                    Uri uri = j56Var.f8205b;
                    wx4 wx4Var = new wx4(n56Var);
                    wx4Var.f18596c = new kx4[]{kx4Var};
                    break;
                } catch (IOException | RuntimeException e) {
                    g36.m4014E(Level.WARNING, ay5Var.m1297a(), e, "Failed to update snapshot for %s flags may be stale.", j56Var.f8206c);
                }
                return null;
        }
    }

    public /* synthetic */ iu5(j56 j56Var, n56 n56Var) {
        this.f7545a = 3;
        this.f7547c = j56Var;
        this.f7546b = n56Var;
    }

    public /* synthetic */ iu5(iv5 iv5Var, Object obj, int i) {
        this.f7545a = i;
        this.f7547c = obj;
        this.f7546b = iv5Var;
    }
}
