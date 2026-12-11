package p000;

import androidx.webkit.ProxyConfig;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rs0 extends at0 {

    /* JADX INFO: renamed from: b */
    public static boolean f14976b = false;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14977a;

    public /* synthetic */ rs0(int i) {
        this.f14977a = i;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public int mo222a() {
        switch (this.f14977a) {
            case 0:
                return 10;
            case 6:
                return 1;
            case 7:
                return -1;
            case 8:
                return 1;
            default:
                return super.mo222a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.at0
    /* JADX INFO: renamed from: b */
    public final boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        jq0 jq0Var;
        gq0 gq0Var3 = null;
        switch (this.f14977a) {
            case 0:
                return true;
            case 1:
                for (yt2 yt2VarM11745l = gq0Var2.m11745l(); yt2VarM11745l != null; yt2VarM11745l = yt2VarM11745l.m11749q()) {
                    if (yt2VarM11745l instanceof wc4) {
                        if (!j74.m6347f(((wc4) yt2VarM11745l).m6322D())) {
                            return false;
                        }
                    } else if (!(yt2VarM11745l instanceof v10) && !(yt2VarM11745l instanceof bo0)) {
                        return false;
                    }
                }
                return true;
            case 2:
                gq0 gq0Var4 = gq0Var2.f20004a;
                return (gq0Var4 == null || (gq0Var4 instanceof un0) || gq0Var2 != gq0Var4.m4250M()) ? false : true;
            case 3:
                gq0 gq0Var5 = gq0Var2.f20004a;
                if (gq0Var5 == null || (gq0Var5 instanceof un0)) {
                    return false;
                }
                for (int size = gq0Var5.f6075e.size() - 1; size >= 0; size--) {
                    yt2 yt2Var = (yt2) gq0Var5.f6075e.get(size);
                    if (yt2Var instanceof gq0) {
                        gq0Var3 = (gq0) yt2Var;
                        if (gq0Var2 == gq0Var3) {
                            return true;
                        }
                        return false;
                    }
                }
                if (gq0Var2 == gq0Var3) {
                    return true;
                }
                return false;
            case 4:
                gq0 gq0Var6 = gq0Var2.f20004a;
                if (gq0Var6 == null || (gq0Var6 instanceof un0)) {
                    return false;
                }
                if (gq0Var6 == null) {
                    jq0Var = new jq0(0);
                } else {
                    List<gq0> listM4245H = gq0Var6.m4245H();
                    jq0 jq0Var2 = new jq0(listM4245H.size() - 1);
                    for (gq0 gq0Var7 : listM4245H) {
                        if (gq0Var7 != gq0Var2) {
                            jq0Var2.add(gq0Var7);
                        }
                    }
                    jq0Var = jq0Var2;
                }
                return jq0Var.isEmpty();
            case 5:
                gq0 gq0Var8 = gq0Var2.f20004a;
                if (gq0Var8 == null || (gq0Var8 instanceof un0)) {
                    return false;
                }
                int i = 0;
                for (gq0 gq0VarM4250M = gq0Var8.m4250M(); gq0VarM4250M != null; gq0VarM4250M = gq0VarM4250M.m11748p()) {
                    if (gq0VarM4250M.f6074d.f7131c.equals(gq0Var2.f6074d.f7131c)) {
                        i++;
                    }
                    if (i > 1) {
                        if (i == 1) {
                            return true;
                        }
                        return false;
                    }
                }
                if (i == 1) {
                    return true;
                }
                return false;
            case 6:
                if (gq0Var instanceof un0) {
                    gq0Var = gq0Var.m4250M();
                }
                return gq0Var2 == gq0Var;
            case 7:
                if (gq0Var2 instanceof yh3) {
                    return true;
                }
                for (yt2 yt2Var2 : gq0Var2.m4249L(wc4.class)) {
                    ic4 ic4Var = gq0Var2.f6074d;
                    yh3 yh3Var = new yh3(new lc4(lc4.f9791d, null).m7181d(ic4Var.f7130b, null, ic4Var.f7129a, true), gq0Var2.mo4255f(), gq0Var2.mo4254e());
                    yt2Var2.m11742B(yh3Var);
                    yh3Var.m4242D(yt2Var2);
                }
                return false;
            default:
                return gq0Var == gq0Var2;
        }
    }

    public final String toString() {
        switch (this.f14977a) {
            case 0:
                return ProxyConfig.MATCH_ALL_SCHEMES;
            case 1:
                return ":empty";
            case 2:
                return ":first-child";
            case 3:
                return ":last-child";
            case 4:
                return ":only-child";
            case 5:
                return ":only-of-type";
            case 6:
                return ":root";
            case 7:
                return ":matchText";
            default:
                return ">";
        }
    }
}
