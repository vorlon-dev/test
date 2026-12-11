package p000;

import com.music.innertube.models.comment.C1047x62a72fe9;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class s20 {
    public static final C1047x62a72fe9 Companion = new C1047x62a72fe9();

    /* JADX INFO: renamed from: a */
    public final r20 f15138a;

    public /* synthetic */ s20(int i, r20 r20Var) {
        if ((i & 1) == 0) {
            this.f15138a = null;
        } else {
            this.f15138a = r20Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s20) && nz1.m7903b(this.f15138a, ((s20) obj).f15138a);
    }

    public final int hashCode() {
        r20 r20Var = this.f15138a;
        if (r20Var == null) {
            return 0;
        }
        return r20Var.hashCode();
    }

    public final String toString() {
        return "Mutation(payload=" + this.f15138a + ")";
    }
}
