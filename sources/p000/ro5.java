package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ro5 extends go5 {

    /* JADX INFO: renamed from: a */
    public final int f14925a;

    /* JADX INFO: renamed from: b */
    public final int f14926b;

    /* JADX INFO: renamed from: c */
    public final int f14927c;

    /* JADX INFO: renamed from: d */
    public final int f14928d;

    /* JADX INFO: renamed from: e */
    public final po5 f14929e;

    /* JADX INFO: renamed from: f */
    public final qo5 f14930f;

    public ro5(int i, int i2, int i3, int i4, po5 po5Var, qo5 qo5Var) {
        this.f14925a = i;
        this.f14926b = i2;
        this.f14927c = i3;
        this.f14928d = i4;
        this.f14929e = po5Var;
        this.f14930f = qo5Var;
    }

    /* JADX INFO: renamed from: b */
    public static C0017ab m9626b() {
        C0017ab c0017ab = new C0017ab();
        c0017ab.f179a = null;
        c0017ab.f180b = null;
        c0017ab.f181c = null;
        c0017ab.f182d = null;
        c0017ab.f183e = null;
        c0017ab.f184f = po5.f13572e;
        return c0017ab;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f14929e != po5.f13572e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ro5)) {
            return false;
        }
        ro5 ro5Var = (ro5) obj;
        return ro5Var.f14925a == this.f14925a && ro5Var.f14926b == this.f14926b && ro5Var.f14927c == this.f14927c && ro5Var.f14928d == this.f14928d && ro5Var.f14929e == this.f14929e && ro5Var.f14930f == this.f14930f;
    }

    public final int hashCode() {
        return Objects.hash(ro5.class, Integer.valueOf(this.f14925a), Integer.valueOf(this.f14926b), Integer.valueOf(this.f14927c), Integer.valueOf(this.f14928d), this.f14929e, this.f14930f);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("AesCtrHmacAead Parameters (variant: ", String.valueOf(this.f14929e), ", hashType: ", String.valueOf(this.f14930f), ", ");
        sbM10666s.append(this.f14927c);
        sbM10666s.append("-byte IV, and ");
        sbM10666s.append(this.f14928d);
        sbM10666s.append("-byte tags, and ");
        sbM10666s.append(this.f14925a);
        sbM10666s.append("-byte AES key, and ");
        sbM10666s.append(this.f14926b);
        sbM10666s.append("-byte HMAC key)");
        return sbM10666s.toString();
    }
}
