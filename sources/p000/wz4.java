package p000;

import com.music.innertube.models.C1036x567098cf;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class wz4 {
    public static final C1036x567098cf Companion = new C1036x567098cf();

    /* JADX INFO: renamed from: a */
    public final String f18630a;

    public /* synthetic */ wz4(int i, String str) {
        if ((i & 1) == 0) {
            this.f18630a = null;
        } else {
            this.f18630a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wz4) && nz1.m7903b(this.f18630a, ((wz4) obj).f18630a);
    }

    public final int hashCode() {
        String str = this.f18630a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("ViewCount(simpleText=", this.f18630a, ")");
    }
}
