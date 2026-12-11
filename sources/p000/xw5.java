package p000;

import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xw5 extends hy5 {

    /* JADX INFO: renamed from: g */
    public static final Set f19250g;

    /* JADX INFO: renamed from: a */
    public final vw5 f19251a;

    /* JADX INFO: renamed from: b */
    public final uw5 f19252b;

    /* JADX INFO: renamed from: c */
    public final ww5 f19253c;

    /* JADX INFO: renamed from: d */
    public final po5 f19254d;

    /* JADX INFO: renamed from: e */
    public final um5 f19255e;

    /* JADX INFO: renamed from: f */
    public final e75 f19256f;

    static {
        try {
            f19250g = (Set) new ep5(24).mo12157zza();
        } catch (Exception e) {
            a34.m143q(e);
        }
    }

    public xw5(vw5 vw5Var, uw5 uw5Var, ww5 ww5Var, um5 um5Var, po5 po5Var, e75 e75Var) {
        this.f19251a = vw5Var;
        this.f19252b = uw5Var;
        this.f19253c = ww5Var;
        this.f19255e = um5Var;
        this.f19254d = po5Var;
        this.f19256f = e75Var;
    }

    /* JADX INFO: renamed from: b */
    public static C0017ab m11426b() {
        C0017ab c0017ab = new C0017ab();
        c0017ab.f179a = null;
        c0017ab.f180b = null;
        c0017ab.f181c = null;
        c0017ab.f182d = null;
        c0017ab.f183e = po5.f13567B;
        c0017ab.f184f = null;
        return c0017ab;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f19254d != po5.f13567B;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xw5)) {
            return false;
        }
        xw5 xw5Var = (xw5) obj;
        return Objects.equals(xw5Var.f19251a, this.f19251a) && Objects.equals(xw5Var.f19252b, this.f19252b) && Objects.equals(xw5Var.f19253c, this.f19253c) && Objects.equals(xw5Var.f19255e, this.f19255e) && Objects.equals(xw5Var.f19254d, this.f19254d) && Objects.equals(xw5Var.f19256f, this.f19256f);
    }

    public final int hashCode() {
        return Objects.hash(xw5.class, this.f19251a, this.f19252b, this.f19253c, this.f19255e, this.f19254d, this.f19256f);
    }

    public final String toString() {
        return String.format("EciesParameters(curveType=%s, hashType=%s, pointFormat=%s, demParameters=%s, variant=%s, salt=%s)", this.f19251a, this.f19252b, this.f19253c, this.f19255e, this.f19254d, this.f19256f);
    }
}
