package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fb5 implements mi5 {

    /* JADX INFO: renamed from: a */
    public final boolean f4932a;

    public fb5(Boolean bool) {
        this.f4932a = bool == null ? false : bool.booleanValue();
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: b */
    public final mi5 mo3409b(String str, lb4 lb4Var, ArrayList arrayList) {
        boolean zEquals = "toString".equals(str);
        boolean z = this.f4932a;
        if (zEquals) {
            return new ej5(Boolean.toString(z));
        }
        throw new IllegalArgumentException(Boolean.toString(z) + "." + str + " is not a function.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fb5) && this.f4932a == ((fb5) obj).f4932a;
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: f */
    public final mi5 mo385f() {
        return new fb5(Boolean.valueOf(this.f4932a));
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f4932a).hashCode();
    }

    public final String toString() {
        return String.valueOf(this.f4932a);
    }

    @Override // p000.mi5
    public final String zzc() {
        return Boolean.toString(this.f4932a);
    }

    @Override // p000.mi5
    public final Double zzd() {
        return Double.valueOf(true != this.f4932a ? 0.0d : 1.0d);
    }

    @Override // p000.mi5
    public final Boolean zze() {
        return Boolean.valueOf(this.f4932a);
    }

    @Override // p000.mi5
    public final Iterator zzf() {
        return null;
    }
}
