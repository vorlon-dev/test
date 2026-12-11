package p000;

import com.music.innertube.models.C1010xe89e2abb;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class h90 {
    public static final C1010xe89e2abb Companion = new C1010xe89e2abb();

    /* JADX INFO: renamed from: a */
    public final String f6431a;

    public /* synthetic */ h90(int i, String str) {
        if (1 == (i & 1)) {
            this.f6431a = str;
        } else {
            u30.m10260U(i, 1, f90.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h90) && nz1.m7903b(this.f6431a, ((h90) obj).f6431a);
    }

    public final int hashCode() {
        String str = this.f6431a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("ContinuationCommand(token=", this.f6431a, ")");
    }
}
