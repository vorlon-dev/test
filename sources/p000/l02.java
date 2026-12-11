package p000;

import com.music.innertube.models.ItemSectionRenderer$Content$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class l02 {
    public static final ItemSectionRenderer$Content$Companion Companion = new ItemSectionRenderer$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final oq2 f9565a;

    public /* synthetic */ l02(int i, oq2 oq2Var) {
        if (1 == (i & 1)) {
            this.f9565a = oq2Var;
        } else {
            u30.m10260U(i, 1, k02.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l02) && nz1.m7903b(this.f9565a, ((l02) obj).f9565a);
    }

    public final int hashCode() {
        oq2 oq2Var = this.f9565a;
        if (oq2Var == null) {
            return 0;
        }
        return oq2Var.hashCode();
    }

    public final String toString() {
        return "Content(musicResponsiveListItemRenderer=" + this.f9565a + ")";
    }
}
