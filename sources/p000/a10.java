package p000;

import io.ktor.util.date.GMTDateParser;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a10 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20a;

    /* JADX INFO: renamed from: b */
    public int f21b;

    /* JADX INFO: renamed from: c */
    public int f22c;

    /* JADX INFO: renamed from: d */
    public int f23d;

    /* JADX INFO: renamed from: e */
    public Object f24e;

    public a10(y85 y85Var, byte b) {
        this.f20a = 3;
        this.f23d = 0;
        byte[] bArr = oh5.f11836a;
        if (y85Var == null) {
            C0522cg.m1954n("input");
            throw null;
        }
        this.f24e = y85Var;
        y85Var.f19481c = this;
    }

    /* JADX INFO: renamed from: V */
    public static final void m11V(int i) throws pa5 {
        if ((i & 3) == 0) {
            return;
        }
        nl5.m7799g("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: W */
    public static final void m12W(int i) throws pa5 {
        if ((i & 7) == 0) {
            return;
        }
        nl5.m7799g("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: A */
    public void m13A(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof sa5;
        int i = this.f21b;
        if (z) {
            sa5 sa5Var = (sa5) ma5Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    sa5Var.m9786d(y85Var.mo10856D());
                } while (y85Var.mo10874e() < iMo10874e);
                m35U(iMo10874e);
                return;
            }
            do {
                sa5Var.m9786d(y85Var.mo10856D());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e2 = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ma5Var.add(Long.valueOf(y85Var.mo10856D()));
                } while (y85Var.mo10874e() < iMo10874e2);
                m35U(iMo10874e2);
                return;
            }
            do {
                ma5Var.add(Long.valueOf(y85Var.mo10856D()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: A0 */
    public void m14A0(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 2) {
            int iMo10863R = y85Var.mo10863R();
            m11V(iMo10863R);
            int iMo10874e = y85Var.mo10874e() + iMo10863R;
            do {
                ma5Var.add(Float.valueOf(y85Var.mo10887y()));
            } while (y85Var.mo10874e() < iMo10874e);
            return;
        }
        if (i != 5) {
            a34.m130c();
            return;
        }
        do {
            ma5Var.add(Float.valueOf(y85Var.mo10887y()));
            if (y85Var.mo10873d()) {
                return;
            } else {
                iMo10883m = y85Var.mo10883m();
            }
        } while (iMo10883m == this.f21b);
        this.f23d = iMo10883m;
    }

    /* JADX INFO: renamed from: B */
    public void m15B(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof ca5;
        int i = this.f21b;
        if (z) {
            ca5 ca5Var = (ca5) ma5Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ca5Var.zzh(y85Var.mo1468E());
                } while (y85Var.mo10874e() < iMo10874e);
                m35U(iMo10874e);
                return;
            }
            do {
                ca5Var.zzh(y85Var.mo1468E());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e2 = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ma5Var.add(Integer.valueOf(y85Var.mo1468E()));
                } while (y85Var.mo10874e() < iMo10874e2);
                m35U(iMo10874e2);
                return;
            }
            do {
                ma5Var.add(Integer.valueOf(y85Var.mo1468E()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: B0 */
    public void m16B0(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof sa5;
        int i = this.f21b;
        if (z) {
            sa5 sa5Var = (sa5) ma5Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    sa5Var.m9786d(y85Var.mo10855B());
                } while (y85Var.mo10874e() < iMo10874e);
                m35U(iMo10874e);
                return;
            }
            do {
                sa5Var.m9786d(y85Var.mo10855B());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e2 = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ma5Var.add(Long.valueOf(y85Var.mo10855B()));
                } while (y85Var.mo10874e() < iMo10874e2);
                m35U(iMo10874e2);
                return;
            }
            do {
                ma5Var.add(Long.valueOf(y85Var.mo10855B()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: C */
    public void m17C(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof sa5;
        int i = this.f21b;
        if (z) {
            sa5 sa5Var = (sa5) ma5Var;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10863R = y85Var.mo10863R();
                m12W(iMo10863R);
                int iMo10874e = y85Var.mo10874e() + iMo10863R;
                do {
                    sa5Var.m9786d(y85Var.mo10857G());
                } while (y85Var.mo10874e() < iMo10874e);
                return;
            }
            do {
                sa5Var.m9786d(y85Var.mo10857G());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10863R2 = y85Var.mo10863R();
                m12W(iMo10863R2);
                int iMo10874e2 = y85Var.mo10874e() + iMo10863R2;
                do {
                    ma5Var.add(Long.valueOf(y85Var.mo10857G()));
                } while (y85Var.mo10874e() < iMo10874e2);
                return;
            }
            do {
                ma5Var.add(Long.valueOf(y85Var.mo10857G()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: D */
    public void m18D(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof ca5;
        int i = this.f21b;
        if (z) {
            ca5 ca5Var = (ca5) ma5Var;
            int i2 = i & 7;
            if (i2 == 2) {
                int iMo10863R = y85Var.mo10863R();
                m11V(iMo10863R);
                int iMo10874e = y85Var.mo10874e() + iMo10863R;
                do {
                    ca5Var.zzh(y85Var.mo1470H());
                } while (y85Var.mo10874e() < iMo10874e);
                return;
            }
            if (i2 != 5) {
                a34.m130c();
                return;
            }
            do {
                ca5Var.zzh(y85Var.mo1470H());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iMo10863R2 = y85Var.mo10863R();
                m11V(iMo10863R2);
                int iMo10874e2 = y85Var.mo10874e() + iMo10863R2;
                do {
                    ma5Var.add(Integer.valueOf(y85Var.mo1470H()));
                } while (y85Var.mo10874e() < iMo10874e2);
                return;
            }
            if (i3 != 5) {
                a34.m130c();
                return;
            }
            do {
                ma5Var.add(Integer.valueOf(y85Var.mo1470H()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: E */
    public void m19E(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ma5Var.add(Boolean.valueOf(y85Var.mo10858J()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            this.f23d = iMo10883m;
            return;
        }
        if (i != 2) {
            a34.m130c();
            return;
        }
        int iMo10874e = y85Var.mo10874e() + y85Var.mo10863R();
        do {
            ma5Var.add(Boolean.valueOf(y85Var.mo10858J()));
        } while (y85Var.mo10874e() < iMo10874e);
        m35U(iMo10874e);
    }

    /* JADX INFO: renamed from: F */
    public void m20F(ma5 ma5Var, boolean z) throws na5 {
        String strMo10859L;
        int iMo10883m;
        y85 y85Var = (y85) this.f24e;
        if ((this.f21b & 7) != 2) {
            a34.m130c();
            return;
        }
        do {
            if (z) {
                m31Q(2);
                strMo10859L = y85Var.mo10860M();
            } else {
                m31Q(2);
                strMo10859L = y85Var.mo10859L();
            }
            ma5Var.add(strMo10859L);
            if (y85Var.mo10873d()) {
                return;
            } else {
                iMo10883m = y85Var.mo10883m();
            }
        } while (iMo10883m == this.f21b);
        this.f23d = iMo10883m;
    }

    /* JADX INFO: renamed from: G */
    public void m21G(ma5 ma5Var, yb5 yb5Var, o95 o95Var) throws pa5 {
        int iMo10883m;
        int i = this.f21b;
        if ((i & 7) != 2) {
            a34.m130c();
            return;
        }
        do {
            aa5 aa5VarZza = yb5Var.zza();
            m32R(aa5VarZza, yb5Var, o95Var);
            yb5Var.mo7166h(aa5VarZza);
            ma5Var.add(aa5VarZza);
            y85 y85Var = (y85) this.f24e;
            if (y85Var.mo10873d() || this.f23d != 0) {
                return;
            } else {
                iMo10883m = y85Var.mo10883m();
            }
        } while (iMo10883m == i);
        this.f23d = iMo10883m;
    }

    /* JADX INFO: renamed from: H */
    public void m22H(ma5 ma5Var, yb5 yb5Var, o95 o95Var) throws na5 {
        int iMo10883m;
        int i = this.f21b;
        if ((i & 7) != 3) {
            a34.m130c();
            return;
        }
        do {
            aa5 aa5VarZza = yb5Var.zza();
            m33S(aa5VarZza, yb5Var, o95Var);
            yb5Var.mo7166h(aa5VarZza);
            ma5Var.add(aa5VarZza);
            y85 y85Var = (y85) this.f24e;
            if (y85Var.mo10873d() || this.f23d != 0) {
                return;
            } else {
                iMo10883m = y85Var.mo10883m();
            }
        } while (iMo10883m == i);
        this.f23d = iMo10883m;
    }

    /* JADX INFO: renamed from: I */
    public void m23I(ma5 ma5Var) throws na5 {
        int iMo10883m;
        if ((this.f21b & 7) != 2) {
            a34.m130c();
            return;
        }
        do {
            ma5Var.add(m86x0());
            y85 y85Var = (y85) this.f24e;
            if (y85Var.mo10873d()) {
                return;
            } else {
                iMo10883m = y85Var.mo10883m();
            }
        } while (iMo10883m == this.f21b);
        this.f23d = iMo10883m;
    }

    /* JADX INFO: renamed from: J */
    public void m24J(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof ca5;
        int i = this.f21b;
        if (z) {
            ca5 ca5Var = (ca5) ma5Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ca5Var.zzh(y85Var.mo10863R());
                } while (y85Var.mo10874e() < iMo10874e);
                m35U(iMo10874e);
                return;
            }
            do {
                ca5Var.zzh(y85Var.mo10863R());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e2 = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ma5Var.add(Integer.valueOf(y85Var.mo10863R()));
                } while (y85Var.mo10874e() < iMo10874e2);
                m35U(iMo10874e2);
                return;
            }
            do {
                ma5Var.add(Integer.valueOf(y85Var.mo10863R()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: K */
    public void m25K(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof ca5;
        int i = this.f21b;
        if (z) {
            ca5 ca5Var = (ca5) ma5Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ca5Var.zzh(y85Var.mo10864T());
                } while (y85Var.mo10874e() < iMo10874e);
                m35U(iMo10874e);
                return;
            }
            do {
                ca5Var.zzh(y85Var.mo10864T());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e2 = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ma5Var.add(Integer.valueOf(y85Var.mo10864T()));
                } while (y85Var.mo10874e() < iMo10874e2);
                m35U(iMo10874e2);
                return;
            }
            do {
                ma5Var.add(Integer.valueOf(y85Var.mo10864T()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: L */
    public void m26L(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof ca5;
        int i = this.f21b;
        if (z) {
            ca5 ca5Var = (ca5) ma5Var;
            int i2 = i & 7;
            if (i2 == 2) {
                int iMo10863R = y85Var.mo10863R();
                m11V(iMo10863R);
                int iMo10874e = y85Var.mo10874e() + iMo10863R;
                do {
                    ca5Var.zzh(y85Var.mo10865V());
                } while (y85Var.mo10874e() < iMo10874e);
                return;
            }
            if (i2 != 5) {
                a34.m130c();
                return;
            }
            do {
                ca5Var.zzh(y85Var.mo10865V());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iMo10863R2 = y85Var.mo10863R();
                m11V(iMo10863R2);
                int iMo10874e2 = y85Var.mo10874e() + iMo10863R2;
                do {
                    ma5Var.add(Integer.valueOf(y85Var.mo10865V()));
                } while (y85Var.mo10874e() < iMo10874e2);
                return;
            }
            if (i3 != 5) {
                a34.m130c();
                return;
            }
            do {
                ma5Var.add(Integer.valueOf(y85Var.mo10865V()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: M */
    public void m27M(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof sa5;
        int i = this.f21b;
        if (z) {
            sa5 sa5Var = (sa5) ma5Var;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10863R = y85Var.mo10863R();
                m12W(iMo10863R);
                int iMo10874e = y85Var.mo10874e() + iMo10863R;
                do {
                    sa5Var.m9786d(y85Var.mo10866X());
                } while (y85Var.mo10874e() < iMo10874e);
                return;
            }
            do {
                sa5Var.m9786d(y85Var.mo10866X());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10863R2 = y85Var.mo10863R();
                m12W(iMo10863R2);
                int iMo10874e2 = y85Var.mo10874e() + iMo10863R2;
                do {
                    ma5Var.add(Long.valueOf(y85Var.mo10866X()));
                } while (y85Var.mo10874e() < iMo10874e2);
                return;
            }
            do {
                ma5Var.add(Long.valueOf(y85Var.mo10866X()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: N */
    public void m28N(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof ca5;
        int i = this.f21b;
        if (z) {
            ca5 ca5Var = (ca5) ma5Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ca5Var.zzh(y85Var.mo10867Z());
                } while (y85Var.mo10874e() < iMo10874e);
                m35U(iMo10874e);
                return;
            }
            do {
                ca5Var.zzh(y85Var.mo10867Z());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e2 = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ma5Var.add(Integer.valueOf(y85Var.mo10867Z()));
                } while (y85Var.mo10874e() < iMo10874e2);
                m35U(iMo10874e2);
                return;
            }
            do {
                ma5Var.add(Integer.valueOf(y85Var.mo10867Z()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: O */
    public void m29O(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        int iMo10883m2;
        y85 y85Var = (y85) this.f24e;
        boolean z = ma5Var instanceof sa5;
        int i = this.f21b;
        if (z) {
            sa5 sa5Var = (sa5) ma5Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    sa5Var.m9786d(y85Var.mo10869a0());
                } while (y85Var.mo10874e() < iMo10874e);
                m35U(iMo10874e);
                return;
            }
            do {
                sa5Var.m9786d(y85Var.mo10869a0());
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m2 = y85Var.mo10883m();
                }
            } while (iMo10883m2 == this.f21b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    a34.m130c();
                    return;
                }
                int iMo10874e2 = y85Var.mo10874e() + y85Var.mo10863R();
                do {
                    ma5Var.add(Long.valueOf(y85Var.mo10869a0()));
                } while (y85Var.mo10874e() < iMo10874e2);
                m35U(iMo10874e2);
                return;
            }
            do {
                ma5Var.add(Long.valueOf(y85Var.mo10869a0()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            iMo10883m2 = iMo10883m;
        }
        this.f23d = iMo10883m2;
    }

    /* JADX INFO: renamed from: P */
    public void m30P(ya5 ya5Var, jf4 jf4Var, o95 o95Var) {
        int i;
        int i2;
        m31Q(2);
        y85 y85Var = (y85) this.f24e;
        int iMo10868a = y85Var.mo10868a(y85Var.mo10863R());
        Object obj = jf4Var.f8405d;
        Object objM34T = "";
        Object objM34T2 = obj;
        while (true) {
            try {
                int iM42b0 = m42b0();
                if (iM42b0 == Integer.MAX_VALUE || y85Var.mo10873d()) {
                    break;
                }
                boolean zMo10885u = false;
                if (iM42b0 == 1) {
                    objM34T = m34T((sc5) jf4Var.f8403b, null, null);
                } else if (iM42b0 != 2) {
                    try {
                        if (!((y85Var.mo10873d() || (i2 = this.f21b) == this.f22c) ? false : y85Var.mo10885u(i2))) {
                            throw new pa5("Unable to parse map entry.");
                        }
                    } catch (na5 e) {
                        if (!y85Var.mo10873d() && (i = this.f21b) != this.f22c) {
                            zMo10885u = y85Var.mo10885u(i);
                        }
                        if (!zMo10885u) {
                            throw new pa5("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objM34T2 = m34T((sc5) jf4Var.f8404c, obj.getClass(), o95Var);
                }
            } catch (Throwable th) {
                y85Var.mo10870b(iMo10868a);
                throw th;
            }
        }
        ya5Var.put(objM34T, objM34T2);
        y85Var.mo10870b(iMo10868a);
    }

    /* JADX INFO: renamed from: Q */
    public void m31Q(int i) {
        if ((this.f21b & 7) == i) {
            return;
        }
        a34.m130c();
    }

    /* JADX INFO: renamed from: R */
    public void m32R(Object obj, yb5 yb5Var, o95 o95Var) throws pa5 {
        y85 y85Var = (y85) this.f24e;
        int iMo10863R = y85Var.mo10863R();
        if (y85Var.f19479a + y85Var.f19480b >= 100) {
            nl5.m7799g("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return;
        }
        int iMo10868a = y85Var.mo10868a(iMo10863R);
        y85Var.f19479a++;
        yb5Var.mo7162d(obj, this, o95Var);
        y85Var.mo10884r(0);
        y85Var.f19479a--;
        y85Var.mo10870b(iMo10868a);
    }

    /* JADX INFO: renamed from: S */
    public void m33S(Object obj, yb5 yb5Var, o95 o95Var) {
        int i = this.f22c;
        this.f22c = ((this.f21b >>> 3) << 3) | 4;
        try {
            yb5Var.mo7162d(obj, this, o95Var);
            if (this.f21b != this.f22c) {
                throw new pa5("Failed to parse the message.");
            }
            this.f22c = i;
        } catch (Throwable th) {
            this.f22c = i;
            throw th;
        }
    }

    /* JADX INFO: renamed from: T */
    public Object m34T(sc5 sc5Var, Class cls, o95 o95Var) throws pa5 {
        y85 y85Var = (y85) this.f24e;
        sc5 sc5Var2 = sc5.f15359c;
        switch (sc5Var.ordinal()) {
            case 0:
                m31Q(1);
                return Double.valueOf(y85Var.mo10886v());
            case 1:
                m31Q(5);
                return Float.valueOf(y85Var.mo10887y());
            case 2:
                m31Q(0);
                return Long.valueOf(y85Var.mo10856D());
            case 3:
                m31Q(0);
                return Long.valueOf(y85Var.mo10855B());
            case 4:
                m31Q(0);
                return Integer.valueOf(y85Var.mo1468E());
            case 5:
                m31Q(1);
                return Long.valueOf(y85Var.mo10857G());
            case 6:
                m31Q(5);
                return Integer.valueOf(y85Var.mo1470H());
            case 7:
                m31Q(0);
                return Boolean.valueOf(y85Var.mo10858J());
            case 8:
                m31Q(2);
                return y85Var.mo10860M();
            case 9:
            default:
                C0522cg.m1952l("unsupported field type.");
                return null;
            case 10:
                m31Q(2);
                yb5 yb5VarM10008a = tb5.f16027c.m10008a(cls);
                aa5 aa5VarZza = yb5VarM10008a.zza();
                m32R(aa5VarZza, yb5VarM10008a, o95Var);
                yb5VarM10008a.mo7166h(aa5VarZza);
                return aa5VarZza;
            case 11:
                return m86x0();
            case 12:
                m31Q(0);
                return Integer.valueOf(y85Var.mo10863R());
            case 13:
                m31Q(0);
                return Integer.valueOf(y85Var.mo10864T());
            case 14:
                m31Q(5);
                return Integer.valueOf(y85Var.mo10865V());
            case 15:
                m31Q(1);
                return Long.valueOf(y85Var.mo10866X());
            case 16:
                m31Q(0);
                return Integer.valueOf(y85Var.mo10867Z());
            case 17:
                m31Q(0);
                return Long.valueOf(y85Var.mo10869a0());
        }
    }

    /* JADX INFO: renamed from: U */
    public void m35U(int i) throws pa5 {
        if (((y85) this.f24e).mo10874e() == i) {
            return;
        }
        nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: X */
    public void m36X(int i) throws th5 {
        if (((y85) this.f24e).mo1491s() != i) {
            throw th5.m10046g();
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m37Y(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((ei5) ph5Var).add(Boolean.valueOf(y85Var.mo1480d0()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1491s = y85Var.mo1491s() + y85Var.mo1470H();
        do {
            ((ei5) ph5Var).add(Boolean.valueOf(y85Var.mo1480d0()));
        } while (y85Var.mo1491s() < iMo1491s);
        m36X(iMo1491s);
    }

    /* JADX INFO: renamed from: Z */
    public void m38Z(ph5 ph5Var, gi5 gi5Var, hh5 hh5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b;
        if ((i & 7) != 3) {
            throw th5.m10040a();
        }
        do {
            mh5 mh5VarZza = gi5Var.zza();
            m52g0(mh5VarZza, gi5Var, hh5Var);
            gi5Var.mo1976c(mh5VarZza);
            ((ei5) ph5Var).add(mh5VarZza);
            if (y85Var.mo1479b0() || this.f23d != 0) {
                return;
            } else {
                iMo1469F = y85Var.mo1469F();
            }
        } while (iMo1469F == i);
        this.f23d = iMo1469F;
    }

    /* JADX INFO: renamed from: a */
    public int m39a(int i, int i2) {
        kx1 kx1Var;
        int i3;
        if (i == 0) {
            return i2;
        }
        if (i2 == 0) {
            return i;
        }
        int i4 = i;
        while (true) {
            kx1Var = ((kx1[]) this.f24e)[i4 >> 1];
            i3 = i4 & 1;
            int i5 = i3 == 0 ? kx1Var.f9517b : kx1Var.f9518c;
            if (i5 == 0) {
                break;
            }
            i4 = i5;
        }
        if (i3 == 0) {
            kx1Var.f9517b = i2;
            return i;
        }
        kx1Var.f9518c = i2;
        return i;
    }

    /* JADX INFO: renamed from: a0 */
    public void m40a0(ph5 ph5Var, boolean z) throws vh5 {
        String strMo1477W;
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        if ((this.f21b & 7) != 2) {
            throw th5.m10040a();
        }
        do {
            if (z) {
                m44c0(2);
                strMo1477W = y85Var.mo1478Y();
            } else {
                m44c0(2);
                strMo1477W = y85Var.mo1477W();
            }
            ((ei5) ph5Var).add(strMo1477W);
            if (y85Var.mo1479b0()) {
                return;
            } else {
                iMo1469F = y85Var.mo1469F();
            }
        } while (iMo1469F == this.f21b);
        this.f23d = iMo1469F;
    }

    /* JADX INFO: renamed from: b */
    public int m41b() {
        int i = this.f23d;
        if (i != 0) {
            this.f21b = i;
            this.f23d = 0;
        } else {
            this.f21b = ((AbstractC2439kx) this.f24e).mo6967u();
        }
        int i2 = this.f21b;
        if (i2 == 0 || i2 == this.f22c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    /* JADX INFO: renamed from: b0 */
    public int m42b0() {
        int iMo10883m = this.f23d;
        if (iMo10883m != 0) {
            this.f21b = iMo10883m;
            this.f23d = 0;
        } else {
            iMo10883m = ((y85) this.f24e).mo10883m();
            this.f21b = iMo10883m;
        }
        if (iMo10883m == 0 || iMo10883m == this.f22c) {
            return Integer.MAX_VALUE;
        }
        return iMo10883m >>> 3;
    }

    /* JADX INFO: renamed from: c */
    public void m43c(Object obj, wt3 wt3Var, dv0 dv0Var) {
        int i = this.f22c;
        this.f22c = ((this.f21b >>> 3) << 3) | 4;
        try {
            wt3Var.mo9543b(obj, this, dv0Var);
            if (this.f21b != this.f22c) {
                throw new yz1("Failed to parse the message.");
            }
            this.f22c = i;
        } catch (Throwable th) {
            this.f22c = i;
            throw th;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m44c0(int i) {
        if ((this.f21b & 7) != i) {
            throw th5.m10040a();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m45d(Object obj, wt3 wt3Var, dv0 dv0Var) throws yz1 {
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int iMo6968v = abstractC2439kx.mo6968v();
        if (abstractC2439kx.f9513b >= 100) {
            throw new yz1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo6951e = abstractC2439kx.mo6951e(iMo6968v);
        abstractC2439kx.f9513b++;
        wt3Var.mo9543b(obj, this, dv0Var);
        abstractC2439kx.mo6947a(0);
        abstractC2439kx.f9513b--;
        abstractC2439kx.mo6950d(iMo6951e);
    }

    /* JADX INFO: renamed from: d0 */
    public void m46d0(ph5 ph5Var) throws vh5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        if ((this.f21b & 7) != 2) {
            throw th5.m10040a();
        }
        do {
            ((ei5) ph5Var).add(m82v0());
            if (y85Var.mo1479b0()) {
                return;
            } else {
                iMo1469F = y85Var.mo1469F();
            }
        } while (iMo1469F == this.f21b);
        this.f23d = iMo1469F;
    }

    /* JADX INFO: renamed from: e */
    public void m47e(int i, int i2) {
        while (i != 0) {
            kx1 kx1Var = ((kx1[]) this.f24e)[i >> 1];
            if ((i & 1) == 0) {
                i = kx1Var.f9517b;
                kx1Var.f9517b = i2;
            } else {
                i = kx1Var.f9518c;
                kx1Var.f9518c = i2;
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m48e0(ph5 ph5Var, gi5 gi5Var, hh5 hh5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b;
        if ((i & 7) != 2) {
            throw th5.m10040a();
        }
        do {
            mh5 mh5VarZza = gi5Var.zza();
            m56i0(mh5VarZza, gi5Var, hh5Var);
            gi5Var.mo1976c(mh5VarZza);
            ((ei5) ph5Var).add(mh5VarZza);
            if (y85Var.mo1479b0() || this.f23d != 0) {
                return;
            } else {
                iMo1469F = y85Var.mo1469F();
            }
        } while (iMo1469F == i);
        this.f23d = iMo1469F;
    }

    /* JADX INFO: renamed from: f */
    public void m49f(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((oh3) ky1Var).add(Boolean.valueOf(abstractC2439kx.mo6952f()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6948b = abstractC2439kx.mo6948b() + abstractC2439kx.mo6968v();
        do {
            ((oh3) ky1Var).add(Boolean.valueOf(abstractC2439kx.mo6952f()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
        m85x(iMo6948b);
    }

    /* JADX INFO: renamed from: f0 */
    public int m50f0() {
        int i = this.f23d;
        if (i != 0) {
            this.f21b = i;
            this.f23d = 0;
        } else {
            this.f21b = ((y85) this.f24e).mo1469F();
        }
        int i2 = this.f21b;
        if (i2 == 0 || i2 == this.f22c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    /* JADX INFO: renamed from: g */
    public C1454fu m51g() throws xz1 {
        m87y(2);
        return ((AbstractC2439kx) this.f24e).mo6953g();
    }

    /* JADX INFO: renamed from: g0 */
    public void m52g0(Object obj, gi5 gi5Var, hh5 hh5Var) throws th5 {
        y85 y85Var = (y85) this.f24e;
        int i = y85Var.f19479a;
        int i2 = y85Var.f19480b;
        if (i + i2 >= 100) {
            throw new th5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i3 = this.f22c;
        this.f22c = ((this.f21b >>> 3) << 3) | 4;
        y85Var.f19480b = i2 + 1;
        try {
            gi5Var.mo1982i(obj, this, hh5Var);
            if (this.f21b != this.f22c) {
                throw th5.m10045f();
            }
            y85Var.f19480b--;
            this.f22c = i3;
        } catch (Throwable th) {
            y85Var.f19480b--;
            this.f22c = i3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m53h(ky1 ky1Var) throws xz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        if ((this.f21b & 7) != 2) {
            throw yz1.m11816b();
        }
        do {
            ((oh3) ky1Var).add(m51g());
            if (abstractC2439kx.mo6949c()) {
                return;
            } else {
                iMo6967u = abstractC2439kx.mo6967u();
            }
        } while (iMo6967u == this.f21b);
        this.f23d = iMo6967u;
    }

    /* JADX INFO: renamed from: h0 */
    public void m54h0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 1) {
            do {
                ((ei5) ph5Var).add(Double.valueOf(y85Var.mo1487l()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1470H = y85Var.mo1470H();
        if ((iMo1470H & 7) != 0) {
            throw th5.m10045f();
        }
        int iMo1491s = y85Var.mo1491s() + iMo1470H;
        do {
            ((ei5) ph5Var).add(Double.valueOf(y85Var.mo1487l()));
        } while (y85Var.mo1491s() < iMo1491s);
    }

    /* JADX INFO: renamed from: i */
    public void m55i(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 1) {
            do {
                ((oh3) ky1Var).add(Double.valueOf(abstractC2439kx.mo6954h()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6968v = abstractC2439kx.mo6968v();
        if ((iMo6968v & 7) != 0) {
            throw new yz1("Failed to parse the message.");
        }
        int iMo6948b = abstractC2439kx.mo6948b() + iMo6968v;
        do {
            ((oh3) ky1Var).add(Double.valueOf(abstractC2439kx.mo6954h()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
    }

    /* JADX INFO: renamed from: i0 */
    public void m56i0(Object obj, gi5 gi5Var, hh5 hh5Var) throws th5 {
        y85 y85Var = (y85) this.f24e;
        int iMo1470H = y85Var.mo1470H();
        if (y85Var.f19479a + y85Var.f19480b >= 100) {
            throw new th5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo1490q = y85Var.mo1490q(iMo1470H);
        y85Var.f19479a++;
        gi5Var.mo1982i(obj, this, hh5Var);
        y85Var.mo1492t(0);
        y85Var.f19479a--;
        y85Var.mo1494x(iMo1490q);
    }

    /* JADX INFO: renamed from: j */
    public void m57j(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6955i()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6948b = abstractC2439kx.mo6948b() + abstractC2439kx.mo6968v();
        do {
            ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6955i()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
        m85x(iMo6948b);
    }

    /* JADX INFO: renamed from: j0 */
    public void m58j0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1493w()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1491s = y85Var.mo1491s() + y85Var.mo1470H();
        do {
            ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1493w()));
        } while (y85Var.mo1491s() < iMo1491s);
        m36X(iMo1491s);
    }

    /* JADX INFO: renamed from: k */
    public Object m59k(uw4 uw4Var, Class cls, dv0 dv0Var) throws yz1 {
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        switch (uw4Var.ordinal()) {
            case 0:
                m87y(1);
                return Double.valueOf(abstractC2439kx.mo6954h());
            case 1:
                m87y(5);
                return Float.valueOf(abstractC2439kx.mo6958l());
            case 2:
                m87y(0);
                return Long.valueOf(abstractC2439kx.mo6960n());
            case 3:
                m87y(0);
                return Long.valueOf(abstractC2439kx.mo6969w());
            case 4:
                m87y(0);
                return Integer.valueOf(abstractC2439kx.mo6959m());
            case 5:
                m87y(1);
                return Long.valueOf(abstractC2439kx.mo6957k());
            case 6:
                m87y(5);
                return Integer.valueOf(abstractC2439kx.mo6956j());
            case 7:
                m87y(0);
                return Boolean.valueOf(abstractC2439kx.mo6952f());
            case 8:
                m87y(2);
                return abstractC2439kx.mo6966t();
            case 9:
            default:
                C0522cg.m1952l("unsupported field type.");
                return null;
            case 10:
                m87y(2);
                wt3 wt3VarM7734a = nh3.f11159c.m7734a(cls);
                kb1 kb1VarNewInstance = wt3VarM7734a.newInstance();
                m45d(kb1VarNewInstance, wt3VarM7734a, dv0Var);
                wt3VarM7734a.makeImmutable(kb1VarNewInstance);
                return kb1VarNewInstance;
            case 11:
                return m51g();
            case 12:
                m87y(0);
                return Integer.valueOf(abstractC2439kx.mo6968v());
            case 13:
                m87y(0);
                return Integer.valueOf(abstractC2439kx.mo6955i());
            case 14:
                m87y(5);
                return Integer.valueOf(abstractC2439kx.mo6961o());
            case 15:
                m87y(1);
                return Long.valueOf(abstractC2439kx.mo6962p());
            case 16:
                m87y(0);
                return Integer.valueOf(abstractC2439kx.mo6963q());
            case 17:
                m87y(0);
                return Long.valueOf(abstractC2439kx.mo6964r());
        }
    }

    /* JADX INFO: renamed from: k0 */
    public void m60k0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 2) {
            int iMo1470H = y85Var.mo1470H();
            if ((iMo1470H & 3) != 0) {
                throw th5.m10045f();
            }
            int iMo1491s = y85Var.mo1491s() + iMo1470H;
            do {
                ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1495z()));
            } while (y85Var.mo1491s() < iMo1491s);
            return;
        }
        if (i != 5) {
            throw th5.m10040a();
        }
        do {
            ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1495z()));
            if (y85Var.mo1479b0()) {
                return;
            } else {
                iMo1469F = y85Var.mo1469F();
            }
        } while (iMo1469F == this.f21b);
        this.f23d = iMo1469F;
    }

    /* JADX INFO: renamed from: l */
    public void m61l(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 2) {
            int iMo6968v = abstractC2439kx.mo6968v();
            if ((iMo6968v & 3) != 0) {
                throw new yz1("Failed to parse the message.");
            }
            int iMo6948b = abstractC2439kx.mo6948b() + iMo6968v;
            do {
                ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6956j()));
            } while (abstractC2439kx.mo6948b() < iMo6948b);
            return;
        }
        if (i != 5) {
            throw yz1.m11816b();
        }
        do {
            ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6956j()));
            if (abstractC2439kx.mo6949c()) {
                return;
            } else {
                iMo6967u = abstractC2439kx.mo6967u();
            }
        } while (iMo6967u == this.f21b);
        this.f23d = iMo6967u;
    }

    /* JADX INFO: renamed from: l0 */
    public void m62l0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 1) {
            do {
                ((ei5) ph5Var).add(Long.valueOf(y85Var.mo1471I()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1470H = y85Var.mo1470H();
        if ((iMo1470H & 7) != 0) {
            throw th5.m10045f();
        }
        int iMo1491s = y85Var.mo1491s() + iMo1470H;
        do {
            ((ei5) ph5Var).add(Long.valueOf(y85Var.mo1471I()));
        } while (y85Var.mo1491s() < iMo1491s);
    }

    /* JADX INFO: renamed from: m */
    public void m63m(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 1) {
            do {
                ((oh3) ky1Var).add(Long.valueOf(abstractC2439kx.mo6957k()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6968v = abstractC2439kx.mo6968v();
        if ((iMo6968v & 7) != 0) {
            throw new yz1("Failed to parse the message.");
        }
        int iMo6948b = abstractC2439kx.mo6948b() + iMo6968v;
        do {
            ((oh3) ky1Var).add(Long.valueOf(abstractC2439kx.mo6957k()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
    }

    /* JADX INFO: renamed from: m0 */
    public void m64m0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 2) {
            int iMo1470H = y85Var.mo1470H();
            if ((iMo1470H & 3) != 0) {
                throw th5.m10045f();
            }
            int iMo1491s = y85Var.mo1491s() + iMo1470H;
            do {
                ((ei5) ph5Var).add(Float.valueOf(y85Var.mo1489p()));
            } while (y85Var.mo1491s() < iMo1491s);
            return;
        }
        if (i != 5) {
            throw th5.m10040a();
        }
        do {
            ((ei5) ph5Var).add(Float.valueOf(y85Var.mo1489p()));
            if (y85Var.mo1479b0()) {
                return;
            } else {
                iMo1469F = y85Var.mo1469F();
            }
        } while (iMo1469F == this.f21b);
        this.f23d = iMo1469F;
    }

    /* JADX INFO: renamed from: n */
    public void m65n(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 2) {
            int iMo6968v = abstractC2439kx.mo6968v();
            if ((iMo6968v & 3) != 0) {
                throw new yz1("Failed to parse the message.");
            }
            int iMo6948b = abstractC2439kx.mo6948b() + iMo6968v;
            do {
                ((oh3) ky1Var).add(Float.valueOf(abstractC2439kx.mo6958l()));
            } while (abstractC2439kx.mo6948b() < iMo6948b);
            return;
        }
        if (i != 5) {
            throw yz1.m11816b();
        }
        do {
            ((oh3) ky1Var).add(Float.valueOf(abstractC2439kx.mo6958l()));
            if (abstractC2439kx.mo6949c()) {
                return;
            } else {
                iMo6967u = abstractC2439kx.mo6967u();
            }
        } while (iMo6967u == this.f21b);
        this.f23d = iMo6967u;
    }

    /* JADX INFO: renamed from: n0 */
    public void m66n0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1466A()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1491s = y85Var.mo1491s() + y85Var.mo1470H();
        do {
            ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1466A()));
        } while (y85Var.mo1491s() < iMo1491s);
        m36X(iMo1491s);
    }

    /* JADX INFO: renamed from: o */
    public void m67o(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6959m()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6948b = abstractC2439kx.mo6948b() + abstractC2439kx.mo6968v();
        do {
            ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6959m()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
        m85x(iMo6948b);
    }

    /* JADX INFO: renamed from: o0 */
    public void m68o0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((ei5) ph5Var).add(Long.valueOf(y85Var.mo1472K()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1491s = y85Var.mo1491s() + y85Var.mo1470H();
        do {
            ((ei5) ph5Var).add(Long.valueOf(y85Var.mo1472K()));
        } while (y85Var.mo1491s() < iMo1491s);
        m36X(iMo1491s);
    }

    /* JADX INFO: renamed from: p */
    public void m69p(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((oh3) ky1Var).add(Long.valueOf(abstractC2439kx.mo6960n()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6948b = abstractC2439kx.mo6948b() + abstractC2439kx.mo6968v();
        do {
            ((oh3) ky1Var).add(Long.valueOf(abstractC2439kx.mo6960n()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
        m85x(iMo6948b);
    }

    /* JADX INFO: renamed from: p0 */
    public void m70p0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 2) {
            int iMo1470H = y85Var.mo1470H();
            if ((iMo1470H & 3) != 0) {
                throw th5.m10045f();
            }
            int iMo1491s = y85Var.mo1491s() + iMo1470H;
            do {
                ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1467C()));
            } while (y85Var.mo1491s() < iMo1491s);
            return;
        }
        if (i != 5) {
            throw th5.m10040a();
        }
        do {
            ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1467C()));
            if (y85Var.mo1479b0()) {
                return;
            } else {
                iMo1469F = y85Var.mo1469F();
            }
        } while (iMo1469F == this.f21b);
        this.f23d = iMo1469F;
    }

    /* JADX INFO: renamed from: q */
    public void m71q(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 2) {
            int iMo6968v = abstractC2439kx.mo6968v();
            if ((iMo6968v & 3) != 0) {
                throw new yz1("Failed to parse the message.");
            }
            int iMo6948b = abstractC2439kx.mo6948b() + iMo6968v;
            do {
                ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6961o()));
            } while (abstractC2439kx.mo6948b() < iMo6948b);
            return;
        }
        if (i != 5) {
            throw yz1.m11816b();
        }
        do {
            ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6961o()));
            if (abstractC2439kx.mo6949c()) {
                return;
            } else {
                iMo6967u = abstractC2439kx.mo6967u();
            }
        } while (iMo6967u == this.f21b);
        this.f23d = iMo6967u;
    }

    /* JADX INFO: renamed from: q0 */
    public void m72q0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 1) {
            do {
                ((ei5) ph5Var).add(Long.valueOf(y85Var.mo1473N()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1470H = y85Var.mo1470H();
        if ((iMo1470H & 7) != 0) {
            throw th5.m10045f();
        }
        int iMo1491s = y85Var.mo1491s() + iMo1470H;
        do {
            ((ei5) ph5Var).add(Long.valueOf(y85Var.mo1473N()));
        } while (y85Var.mo1491s() < iMo1491s);
    }

    /* JADX INFO: renamed from: r */
    public void m73r(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 1) {
            do {
                ((oh3) ky1Var).add(Long.valueOf(abstractC2439kx.mo6962p()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6968v = abstractC2439kx.mo6968v();
        if ((iMo6968v & 7) != 0) {
            throw new yz1("Failed to parse the message.");
        }
        int iMo6948b = abstractC2439kx.mo6948b() + iMo6968v;
        do {
            ((oh3) ky1Var).add(Long.valueOf(abstractC2439kx.mo6962p()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
    }

    /* JADX INFO: renamed from: r0 */
    public void m74r0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1468E()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1491s = y85Var.mo1491s() + y85Var.mo1470H();
        do {
            ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1468E()));
        } while (y85Var.mo1491s() < iMo1491s);
        m36X(iMo1491s);
    }

    /* JADX INFO: renamed from: s */
    public void m75s(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6963q()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6948b = abstractC2439kx.mo6948b() + abstractC2439kx.mo6968v();
        do {
            ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6963q()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
        m85x(iMo6948b);
    }

    /* JADX INFO: renamed from: s0 */
    public void m76s0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((ei5) ph5Var).add(Long.valueOf(y85Var.mo1474P()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1491s = y85Var.mo1491s() + y85Var.mo1470H();
        do {
            ((ei5) ph5Var).add(Long.valueOf(y85Var.mo1474P()));
        } while (y85Var.mo1491s() < iMo1491s);
        m36X(iMo1491s);
    }

    /* JADX INFO: renamed from: t */
    public void m77t(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((oh3) ky1Var).add(Long.valueOf(abstractC2439kx.mo6964r()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6948b = abstractC2439kx.mo6948b() + abstractC2439kx.mo6968v();
        do {
            ((oh3) ky1Var).add(Long.valueOf(abstractC2439kx.mo6964r()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
        m85x(iMo6948b);
    }

    /* JADX INFO: renamed from: t0 */
    public void m78t0(ph5 ph5Var) throws vh5 {
        m40a0(ph5Var, false);
    }

    public String toString() {
        switch (this.f20a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < this.f21b; i++) {
                    int length = sb.length();
                    sb.append(i);
                    if (i == this.f22c) {
                        sb.append(GMTDateParser.ANY);
                    }
                    sb.append("        ".substring(sb.length() - length));
                    sb.append(((kx1[]) this.f24e)[i]);
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m79u(ky1 ky1Var, boolean z) throws xz1 {
        String strMo6965s;
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        if ((this.f21b & 7) != 2) {
            throw yz1.m11816b();
        }
        do {
            if (z) {
                m87y(2);
                strMo6965s = abstractC2439kx.mo6966t();
            } else {
                m87y(2);
                strMo6965s = abstractC2439kx.mo6965s();
            }
            ((oh3) ky1Var).add(strMo6965s);
            if (abstractC2439kx.mo6949c()) {
                return;
            } else {
                iMo6967u = abstractC2439kx.mo6967u();
            }
        } while (iMo6967u == this.f21b);
        this.f23d = iMo6967u;
    }

    /* JADX INFO: renamed from: u0 */
    public void m80u0(ph5 ph5Var) throws vh5 {
        m40a0(ph5Var, true);
    }

    /* JADX INFO: renamed from: v */
    public void m81v(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6968v()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6948b = abstractC2439kx.mo6948b() + abstractC2439kx.mo6968v();
        do {
            ((oh3) ky1Var).add(Integer.valueOf(abstractC2439kx.mo6968v()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
        m85x(iMo6948b);
    }

    /* JADX INFO: renamed from: v0 */
    public xg5 m82v0() {
        m44c0(2);
        return ((y85) this.f24e).mo1476U();
    }

    /* JADX INFO: renamed from: w */
    public void m83w(ky1 ky1Var) throws yz1 {
        int iMo6967u;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((oh3) ky1Var).add(Long.valueOf(abstractC2439kx.mo6969w()));
                if (abstractC2439kx.mo6949c()) {
                    return;
                } else {
                    iMo6967u = abstractC2439kx.mo6967u();
                }
            } while (iMo6967u == this.f21b);
            this.f23d = iMo6967u;
            return;
        }
        if (i != 2) {
            throw yz1.m11816b();
        }
        int iMo6948b = abstractC2439kx.mo6948b() + abstractC2439kx.mo6968v();
        do {
            ((oh3) ky1Var).add(Long.valueOf(abstractC2439kx.mo6969w()));
        } while (abstractC2439kx.mo6948b() < iMo6948b);
        m85x(iMo6948b);
    }

    /* JADX INFO: renamed from: w0 */
    public void m84w0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1470H()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1491s = y85Var.mo1491s() + y85Var.mo1470H();
        do {
            ((ei5) ph5Var).add(Integer.valueOf(y85Var.mo1470H()));
        } while (y85Var.mo1491s() < iMo1491s);
        m36X(iMo1491s);
    }

    /* JADX INFO: renamed from: x */
    public void m85x(int i) throws yz1 {
        if (((AbstractC2439kx) this.f24e).mo6948b() != i) {
            throw yz1.m11819e();
        }
    }

    /* JADX INFO: renamed from: x0 */
    public v85 m86x0() {
        m31Q(2);
        return ((y85) this.f24e).mo10861O();
    }

    /* JADX INFO: renamed from: y */
    public void m87y(int i) throws xz1 {
        if ((this.f21b & 7) != i) {
            throw yz1.m11816b();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m88y0(ph5 ph5Var) throws th5 {
        int iMo1469F;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 0) {
            do {
                ((ei5) ph5Var).add(Long.valueOf(y85Var.mo1475S()));
                if (y85Var.mo1479b0()) {
                    return;
                } else {
                    iMo1469F = y85Var.mo1469F();
                }
            } while (iMo1469F == this.f21b);
            this.f23d = iMo1469F;
            return;
        }
        if (i != 2) {
            throw th5.m10040a();
        }
        int iMo1491s = y85Var.mo1491s() + y85Var.mo1470H();
        do {
            ((ei5) ph5Var).add(Long.valueOf(y85Var.mo1475S()));
        } while (y85Var.mo1491s() < iMo1491s);
        m36X(iMo1491s);
    }

    /* JADX INFO: renamed from: z */
    public boolean m89z() {
        int i;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f24e;
        if (abstractC2439kx.mo6949c() || (i = this.f21b) == this.f22c) {
            return false;
        }
        return abstractC2439kx.mo6971y(i);
    }

    /* JADX INFO: renamed from: z0 */
    public void m90z0(ma5 ma5Var) throws pa5 {
        int iMo10883m;
        y85 y85Var = (y85) this.f24e;
        int i = this.f21b & 7;
        if (i == 1) {
            do {
                ma5Var.add(Double.valueOf(y85Var.mo10886v()));
                if (y85Var.mo10873d()) {
                    return;
                } else {
                    iMo10883m = y85Var.mo10883m();
                }
            } while (iMo10883m == this.f21b);
            this.f23d = iMo10883m;
            return;
        }
        if (i != 2) {
            a34.m130c();
            return;
        }
        int iMo10863R = y85Var.mo10863R();
        m12W(iMo10863R);
        int iMo10874e = y85Var.mo10874e() + iMo10863R;
        do {
            ma5Var.add(Double.valueOf(y85Var.mo10886v()));
        } while (y85Var.mo10874e() < iMo10874e);
    }

    public a10(y85 y85Var) {
        this.f20a = 2;
        this.f23d = 0;
        this.f24e = y85Var;
        y85Var.f19481c = this;
    }

    public a10(AbstractC2439kx abstractC2439kx) {
        this.f20a = 0;
        this.f23d = 0;
        Charset charset = ly1.f10266a;
        this.f24e = abstractC2439kx;
        abstractC2439kx.f9514c = this;
    }

    public /* synthetic */ a10() {
        this.f20a = 1;
    }
}
