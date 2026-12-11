package p000;

import com.music.innertube.models.response.C1078x227d3381;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class wc1 {
    public static final C1078x227d3381 Companion = new C1078x227d3381();

    /* JADX INFO: renamed from: a */
    public final String f18223a;

    public /* synthetic */ wc1(int i, String str) {
        if (1 == (i & 1)) {
            this.f18223a = str;
        } else {
            u30.m10260U(i, 1, vc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wc1) && nz1.m7903b(this.f18223a, ((wc1) obj).f18223a);
    }

    public final int hashCode() {
        return this.f18223a.hashCode();
    }

    public final String toString() {
        return n32.m7633i("SimpleText(simpleText=", this.f18223a, ")");
    }
}
