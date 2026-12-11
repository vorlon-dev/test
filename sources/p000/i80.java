package p000;

import com.music.innertube.models.Context$ThirdParty$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class i80 {
    public static final Context$ThirdParty$Companion Companion = new Context$ThirdParty$Companion();

    /* JADX INFO: renamed from: a */
    public final String f7038a;

    public /* synthetic */ i80(int i, String str) {
        if (1 == (i & 1)) {
            this.f7038a = str;
        } else {
            u30.m10260U(i, 1, h80.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i80) && nz1.m7903b(this.f7038a, ((i80) obj).f7038a);
    }

    public final int hashCode() {
        return this.f7038a.hashCode();
    }

    public final String toString() {
        return n32.m7633i("ThirdParty(embedUrl=", this.f7038a, ")");
    }

    public i80(String str) {
        this.f7038a = str;
    }
}
