package p000;

import com.music.innertube.models.C1016x92cf6e51;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class jq2 {
    public static final C1016x92cf6e51 Companion = new C1016x92cf6e51();

    /* JADX INFO: renamed from: a */
    public final iq2 f8621a;

    public /* synthetic */ jq2(int i, iq2 iq2Var) {
        if (1 == (i & 1)) {
            this.f8621a = iq2Var;
        } else {
            u30.m10260U(i, 1, gq2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jq2) && nz1.m7903b(this.f8621a, ((jq2) obj).f8621a);
    }

    public final int hashCode() {
        return this.f8621a.hashCode();
    }

    public final String toString() {
        return "Content(musicPlayButtonRenderer=" + this.f8621a + ")";
    }
}
