package p000;

import com.music.innertube.models.C1043x70e60e6b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class m05 {
    public static final C1043x70e60e6b Companion = new C1043x70e60e6b();

    /* JADX INFO: renamed from: b */
    public static final w52[] f10303b = {tx3.m10190r(i62.f6985a, new lr4(6))};

    /* JADX INFO: renamed from: a */
    public final List f10304a;

    public /* synthetic */ m05(int i, List list) {
        if ((i & 1) == 0) {
            this.f10304a = null;
        } else {
            this.f10304a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m05) && nz1.m7903b(this.f10304a, ((m05) obj).f10304a);
    }

    public final int hashCode() {
        List list = this.f10304a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("Title(runs=", ")", this.f10304a);
    }
}
