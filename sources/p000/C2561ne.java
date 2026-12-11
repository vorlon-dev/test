package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: ne */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2561ne implements qw3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11112a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11113b;

    public /* synthetic */ C2561ne(Object obj, int i) {
        this.f11112a = i;
        this.f11113b = obj;
    }

    @Override // p000.qw3
    public final Iterator iterator() {
        int i = this.f11112a;
        Object obj = this.f11113b;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return new C0455b1(objArr);
            case 1:
                return ((Iterable) obj).iterator();
            default:
                rw3 rw3Var = new rw3();
                rw3Var.f15056c = uz1.createCoroutineUnintercepted((ba1) obj, rw3Var, rw3Var);
                return rw3Var;
        }
    }
}
