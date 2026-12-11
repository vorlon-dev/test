package p000;

import com.music.innertube.models.response.GetTranscriptResponse$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class hd1 {
    public static final GetTranscriptResponse$Companion Companion = new GetTranscriptResponse$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f6509b = {tx3.m10190r(i62.f6985a, new cb1(4))};

    /* JADX INFO: renamed from: a */
    public final List f6510a;

    public /* synthetic */ hd1(int i, List list) {
        if (1 == (i & 1)) {
            this.f6510a = list;
        } else {
            u30.m10260U(i, 1, kc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hd1) && nz1.m7903b(this.f6510a, ((hd1) obj).f6510a);
    }

    public final int hashCode() {
        List list = this.f6510a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("GetTranscriptResponse(actions=", ")", this.f6510a);
    }
}
