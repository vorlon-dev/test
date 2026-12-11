package p000;

import com.music.innertube.models.C1011xe60ec3ac;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class eo2 {
    public static final C1011xe60ec3ac Companion = new C1011xe60ec3ac();

    /* JADX INFO: renamed from: a */
    public final wr3 f4496a;

    public /* synthetic */ eo2(int i, wr3 wr3Var) {
        if (1 == (i & 1)) {
            this.f4496a = wr3Var;
        } else {
            u30.m10260U(i, 1, do2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eo2) && nz1.m7903b(this.f4496a, ((eo2) obj).f4496a);
    }

    public final int hashCode() {
        return this.f4496a.hashCode();
    }

    public final String toString() {
        return "MusicCardShelfHeaderBasicRenderer(title=" + this.f4496a + ")";
    }
}
