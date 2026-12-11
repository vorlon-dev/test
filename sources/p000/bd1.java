package p000;

import com.music.innertube.models.response.C1073xcd1db66e;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class bd1 {
    public static final C1073xcd1db66e Companion = new C1073xcd1db66e();

    /* JADX INFO: renamed from: b */
    public static final w52[] f1453b = {tx3.m10190r(i62.f6985a, new cb1(5))};

    /* JADX INFO: renamed from: a */
    public final List f1454a;

    public /* synthetic */ bd1(int i, List list) {
        if (1 == (i & 1)) {
            this.f1454a = list;
        } else {
            u30.m10260U(i, 1, qc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bd1) && nz1.m7903b(this.f1454a, ((bd1) obj).f1454a);
    }

    public final int hashCode() {
        return this.f1454a.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("TranscriptBodyRenderer(cueGroups=", ")", this.f1454a);
    }
}
