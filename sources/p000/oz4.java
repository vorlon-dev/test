package p000;

import com.music.innertube.models.C1031xfeef6478;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class oz4 {
    public static final C1031xfeef6478 Companion = new C1031xfeef6478();

    /* JADX INFO: renamed from: a */
    public final String f13037a;

    public /* synthetic */ oz4(int i, String str) {
        if ((i & 1) == 0) {
            this.f13037a = null;
        } else {
            this.f13037a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oz4) && nz1.m7903b(this.f13037a, ((oz4) obj).f13037a);
    }

    public final int hashCode() {
        String str = this.f13037a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("DateText(simpleText=", this.f13037a, ")");
    }
}
