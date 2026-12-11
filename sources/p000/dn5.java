package p000;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dn5 extends up5 {

    /* JADX INFO: renamed from: b */
    public final C1478ge f3821b;

    /* JADX INFO: renamed from: c */
    public final C1478ge f3822c;

    /* JADX INFO: renamed from: d */
    public long f3823d;

    public dn5(gu5 gu5Var) {
        super(gu5Var);
        this.f3822c = new C1478ge(0);
        this.f3821b = new C1478ge(0);
    }

    /* JADX INFO: renamed from: P */
    public final void m3134P(long j, String str) {
        gu5 gu5Var = (gu5) this.f19021a;
        if (str == null || str.length() == 0) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Ad unit id must be a non-empty string");
        } else {
            au5 au5Var = gu5Var.f6171v;
            gu5.m4323m(au5Var);
            au5Var.m1249X(new a65(this, str, j, 0));
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m3135Q(long j, String str) {
        gu5 gu5Var = (gu5) this.f19021a;
        if (str == null || str.length() == 0) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Ad unit id must be a non-empty string");
        } else {
            au5 au5Var = gu5Var.f6171v;
            gu5.m4323m(au5Var);
            au5Var.m1249X(new a65(this, str, j, 1));
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m3136R(long j) {
        zy5 zy5Var = ((gu5) this.f19021a).f6145A;
        gu5.m4322l(zy5Var);
        oy5 oy5VarM12122S = zy5Var.m12122S(false);
        C1478ge c1478ge = this.f3821b;
        for (String str : (C1312de) c1478ge.keySet()) {
            m3138T(str, j - ((Long) c1478ge.get(str)).longValue(), oy5VarM12122S);
        }
        if (!c1478ge.isEmpty()) {
            m3137S(j - this.f3823d, oy5VarM12122S);
        }
        m3139U(j);
    }

    /* JADX INFO: renamed from: S */
    public final void m3137S(long j, oy5 oy5Var) {
        gu5 gu5Var = (gu5) this.f19021a;
        if (oy5Var == null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12035a("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3244C.m12036b(Long.valueOf(j), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            j46.m6249L0(oy5Var, bundle, true);
            zx5 zx5Var = gu5Var.f6146B;
            gu5.m4322l(zx5Var);
            zx5Var.m12098V("am", "_xa", bundle);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m3138T(String str, long j, oy5 oy5Var) {
        gu5 gu5Var = (gu5) this.f19021a;
        if (oy5Var == null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12035a("Not logging ad unit exposure. No active activity");
        } else {
            if (j < 1000) {
                cs5 cs5Var2 = gu5Var.f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3244C.m12036b(Long.valueOf(j), "Not logging ad unit exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            j46.m6249L0(oy5Var, bundle, true);
            zx5 zx5Var = gu5Var.f6146B;
            gu5.m4322l(zx5Var);
            zx5Var.m12098V("am", "_xu", bundle);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m3139U(long j) {
        C1478ge c1478ge = this.f3821b;
        Iterator it = ((C1312de) c1478ge.keySet()).iterator();
        while (it.hasNext()) {
            c1478ge.put((String) it.next(), Long.valueOf(j));
        }
        if (c1478ge.isEmpty()) {
            return;
        }
        this.f3823d = j;
    }
}
