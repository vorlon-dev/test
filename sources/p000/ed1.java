package p000;

import com.music.innertube.models.response.C1071xc4f15cf8;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ed1 {
    public static final C1071xc4f15cf8 Companion = new C1071xc4f15cf8();

    /* JADX INFO: renamed from: a */
    public final dd1 f4259a;

    public /* synthetic */ ed1(int i, dd1 dd1Var) {
        if (1 == (i & 1)) {
            this.f4259a = dd1Var;
        } else {
            u30.m10260U(i, 1, nc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ed1) && nz1.m7903b(this.f4259a, ((ed1) obj).f4259a);
    }

    public final int hashCode() {
        return this.f4259a.f3598a.hashCode();
    }

    public final String toString() {
        return "Content(transcriptRenderer=" + this.f4259a + ")";
    }
}
