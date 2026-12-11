package p000;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zy5 extends wq5 {

    /* JADX INFO: renamed from: A */
    public final Object f20850A;

    /* JADX INFO: renamed from: c */
    public volatile oy5 f20851c;

    /* JADX INFO: renamed from: d */
    public volatile oy5 f20852d;

    /* JADX INFO: renamed from: e */
    public oy5 f20853e;

    /* JADX INFO: renamed from: f */
    public final ConcurrentHashMap f20854f;

    /* JADX INFO: renamed from: v */
    public tn5 f20855v;

    /* JADX INFO: renamed from: w */
    public volatile boolean f20856w;

    /* JADX INFO: renamed from: x */
    public volatile oy5 f20857x;

    /* JADX INFO: renamed from: y */
    public oy5 f20858y;

    /* JADX INFO: renamed from: z */
    public boolean f20859z;

    public zy5(gu5 gu5Var) {
        super(gu5Var);
        this.f20850A = new Object();
        this.f20854f = new ConcurrentHashMap();
    }

    @Override // p000.wq5
    /* JADX INFO: renamed from: R */
    public final boolean mo93R() {
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final oy5 m12122S(boolean z) {
        m11056P();
        mo1242N();
        oy5 oy5Var = this.f20853e;
        return (z && oy5Var == null) ? this.f20858y : oy5Var;
    }

    /* JADX INFO: renamed from: T */
    public final String m12123T(String str) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        gu5 gu5Var = (gu5) this.f19021a;
        int length2 = str2.length();
        gu5Var.f6168d.getClass();
        if (length2 <= 500) {
            return str2;
        }
        gu5Var.f6168d.getClass();
        return str2.substring(0, 500);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX INFO: renamed from: U */
    public final void m12124U(oy5 oy5Var, oy5 oy5Var2, long j, boolean z, Bundle bundle) {
        boolean z2;
        long j2;
        Bundle bundle2;
        boolean z3 = oy5Var.f13030e;
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        boolean z4 = false;
        if (oy5Var2 != null) {
            if (oy5Var2.f13028c == oy5Var.f13028c && Objects.equals(oy5Var2.f13027b, oy5Var.f13027b) && Objects.equals(oy5Var2.f13026a, oy5Var.f13026a)) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        if (z && this.f20853e != null) {
            z4 = true;
        }
        if (z2) {
            Bundle bundle3 = bundle != null ? new Bundle(bundle) : new Bundle();
            j46.m6249L0(oy5Var, bundle3, true);
            if (oy5Var2 != null) {
                String str = oy5Var2.f13026a;
                if (str != null) {
                    bundle3.putString("_pn", str);
                }
                String str2 = oy5Var2.f13027b;
                if (str2 != null) {
                    bundle3.putString("_pc", str2);
                }
                bundle3.putLong("_pi", oy5Var2.f13028c);
            }
            if (z4) {
                f26 f26Var = gu5Var.f6172w;
                gu5.m4322l(f26Var);
                d26 d26Var = f26Var.f4751f;
                long j3 = j - d26Var.f3409b;
                d26Var.f3409b = j;
                if (j3 > 0) {
                    j46 j46Var = gu5Var.f6173x;
                    gu5.m4321k(j46Var);
                    j46Var.m6265B0(bundle3, j3);
                }
            }
            fh5 fh5Var = gu5Var.f6168d;
            jc4 jc4Var = gu5Var.f6175z;
            if (!fh5Var.m3634d0()) {
                bundle3.putLong("_mst", 1L);
            }
            String str3 = true != z3 ? TtmlNode.TEXT_EMPHASIS_AUTO : "app";
            jc4Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z3) {
                long j4 = oy5Var.f13031f;
                if (j4 != 0) {
                    j2 = j4;
                } else {
                    j2 = jCurrentTimeMillis;
                }
            } else {
                j2 = jCurrentTimeMillis;
            }
            long jElapsedRealtime = gu5Var.f6168d.m3630Z(null, tq5.f16403e1) ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                bundle2 = bundle3;
                long j5 = oy5Var.f13032g;
                if (j5 != 0) {
                    jElapsedRealtime = j5;
                }
            } else {
                bundle2 = bundle3;
            }
            zx5 zx5Var = gu5Var.f6146B;
            gu5.m4322l(zx5Var);
            zx5Var.m12099W(j2, jElapsedRealtime, bundle2, str3, "_vs");
        }
        if (z4) {
            m12127X(this.f20853e, true, j);
        }
        this.f20853e = oy5Var;
        if (z3) {
            this.f20858y = oy5Var;
        }
        a16 a16VarM4331p = gu5Var.m4331p();
        a16VarM4331p.mo1242N();
        a16VarM4331p.m11056P();
        a16VarM4331p.m104c0(new xx5(a16VarM4331p, oy5Var));
    }

    /* JADX INFO: renamed from: V */
    public final void m12125V(tn5 tn5Var, Bundle bundle) {
        Bundle bundle2;
        if (!((gu5) this.f19021a).f6168d.m3634d0() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f20854f.put(Integer.valueOf(tn5Var.f16302a), new oy5(bundle2.getLong(TtmlNode.ATTR_ID), bundle2.getString("name"), bundle2.getString("referrer_name")));
    }

    /* JADX INFO: renamed from: W */
    public final void m12126W(String str, oy5 oy5Var, boolean z) {
        oy5 oy5Var2;
        oy5 oy5Var3 = this.f20851c == null ? this.f20852d : this.f20851c;
        if (oy5Var.f13027b == null) {
            oy5Var2 = new oy5(oy5Var.f13026a, str != null ? m12123T(str) : null, oy5Var.f13028c, oy5Var.f13030e, oy5Var.f13031f, oy5Var.f13032g);
        } else {
            oy5Var2 = oy5Var;
        }
        this.f20852d = this.f20851c;
        this.f20851c = oy5Var2;
        gu5 gu5Var = (gu5) this.f19021a;
        gu5Var.f6175z.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        au5 au5Var = gu5Var.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new ry5(this, oy5Var2, oy5Var3, jElapsedRealtime, z));
    }

    /* JADX INFO: renamed from: X */
    public final void m12127X(oy5 oy5Var, boolean z, long j) {
        gu5 gu5Var = (gu5) this.f19021a;
        dn5 dn5Var = gu5Var.f6147C;
        gu5.m4320j(dn5Var);
        gu5Var.f6175z.getClass();
        dn5Var.m3136R(SystemClock.elapsedRealtime());
        boolean z2 = oy5Var != null && oy5Var.f13029d;
        f26 f26Var = gu5Var.f6172w;
        gu5.m4322l(f26Var);
        if (!f26Var.f4751f.m2864a(j, z2, z) || oy5Var == null) {
            return;
        }
        oy5Var.f13029d = false;
    }

    /* JADX INFO: renamed from: Y */
    public final oy5 m12128Y(tn5 tn5Var) {
        lh0.m7228k(tn5Var);
        Integer numValueOf = Integer.valueOf(tn5Var.f16302a);
        ConcurrentHashMap concurrentHashMap = this.f20854f;
        oy5 oy5Var = (oy5) concurrentHashMap.get(numValueOf);
        if (oy5Var == null) {
            String strM12123T = m12123T(tn5Var.f16303b);
            j46 j46Var = ((gu5) this.f19021a).f6173x;
            gu5.m4321k(j46Var);
            oy5 oy5Var2 = new oy5(j46Var.m6274N0(), null, strM12123T);
            concurrentHashMap.put(numValueOf, oy5Var2);
            oy5Var = oy5Var2;
        }
        return this.f20857x != null ? this.f20857x : oy5Var;
    }
}
