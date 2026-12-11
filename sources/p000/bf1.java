package p000;

import com.music.innertube.models.GridRenderer$Header$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class bf1 {
    public static final GridRenderer$Header$Companion Companion = new GridRenderer$Header$Companion();

    /* JADX INFO: renamed from: a */
    public final af1 f1497a;

    public /* synthetic */ bf1(int i, af1 af1Var) {
        if (1 == (i & 1)) {
            this.f1497a = af1Var;
        } else {
            u30.m10260U(i, 1, ye1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bf1) && nz1.m7903b(this.f1497a, ((bf1) obj).f1497a);
    }

    public final int hashCode() {
        return this.f1497a.f259a.hashCode();
    }

    public final String toString() {
        return "Header(gridHeaderRenderer=" + this.f1497a + ")";
    }
}
