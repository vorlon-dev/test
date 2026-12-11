package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sk3 implements je3, Serializable {

    /* JADX INFO: renamed from: c */
    public static final sk3 f15504c = new sk3(we0.f18258d, we0.f18257c);

    /* JADX INFO: renamed from: a */
    public final we0 f15505a;

    /* JADX INFO: renamed from: b */
    public final we0 f15506b;

    public sk3(we0 we0Var, we0 we0Var2) {
        this.f15505a = we0Var;
        this.f15506b = we0Var2;
        if (we0Var.m10996b(we0Var2) > 0 || we0Var == we0.f18257c || we0Var2 == we0.f18258d) {
            StringBuilder sb = new StringBuilder(16);
            we0Var.m10997c(sb);
            sb.append("..");
            we0Var2.m10998d(sb);
            C0522cg.m1952l("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    @Override // p000.je3
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        return this.f15505a.m10999e(comparable) && !this.f15506b.m10999e(comparable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sk3)) {
            return false;
        }
        sk3 sk3Var = (sk3) obj;
        return this.f15505a.equals(sk3Var.f15505a) && this.f15506b.equals(sk3Var.f15506b);
    }

    public final int hashCode() {
        return this.f15506b.hashCode() + (this.f15505a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.f15505a.m10997c(sb);
        sb.append("..");
        this.f15506b.m10998d(sb);
        return sb.toString();
    }
}
