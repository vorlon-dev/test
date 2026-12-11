package p000;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: qt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2715qt extends y63 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final x91 f14376a;

    /* JADX INFO: renamed from: b */
    public final y63 f14377b;

    public C2715qt(x91 x91Var, y63 y63Var) {
        this.f14376a = x91Var;
        this.f14377b = y63Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        x91 x91Var = this.f14376a;
        return this.f14377b.compare(x91Var.apply(obj), x91Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2715qt)) {
            return false;
        }
        C2715qt c2715qt = (C2715qt) obj;
        return this.f14376a.equals(c2715qt.f14376a) && this.f14377b.equals(c2715qt.f14377b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14376a, this.f14377b});
    }

    public final String toString() {
        return this.f14377b + ".onResultOf(" + this.f14376a + ")";
    }
}
