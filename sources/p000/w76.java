package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w76 implements InterfaceC2915ve {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18136a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ u46 f18137b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f18138c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f18139d;

    public /* synthetic */ w76(u46 u46Var, int i, ArrayList arrayList) {
        this.f18137b = u46Var;
        this.f18139d = i;
        this.f18138c = arrayList;
    }

    @Override // p000.InterfaceC2915ve
    public final ListenableFuture apply(Object obj) {
        int i = this.f18136a;
        int i2 = this.f18139d;
        ArrayList arrayList = this.f18138c;
        u46 u46Var = this.f18137b;
        switch (i) {
            case 0:
                ArrayList arrayList2 = new ArrayList(i2);
                for (int i3 = 0; i3 < i2; i3++) {
                    if (((Boolean) va1.m10624b((Future) arrayList.get(i3))).booleanValue()) {
                        ((List) u46Var.f16767b).get(i3).getClass();
                        xh2.m11303i();
                        return null;
                    }
                }
                ir1 ir1VarM5734k = ir1.m5734k(arrayList2);
                CallableC1332dv callableC1332dv = new CallableC1332dv();
                q10 q10Var = new q10(ir1VarM5734k, true);
                q10Var.f13802C = new p10(q10Var, callableC1332dv);
                q10Var.m9023s();
                return q10Var;
            default:
                ir1 ir1VarM5734k2 = ir1.m5734k(arrayList);
                wx4 wx4VarM333a = ad6.m333a(new u96(u46Var, (o85) obj, i2, arrayList));
                Executor executor = (Executor) u46Var.f16768c;
                q10 q10Var2 = new q10(ir1VarM5734k2, false);
                q10Var2.f13802C = new p10(q10Var2, wx4VarM333a, executor);
                q10Var2.m9023s();
                return q10Var2;
        }
    }

    public /* synthetic */ w76(u46 u46Var, ArrayList arrayList, int i) {
        this.f18137b = u46Var;
        this.f18138c = arrayList;
        this.f18139d = i;
    }
}
