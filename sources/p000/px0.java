package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class px0 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qx0 f13741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ r54 f13742b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f13743c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f13744d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px0(qx0 qx0Var, r54 r54Var, List<String> list, List<String> list2) {
        super(0);
        this.f13741a = qx0Var;
        this.f13742b = r54Var;
        this.f13743c = list;
        this.f13744d = list2;
    }

    @Override // p000.l91
    public final Object invoke() {
        qx0 qx0Var = this.f13741a;
        boolean z = qx0Var.f14434d == null;
        if (z) {
            qx0Var.f14434d = this.f13742b.f14594b;
        }
        return qx0Var.m9410a(true, z, this.f13743c, this.f13744d);
    }
}
