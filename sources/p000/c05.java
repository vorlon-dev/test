package p000;

import com.music.innertube.models.C1037x2d0c2a79;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class c05 {
    public static final C1037x2d0c2a79 Companion = new C1037x2d0c2a79();

    /* JADX INFO: renamed from: a */
    public final String f1933a;

    public /* synthetic */ c05(int i, String str) {
        if ((i & 1) == 0) {
            this.f1933a = null;
        } else {
            this.f1933a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c05) && nz1.m7903b(this.f1933a, ((c05) obj).f1933a);
    }

    public final int hashCode() {
        String str = this.f1933a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("AttributedDescription(content=", this.f1933a, ")");
    }
}
