package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class h36 extends um5 {

    /* JADX INFO: renamed from: a */
    public final jf4 f6337a;

    public h36(jf4 jf4Var) {
        this.f6337a = jf4Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return !((xm5) this.f6337a.f8405d).equals(xm5.f19067e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h36)) {
            return false;
        }
        jf4 jf4Var = ((h36) obj).f6337a;
        jf4 jf4Var2 = this.f6337a;
        return ((xm5) jf4Var2.f8405d).equals((xm5) jf4Var.f8405d) && ((String) jf4Var2.f8404c).equals((String) jf4Var.f8404c) && ((xg5) jf4Var2.f8403b).equals((xg5) jf4Var.f8403b);
    }

    public final int hashCode() {
        jf4 jf4Var = this.f6337a;
        return Objects.hash((String) jf4Var.f8404c, (xg5) jf4Var.f8403b, (xm5) jf4Var.f8405d);
    }

    public final String toString() {
        jf4 jf4Var = this.f6337a;
        return "(typeUrl=" + ((String) jf4Var.f8404c) + ", outputPrefixType=" + ((xm5) jf4Var.f8405d) + ")";
    }
}
