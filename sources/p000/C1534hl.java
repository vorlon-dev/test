package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: hl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1534hl {

    /* JADX INFO: renamed from: a */
    public final String f6688a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f6689b;

    public C1534hl(String str, ArrayList arrayList) {
        if (str == null) {
            C0522cg.m1954n("Null userAgent");
            throw null;
        }
        this.f6688a = str;
        this.f6689b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1534hl)) {
            return false;
        }
        C1534hl c1534hl = (C1534hl) obj;
        return this.f6688a.equals(c1534hl.f6688a) && this.f6689b.equals(c1534hl.f6689b);
    }

    public final int hashCode() {
        return this.f6689b.hashCode() ^ ((this.f6688a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f6688a + ", usedDates=" + this.f6689b + "}";
    }
}
