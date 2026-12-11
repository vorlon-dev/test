package p000;

import com.music.innertube.models.response.GetTranscriptResponse$Action$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class gd1 {
    public static final GetTranscriptResponse$Action$Companion Companion = new GetTranscriptResponse$Action$Companion();

    /* JADX INFO: renamed from: a */
    public final fd1 f5785a;

    public /* synthetic */ gd1(int i, fd1 fd1Var) {
        if (1 == (i & 1)) {
            this.f5785a = fd1Var;
        } else {
            u30.m10260U(i, 1, lc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gd1) && nz1.m7903b(this.f5785a, ((gd1) obj).f5785a);
    }

    public final int hashCode() {
        return this.f5785a.f4953a.hashCode();
    }

    public final String toString() {
        return "Action(updateEngagementPanelAction=" + this.f5785a + ")";
    }
}
