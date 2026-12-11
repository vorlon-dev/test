package p000;

import com.music.innertube.models.response.C1074xaa3d1332;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ad1 {
    public static final C1074xaa3d1332 Companion = new C1074xaa3d1332();

    /* JADX INFO: renamed from: a */
    public final zc1 f211a;

    public /* synthetic */ ad1(int i, zc1 zc1Var) {
        if (1 == (i & 1)) {
            this.f211a = zc1Var;
        } else {
            u30.m10260U(i, 1, rc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ad1) && nz1.m7903b(this.f211a, ((ad1) obj).f211a);
    }

    public final int hashCode() {
        return this.f211a.f20428a.hashCode();
    }

    public final String toString() {
        return "CueGroup(transcriptCueGroupRenderer=" + this.f211a + ")";
    }
}
