package p000;

import com.music.innertube.models.QueueAddEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class sj3 extends yr0 {
    public static final QueueAddEndpoint$Companion Companion = new QueueAddEndpoint$Companion();

    /* JADX INFO: renamed from: b */
    public final String f15484b;

    /* JADX INFO: renamed from: c */
    public final rj3 f15485c;

    public /* synthetic */ sj3(int i, String str, rj3 rj3Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, pj3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f15484b = str;
        this.f15485c = rj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj3)) {
            return false;
        }
        sj3 sj3Var = (sj3) obj;
        return nz1.m7903b(this.f15484b, sj3Var.f15484b) && nz1.m7903b(this.f15485c, sj3Var.f15485c);
    }

    public final int hashCode() {
        return this.f15485c.hashCode() + (this.f15484b.hashCode() * 31);
    }

    public final String toString() {
        return "QueueAddEndpoint(queueInsertPosition=" + this.f15484b + ", queueTarget=" + this.f15485c + ")";
    }
}
