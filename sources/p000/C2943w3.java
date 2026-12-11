package p000;

import com.music.innertube.models.response.AccountMenuResponse$Action$OpenPopupAction$Popup$Companion;

/* JADX INFO: renamed from: w3 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2943w3 {
    public static final AccountMenuResponse$Action$OpenPopupAction$Popup$Companion Companion = new AccountMenuResponse$Action$OpenPopupAction$Popup$Companion();

    /* JADX INFO: renamed from: a */
    public final C2901v3 f18042a;

    public /* synthetic */ C2943w3(int i, C2901v3 c2901v3) {
        if (1 == (i & 1)) {
            this.f18042a = c2901v3;
        } else {
            u30.m10260U(i, 1, C2640p3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2943w3) && nz1.m7903b(this.f18042a, ((C2943w3) obj).f18042a);
    }

    public final int hashCode() {
        return this.f18042a.hashCode();
    }

    public final String toString() {
        return "Popup(multiPageMenuRenderer=" + this.f18042a + ")";
    }
}
