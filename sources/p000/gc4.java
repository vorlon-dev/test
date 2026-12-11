package p000;

import com.music.innertube.models.Tabs$Tab$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class gc4 {
    public static final Tabs$Tab$Companion Companion = new Tabs$Tab$Companion();

    /* JADX INFO: renamed from: a */
    public final fc4 f5774a;

    public /* synthetic */ gc4(int i, fc4 fc4Var) {
        if (1 == (i & 1)) {
            this.f5774a = fc4Var;
        } else {
            u30.m10260U(i, 1, bc4.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gc4) && nz1.m7903b(this.f5774a, ((gc4) obj).f5774a);
    }

    public final int hashCode() {
        return this.f5774a.hashCode();
    }

    public final String toString() {
        return "Tab(tabRenderer=" + this.f5774a + ")";
    }
}
