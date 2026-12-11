package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface e50 {
    /* JADX INFO: renamed from: a */
    uh3 mo3308a(mj3 mj3Var);

    /* JADX INFO: renamed from: b */
    uh3 mo3309b(mj3 mj3Var);

    /* JADX INFO: renamed from: c */
    default Object mo3310c(mj3 mj3Var) {
        uh3 uh3VarMo3309b = mo3309b(mj3Var);
        if (uh3VarMo3309b == null) {
            return null;
        }
        return uh3VarMo3309b.get();
    }

    /* JADX INFO: renamed from: d */
    default Set mo3311d(mj3 mj3Var) {
        return (Set) mo3308a(mj3Var).get();
    }

    /* JADX INFO: renamed from: e */
    default uh3 mo3312e(Class cls) {
        return mo3309b(mj3.m7512a(cls));
    }

    /* JADX INFO: renamed from: f */
    mk0 mo3313f(mj3 mj3Var);

    /* JADX INFO: renamed from: g */
    default mk0 mo3314g(Class cls) {
        return mo3313f(mj3.m7512a(cls));
    }

    default Object get(Class cls) {
        return mo3310c(mj3.m7512a(cls));
    }
}
