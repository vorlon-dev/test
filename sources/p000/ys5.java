package p000;

import android.content.SharedPreferences;
import com.google.android.gms.measurement.internal.C0538b;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ys5 {

    /* JADX INFO: renamed from: a */
    public long f19989a;

    /* JADX INFO: renamed from: b */
    public Object f19990b;

    /* JADX INFO: renamed from: c */
    public Serializable f19991c;

    /* JADX INFO: renamed from: d */
    public Serializable f19992d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ nv5 f19993e;

    public /* synthetic */ ys5(bt5 bt5Var, long j) {
        this.f19993e = bt5Var;
        lh0.m7225h("health_monitor");
        lh0.m7223f(j > 0);
        this.f19990b = "health_monitor:start";
        this.f19991c = "health_monitor:count";
        this.f19992d = "health_monitor:value";
        this.f19989a = j;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009c  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public boolean m11740a(long j, ot5 ot5Var) {
        hu5 hu5Var;
        if (((ArrayList) this.f19992d) == null) {
            this.f19992d = new ArrayList();
        }
        if (((ArrayList) this.f19991c) == null) {
            this.f19991c = new ArrayList();
        }
        if (((ArrayList) this.f19992d).isEmpty() || ((((ot5) ((ArrayList) this.f19992d).get(0)).m8652A() / 1000) / 60) / 60 == ((ot5Var.m8652A() / 1000) / 60) / 60) {
            long jM284m = this.f19989a + ((long) ot5Var.m284m());
            C0538b c0538b = (C0538b) this.f19993e;
            if (!c0538b.m2091f0().m3630Z(null, tq5.f16386Y0)) {
                c0538b.m2091f0();
                if (jM284m < Math.max(0, ((Integer) tq5.f16416j.m9898a(null)).intValue())) {
                    this.f19989a = jM284m;
                    ((ArrayList) this.f19992d).add(ot5Var);
                    ((ArrayList) this.f19991c).add(Long.valueOf(j));
                    hu5Var = (hu5) this.f19990b;
                    if (((ArrayList) this.f19992d).size() < Math.max(1, c0538b.m2091f0().m3628X(hu5Var != null ? hu5Var.m4702t() : null, tq5.f16419k))) {
                        return true;
                    }
                }
            } else if (((ArrayList) this.f19992d).isEmpty()) {
                this.f19989a = jM284m;
                ((ArrayList) this.f19992d).add(ot5Var);
                ((ArrayList) this.f19991c).add(Long.valueOf(j));
                hu5Var = (hu5) this.f19990b;
                if (((ArrayList) this.f19992d).size() < Math.max(1, c0538b.m2091f0().m3628X(hu5Var != null ? hu5Var.m4702t() : null, tq5.f16419k))) {
                    return true;
                }
            } else {
                c0538b.m2091f0();
                if (jM284m < Math.max(0, ((Integer) tq5.f16416j.m9898a(null)).intValue())) {
                    this.f19989a = jM284m;
                    ((ArrayList) this.f19992d).add(ot5Var);
                    ((ArrayList) this.f19991c).add(Long.valueOf(j));
                    hu5Var = (hu5) this.f19990b;
                    if (((ArrayList) this.f19992d).size() < Math.max(1, c0538b.m2091f0().m3628X(hu5Var != null ? hu5Var.m4702t() : null, tq5.f16419k))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m11741b() {
        bt5 bt5Var = (bt5) this.f19993e;
        bt5Var.mo1242N();
        ((gu5) bt5Var.f19021a).f6175z.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = bt5Var.m1640S().edit();
        editorEdit.remove((String) this.f19991c);
        editorEdit.remove((String) this.f19992d);
        editorEdit.putLong((String) this.f19990b, jCurrentTimeMillis);
        editorEdit.apply();
    }

    public /* synthetic */ ys5(C0538b c0538b) {
        this.f19993e = c0538b;
    }
}
