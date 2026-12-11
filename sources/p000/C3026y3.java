package p000;

import com.music.innertube.models.response.AccountMenuResponse$Action$Companion;

/* JADX INFO: renamed from: y3 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C3026y3 {
    public static final AccountMenuResponse$Action$Companion Companion = new AccountMenuResponse$Action$Companion();

    /* JADX INFO: renamed from: a */
    public final C2986x3 f19347a;

    public /* synthetic */ C3026y3(int i, C2986x3 c2986x3) {
        if (1 == (i & 1)) {
            this.f19347a = c2986x3;
        } else {
            u30.m10260U(i, 1, C2548n3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3026y3) && nz1.m7903b(this.f19347a, ((C3026y3) obj).f19347a);
    }

    public final int hashCode() {
        return this.f19347a.hashCode();
    }

    public final String toString() {
        return "Action(openPopupAction=" + this.f19347a + ")";
    }
}
