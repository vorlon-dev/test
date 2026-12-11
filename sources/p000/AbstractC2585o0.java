package p000;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: o0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2585o0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m7936a(Unsafe unsafe, AbstractC2856u0 abstractC2856u0, long j, C1293d0 c1293d0, C1293d0 c1293d1) {
        while (!unsafe.compareAndSwapObject(abstractC2856u0, j, c1293d0, c1293d1)) {
            if (unsafe.getObject(abstractC2856u0, j) != c1293d0) {
                return false;
            }
        }
        return true;
    }
}
