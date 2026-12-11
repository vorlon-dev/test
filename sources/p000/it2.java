package p000;

import com.music.innertube.models.response.NextResponse$Contents$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class it2 {
    public static final NextResponse$Contents$Companion Companion = new NextResponse$Contents$Companion();

    /* JADX INFO: renamed from: a */
    public final ht2 f7525a;

    /* JADX INFO: renamed from: b */
    public final t05 f7526b;

    public /* synthetic */ it2(int i, ht2 ht2Var, t05 t05Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, bt2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f7525a = ht2Var;
        this.f7526b = t05Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof it2)) {
            return false;
        }
        it2 it2Var = (it2) obj;
        return nz1.m7903b(this.f7525a, it2Var.f7525a) && nz1.m7903b(this.f7526b, it2Var.f7526b);
    }

    public final int hashCode() {
        ht2 ht2Var = this.f7525a;
        int iHashCode = (ht2Var == null ? 0 : ht2Var.hashCode()) * 31;
        t05 t05Var = this.f7526b;
        return iHashCode + (t05Var != null ? t05Var.hashCode() : 0);
    }

    public final String toString() {
        return "Contents(singleColumnMusicWatchNextResultsRenderer=" + this.f7525a + ", twoColumnWatchNextResults=" + this.f7526b + ")";
    }
}
