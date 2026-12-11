package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class kw3 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9504b = AtomicReferenceFieldUpdater.newUpdater(kw3.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicLongFieldUpdater f9505c = AtomicLongFieldUpdater.newUpdater(kw3.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9506d = AtomicReferenceFieldUpdater.newUpdater(kw3.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f9507e = AtomicLongFieldUpdater.newUpdater(kw3.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f9508f = AtomicIntegerFieldUpdater.newUpdater(kw3.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a */
    public final C2849tv f9509a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public kw3() {
        mw3 mw3Var = new mw3(0L, null, 2);
        this.head$volatile = mw3Var;
        this.tail$volatile = mw3Var;
        this._availablePermits$volatile = 1;
        this.f9509a = new C2849tv(this, 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m6939a(er2 er2Var) throws zm0 {
        Object objM11648k;
        long j;
        mw3 mw3Var;
        while (true) {
            int andDecrement = f9508f.getAndDecrement(this);
            if (andDecrement <= 1) {
                da1 da1Var = this.f9509a;
                if (andDecrement > 0) {
                    er2Var.mo3441c(Unit.INSTANCE, da1Var);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9506d;
                mw3 mw3Var2 = (mw3) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f9507e.getAndIncrement(this);
                iw3 iw3Var = iw3.f7576a;
                long j2 = andIncrement / ((long) lw3.f10234f);
                while (true) {
                    objM11648k = yk3.m11648k(mw3Var2, j2, iw3Var);
                    if (jd1.m6412R(objM11648k)) {
                        j = andIncrement;
                        break;
                    }
                    zv3 zv3VarM6408L = jd1.m6408L(objM11648k);
                    while (true) {
                        zv3 zv3Var = (zv3) atomicReferenceFieldUpdater.get(this);
                        mw3Var = mw3Var2;
                        j = andIncrement;
                        if (zv3Var.f20778c >= zv3VarM6408L.f20778c) {
                            break;
                        }
                        if (!zv3VarM6408L.m12090j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, zv3Var, zv3VarM6408L)) {
                                if (!zv3Var.m12088f()) {
                                    break;
                                }
                                zv3Var.m1843e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == zv3Var);
                        if (zv3VarM6408L.m12088f()) {
                            zv3VarM6408L.m1843e();
                        }
                        mw3Var2 = mw3Var;
                        andIncrement = j;
                    }
                    mw3Var2 = mw3Var;
                    andIncrement = j;
                }
                mw3 mw3Var3 = (mw3) jd1.m6408L(objM11648k);
                AtomicReferenceArray atomicReferenceArray = mw3Var3.f10848e;
                int i = (int) (j % ((long) lw3.f10234f));
                do {
                    if (atomicReferenceArray.compareAndSet(i, null, er2Var)) {
                        er2Var.mo3440b(mw3Var3, i);
                        return;
                    }
                } while (atomicReferenceArray.get(i) == null);
                po5 po5Var = lw3.f10230b;
                po5 po5Var2 = lw3.f10231c;
                do {
                    if (atomicReferenceArray.compareAndSet(i, po5Var, po5Var2)) {
                        er2Var.mo3441c(Unit.INSTANCE, da1Var);
                        return;
                    }
                } while (atomicReferenceArray.get(i) == po5Var);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX INFO: renamed from: b */
    public final void m6940b() {
        boolean z;
        int i;
        Object objM11648k;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9508f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z = true;
            if (andIncrement >= 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
                xh2.m11305k("The number of released permits cannot be greater than 1");
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9504b;
            mw3 mw3Var = (mw3) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f9505c.getAndIncrement(this);
            long j = andIncrement2 / ((long) lw3.f10234f);
            jw3 jw3Var = jw3.f8756a;
            while (true) {
                objM11648k = yk3.m11648k(mw3Var, j, jw3Var);
                if (!jd1.m6412R(objM11648k)) {
                    zv3 zv3VarM6408L = jd1.m6408L(objM11648k);
                    while (true) {
                        zv3 zv3Var = (zv3) atomicReferenceFieldUpdater.get(this);
                        if (zv3Var.f20778c >= zv3VarM6408L.f20778c) {
                            break;
                        }
                        if (!zv3VarM6408L.m12090j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, zv3Var, zv3VarM6408L)) {
                                if (!zv3Var.m12088f()) {
                                    break;
                                }
                                zv3Var.m1843e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == zv3Var);
                        if (zv3VarM6408L.m12088f()) {
                            zv3VarM6408L.m1843e();
                        }
                    }
                } else {
                    break;
                }
            }
            mw3 mw3Var2 = (mw3) jd1.m6408L(objM11648k);
            AtomicReferenceArray atomicReferenceArray = mw3Var2.f10848e;
            mw3Var2.m1840b();
            boolean z2 = false;
            if (mw3Var2.f20778c <= j) {
                int i2 = (int) (andIncrement2 % ((long) lw3.f10234f));
                Object andSet = atomicReferenceArray.getAndSet(i2, lw3.f10230b);
                if (andSet == null) {
                    int i3 = lw3.f10229a;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i3) {
                            po5 po5Var = lw3.f10230b;
                            po5 po5Var2 = lw3.f10232d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i2, po5Var, po5Var2)) {
                                    z2 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i2) == po5Var);
                            z = true ^ z2;
                            break;
                        }
                        if (atomicReferenceArray.get(i2) == lw3.f10231c) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                } else if (andSet == lw3.f10233e) {
                    z = false;
                } else {
                    if (!(andSet instanceof InterfaceC2810sv)) {
                        ff0.m3611f(andSet, "unexpected: ");
                        return;
                    }
                    InterfaceC2810sv interfaceC2810sv = (InterfaceC2810sv) andSet;
                    po5 po5VarMo3439a = interfaceC2810sv.mo3439a(Unit.INSTANCE, this.f9509a);
                    if (po5VarMo3439a != null) {
                        interfaceC2810sv.mo3442d(po5VarMo3439a);
                    } else {
                        z = false;
                    }
                }
            } else {
                z = false;
            }
        } while (!z);
    }
}
