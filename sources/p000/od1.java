package p000;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class od1 extends AbstractC3053yn {

    /* JADX INFO: renamed from: E */
    public final Set f11742E;

    /* JADX WARN: Illegal instructions before constructor call */
    public od1(Context context, Looper looper, int i, kz0 kz0Var, ee1 ee1Var, fe1 fe1Var, int i2) {
        q46 q46VarM9033a = q46.m9033a(context);
        ce1 ce1Var = ce1.f2196e;
        lh0.m7228k(ee1Var);
        lh0.m7228k(fe1Var);
        super(context, looper, q46VarM9033a, ce1Var, i, new kl5(ee1Var, 28), new gr3(fe1Var, 27), (String) kz0Var.f9548e);
        Set set = (Set) kz0Var.f9546c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                C0522cg.m1953m("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.f11742E = set;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: f */
    public final Account mo8033f() {
        return null;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: h */
    public final Executor mo8034h() {
        return null;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: l */
    public final Set mo8035l() {
        return this.f11742E;
    }
}
