package p000;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b81 {

    /* JADX INFO: renamed from: a */
    public static final a81 f1376a = a81.f145a;

    /* JADX INFO: renamed from: a */
    public static a81 m1343a(t61 t61Var) {
        while (t61Var != null) {
            if (t61Var.isAdded()) {
                t61Var.getParentFragmentManager().getClass();
            }
            t61Var = t61Var.getParentFragment();
        }
        return f1376a;
    }

    /* JADX INFO: renamed from: b */
    public static void m1344b(it4 it4Var) {
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(it4Var.f7527a.getClass().getName()), it4Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m1345c(t61 t61Var, String str) {
        t61Var.getClass();
        str.getClass();
        m1344b(new w71(t61Var, "Attempting to reuse fragment " + t61Var + " with previous ID " + str));
        m1343a(t61Var).getClass();
    }
}
