package p000;

import com.music.innertube.models.C1026x10ee5e5b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class kz4 {
    public static final C1026x10ee5e5b Companion = new C1026x10ee5e5b();

    /* JADX INFO: renamed from: a */
    public final jz4 f9563a;

    public /* synthetic */ kz4(int i, jz4 jz4Var) {
        if ((i & 1) == 0) {
            this.f9563a = null;
        } else {
            this.f9563a = jz4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kz4) && nz1.m7903b(this.f9563a, ((kz4) obj).f9563a);
    }

    public final int hashCode() {
        jz4 jz4Var = this.f9563a;
        if (jz4Var == null) {
            return 0;
        }
        return jz4Var.hashCode();
    }

    public final String toString() {
        return "Content(continuationItemRenderer=" + this.f9563a + ")";
    }
}
