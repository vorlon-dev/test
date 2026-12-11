package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gc5 implements mi5 {

    /* JADX INFO: renamed from: a */
    public final mi5 f5775a;

    /* JADX INFO: renamed from: b */
    public final String f5776b;

    public gc5(String str) {
        this.f5775a = mi5.f10626n;
        this.f5776b = str;
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: b */
    public final mi5 mo3409b(String str, lb4 lb4Var, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gc5)) {
            return false;
        }
        gc5 gc5Var = (gc5) obj;
        return this.f5776b.equals(gc5Var.f5776b) && this.f5775a.equals(gc5Var.f5775a);
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: f */
    public final mi5 mo385f() {
        return new gc5(this.f5776b, this.f5775a.mo385f());
    }

    public final int hashCode() {
        return this.f5775a.hashCode() + (this.f5776b.hashCode() * 31);
    }

    @Override // p000.mi5
    public final String zzc() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // p000.mi5
    public final Double zzd() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // p000.mi5
    public final Boolean zze() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // p000.mi5
    public final Iterator zzf() {
        return null;
    }

    public gc5(String str, mi5 mi5Var) {
        this.f5775a = mi5Var;
        this.f5776b = str;
    }
}
