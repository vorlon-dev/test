package p000;

import com.music.innertube.models.NavigationEndpoint$ContinuationCommand$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class wr2 {
    public static final NavigationEndpoint$ContinuationCommand$Companion Companion = new NavigationEndpoint$ContinuationCommand$Companion();

    /* JADX INFO: renamed from: a */
    public final String f18513a;

    public /* synthetic */ wr2(int i, String str) {
        if ((i & 1) == 0) {
            this.f18513a = null;
        } else {
            this.f18513a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wr2) && nz1.m7903b(this.f18513a, ((wr2) obj).f18513a);
    }

    public final int hashCode() {
        String str = this.f18513a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("ContinuationCommand(token=", this.f18513a, ")");
    }
}
