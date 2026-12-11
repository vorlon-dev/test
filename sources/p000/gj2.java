package p000;

import com.music.innertube.models.Menu$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class gj2 {
    public static final Menu$Companion Companion = new Menu$Companion();

    /* JADX INFO: renamed from: a */
    public final fj2 f5948a;

    public /* synthetic */ gj2(int i, fj2 fj2Var) {
        if (1 == (i & 1)) {
            this.f5948a = fj2Var;
        } else {
            u30.m10260U(i, 1, ri2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gj2) && nz1.m7903b(this.f5948a, ((gj2) obj).f5948a);
    }

    public final int hashCode() {
        return this.f5948a.hashCode();
    }

    public final String toString() {
        return "Menu(menuRenderer=" + this.f5948a + ")";
    }
}
