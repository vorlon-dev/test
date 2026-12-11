package p000;

import com.music.innertube.models.AutomixPreviewVideoRenderer$Companion;

/* JADX INFO: renamed from: km */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2420km {
    public static final AutomixPreviewVideoRenderer$Companion Companion = new AutomixPreviewVideoRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final C2371jm f9340a;

    public /* synthetic */ C2420km(int i, C2371jm c2371jm) {
        if (1 == (i & 1)) {
            this.f9340a = c2371jm;
        } else {
            u30.m10260U(i, 1, C1446fm.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2420km) && nz1.m7903b(this.f9340a, ((C2420km) obj).f9340a);
    }

    public final int hashCode() {
        return this.f9340a.hashCode();
    }

    public final String toString() {
        return "AutomixPreviewVideoRenderer(content=" + this.f9340a + ")";
    }
}
