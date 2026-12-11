package p000;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lk5 {

    /* JADX INFO: renamed from: a */
    public final String f10031a;

    /* JADX INFO: renamed from: b */
    public final String f10032b;

    /* JADX INFO: renamed from: c */
    public final String f10033c;

    /* JADX INFO: renamed from: d */
    public final long f10034d;

    /* JADX INFO: renamed from: e */
    public final long f10035e;

    /* JADX INFO: renamed from: f */
    public final long f10036f;

    /* JADX INFO: renamed from: g */
    public final pk5 f10037g;

    public lk5(gu5 gu5Var, String str, String str2, String str3, long j, long j2, long j3, Bundle bundle) {
        pk5 pk5Var;
        lh0.m7225h(str2);
        lh0.m7225h(str3);
        this.f10031a = str2;
        this.f10032b = str3;
        this.f10033c = true == TextUtils.isEmpty(str) ? null : str;
        this.f10034d = j;
        this.f10035e = j2;
        this.f10036f = j3;
        if (j3 != 0 && j3 > j) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(cs5.m2778W(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            pk5Var = new pk5(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12035a("Param name can't be null");
                    it.remove();
                } else {
                    j46 j46Var = gu5Var.f6173x;
                    gu5.m4321k(j46Var);
                    Object objM6286X = j46Var.m6286X(bundle2.get(next), next);
                    if (objM6286X == null) {
                        cs5 cs5Var3 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var3);
                        cs5Var3.f3251x.m12036b(gu5Var.f6174y.m9901b(next), "Param value can't be null");
                        it.remove();
                    } else {
                        j46 j46Var2 = gu5Var.f6173x;
                        gu5.m4321k(j46Var2);
                        j46Var2.m6298f0(bundle2, next, objM6286X);
                    }
                }
            }
            pk5Var = new pk5(bundle2);
        }
        this.f10037g = pk5Var;
    }

    /* JADX INFO: renamed from: a */
    public final lk5 m7264a(gu5 gu5Var, long j) {
        return new lk5(gu5Var, this.f10033c, this.f10031a, this.f10032b, this.f10034d, this.f10035e, j, this.f10037g);
    }

    public final String toString() {
        String string = this.f10037g.toString();
        String str = this.f10031a;
        int length = String.valueOf(str).length();
        String str2 = this.f10032b;
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
        ba0.m1356B(sb, "Event{appId='", str, "', name='", str2);
        return n32.m7636l(sb, "', params=", string, "}");
    }

    public lk5(gu5 gu5Var, String str, String str2, String str3, long j, long j2, long j3, pk5 pk5Var) {
        lh0.m7225h(str2);
        lh0.m7225h(str3);
        lh0.m7228k(pk5Var);
        this.f10031a = str2;
        this.f10032b = str3;
        this.f10033c = true == TextUtils.isEmpty(str) ? null : str;
        this.f10034d = j;
        this.f10035e = j2;
        this.f10036f = j3;
        if (j3 != 0 && j3 > j) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12037c(cs5.m2778W(str2), cs5.m2778W(str3), "Event created with reverse previous/current timestamps. appId, name");
        }
        this.f10037g = pk5Var;
    }
}
