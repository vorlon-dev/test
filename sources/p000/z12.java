package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z12 extends oa1 implements da1 {

    /* JADX INFO: renamed from: a */
    public static final z12 f20208a = new z12(3, c22.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // p000.da1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        c22 c22Var = (c22) obj;
        if (obj2 != null) {
            throw new ClassCastException();
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c22.f1977a;
        c22Var.getClass();
        do {
            obj4 = c22.f1977a.get(c22Var);
            if (!(obj4 instanceof dw1)) {
                throw null;
            }
        } while (c22Var.m1780J(obj4) < 0);
        g36.m4025k(c22Var, true, new pn0(c22Var));
        throw null;
    }
}
