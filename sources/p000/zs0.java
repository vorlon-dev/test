package p000;

import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zs0 extends at0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20716a;

    /* JADX INFO: renamed from: b */
    public final qm3 f20717b;

    public /* synthetic */ zs0(qm3 qm3Var, int i) {
        this.f20716a = i;
        this.f20717b = qm3Var;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        switch (this.f20716a) {
            case 0:
                return 8;
            case 1:
                return 7;
            case 2:
                return 7;
            default:
                return 8;
        }
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: b */
    public final boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        int i = this.f20716a;
        qm3 qm3Var = this.f20717b;
        switch (i) {
            case 0:
                gq0Var2.getClass();
                StringBuilder sbM6343b = j74.m6343b();
                new kd1(sbM6343b, 8).m3899l(gq0Var2);
                return qm3Var.mo9293b(j74.m6352k(sbM6343b).trim()).mo4282a();
            case 1:
                return qm3Var.mo9293b(gq0Var2.m4253P()).mo4282a();
            case 2:
                Stream map = gq0Var2.f6075e.stream().map(new ib0(2));
                String[] strArr = j74.f8247a;
                return qm3Var.mo9293b((String) map.collect(Collector.of(new f74(""), new g74(), new h74(), new ib0(5), new Collector.Characteristics[0]))).mo4282a();
            default:
                gq0Var2.getClass();
                Stream map2 = jd1.m6423c0(gq0Var2, yt2.class).map(new ib0(2));
                String[] strArr2 = j74.f8247a;
                return qm3Var.mo9293b((String) map2.collect(Collector.of(new f74(""), new g74(), new h74(), new ib0(5), new Collector.Characteristics[0]))).mo4282a();
        }
    }

    public final String toString() {
        int i = this.f20716a;
        qm3 qm3Var = this.f20717b;
        switch (i) {
            case 0:
                return String.format(":matches(%s)", qm3Var);
            case 1:
                return String.format(":matchesOwn(%s)", qm3Var);
            case 2:
                return String.format(":matchesWholeOwnText(%s)", qm3Var);
            default:
                return String.format(":matchesWholeText(%s)", qm3Var);
        }
    }
}
