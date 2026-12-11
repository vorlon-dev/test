package p000;

import com.music.innertube.models.AutomixPreviewVideoRenderer$Content$Companion;

/* JADX INFO: renamed from: jm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2371jm {
    public static final AutomixPreviewVideoRenderer$Content$Companion Companion = new AutomixPreviewVideoRenderer$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final C1575im f8555a;

    public /* synthetic */ C2371jm(int i, C1575im c1575im) {
        if (1 == (i & 1)) {
            this.f8555a = c1575im;
        } else {
            u30.m10260U(i, 1, C1488gm.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2371jm) && nz1.m7903b(this.f8555a, ((C2371jm) obj).f8555a);
    }

    public final int hashCode() {
        return this.f8555a.f7300a.hashCode();
    }

    public final String toString() {
        return "Content(automixPlaylistVideoRenderer=" + this.f8555a + ")";
    }
}
