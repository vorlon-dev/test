package p000;

import com.music.innertube.models.response.GetQueueResponse$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class wb1 {
    public static final GetQueueResponse$Companion Companion = new GetQueueResponse$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f18192b = {tx3.m10190r(i62.f6985a, new cb1(2))};

    /* JADX INFO: renamed from: a */
    public final List f18193a;

    public /* synthetic */ wb1(int i, List list) {
        if (1 == (i & 1)) {
            this.f18193a = list;
        } else {
            u30.m10260U(i, 1, tb1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wb1) && nz1.m7903b(this.f18193a, ((wb1) obj).f18193a);
    }

    public final int hashCode() {
        return this.f18193a.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("GetQueueResponse(queueDatas=", ")", this.f18193a);
    }
}
