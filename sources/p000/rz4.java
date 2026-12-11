package p000;

import com.music.innertube.models.C1033x8b173052;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class rz4 {
    public static final C1033x8b173052 Companion = new C1033x8b173052();

    /* JADX INFO: renamed from: a */
    public final String f15096a;

    public /* synthetic */ rz4(int i, String str) {
        if ((i & 1) == 0) {
            this.f15096a = null;
        } else {
            this.f15096a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rz4) && nz1.m7903b(this.f15096a, ((rz4) obj).f15096a);
    }

    public final int hashCode() {
        String str = this.f15096a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("Run(text=", this.f15096a, ")");
    }
}
