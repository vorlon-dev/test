package p000;

import com.music.innertube.models.response.AccountMenuResponse$Action$OpenPopupAction$Companion;

/* JADX INFO: renamed from: x3 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2986x3 {
    public static final AccountMenuResponse$Action$OpenPopupAction$Companion Companion = new AccountMenuResponse$Action$OpenPopupAction$Companion();

    /* JADX INFO: renamed from: a */
    public final C2943w3 f18688a;

    public /* synthetic */ C2986x3(int i, C2943w3 c2943w3) {
        if (1 == (i & 1)) {
            this.f18688a = c2943w3;
        } else {
            u30.m10260U(i, 1, C2589o3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2986x3) && nz1.m7903b(this.f18688a, ((C2986x3) obj).f18688a);
    }

    public final int hashCode() {
        return this.f18688a.f18042a.hashCode();
    }

    public final String toString() {
        return "OpenPopupAction(popup=" + this.f18688a + ")";
    }
}
