package p000;

import androidx.savedstate.serialization.serializers.SparseArraySerializer$SparseArraySurrogate$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@dx3
public final class p44<T> {
    public static final SparseArraySerializer$SparseArraySurrogate$Companion Companion = new SparseArraySerializer$SparseArraySurrogate$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f13133c = {tx3.m10190r(i62.f6985a, new ep3(13)), null};

    /* JADX INFO: renamed from: d */
    public static final yd3 f13134d;

    /* JADX INFO: renamed from: a */
    public final List f13135a;

    /* JADX INFO: renamed from: b */
    public final List f13136b;

    static {
        yd3 yd3Var = new yd3("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", null, 2);
        yd3Var.m11591j("keys", false);
        yd3Var.m11591j("values", false);
        f13134d = yd3Var;
    }

    public /* synthetic */ p44(List list, int i, List list2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, f13134d);
            throw null;
        }
        this.f13135a = list;
        this.f13136b = list2;
    }
}
