package p000;

import com.music.innertube.models.response.C1068x8e0bd7eb;

/* JADX INFO: renamed from: sr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2804sr {
    public static final C1068x8e0bd7eb Companion = new C1068x8e0bd7eb();

    /* JADX INFO: renamed from: a */
    public final C2756rr f15653a;

    public /* synthetic */ C2804sr(int i, C2756rr c2756rr) {
        if (1 == (i & 1)) {
            this.f15653a = c2756rr;
        } else {
            u30.m10260U(i, 1, C2670pr.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2804sr) && nz1.m7903b(this.f15653a, ((C2804sr) obj).f15653a);
    }

    public final int hashCode() {
        C2756rr c2756rr = this.f15653a;
        if (c2756rr == null) {
            return 0;
        }
        return c2756rr.hashCode();
    }

    public final String toString() {
        return "SubscriptionButton2(subscribeButtonRenderer=" + this.f15653a + ")";
    }
}
