package p000;

import com.music.innertube.models.GridRenderer$Header$GridHeaderRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class af1 {
    public static final GridRenderer$Header$GridHeaderRenderer$Companion Companion = new GridRenderer$Header$GridHeaderRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f259a;

    public /* synthetic */ af1(int i, wr3 wr3Var) {
        if (1 == (i & 1)) {
            this.f259a = wr3Var;
        } else {
            u30.m10260U(i, 1, ze1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof af1) && nz1.m7903b(this.f259a, ((af1) obj).f259a);
    }

    public final int hashCode() {
        return this.f259a.hashCode();
    }

    public final String toString() {
        return "GridHeaderRenderer(title=" + this.f259a + ")";
    }
}
