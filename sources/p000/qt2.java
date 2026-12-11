package p000;

import com.music.innertube.models.response.C1084x3dc9c4ed;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class qt2 {
    public static final C1084x3dc9c4ed Companion = new C1084x3dc9c4ed();

    /* JADX INFO: renamed from: a */
    public final pt2 f14380a;

    public /* synthetic */ qt2(int i, pt2 pt2Var) {
        if ((i & 1) == 0) {
            this.f14380a = null;
        } else {
            this.f14380a = pt2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qt2) && nz1.m7903b(this.f14380a, ((qt2) obj).f14380a);
    }

    public final int hashCode() {
        pt2 pt2Var = this.f14380a;
        if (pt2Var == null) {
            return 0;
        }
        return pt2Var.hashCode();
    }

    public final String toString() {
        return "Content(sectionListRenderer=" + this.f14380a + ")";
    }
}
