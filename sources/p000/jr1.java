package p000;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jr1 {

    /* JADX INFO: renamed from: a */
    public y30 f8630a;

    /* JADX INFO: renamed from: a */
    public final kr1 m6573a() {
        y30 y30Var = this.f8630a;
        if (y30Var == null) {
            return kr0.f9413v;
        }
        Collection collectionEntrySet = y30Var.entrySet();
        if (((AbstractCollection) collectionEntrySet).isEmpty()) {
            return kr0.f9413v;
        }
        w30<Map.Entry> w30Var = (w30) collectionEntrySet;
        mr1 mr1Var = new mr1(w30Var.f18044b.size());
        int i = 0;
        for (Map.Entry entry : w30Var) {
            Object key = entry.getKey();
            um3 um3VarM3438g = ((er1) entry.getValue()).m3438g();
            mr1Var.m7546b(key, um3VarM3438g);
            i += um3VarM3438g.f17081d;
        }
        return new kr1(mr1Var.m7545a(true), i);
    }

    /* JADX INFO: renamed from: b */
    public final void m6574b(String str, String str2) {
        dc0.m2969J(str, str2);
        y30 y30VarM11467a = this.f8630a;
        if (y30VarM11467a == null) {
            y30VarM11467a = y30.m11467a();
            this.f8630a = y30VarM11467a;
        }
        ar1 ar1VarM5733j = (ar1) y30VarM11467a.get(str);
        if (ar1VarM5733j == null) {
            ar1VarM5733j = ir1.m5733j(4);
            y30 y30VarM11467a2 = this.f8630a;
            if (y30VarM11467a2 == null) {
                y30VarM11467a2 = y30.m11467a();
                this.f8630a = y30VarM11467a2;
            }
            y30VarM11467a2.put(str, ar1VarM5733j);
        }
        ar1VarM5733j.mo1211a(str2);
    }
}
