package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class at0 {
    /* JADX INFO: renamed from: a */
    public int mo222a() {
        return 5;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo1228b(gq0 gq0Var, gq0 gq0Var2);

    /* JADX INFO: renamed from: c */
    public boolean mo1229c(gq0 gq0Var, j62 j62Var) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1230d(gq0 gq0Var, yt2 yt2Var) {
        if (yt2Var instanceof gq0) {
            return mo1228b(gq0Var, (gq0) yt2Var);
        }
        if ((yt2Var instanceof j62) && mo1232f()) {
            return mo1229c(gq0Var, (j62) yt2Var);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo1232f() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void mo1231e() {
    }
}
