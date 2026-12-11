package p000;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: p0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2636p0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m8714a(Unsafe unsafe, AbstractC2856u0 abstractC2856u0, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC2856u0, j, obj, obj2)) {
            if (unsafe.getObject(abstractC2856u0, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
