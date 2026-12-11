package p000;

import com.music.innertube.models.C1022x1b9540e;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class s05 {
    public static final C1022x1b9540e Companion = new C1022x1b9540e();

    /* JADX INFO: renamed from: a */
    public final r05 f15117a;

    public /* synthetic */ s05(int i, r05 r05Var) {
        if ((i & 1) == 0) {
            this.f15117a = null;
        } else {
            this.f15117a = r05Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s05) && nz1.m7903b(this.f15117a, ((s05) obj).f15117a);
    }

    public final int hashCode() {
        r05 r05Var = this.f15117a;
        if (r05Var == null) {
            return 0;
        }
        return r05Var.hashCode();
    }

    public final String toString() {
        return "Results(results=" + this.f15117a + ")";
    }
}
