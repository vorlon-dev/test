package p000;

import com.music.innertube.models.MusicCardShelfRenderer$Content$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class bo2 {
    public static final MusicCardShelfRenderer$Content$Companion Companion = new MusicCardShelfRenderer$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final oq2 f1651a;

    public /* synthetic */ bo2(int i, oq2 oq2Var) {
        if (1 == (i & 1)) {
            this.f1651a = oq2Var;
        } else {
            u30.m10260U(i, 1, ao2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bo2) && nz1.m7903b(this.f1651a, ((bo2) obj).f1651a);
    }

    public final int hashCode() {
        oq2 oq2Var = this.f1651a;
        if (oq2Var == null) {
            return 0;
        }
        return oq2Var.hashCode();
    }

    public final String toString() {
        return "Content(musicResponsiveListItemRenderer=" + this.f1651a + ")";
    }
}
