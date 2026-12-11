package p000;

import com.music.innertube.models.C1038xfac47969;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class p05 {
    public static final C1038xfac47969 Companion = new C1038xfac47969();

    /* JADX INFO: renamed from: a */
    public final o05 f13051a;

    /* JADX INFO: renamed from: b */
    public final c05 f13052b;

    public /* synthetic */ p05(int i, o05 o05Var, c05 c05Var) {
        if ((i & 1) == 0) {
            this.f13051a = null;
        } else {
            this.f13051a = o05Var;
        }
        if ((i & 2) == 0) {
            this.f13052b = null;
        } else {
            this.f13052b = c05Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p05)) {
            return false;
        }
        p05 p05Var = (p05) obj;
        return nz1.m7903b(this.f13051a, p05Var.f13051a) && nz1.m7903b(this.f13052b, p05Var.f13052b);
    }

    public final int hashCode() {
        o05 o05Var = this.f13051a;
        int iHashCode = (o05Var == null ? 0 : o05Var.hashCode()) * 31;
        c05 c05Var = this.f13052b;
        return iHashCode + (c05Var != null ? c05Var.hashCode() : 0);
    }

    public final String toString() {
        return "VideoSecondaryInfoRenderer(owner=" + this.f13051a + ", attributedDescription=" + this.f13052b + ")";
    }
}
