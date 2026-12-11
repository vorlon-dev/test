package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class q31 implements y21 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13825a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bm3 f13826b;

    public /* synthetic */ q31(bm3 bm3Var, int i) {
        this.f13825a = i;
        this.f13826b = bm3Var;
    }

    @Override // p000.y21
    public final Object emit(Object obj, Continuation continuation) {
        int i = this.f13825a;
        bm3 bm3Var = this.f13826b;
        switch (i) {
            case 0:
                bm3Var.f1638a = obj;
                throw new C1292d(this);
            default:
                bm3Var.f1638a = obj;
                throw new C1292d(this);
        }
    }
}
