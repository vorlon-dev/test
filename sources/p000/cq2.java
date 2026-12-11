package p000;

import com.music.innertube.models.C1014xef9e41c6;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class cq2 {
    public static final C1014xef9e41c6 Companion = new C1014xef9e41c6();

    /* JADX INFO: renamed from: a */
    public final wr3 f3207a;

    public /* synthetic */ cq2(int i, wr3 wr3Var) {
        if (1 == (i & 1)) {
            this.f3207a = wr3Var;
        } else {
            u30.m10260U(i, 1, bq2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cq2) && nz1.m7903b(this.f3207a, ((cq2) obj).f3207a);
    }

    public final int hashCode() {
        wr3 wr3Var = this.f3207a;
        if (wr3Var == null) {
            return 0;
        }
        return wr3Var.hashCode();
    }

    public final String toString() {
        return "MusicResponsiveListItemFlexColumnRenderer(text=" + this.f3207a + ")";
    }
}
