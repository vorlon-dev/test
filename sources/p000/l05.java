package p000;

import com.music.innertube.models.C1044x6ca797f2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class l05 {
    public static final C1044x6ca797f2 Companion = new C1044x6ca797f2();

    /* JADX INFO: renamed from: a */
    public final String f9584a;

    public /* synthetic */ l05(int i, String str) {
        if ((i & 1) == 0) {
            this.f9584a = null;
        } else {
            this.f9584a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l05) && nz1.m7903b(this.f9584a, ((l05) obj).f9584a);
    }

    public final int hashCode() {
        String str = this.f9584a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("Run(text=", this.f9584a, ")");
    }
}
