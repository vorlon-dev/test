package p000;

import com.music.innertube.models.Thumbnails$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class je4 {
    public static final Thumbnails$Companion Companion = new Thumbnails$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f8378b = {tx3.m10190r(i62.f6985a, new ep3(20))};

    /* JADX INFO: renamed from: a */
    public final List f8379a;

    public /* synthetic */ je4(int i, List list) {
        if (1 == (i & 1)) {
            this.f8379a = list;
        } else {
            u30.m10260U(i, 1, ie4.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof je4) && nz1.m7903b(this.f8379a, ((je4) obj).f8379a);
    }

    public final int hashCode() {
        return this.f8379a.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("Thumbnails(thumbnails=", ")", this.f8379a);
    }
}
