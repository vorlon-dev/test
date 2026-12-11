package p000;

import com.music.innertube.models.body.PlayerBody$ServiceIntegrityDimensions$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class lc3 {
    public static final PlayerBody$ServiceIntegrityDimensions$Companion Companion = new PlayerBody$ServiceIntegrityDimensions$Companion();

    /* JADX INFO: renamed from: a */
    public final String f9790a;

    public /* synthetic */ lc3(int i, String str) {
        if (1 == (i & 1)) {
            this.f9790a = str;
        } else {
            u30.m10260U(i, 1, kc3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lc3) && nz1.m7903b(this.f9790a, ((lc3) obj).f9790a);
    }

    public final int hashCode() {
        return this.f9790a.hashCode();
    }

    public final String toString() {
        return n32.m7633i("ServiceIntegrityDimensions(poToken=", this.f9790a, ")");
    }
}
