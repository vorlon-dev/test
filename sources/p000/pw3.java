package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pw3 implements y21 {

    /* JADX INFO: renamed from: a */
    public final nw3 f13732a;

    public pw3(pg3 pg3Var) {
        this.f13732a = pg3Var;
    }

    @Override // p000.y21
    public final Object emit(Object obj, Continuation continuation) {
        Object objSend = this.f13732a.send(obj, continuation);
        return objSend == vz1.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }
}
