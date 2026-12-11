package p000;

import com.music.innertube.models.Badges$MusicInlineBadgeRenderer$Companion;

/* JADX INFO: renamed from: mn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2530mn {
    public static final Badges$MusicInlineBadgeRenderer$Companion Companion = new Badges$MusicInlineBadgeRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final dq1 f10701a;

    public /* synthetic */ C2530mn(int i, dq1 dq1Var) {
        if (1 == (i & 1)) {
            this.f10701a = dq1Var;
        } else {
            u30.m10260U(i, 1, C2477ln.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2530mn) && nz1.m7903b(this.f10701a, ((C2530mn) obj).f10701a);
    }

    public final int hashCode() {
        return this.f10701a.f3861a.hashCode();
    }

    public final String toString() {
        return "MusicInlineBadgeRenderer(icon=" + this.f10701a + ")";
    }
}
