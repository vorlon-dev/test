package p000;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gb2 {
    public static final eb2 Companion = new eb2();

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5737e = AtomicReferenceFieldUpdater.newUpdater(gb2.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f5738f = AtomicLongFieldUpdater.newUpdater(gb2.class, "_state$volatile");

    /* JADX INFO: renamed from: g */
    public static final po5 f5739g = new po5("REMOVE_FROZEN", 5);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a */
    public final int f5740a;

    /* JADX INFO: renamed from: b */
    public final boolean f5741b;

    /* JADX INFO: renamed from: c */
    public final int f5742c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f5743d;

    public gb2(int i, boolean z) {
        this.f5740a = i;
        this.f5741b = z;
        int i2 = i - 1;
        this.f5742c = i2;
        this.f5743d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            C0522cg.m1953m("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        C0522cg.m1953m("Check failed.");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m4109a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f5738f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                Companion.getClass();
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.f5742c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = this.f5741b;
            AtomicReferenceArray atomicReferenceArray = this.f5743d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                Companion.getClass();
                gb2 gb2Var = this;
                if (f5738f.compareAndSet(gb2Var, j, ((-1152921503533105153L) & j) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    gb2 gb2VarM4111c = gb2Var;
                    while ((atomicLongFieldUpdater.get(gb2VarM4111c) & 1152921504606846976L) != 0) {
                        gb2VarM4111c = gb2VarM4111c.m4111c();
                        AtomicReferenceArray atomicReferenceArray2 = gb2VarM4111c.f5743d;
                        int i4 = gb2VarM4111c.f5742c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof fb2) && ((fb2) obj2).f4926a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            gb2VarM4111c = null;
                        }
                        if (gb2VarM4111c == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = gb2Var;
            } else {
                int i5 = this.f5740a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4110b() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f5738f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            gb2 gb2Var = this;
            if (atomicLongFieldUpdater.compareAndSet(gb2Var, j, 2305843009213693952L | j)) {
                return true;
            }
            this = gb2Var;
        }
    }

    /* JADX INFO: renamed from: c */
    public final gb2 m4111c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        gb2 gb2Var;
        while (true) {
            atomicLongFieldUpdater = f5738f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                gb2Var = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            gb2Var = this;
            if (atomicLongFieldUpdater.compareAndSet(gb2Var, j, j2)) {
                j = j2;
                break;
            }
            this = gb2Var;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5737e;
            gb2 gb2Var2 = (gb2) atomicReferenceFieldUpdater.get(gb2Var);
            if (gb2Var2 != null) {
                return gb2Var2;
            }
            gb2 gb2Var3 = new gb2(gb2Var.f5740a * 2, gb2Var.f5741b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = gb2Var.f5742c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object fb2Var = gb2Var.f5743d.get(i4);
                if (fb2Var == null) {
                    fb2Var = new fb2(i);
                }
                gb2Var3.f5743d.set(gb2Var3.f5742c & i, fb2Var);
                i++;
            }
            Companion.getClass();
            atomicLongFieldUpdater.set(gb2Var3, (-1152921504606846977L) & j);
            while (!atomicReferenceFieldUpdater.compareAndSet(gb2Var, null, gb2Var3) && atomicReferenceFieldUpdater.get(gb2Var) == null) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final Object m4112d() {
        gb2 gb2VarM4111c = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f5738f;
            long j = atomicLongFieldUpdater.get(gb2VarM4111c);
            if ((j & 1152921504606846976L) != 0) {
                return f5739g;
            }
            int i = (int) (j & 1073741823);
            int i2 = gb2VarM4111c.f5742c;
            int i3 = i & i2;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i2) != i3) {
                AtomicReferenceArray atomicReferenceArray = gb2VarM4111c.f5743d;
                Object obj = atomicReferenceArray.get(i3);
                boolean z = gb2VarM4111c.f5741b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof fb2)) {
                    Companion.getClass();
                    long j2 = (i + 1) & 1073741823;
                    if (f5738f.compareAndSet(gb2VarM4111c, j, (j & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i3, null);
                        return obj;
                    }
                    gb2VarM4111c = this;
                    if (z) {
                        while (true) {
                            long j3 = atomicLongFieldUpdater.get(gb2VarM4111c);
                            int i4 = (int) (j3 & 1073741823);
                            if ((j3 & 1152921504606846976L) != 0) {
                                gb2VarM4111c = gb2VarM4111c.m4111c();
                            } else {
                                Companion.getClass();
                                gb2 gb2Var = gb2VarM4111c;
                                if (f5738f.compareAndSet(gb2Var, j3, (j3 & (-1073741824)) | j2)) {
                                    gb2Var.f5743d.set(i4 & gb2Var.f5742c, null);
                                    gb2VarM4111c = null;
                                } else {
                                    gb2VarM4111c = gb2Var;
                                }
                            }
                            if (gb2VarM4111c == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
