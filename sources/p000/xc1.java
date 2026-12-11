package p000;

import com.music.innertube.models.response.C1077xf0530252;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class xc1 {
    public static final C1077xf0530252 Companion = new C1077xf0530252();

    /* JADX INFO: renamed from: a */
    public final wc1 f18887a;

    /* JADX INFO: renamed from: b */
    public final long f18888b;

    /* JADX INFO: renamed from: c */
    public final long f18889c;

    public /* synthetic */ xc1(int i, wc1 wc1Var, long j, long j2) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, uc1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f18887a = wc1Var;
        this.f18888b = j;
        this.f18889c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc1)) {
            return false;
        }
        xc1 xc1Var = (xc1) obj;
        return nz1.m7903b(this.f18887a, xc1Var.f18887a) && this.f18888b == xc1Var.f18888b && this.f18889c == xc1Var.f18889c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f18889c) + ((Long.hashCode(this.f18888b) + (this.f18887a.f18223a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TranscriptCueRenderer(cue=" + this.f18887a + ", startOffsetMs=" + this.f18888b + ", durationMs=" + this.f18889c + ")";
    }
}
