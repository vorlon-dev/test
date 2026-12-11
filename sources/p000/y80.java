package p000;

import com.music.innertube.models.Continuation$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class y80 {
    public static final Continuation$Companion Companion = new Continuation$Companion();

    /* JADX INFO: renamed from: a */
    public final x80 f19475a;

    public /* synthetic */ y80(int i, x80 x80Var) {
        if (1 == (i & 1)) {
            this.f19475a = x80Var;
        } else {
            u30.m10260U(i, 1, v80.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y80) && nz1.m7903b(this.f19475a, ((y80) obj).f19475a);
    }

    public final int hashCode() {
        x80 x80Var = this.f19475a;
        if (x80Var == null) {
            return 0;
        }
        return x80Var.f18787a.hashCode();
    }

    public final String toString() {
        return "Continuation(nextContinuationData=" + this.f19475a + ")";
    }
}
