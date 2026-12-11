package p000;

import com.music.innertube.models.response.BrowseResponse$Microformat$MicroformatDataRenderer$Companion;

/* JADX INFO: renamed from: ds */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C1328ds {
    public static final BrowseResponse$Microformat$MicroformatDataRenderer$Companion Companion = new BrowseResponse$Microformat$MicroformatDataRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final String f3877a;

    public /* synthetic */ C1328ds(int i, String str) {
        if (1 == (i & 1)) {
            this.f3877a = str;
        } else {
            u30.m10260U(i, 1, C1284cs.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1328ds) && nz1.m7903b(this.f3877a, ((C1328ds) obj).f3877a);
    }

    public final int hashCode() {
        String str = this.f3877a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("MicroformatDataRenderer(urlCanonical=", this.f3877a, ")");
    }
}
