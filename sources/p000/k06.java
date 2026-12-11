package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k06 extends se5 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f8838c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k06(String str, int i) {
        super(str);
        this.f8838c = i;
    }

    @Override // p000.se5
    /* JADX INFO: renamed from: g */
    public final mi5 mo386g(lb4 lb4Var, List list) {
        int i = this.f8838c;
        hj5 hj5Var = mi5.f10626n;
        switch (i) {
            case 0:
                return hj5Var;
            case 1:
            case 2:
                return this;
            case 3:
                return new jd5(Double.valueOf(0.0d));
            default:
                return hj5Var;
        }
    }
}
