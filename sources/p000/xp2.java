package p000;

import com.music.innertube.models.MusicResponsiveHeaderRenderer$Button$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class xp2 {
    public static final MusicResponsiveHeaderRenderer$Button$Companion Companion = new MusicResponsiveHeaderRenderer$Button$Companion();

    /* JADX INFO: renamed from: a */
    public final wp2 f19110a;

    /* JADX INFO: renamed from: b */
    public final fj2 f19111b;

    public /* synthetic */ xp2(int i, wp2 wp2Var, fj2 fj2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, up2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f19110a = wp2Var;
        this.f19111b = fj2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xp2)) {
            return false;
        }
        xp2 xp2Var = (xp2) obj;
        return nz1.m7903b(this.f19110a, xp2Var.f19110a) && nz1.m7903b(this.f19111b, xp2Var.f19111b);
    }

    public final int hashCode() {
        wp2 wp2Var = this.f19110a;
        int iHashCode = (wp2Var == null ? 0 : wp2Var.hashCode()) * 31;
        fj2 fj2Var = this.f19111b;
        return iHashCode + (fj2Var != null ? fj2Var.hashCode() : 0);
    }

    public final String toString() {
        return "Button(musicPlayButtonRenderer=" + this.f19110a + ", menuRenderer=" + this.f19111b + ")";
    }
}
