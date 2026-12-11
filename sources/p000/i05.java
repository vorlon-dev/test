package p000;

import com.music.innertube.models.C1042x8a6bb67f;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class i05 {
    public static final C1042x8a6bb67f Companion = new C1042x8a6bb67f();

    /* JADX INFO: renamed from: b */
    public static final w52[] f6897b = {tx3.m10190r(i62.f6985a, new lr4(5))};

    /* JADX INFO: renamed from: a */
    public final List f6898a;

    public /* synthetic */ i05(int i, List list) {
        if ((i & 1) == 0) {
            this.f6898a = null;
        } else {
            this.f6898a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i05) && nz1.m7903b(this.f6898a, ((i05) obj).f6898a);
    }

    public final int hashCode() {
        List list = this.f6898a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("Thumbnail(thumbnails=", ")", this.f6898a);
    }
}
