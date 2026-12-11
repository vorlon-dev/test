package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b22 extends oa1 implements da1 {

    /* JADX INFO: renamed from: a */
    public static final b22 f1261a = new b22(3, c22.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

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
                Unit unit = Unit.INSTANCE;
                throw null;
            }
        } while (c22Var.m1780J(obj4) < 0);
        g36.m4025k(c22Var, true, new x12());
        throw null;
    }
}
