package p000;

import com.music.innertube.models.response.C1062x67fa5ef7;

/* JADX INFO: renamed from: v3 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2901v3 {
    public static final C1062x67fa5ef7 Companion = new C1062x67fa5ef7();

    /* JADX INFO: renamed from: a */
    public final C2859u3 f17439a;

    public /* synthetic */ C2901v3(int i, C2859u3 c2859u3) {
        if (1 == (i & 1)) {
            this.f17439a = c2859u3;
        } else {
            u30.m10260U(i, 1, C2687q3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2901v3) && nz1.m7903b(this.f17439a, ((C2901v3) obj).f17439a);
    }

    public final int hashCode() {
        C2859u3 c2859u3 = this.f17439a;
        if (c2859u3 == null) {
            return 0;
        }
        return c2859u3.f16689a.hashCode();
    }

    public final String toString() {
        return "MultiPageMenuRenderer(header=" + this.f17439a + ")";
    }
}
