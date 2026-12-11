package p000;

import com.music.innertube.models.response.AccountMenuResponse$Companion;
import java.util.List;

/* JADX INFO: renamed from: z3 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C3072z3 {
    public static final AccountMenuResponse$Companion Companion = new AccountMenuResponse$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f20262b = {tx3.m10190r(i62.f6985a, new C2686q2(1))};

    /* JADX INFO: renamed from: a */
    public final List f20263a;

    public /* synthetic */ C3072z3(int i, List list) {
        if (1 == (i & 1)) {
            this.f20263a = list;
        } else {
            u30.m10260U(i, 1, C2506m3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3072z3) && nz1.m7903b(this.f20263a, ((C3072z3) obj).f20263a);
    }

    public final int hashCode() {
        return this.f20263a.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("AccountMenuResponse(actions=", ")", this.f20263a);
    }
}
