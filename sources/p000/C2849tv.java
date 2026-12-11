package p000;

import kotlin.Unit;

/* JADX INFO: renamed from: tv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2849tv implements da1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16514a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16515b;

    public /* synthetic */ C2849tv(fr2 fr2Var, er2 er2Var) {
        this.f16514a = 1;
        this.f16515b = fr2Var;
    }

    @Override // p000.da1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.f16514a;
        Object obj4 = this.f16515b;
        switch (i) {
            case 0:
                ((C2771s) obj4).invoke((Throwable) obj);
                break;
            case 1:
                fr2 fr2Var = (fr2) obj4;
                fr2.f5342g.set(fr2Var, null);
                fr2Var.m3857f(null);
                break;
            default:
                ((kw3) obj4).m6940b();
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C2849tv(Object obj, int i) {
        this.f16514a = i;
        this.f16515b = obj;
    }
}
