package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e04 implements y21, la1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f4016a;

    public e04(AtomicReference atomicReference) {
        this.f4016a = atomicReference;
    }

    @Override // p000.y21
    public final Object emit(Object obj, Continuation continuation) {
        this.f4016a.set((dy3) obj);
        Unit unit = Unit.INSTANCE;
        vz1.getCOROUTINE_SUSPENDED();
        return unit;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof y21) && (obj instanceof la1)) {
            return nz1.m7903b(getFunctionDelegate(), ((la1) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p000.la1
    public final ca1 getFunctionDelegate() {
        return new C2989x6(2, this.f4016a, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
