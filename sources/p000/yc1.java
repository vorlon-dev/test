package p000;

import com.music.innertube.models.response.C1076x7c25f716;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class yc1 {
    public static final C1076x7c25f716 Companion = new C1076x7c25f716();

    /* JADX INFO: renamed from: a */
    public final xc1 f19582a;

    public /* synthetic */ yc1(int i, xc1 xc1Var) {
        if (1 == (i & 1)) {
            this.f19582a = xc1Var;
        } else {
            u30.m10260U(i, 1, tc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yc1) && nz1.m7903b(this.f19582a, ((yc1) obj).f19582a);
    }

    public final int hashCode() {
        return this.f19582a.hashCode();
    }

    public final String toString() {
        return "Cue(transcriptCueRenderer=" + this.f19582a + ")";
    }
}
