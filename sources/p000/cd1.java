package p000;

import com.music.innertube.models.response.C1072x3b2889e1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class cd1 {
    public static final C1072x3b2889e1 Companion = new C1072x3b2889e1();

    /* JADX INFO: renamed from: a */
    public final bd1 f2183a;

    public /* synthetic */ cd1(int i, bd1 bd1Var) {
        if (1 == (i & 1)) {
            this.f2183a = bd1Var;
        } else {
            u30.m10260U(i, 1, pc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cd1) && nz1.m7903b(this.f2183a, ((cd1) obj).f2183a);
    }

    public final int hashCode() {
        return this.f2183a.f1454a.hashCode();
    }

    public final String toString() {
        return "Body(transcriptBodyRenderer=" + this.f2183a + ")";
    }
}
