package p000;

import com.music.innertube.models.response.PlayerResponse$PlayerConfig$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class bd3 {
    public static final PlayerResponse$PlayerConfig$Companion Companion = new PlayerResponse$PlayerConfig$Companion();

    /* JADX INFO: renamed from: a */
    public final ad3 f1460a;

    public /* synthetic */ bd3(int i, ad3 ad3Var) {
        if (1 == (i & 1)) {
            this.f1460a = ad3Var;
        } else {
            u30.m10260U(i, 1, yc3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bd3) && nz1.m7903b(this.f1460a, ((bd3) obj).f1460a);
    }

    public final int hashCode() {
        return this.f1460a.hashCode();
    }

    public final String toString() {
        return "PlayerConfig(audioConfig=" + this.f1460a + ")";
    }
}
