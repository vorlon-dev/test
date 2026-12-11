package p000;

import com.music.innertube.models.body.LikeBody$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class r72 {
    public static final LikeBody$Companion Companion = new LikeBody$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f14632c = {null, tx3.m10190r(i62.f6985a, new cb1(23))};

    /* JADX INFO: renamed from: a */
    public final n80 f14633a;

    /* JADX INFO: renamed from: b */
    public final q72 f14634b;

    public /* synthetic */ r72(int i, n80 n80Var, q72 q72Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, l72.INSTANCE.getDescriptor());
            throw null;
        }
        this.f14633a = n80Var;
        this.f14634b = q72Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r72)) {
            return false;
        }
        r72 r72Var = (r72) obj;
        return nz1.m7903b(this.f14633a, r72Var.f14633a) && nz1.m7903b(this.f14634b, r72Var.f14634b);
    }

    public final int hashCode() {
        return this.f14634b.hashCode() + (this.f14633a.hashCode() * 31);
    }

    public final String toString() {
        return "LikeBody(context=" + this.f14633a + ", target=" + this.f14634b + ")";
    }
}
