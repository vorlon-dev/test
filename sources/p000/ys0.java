package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ys0 extends at0 {

    /* JADX INFO: renamed from: a */
    public final int f19982a;

    /* JADX INFO: renamed from: b */
    public final int f19983b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f19984c;

    public ys0(int i, int i2, int i3) {
        this.f19984c = i3;
        this.f19982a = i;
        this.f19983b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091 A[RETURN] */
    @Override // p000.at0
    /* JADX INFO: renamed from: b */
    public final boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        int iM4248K;
        gq0 gq0Var3 = gq0Var2.f20004a;
        if (gq0Var3 != null && !(gq0Var3 instanceof un0)) {
            switch (this.f19984c) {
                case 0:
                    iM4248K = gq0Var2.m4248K() + 1;
                    break;
                case 1:
                    gq0 gq0Var4 = gq0Var2.f20004a;
                    if (gq0Var4 == null) {
                        iM4248K = 0;
                    } else {
                        iM4248K = (gq0Var4.f6075e.size() == 0 ? 0 : gq0Var4.m4245H().size()) - gq0Var2.m4248K();
                    }
                    break;
                case 2:
                    if (gq0Var2.f20004a == null) {
                        iM4248K = 0;
                    } else {
                        int i = 0;
                        for (gq0 gq0VarM11748p = gq0Var2; gq0VarM11748p != null; gq0VarM11748p = gq0VarM11748p.m11748p()) {
                            if (gq0VarM11748p.f6074d.f7131c.equals(gq0Var2.f6074d.f7131c)) {
                                i++;
                            }
                        }
                        iM4248K = i;
                    }
                    break;
                default:
                    gq0 gq0Var5 = gq0Var2.f20004a;
                    if (gq0Var5 == null) {
                        iM4248K = 0;
                    } else {
                        int size = gq0Var5.f6075e.size();
                        iM4248K = 0;
                        for (int i2 = 0; i2 < size; i2++) {
                            yt2 yt2VarM11744g = gq0Var5.m11744g(i2);
                            if (yt2VarM11744g.mo4262t().equals(gq0Var2.f6074d.f7131c)) {
                                iM4248K++;
                            }
                            if (yt2VarM11744g == gq0Var2) {
                            }
                        }
                    }
                    break;
            }
            int i3 = this.f19982a;
            int i4 = this.f19983b;
            if (i3 != 0) {
                int i5 = iM4248K - i4;
                if (i5 * i3 >= 0 && i5 % i3 == 0) {
                    return true;
                }
            } else if (iM4248K == i4) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String str;
        String str2;
        int i = this.f19983b;
        int i2 = this.f19982a;
        if (i2 == 0) {
            str = ":%s(%3$d)";
        } else {
            str = i == 0 ? ":%s(%2$dn)" : ":%s(%2$dn%3$+d)";
        }
        switch (this.f19984c) {
            case 0:
                str2 = "nth-child";
                break;
            case 1:
                str2 = "nth-last-child";
                break;
            case 2:
                str2 = "nth-last-of-type";
                break;
            default:
                str2 = "nth-of-type";
                break;
        }
        return String.format(str, str2, Integer.valueOf(i2), Integer.valueOf(i));
    }
}
