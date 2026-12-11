package p000;

import com.music.innertube.models.YouTubeLocale$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class x05 {
    public static final YouTubeLocale$Companion Companion = new YouTubeLocale$Companion();

    /* JADX INFO: renamed from: a */
    public final String f18644a;

    /* JADX INFO: renamed from: b */
    public final String f18645b;

    public /* synthetic */ x05(int i, String str, String str2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, w05.INSTANCE.getDescriptor());
            throw null;
        }
        this.f18644a = str;
        this.f18645b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x05)) {
            return false;
        }
        x05 x05Var = (x05) obj;
        return nz1.m7903b(this.f18644a, x05Var.f18644a) && nz1.m7903b(this.f18645b, x05Var.f18645b);
    }

    public final int hashCode() {
        return this.f18645b.hashCode() + (this.f18644a.hashCode() * 31);
    }

    public final String toString() {
        return vc4.m10664q("YouTubeLocale(gl=", this.f18644a, ", hl=", this.f18645b, ")");
    }

    public x05(String str, String str2) {
        this.f18644a = str;
        this.f18645b = str2;
    }
}
