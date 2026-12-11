package p000;

import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e15 extends mz0 {
    private static final d15 Companion = new d15();

    /* JADX INFO: renamed from: e */
    public static final da3 f4024e;

    /* JADX INFO: renamed from: b */
    public final da3 f4025b;

    /* JADX INFO: renamed from: c */
    public final mz0 f4026c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f4027d;

    static {
        da3.Companion.getClass();
        f4024e = ca3.m1890a("/");
    }

    public e15(da3 da3Var, mz0 mz0Var, LinkedHashMap linkedHashMap) {
        this.f4025b = da3Var;
        this.f4026c = mz0Var;
        this.f4027d = linkedHashMap;
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: L */
    public final List mo3269L(da3 da3Var) throws IOException {
        da3 da3Var2 = f4024e;
        da3Var2.getClass();
        c15 c15Var = (c15) this.f4027d.get(AbstractC0500c.m1722b(da3Var2, da3Var, true));
        if (c15Var != null) {
            return h10.m4386b1(c15Var.f1970q);
        }
        a34.m137j(da3Var, "not a directory: ");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    @Override // p000.mz0
    /* JADX INFO: renamed from: S */
    public final C1466g5 mo3270S(da3 da3Var) throws Throwable {
        Long lValueOf;
        Long lValueOf2;
        Long l;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        da3Var.getClass();
        da3 da3Var2 = f4024e;
        da3Var2.getClass();
        c15 c15VarM6417Y = (c15) this.f4027d.get(AbstractC0500c.m1722b(da3Var2, da3Var, true));
        if (c15VarM6417Y == null) {
            return null;
        }
        long j = c15VarM6417Y.f1961h;
        if (j != -1) {
            u32 u32VarMo3271T = this.f4026c.mo3271T(this.f4025b);
            try {
                ll3 ll3Var = new ll3(u32VarMo3271T.m10314b(j));
                try {
                    c15VarM6417Y = jd1.m6417Y(ll3Var, c15VarM6417Y);
                    c15VarM6417Y.getClass();
                    try {
                        ll3Var.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        ll3Var.close();
                    } catch (Throwable th5) {
                        dc0.m2966G(th4, th5);
                    }
                    th2 = th4;
                    c15VarM6417Y = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    u32VarMo3271T.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (u32VarMo3271T != null) {
                    try {
                        u32VarMo3271T.close();
                    } catch (Throwable th8) {
                        dc0.m2966G(th7, th8);
                    }
                }
                th = th7;
                c15VarM6417Y = null;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z = c15VarM6417Y.f1955b;
        boolean z2 = !z;
        Long lValueOf4 = z ? null : Long.valueOf(c15VarM6417Y.f1959f);
        Long l2 = c15VarM6417Y.f1966m;
        if (l2 != null) {
            lValueOf = Long.valueOf((l2.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num = c15VarM6417Y.f1969p;
            lValueOf = num != null ? Long.valueOf(((long) num.intValue()) * 1000) : null;
        }
        Long l3 = c15VarM6417Y.f1964k;
        if (l3 != null) {
            lValueOf2 = Long.valueOf((l3.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num2 = c15VarM6417Y.f1967n;
            if (num2 != null) {
                lValueOf2 = Long.valueOf(((long) num2.intValue()) * 1000);
            } else {
                int i = c15VarM6417Y.f1963j;
                if (i != -1) {
                    int i2 = c15VarM6417Y.f1962i;
                    if (i == -1) {
                        lValueOf2 = null;
                    } else {
                        int i3 = (i >> 11) & 31;
                        int i4 = (i >> 5) & 63;
                        int i5 = (i & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i2 >> 9) & 127) + 1980, ((i2 >> 5) & 15) - 1, i2 & 31, i3, i4, i5);
                        lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                    }
                } else {
                    lValueOf2 = null;
                }
            }
        }
        Long l4 = c15VarM6417Y.f1965l;
        if (l4 == null) {
            Integer num3 = c15VarM6417Y.f1968o;
            if (num3 != null) {
                lValueOf3 = Long.valueOf(((long) num3.intValue()) * 1000);
            } else {
                l = null;
            }
            return new C1466g5(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
        }
        lValueOf3 = Long.valueOf((l4.longValue() / 10000) - 11644473600000L);
        l = lValueOf3;
        return new C1466g5(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: T */
    public final u32 mo3271T(da3 da3Var) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: U */
    public final x34 mo3272U(da3 da3Var) throws IOException {
        da3Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: V */
    public final h44 mo3273V(da3 da3Var) throws Throwable {
        Throwable th;
        ll3 ll3Var;
        da3Var.getClass();
        da3 da3Var2 = f4024e;
        da3Var2.getClass();
        c15 c15Var = (c15) this.f4027d.get(AbstractC0500c.m1722b(da3Var2, da3Var, true));
        if (c15Var == null) {
            gu0.m4314e(da3Var, "no such file: ");
            return null;
        }
        long j = c15Var.f1959f;
        u32 u32VarMo3271T = this.f4026c.mo3271T(this.f4025b);
        try {
            ll3Var = new ll3(u32VarMo3271T.m10314b(c15Var.f1961h));
            try {
                u32VarMo3271T.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (u32VarMo3271T != null) {
                try {
                    u32VarMo3271T.close();
                } catch (Throwable th4) {
                    dc0.m2966G(th3, th4);
                }
            }
            th = th3;
            ll3Var = null;
        }
        if (th != null) {
            throw th;
        }
        ll3Var.getClass();
        jd1.m6417Y(ll3Var, null);
        if (c15Var.f1960g == 0) {
            return new r21(ll3Var, j, true);
        }
        return new r21(new iw1(new ll3(new r21(ll3Var, c15Var.f1958e, true)), new Inflater(true)), j, false);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: b */
    public final x34 mo3274b(da3 da3Var) throws IOException {
        da3Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: i */
    public final void mo3275i(da3 da3Var, da3 da3Var2) throws IOException {
        da3Var.getClass();
        da3Var2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: o */
    public final void mo3276o(da3 da3Var) throws IOException {
        da3Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: p */
    public final void mo3277p(da3 da3Var) throws IOException {
        da3Var.getClass();
        throw new IOException("zip file systems are read-only");
    }
}
