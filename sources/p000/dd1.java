package p000;

import com.music.innertube.models.response.C1079x938e4d35;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class dd1 {
    public static final C1079x938e4d35 Companion = new C1079x938e4d35();

    /* JADX INFO: renamed from: a */
    public final cd1 f3598a;

    public /* synthetic */ dd1(int i, cd1 cd1Var) {
        if (1 == (i & 1)) {
            this.f3598a = cd1Var;
        } else {
            u30.m10260U(i, 1, oc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dd1) && nz1.m7903b(this.f3598a, ((dd1) obj).f3598a);
    }

    public final int hashCode() {
        return this.f3598a.hashCode();
    }

    public final String toString() {
        return "TranscriptRenderer(body=" + this.f3598a + ")";
    }
}
