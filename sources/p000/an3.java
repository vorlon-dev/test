package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class an3 extends vr1 {

    /* JADX INFO: renamed from: w */
    public static final an3 f442w;

    /* JADX INFO: renamed from: e */
    public final transient l13 f443e;

    /* JADX INFO: renamed from: f */
    public final transient int f444f;

    /* JADX INFO: renamed from: v */
    public transient ur1 f445v;

    static {
        l13 l13Var = new l13();
        l13Var.m7039d(3);
        f442w = new an3(l13Var);
    }

    public an3(l13 l13Var) {
        this.f443e = l13Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = l13Var.f9608c;
            if (i >= i2) {
                this.f444f = oq4.m8575O(j);
                return;
            } else {
                jd1.m6446r(i, i2);
                j += (long) l13Var.f9607b[i];
                i++;
            }
        }
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        throw null;
    }

    @Override // p000.vr1
    /* JADX INFO: renamed from: h */
    public final xr1 mo426h() {
        ur1 ur1Var = this.f445v;
        if (ur1Var != null) {
            return ur1Var;
        }
        ur1 ur1Var2 = new ur1(this, 1);
        this.f445v = ur1Var2;
        return ur1Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f444f;
    }
}
