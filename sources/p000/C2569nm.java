package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;

/* JADX INFO: renamed from: nm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2569nm {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11265b = AtomicIntegerFieldUpdater.newUpdater(C2569nm.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a */
    public final lk0[] f11266a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C2569nm(lk0[] lk0VarArr) {
        this.f11266a = lk0VarArr;
        this.notCompletedCount$volatile = lk0VarArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final Object m7800a(pa4 pa4Var) {
        C2891uv c2891uv = new C2891uv(1, uz1.intercepted(pa4Var));
        c2891uv.m10478r();
        lk0[] lk0VarArr = this.f11266a;
        int length = lk0VarArr.length;
        C2476lm[] c2476lmArr = new C2476lm[length];
        for (int i = 0; i < length; i++) {
            lk0 lk0Var = lk0VarArr[i];
            lk0Var.start();
            C2476lm c2476lm = new C2476lm(this, c2891uv);
            c2476lm.f10068f = g36.m4025k(lk0Var, true, c2476lm);
            Unit unit = Unit.INSTANCE;
            c2476lmArr[i] = c2476lm;
        }
        C2529mm c2529mm = new C2529mm(c2476lmArr);
        for (int i2 = 0; i2 < length; i2++) {
            C2476lm c2476lm2 = c2476lmArr[i2];
            c2476lm2.getClass();
            C2476lm.f10066w.set(c2476lm2, c2529mm);
        }
        if (C2891uv.f17262v.get(c2891uv) instanceof ku2) {
            c2891uv.m10481u(c2529mm);
        } else {
            c2529mm.m7532b();
        }
        Object objM10477q = c2891uv.m10477q();
        vz1.getCOROUTINE_SUSPENDED();
        return objM10477q;
    }
}
