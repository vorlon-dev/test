package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f64 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f4851a = new AtomicReference(null);

    /* JADX INFO: renamed from: a */
    public final Object m3559a(d64 d64Var) {
        C2891uv c2891uv = new C2891uv(1, uz1.intercepted(d64Var));
        c2891uv.m10478r();
        po5 po5Var = pd6.f13366c;
        while (true) {
            AtomicReference atomicReference = this.f4851a;
            if (atomicReference.compareAndSet(po5Var, c2891uv)) {
                break;
            }
            if (atomicReference.get() != po5Var) {
                c2891uv.resumeWith(Result.m12273constructorimpl(Unit.INSTANCE));
                break;
            }
        }
        Object objM10477q = c2891uv.m10477q();
        vz1.getCOROUTINE_SUSPENDED();
        return objM10477q == vz1.getCOROUTINE_SUSPENDED() ? objM10477q : Unit.INSTANCE;
    }
}
