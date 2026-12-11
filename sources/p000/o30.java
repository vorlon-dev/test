package p000;

import com.music.innertube.models.comment.C1060xf4b0683d;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class o30 {
    public static final C1060xf4b0683d Companion = new C1060xf4b0683d();

    /* JADX INFO: renamed from: a */
    public final k90 f11562a;

    public /* synthetic */ o30(int i, k90 k90Var) {
        if ((i & 1) == 0) {
            this.f11562a = null;
        } else {
            this.f11562a = k90Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o30) && nz1.m7903b(this.f11562a, ((o30) obj).f11562a);
    }

    public final int hashCode() {
        k90 k90Var = this.f11562a;
        if (k90Var == null) {
            return 0;
        }
        return k90Var.hashCode();
    }

    public final String toString() {
        return "Content(continuationItemRenderer=" + this.f11562a + ")";
    }
}
