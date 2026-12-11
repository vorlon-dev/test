package p000;

import com.music.innertube.models.ShareEntityEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class z04 extends yr0 {
    public static final ShareEntityEndpoint$Companion Companion = new ShareEntityEndpoint$Companion();

    /* JADX INFO: renamed from: b */
    public final String f20198b;

    public /* synthetic */ z04(int i, String str) {
        if (1 == (i & 1)) {
            this.f20198b = str;
        } else {
            u30.m10260U(i, 1, y04.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z04) && nz1.m7903b(this.f20198b, ((z04) obj).f20198b);
    }

    public final int hashCode() {
        return this.f20198b.hashCode();
    }

    public final String toString() {
        return n32.m7633i("ShareEntityEndpoint(serializedShareEntity=", this.f20198b, ")");
    }
}
