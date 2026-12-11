package p000;

import com.music.innertube.models.response.BrowseResponse$ResponseAction$Companion;

/* JADX INFO: renamed from: is */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2128is {
    public static final BrowseResponse$ResponseAction$Companion Companion = new BrowseResponse$ResponseAction$Companion();

    /* JADX INFO: renamed from: a */
    public final C1543hs f7501a;

    public /* synthetic */ C2128is(int i, C1543hs c1543hs) {
        if (1 == (i & 1)) {
            this.f7501a = c1543hs;
        } else {
            u30.m10260U(i, 1, C1452fs.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2128is) && nz1.m7903b(this.f7501a, ((C2128is) obj).f7501a);
    }

    public final int hashCode() {
        C1543hs c1543hs = this.f7501a;
        if (c1543hs == null) {
            return 0;
        }
        return c1543hs.hashCode();
    }

    public final String toString() {
        return "ResponseAction(appendContinuationItemsAction=" + this.f7501a + ")";
    }
}
