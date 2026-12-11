package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e40 extends c22 implements d40 {
    /* JADX INFO: renamed from: O */
    public final boolean m3297O(Throwable th) {
        return m1801z(new i40(th, false));
    }

    @Override // p000.lk0
    public final Object await(Continuation continuation) throws Throwable {
        Object objM1783g = m1783g(continuation);
        vz1.getCOROUTINE_SUSPENDED();
        return objM1783g;
    }
}
