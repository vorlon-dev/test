package p000;

import com.music.innertube.models.Menu$MenuRenderer$TopLevelButton$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ej2 {
    public static final Menu$MenuRenderer$TopLevelButton$Companion Companion = new Menu$MenuRenderer$TopLevelButton$Companion();

    /* JADX INFO: renamed from: a */
    public final dj2 f4436a;

    public /* synthetic */ ej2(int i, dj2 dj2Var) {
        if (1 == (i & 1)) {
            this.f4436a = dj2Var;
        } else {
            u30.m10260U(i, 1, bj2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ej2) && nz1.m7903b(this.f4436a, ((ej2) obj).f4436a);
    }

    public final int hashCode() {
        dj2 dj2Var = this.f4436a;
        if (dj2Var == null) {
            return 0;
        }
        return dj2Var.hashCode();
    }

    public final String toString() {
        return "TopLevelButton(buttonRenderer=" + this.f4436a + ")";
    }
}
