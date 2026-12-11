package p000;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: renamed from: k7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2403k7 extends AbstractC2503m0 {

    /* JADX INFO: renamed from: y */
    public static final oq4 f8983y;

    /* JADX INFO: renamed from: z */
    public static final f62 f8984z = new f62(AbstractC2403k7.class);

    /* JADX INFO: renamed from: w */
    public volatile Set f8985w;

    /* JADX INFO: renamed from: x */
    public volatile int f8986x;

    static {
        Throwable th;
        oq4 c2355j7;
        try {
            c2355j7 = new C1559i7(AtomicReferenceFieldUpdater.newUpdater(AbstractC2403k7.class, Set.class, "w"), AtomicIntegerFieldUpdater.newUpdater(AbstractC2403k7.class, "x"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            c2355j7 = new C2355j7();
        }
        f8983y = c2355j7;
        if (th != null) {
            f8984z.m3558a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
