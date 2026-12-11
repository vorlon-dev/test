package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k13 {

    /* JADX INFO: renamed from: a */
    public final Object f8848a;

    /* JADX INFO: renamed from: b */
    public int f8849b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ l13 f8850c;

    public k13(l13 l13Var, int i) {
        this.f8850c = l13Var;
        this.f8848a = l13Var.f9606a[i];
        this.f8849b = i;
    }

    /* JADX INFO: renamed from: a */
    public final int m6652a() {
        int i = this.f8849b;
        Object obj = this.f8848a;
        l13 l13Var = this.f8850c;
        if (i == -1 || i >= l13Var.f9608c || !tx3.m10184l(obj, l13Var.f9606a[i])) {
            this.f8849b = l13Var.m7038c(obj);
        }
        int i2 = this.f8849b;
        if (i2 == -1) {
            return 0;
        }
        return l13Var.f9607b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k13) {
            k13 k13Var = (k13) obj;
            if (m6652a() == k13Var.m6652a() && tx3.m10184l(this.f8848a, k13Var.f8848a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f8848a;
        return m6652a() ^ (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f8848a);
        int iM6652a = m6652a();
        if (iM6652a == 1) {
            return strValueOf;
        }
        return strValueOf + " x " + iM6652a;
    }
}
