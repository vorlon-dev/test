package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d66 extends hy5 {

    /* JADX INFO: renamed from: a */
    public final int f3483a;

    /* JADX INFO: renamed from: b */
    public final int f3484b;

    /* JADX INFO: renamed from: c */
    public final ll5 f3485c;

    /* JADX INFO: renamed from: d */
    public final c66 f3486d;

    public d66(int i, int i2, ll5 ll5Var, c66 c66Var) {
        this.f3483a = i;
        this.f3484b = i2;
        this.f3485c = ll5Var;
        this.f3486d = c66Var;
    }

    /* JADX INFO: renamed from: b */
    public static lb4 m2910b() {
        lb4 lb4Var = new lb4(20, false);
        lb4Var.f9770b = null;
        lb4Var.f9771c = null;
        lb4Var.f9772d = null;
        lb4Var.f9773e = ll5.f10054F;
        return lb4Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f3485c != ll5.f10054F;
    }

    /* JADX INFO: renamed from: c */
    public final int m2911c() {
        ll5 ll5Var = ll5.f10054F;
        int i = this.f3484b;
        ll5 ll5Var2 = this.f3485c;
        if (ll5Var2 == ll5Var) {
            return i;
        }
        if (ll5Var2 == ll5.f10051C) {
            return i + 5;
        }
        if (ll5Var2 == ll5.f10052D) {
            return i + 5;
        }
        if (ll5Var2 == ll5.f10053E) {
            return i + 5;
        }
        C0522cg.m1953m("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d66)) {
            return false;
        }
        d66 d66Var = (d66) obj;
        return d66Var.f3483a == this.f3483a && d66Var.m2911c() == m2911c() && d66Var.f3485c == this.f3485c && d66Var.f3486d == this.f3486d;
    }

    public final int hashCode() {
        return Objects.hash(d66.class, Integer.valueOf(this.f3483a), Integer.valueOf(this.f3484b), this.f3485c, this.f3486d);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("HMAC Parameters (variant: ", String.valueOf(this.f3485c), ", hashType: ", String.valueOf(this.f3486d), ", ");
        sbM10666s.append(this.f3484b);
        sbM10666s.append("-byte tags, and ");
        sbM10666s.append(this.f3483a);
        sbM10666s.append("-byte key)");
        return sbM10666s.toString();
    }
}
