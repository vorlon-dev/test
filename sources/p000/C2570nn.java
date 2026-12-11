package p000;

import com.music.innertube.models.Badges$Companion;

/* JADX INFO: renamed from: nn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2570nn {
    public static final Badges$Companion Companion = new Badges$Companion();

    /* JADX INFO: renamed from: a */
    public final C2530mn f11273a;

    public /* synthetic */ C2570nn(int i, C2530mn c2530mn) {
        if (1 == (i & 1)) {
            this.f11273a = c2530mn;
        } else {
            u30.m10260U(i, 1, C2421kn.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2570nn) && nz1.m7903b(this.f11273a, ((C2570nn) obj).f11273a);
    }

    public final int hashCode() {
        C2530mn c2530mn = this.f11273a;
        if (c2530mn == null) {
            return 0;
        }
        return c2530mn.hashCode();
    }

    public final String toString() {
        return "Badges(musicInlineBadgeRenderer=" + this.f11273a + ")";
    }
}
