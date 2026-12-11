package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nx4 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11442b = AtomicReferenceFieldUpdater.newUpdater(nx4.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11443c = AtomicIntegerFieldUpdater.newUpdater(nx4.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11444d = AtomicIntegerFieldUpdater.newUpdater(nx4.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11445e = AtomicIntegerFieldUpdater.newUpdater(nx4.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceArray f11446a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* JADX INFO: renamed from: a */
    public final mc4 m7888a(mc4 mc4Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11443c;
        if (atomicIntegerFieldUpdater.get(this) - f11444d.get(this) == 127) {
            return mc4Var;
        }
        if (mc4Var.f10491b) {
            f11445e.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f11446a;
            if (atomicReferenceArray.get(i) == null) {
                atomicReferenceArray.lazySet(i, mc4Var);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* JADX INFO: renamed from: b */
    public final mc4 m7889b() {
        mc4 mc4Var;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11444d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - f11443c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (mc4Var = (mc4) this.f11446a.getAndSet(i2, null)) != null) {
                if (mc4Var.f10491b) {
                    f11445e.decrementAndGet(this);
                }
                return mc4Var;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final mc4 m7890c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.f11446a;
        mc4 mc4Var = (mc4) atomicReferenceArray.get(i2);
        if (mc4Var != null && mc4Var.f10491b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, mc4Var, null)) {
                if (atomicReferenceArray.get(i2) != mc4Var) {
                }
            }
            if (z) {
                f11445e.decrementAndGet(this);
            }
            return mc4Var;
        }
        return null;
    }
}
