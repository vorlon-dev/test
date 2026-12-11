package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hj5 implements mi5 {
    @Override // p000.mi5
    /* JADX INFO: renamed from: b */
    public final mi5 mo3409b(String str, lb4 lb4Var, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof hj5;
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: f */
    public final mi5 mo385f() {
        return mi5.f10626n;
    }

    @Override // p000.mi5
    public final String zzc() {
        return "undefined";
    }

    @Override // p000.mi5
    public final Double zzd() {
        return Double.valueOf(Double.NaN);
    }

    @Override // p000.mi5
    public final Boolean zze() {
        return Boolean.FALSE;
    }

    @Override // p000.mi5
    public final Iterator zzf() {
        return null;
    }
}
