package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rk3 {

    /* JADX INFO: renamed from: c */
    public static final rk3 f14847c;

    /* JADX INFO: renamed from: a */
    public final qk3 f14848a;

    /* JADX INFO: renamed from: b */
    public final qk3 f14849b;

    static {
        qk3 qk3Var = new qk3(-1, -1, -1);
        f14847c = new rk3(qk3Var, qk3Var);
    }

    public rk3(qk3 qk3Var, qk3 qk3Var2) {
        this.f14848a = qk3Var;
        this.f14849b = qk3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rk3.class != obj.getClass()) {
            return false;
        }
        rk3 rk3Var = (rk3) obj;
        if (this.f14848a.equals(rk3Var.f14848a)) {
            return this.f14849b.equals(rk3Var.f14849b);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f14848a, this.f14849b);
    }

    public final String toString() {
        return this.f14848a + "-" + this.f14849b;
    }
}
