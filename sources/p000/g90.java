package p000;

import com.music.innertube.models.comment.C1061xe89e2abb;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class g90 {
    public static final C1061xe89e2abb Companion = new C1061xe89e2abb();

    /* JADX INFO: renamed from: a */
    public final String f5699a;

    public /* synthetic */ g90(int i, String str) {
        if ((i & 1) == 0) {
            this.f5699a = null;
        } else {
            this.f5699a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g90) && nz1.m7903b(this.f5699a, ((g90) obj).f5699a);
    }

    public final int hashCode() {
        String str = this.f5699a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("ContinuationCommand(token=", this.f5699a, ")");
    }
}
