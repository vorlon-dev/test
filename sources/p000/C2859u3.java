package p000;

import com.music.innertube.models.response.C1064x659c174a;

/* JADX INFO: renamed from: u3 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2859u3 {
    public static final C1064x659c174a Companion = new C1064x659c174a();

    /* JADX INFO: renamed from: a */
    public final C2820t3 f16689a;

    public /* synthetic */ C2859u3(int i, C2820t3 c2820t3) {
        if (1 == (i & 1)) {
            this.f16689a = c2820t3;
        } else {
            u30.m10260U(i, 1, C2728r3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2859u3) && nz1.m7903b(this.f16689a, ((C2859u3) obj).f16689a);
    }

    public final int hashCode() {
        return this.f16689a.hashCode();
    }

    public final String toString() {
        return "Header(activeAccountHeaderRenderer=" + this.f16689a + ")";
    }
}
