package p000;

import com.music.innertube.models.response.C1075x20b435e7;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class zc1 {
    public static final C1075x20b435e7 Companion = new C1075x20b435e7();

    /* JADX INFO: renamed from: b */
    public static final w52[] f20427b = {tx3.m10190r(i62.f6985a, new cb1(6))};

    /* JADX INFO: renamed from: a */
    public final List f20428a;

    public /* synthetic */ zc1(int i, List list) {
        if (1 == (i & 1)) {
            this.f20428a = list;
        } else {
            u30.m10260U(i, 1, sc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zc1) && nz1.m7903b(this.f20428a, ((zc1) obj).f20428a);
    }

    public final int hashCode() {
        return this.f20428a.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("TranscriptCueGroupRenderer(cues=", ")", this.f20428a);
    }
}
