package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gq5 extends go5 {

    /* JADX INFO: renamed from: a */
    public final String f6088a;

    /* JADX INFO: renamed from: b */
    public final ll5 f6089b;

    public gq5(String str, ll5 ll5Var) {
        this.f6088a = str;
        this.f6089b = ll5Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f6089b != ll5.f10062y;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gq5) {
            gq5 gq5Var = (gq5) obj;
            return gq5Var.f6088a.equals(this.f6088a) && gq5Var.f6089b == this.f6089b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(gq5.class, this.f6088a, this.f6089b);
    }

    public final String toString() {
        return vc4.m10664q("LegacyKmsAead Parameters (keyUri: ", this.f6088a, ", variant: ", String.valueOf(this.f6089b), ")");
    }
}
