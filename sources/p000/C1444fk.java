package p000;

import java.util.List;

/* JADX INFO: renamed from: fk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1444fk extends nc0 {

    /* JADX INFO: renamed from: a */
    public final lc0 f5103a;

    /* JADX INFO: renamed from: b */
    public final List f5104b;

    /* JADX INFO: renamed from: c */
    public final List f5105c;

    /* JADX INFO: renamed from: d */
    public final Boolean f5106d;

    /* JADX INFO: renamed from: e */
    public final mc0 f5107e;

    /* JADX INFO: renamed from: f */
    public final List f5108f;

    /* JADX INFO: renamed from: g */
    public final int f5109g;

    public C1444fk(lc0 lc0Var, List list, List list2, Boolean bool, mc0 mc0Var, List list3, int i) {
        this.f5103a = lc0Var;
        this.f5104b = list;
        this.f5105c = list2;
        this.f5106d = bool;
        this.f5107e = mc0Var;
        this.f5108f = list3;
        this.f5109g = i;
    }

    @Override // p000.nc0
    /* JADX INFO: renamed from: a */
    public final C1391ek mo3659a() {
        C1391ek c1391ek = new C1391ek();
        c1391ek.f4442a = this.f5103a;
        c1391ek.f4443b = this.f5104b;
        c1391ek.f4444c = this.f5105c;
        c1391ek.f4445d = this.f5106d;
        c1391ek.f4446e = this.f5107e;
        c1391ek.f4447f = this.f5108f;
        c1391ek.f4448g = this.f5109g;
        c1391ek.f4449h = (byte) 1;
        return c1391ek;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nc0) {
            C1444fk c1444fk = (C1444fk) ((nc0) obj);
            if (this.f5103a.equals(c1444fk.f5103a)) {
                List list = c1444fk.f5104b;
                List list2 = this.f5104b;
                if (list2 != null ? list2.equals(list) : list == null) {
                    List list3 = c1444fk.f5105c;
                    List list4 = this.f5105c;
                    if (list4 != null ? list4.equals(list3) : list3 == null) {
                        Boolean bool = c1444fk.f5106d;
                        Boolean bool2 = this.f5106d;
                        if (bool2 != null ? bool2.equals(bool) : bool == null) {
                            mc0 mc0Var = c1444fk.f5107e;
                            mc0 mc0Var2 = this.f5107e;
                            if (mc0Var2 != null ? mc0Var2.equals(mc0Var) : mc0Var == null) {
                                List list5 = c1444fk.f5108f;
                                List list6 = this.f5108f;
                                if (list6 != null ? list6.equals(list5) : list5 == null) {
                                    if (this.f5109g == c1444fk.f5109g) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f5103a.hashCode() ^ 1000003) * 1000003;
        List list = this.f5104b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f5105c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f5106d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        mc0 mc0Var = this.f5107e;
        int iHashCode5 = (iHashCode4 ^ (mc0Var == null ? 0 : mc0Var.hashCode())) * 1000003;
        List list3 = this.f5108f;
        return this.f5109g ^ ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{execution=");
        sb.append(this.f5103a);
        sb.append(", customAttributes=");
        sb.append(this.f5104b);
        sb.append(", internalKeys=");
        sb.append(this.f5105c);
        sb.append(", background=");
        sb.append(this.f5106d);
        sb.append(", currentProcessDetails=");
        sb.append(this.f5107e);
        sb.append(", appProcessDetails=");
        sb.append(this.f5108f);
        sb.append(", uiOrientation=");
        return n32.m7630f(this.f5109g, "}", sb);
    }
}
