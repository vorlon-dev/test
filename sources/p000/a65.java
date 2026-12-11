package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a65 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f133a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f134b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f135c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ dn5 f136d;

    public /* synthetic */ a65(dn5 dn5Var, String str, long j, int i) {
        this.f133a = i;
        this.f134b = str;
        this.f135c = j;
        this.f136d = dn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f133a;
        long j = this.f135c;
        String str = this.f134b;
        dn5 dn5Var = this.f136d;
        switch (i) {
            case 0:
                dn5Var.mo1242N();
                lh0.m7225h(str);
                C1478ge c1478ge = dn5Var.f3822c;
                if (c1478ge.isEmpty()) {
                    dn5Var.f3823d = j;
                }
                Integer num = (Integer) c1478ge.get(str);
                if (num != null) {
                    c1478ge.put(str, Integer.valueOf(num.intValue() + 1));
                } else if (c1478ge.f18035c < 100) {
                    c1478ge.put(str, 1);
                    dn5Var.f3821b.put(str, Long.valueOf(j));
                } else {
                    cs5 cs5Var = ((gu5) dn5Var.f19021a).f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3251x.m12035a("Too many ads visible");
                }
                break;
            default:
                dn5Var.mo1242N();
                lh0.m7225h(str);
                C1478ge c1478ge2 = dn5Var.f3822c;
                Integer num2 = (Integer) c1478ge2.get(str);
                gu5 gu5Var = (gu5) dn5Var.f19021a;
                if (num2 == null) {
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12036b(str, "Call to endAdUnitExposure for unknown ad unit id");
                } else {
                    zy5 zy5Var = gu5Var.f6145A;
                    cs5 cs5Var3 = gu5Var.f6170f;
                    gu5.m4322l(zy5Var);
                    oy5 oy5VarM12122S = zy5Var.m12122S(false);
                    int iIntValue = num2.intValue() - 1;
                    if (iIntValue != 0) {
                        c1478ge2.put(str, Integer.valueOf(iIntValue));
                    } else {
                        c1478ge2.remove(str);
                        C1478ge c1478ge3 = dn5Var.f3821b;
                        Long l = (Long) c1478ge3.get(str);
                        if (l == null) {
                            gu5.m4323m(cs5Var3);
                            cs5Var3.f3248f.m12035a("First ad unit exposure time was never set");
                        } else {
                            long jLongValue = j - l.longValue();
                            c1478ge3.remove(str);
                            dn5Var.m3138T(str, jLongValue, oy5VarM12122S);
                        }
                        if (c1478ge2.isEmpty()) {
                            long j2 = dn5Var.f3823d;
                            if (j2 != 0) {
                                dn5Var.m3137S(j - j2, oy5VarM12122S);
                                dn5Var.f3823d = 0L;
                            } else {
                                gu5.m4323m(cs5Var3);
                                cs5Var3.f3248f.m12035a("First ad exposure time was never set");
                            }
                        }
                    }
                }
                break;
        }
    }
}
