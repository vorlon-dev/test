package p000;

import com.music.innertube.models.MusicQueueRenderer$Header$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class rp2 {
    public static final MusicQueueRenderer$Header$Companion Companion = new MusicQueueRenderer$Header$Companion();

    /* JADX INFO: renamed from: a */
    public final qp2 f14931a;

    public /* synthetic */ rp2(int i, qp2 qp2Var) {
        if (1 == (i & 1)) {
            this.f14931a = qp2Var;
        } else {
            u30.m10260U(i, 1, op2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rp2) && nz1.m7903b(this.f14931a, ((rp2) obj).f14931a);
    }

    public final int hashCode() {
        qp2 qp2Var = this.f14931a;
        if (qp2Var == null) {
            return 0;
        }
        return qp2Var.hashCode();
    }

    public final String toString() {
        return "Header(musicQueueHeaderRenderer=" + this.f14931a + ")";
    }
}
