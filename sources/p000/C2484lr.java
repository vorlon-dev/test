package p000;

import com.music.innertube.models.response.BrowseResponse$Header$Buttons$Companion;

/* JADX INFO: renamed from: lr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2484lr {
    public static final BrowseResponse$Header$Buttons$Companion Companion = new BrowseResponse$Header$Buttons$Companion();

    /* JADX INFO: renamed from: a */
    public final fj2 f10145a;

    public /* synthetic */ C2484lr(int i, fj2 fj2Var) {
        if (1 == (i & 1)) {
            this.f10145a = fj2Var;
        } else {
            u30.m10260U(i, 1, C2432kr.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2484lr) && nz1.m7903b(this.f10145a, ((C2484lr) obj).f10145a);
    }

    public final int hashCode() {
        fj2 fj2Var = this.f10145a;
        if (fj2Var == null) {
            return 0;
        }
        return fj2Var.hashCode();
    }

    public final String toString() {
        return "Buttons(menuRenderer=" + this.f10145a + ")";
    }
}
