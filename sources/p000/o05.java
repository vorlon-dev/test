package p000;

import com.music.innertube.models.C1039xedbf6d8;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class o05 {
    public static final C1039xedbf6d8 Companion = new C1039xedbf6d8();

    /* JADX INFO: renamed from: a */
    public final n05 f11526a;

    public /* synthetic */ o05(int i, n05 n05Var) {
        if ((i & 1) == 0) {
            this.f11526a = null;
        } else {
            this.f11526a = n05Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o05) && nz1.m7903b(this.f11526a, ((o05) obj).f11526a);
    }

    public final int hashCode() {
        n05 n05Var = this.f11526a;
        if (n05Var == null) {
            return 0;
        }
        return n05Var.hashCode();
    }

    public final String toString() {
        return "Owner(videoOwnerRenderer=" + this.f11526a + ")";
    }
}
