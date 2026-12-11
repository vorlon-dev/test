package p000;

import com.music.innertube.models.C1041x66de5527;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class g05 {
    public static final C1041x66de5527 Companion = new C1041x66de5527();

    /* JADX INFO: renamed from: a */
    public final String f5488a;

    public /* synthetic */ g05(int i, String str) {
        if ((i & 1) == 0) {
            this.f5488a = null;
        } else {
            this.f5488a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g05) && nz1.m7903b(this.f5488a, ((g05) obj).f5488a);
    }

    public final int hashCode() {
        String str = this.f5488a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("SubscriberCountText(simpleText=", this.f5488a, ")");
    }
}
