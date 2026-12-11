package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class c22 implements f12, InterfaceC2813sy {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f1977a = AtomicReferenceFieldUpdater.newUpdater(c22.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f1978b = AtomicReferenceFieldUpdater.newUpdater(c22.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public c22(boolean z) {
        this._state$volatile = z ? AbstractC3062yw.f20063m : AbstractC3062yw.f20062l;
    }

    /* JADX INFO: renamed from: C */
    public static C2769ry m1770C(cb2 cb2Var) {
        while (cb2Var.mo1906g()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = cb2.f2155b;
            cb2 cb2VarM1903d = cb2Var.m1903d();
            if (cb2VarM1903d == null) {
                Object obj = atomicReferenceFieldUpdater.get(cb2Var);
                while (true) {
                    cb2Var = (cb2) obj;
                    if (!cb2Var.mo1906g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(cb2Var);
                }
            } else {
                cb2Var = cb2VarM1903d;
            }
        }
        while (true) {
            cb2Var = cb2Var.m1905f();
            if (!cb2Var.mo1906g()) {
                if (cb2Var instanceof C2769ry) {
                    return (C2769ry) cb2Var;
                }
                if (cb2Var instanceof eu2) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public static String m1771K(Object obj) {
        if (!(obj instanceof w12)) {
            if (obj instanceof dw1) {
                return ((dw1) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof i40 ? "Cancelled" : "Completed";
        }
        w12 w12Var = (w12) obj;
        if (w12Var.m10814d()) {
            return "Cancelling";
        }
        return w12.f18012b.get(w12Var) == 1 ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: L */
    public static CancellationException m1772L(c22 c22Var, Throwable th) {
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new g12(c22Var.mo1787k(), th, c22Var) : cancellationException;
    }

    /* JADX INFO: renamed from: A */
    public final Object m1773A(Object obj) {
        Object objM1781M;
        do {
            objM1781M = m1781M(f1977a.get(this), obj);
            if (objM1781M == AbstractC3062yw.f20057g) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                i40 i40Var = obj instanceof i40 ? (i40) obj : null;
                throw new IllegalStateException(str, i40Var != null ? i40Var.f6952a : null);
            }
        } while (objM1781M == AbstractC3062yw.f20059i);
        return objM1781M;
    }

    /* JADX INFO: renamed from: B */
    public String mo1444B() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: D */
    public final void m1774D(eu2 eu2Var, Throwable th) {
        mo1775E(th);
        eu2Var.m1902c(new b82(4), 4);
        Object obj = cb2.f2154a.get(eu2Var);
        obj.getClass();
        j40 j40Var = null;
        for (cb2 cb2VarM1905f = (cb2) obj; !cb2VarM1905f.equals(eu2Var); cb2VarM1905f = cb2VarM1905f.m1905f()) {
            if ((cb2VarM1905f instanceof t12) && ((t12) cb2VarM1905f).mo3502i()) {
                try {
                    ((t12) cb2VarM1905f).mo3503j(th);
                } catch (Throwable th2) {
                    if (j40Var != null) {
                        dc0.m2966G(j40Var, th2);
                    } else {
                        j40Var = new j40("Exception in completion handler " + cb2VarM1905f + " for " + this, th2, 0);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (j40Var != null) {
            mo1798v(j40Var);
        }
        m1786j(th);
    }

    /* JADX INFO: renamed from: H */
    public final void m1778H(hr0 hr0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        eu2 eu2Var = new eu2();
        Object cw1Var = eu2Var;
        if (!hr0Var.f6753a) {
            cw1Var = new cw1(eu2Var);
        }
        do {
            atomicReferenceFieldUpdater = f1977a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, hr0Var, cw1Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == hr0Var);
    }

    /* JADX INFO: renamed from: I */
    public final void m1779I(t12 t12Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        eu2 eu2Var = new eu2();
        t12Var.getClass();
        cb2.f2155b.set(eu2Var, t12Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = cb2.f2154a;
        atomicReferenceFieldUpdater2.set(eu2Var, t12Var);
        loop0: while (atomicReferenceFieldUpdater2.get(t12Var) == t12Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(t12Var, t12Var, eu2Var)) {
                    eu2Var.m1904e(t12Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(t12Var) == t12Var);
        }
        cb2 cb2VarM1905f = t12Var.m1905f();
        do {
            atomicReferenceFieldUpdater = f1977a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, t12Var, cb2VarM1905f)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == t12Var);
    }

    /* JADX INFO: renamed from: J */
    public final int m1780J(Object obj) {
        boolean z = obj instanceof hr0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1977a;
        if (z) {
            if (((hr0) obj).f6753a) {
                return 0;
            }
            hr0 hr0Var = AbstractC3062yw.f20063m;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, hr0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            mo1777G();
            return 1;
        }
        if (!(obj instanceof cw1)) {
            return 0;
        }
        eu2 eu2Var = ((cw1) obj).f3281a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, eu2Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        mo1777G();
        return 1;
    }

    /* JADX INFO: renamed from: M */
    public final Object m1781M(Object obj, Object obj2) {
        if (!(obj instanceof dw1)) {
            return AbstractC3062yw.f20057g;
        }
        if (((obj instanceof hr0) || (obj instanceof t12)) && !(obj instanceof C2769ry) && !(obj2 instanceof i40)) {
            dw1 dw1Var = (dw1) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1977a;
            Object ew1Var = obj2 instanceof dw1 ? new ew1((dw1) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, dw1Var, ew1Var)) {
                if (atomicReferenceFieldUpdater.get(this) != dw1Var) {
                    return AbstractC3062yw.f20059i;
                }
            }
            mo1775E(null);
            mo1776F(obj2);
            m1789m(dw1Var, obj2);
            return obj2;
        }
        dw1 dw1Var2 = (dw1) obj;
        eu2 eu2VarM1796t = m1796t(dw1Var2);
        if (eu2VarM1796t == null) {
            return AbstractC3062yw.f20059i;
        }
        w12 w12Var = dw1Var2 instanceof w12 ? (w12) dw1Var2 : null;
        if (w12Var == null) {
            w12Var = new w12(eu2VarM1796t, null);
        }
        synchronized (w12Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = w12.f18012b;
            if (atomicIntegerFieldUpdater.get(w12Var) == 1) {
                return AbstractC3062yw.f20057g;
            }
            atomicIntegerFieldUpdater.set(w12Var, 1);
            if (w12Var != dw1Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1977a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, dw1Var2, w12Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != dw1Var2) {
                        return AbstractC3062yw.f20059i;
                    }
                }
            }
            boolean zM10814d = w12Var.m10814d();
            i40 i40Var = obj2 instanceof i40 ? (i40) obj2 : null;
            if (i40Var != null) {
                w12Var.m10812b(i40Var.f6952a);
            }
            Throwable thM10813c = zM10814d ? null : w12Var.m10813c();
            Unit unit = Unit.INSTANCE;
            if (thM10813c != null) {
                m1774D(eu2VarM1796t, thM10813c);
            }
            C2769ry c2769ryM1770C = m1770C(eu2VarM1796t);
            if (c2769ryM1770C != null && m1782N(w12Var, c2769ryM1770C, obj2)) {
                return AbstractC3062yw.f20058h;
            }
            eu2VarM1796t.m1902c(new b82(2), 2);
            C2769ry c2769ryM1770C2 = m1770C(eu2VarM1796t);
            return (c2769ryM1770C2 == null || !m1782N(w12Var, c2769ryM1770C2, obj2)) ? m1791o(w12Var, obj2) : AbstractC3062yw.f20058h;
        }
    }

    /* JADX INFO: renamed from: N */
    public final boolean m1782N(w12 w12Var, C2769ry c2769ry, Object obj) {
        while (g36.m4025k(c2769ry.f15076e, false, new v12(this, w12Var, c2769ry, obj)) == hu2.f6807a) {
            c2769ry = m1770C(c2769ry);
            if (c2769ry == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.f12
    public final InterfaceC2721qy attachChild(InterfaceC2813sy interfaceC2813sy) {
        C2769ry c2769ry = new C2769ry(interfaceC2813sy);
        c2769ry.f15792d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1977a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof hr0) {
                hr0 hr0Var = (hr0) obj;
                if (hr0Var.f6753a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c2769ry)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                m1778H(hr0Var);
            } else {
                boolean z = obj instanceof dw1;
                hu2 hu2Var = hu2.f6807a;
                Throwable thM10813c = null;
                if (!z) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    i40 i40Var = obj2 instanceof i40 ? (i40) obj2 : null;
                    c2769ry.mo3503j(i40Var != null ? i40Var.f6952a : null);
                    return hu2Var;
                }
                eu2 eu2VarMo2801a = ((dw1) obj).mo2801a();
                if (eu2VarMo2801a != null) {
                    if (eu2VarMo2801a.m1902c(c2769ry, 7)) {
                        break;
                    }
                    boolean zM1902c = eu2VarMo2801a.m1902c(c2769ry, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof w12) {
                        thM10813c = ((w12) obj3).m10813c();
                    } else {
                        i40 i40Var2 = obj3 instanceof i40 ? (i40) obj3 : null;
                        if (i40Var2 != null) {
                            thM10813c = i40Var2.f6952a;
                        }
                    }
                    c2769ry.mo3503j(thM10813c);
                    if (zM1902c) {
                        break;
                    }
                    return hu2Var;
                }
                m1779I((t12) obj);
            }
        }
        return c2769ry;
    }

    @Override // p000.f12
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new g12(mo1787k(), null, this);
        }
        mo1785i(cancellationException);
    }

    /* JADX INFO: renamed from: f */
    public void mo1240f(Object obj) {
        mo1239e(obj);
    }

    @Override // p000.fa0
    public final Object fold(Object obj, ba1 ba1Var) {
        return ba1Var.invoke(obj, this);
    }

    /* JADX INFO: renamed from: g */
    public final Object m1783g(Continuation continuation) throws Throwable {
        Object obj;
        do {
            obj = f1977a.get(this);
            if (!(obj instanceof dw1)) {
                if (obj instanceof i40) {
                    throw ((i40) obj).f6952a;
                }
                return AbstractC3062yw.m11767A(obj);
            }
        } while (m1780J(obj) < 0);
        u12 u12Var = new u12(uz1.intercepted(continuation), this);
        u12Var.m10478r();
        u12Var.m10481u(new C2630ov(g36.m4025k(this, true, new pn0(u12Var, 3)), 2));
        Object objM10477q = u12Var.m10477q();
        if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
            continuation.getClass();
        }
        return objM10477q;
    }

    @Override // p000.fa0
    public final da0 get(ea0 ea0Var) {
        return rl5.m9594i(this, ea0Var);
    }

    @Override // p000.f12
    public final CancellationException getCancellationException() {
        Object obj = f1977a.get(this);
        if (!(obj instanceof w12)) {
            if (!(obj instanceof dw1)) {
                return obj instanceof i40 ? m1772L(this, ((i40) obj).f6952a) : new g12(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            ff0.m3611f(this, "Job is still new or active: ");
            return null;
        }
        Throwable thM10813c = ((w12) obj).m10813c();
        if (thM10813c == null) {
            ff0.m3611f(this, "Job is still new or active: ");
            return null;
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = thM10813c instanceof CancellationException ? (CancellationException) thM10813c : null;
        return cancellationException == null ? new g12(strConcat, thM10813c, this) : cancellationException;
    }

    @Override // p000.f12
    public final qw3 getChildren() {
        return new C2561ne(new y12(this, null, 0), 2);
    }

    public Object getCompleted() {
        return m1792p();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object obj = f1977a.get(this);
        if (obj instanceof dw1) {
            C0522cg.m1953m("This job has not completed yet");
            return null;
        }
        i40 i40Var = obj instanceof i40 ? (i40) obj : null;
        if (i40Var != null) {
            return i40Var.f6952a;
        }
        return null;
    }

    @Override // p000.da0
    public final ea0 getKey() {
        return xp0.f19105d;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r0
  0x003e: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x004f, B:26:0x005c, B:31:0x0064, B:33:0x006d, B:34:0x0071), top: B:78:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0064 A[Catch: all -> 0x0062, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x004f, B:26:0x005c, B:31:0x0064, B:33:0x006d, B:34:0x0071), top: B:78:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x006d A[Catch: all -> 0x0062, TryCatch #0 {, blocks: (B:24:0x004f, B:26:0x005c, B:31:0x0064, B:33:0x006d, B:34:0x0071), top: B:78:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:78:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[LOOP:2: B:53:0x00af->B:95:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0042, please report this as an issue */
    /* JADX INFO: renamed from: h */
    public final boolean m1784h(Object obj) {
        Throwable thM1790n;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        Throwable thM10813c;
        po5 po5Var;
        dw1 dw1Var;
        eu2 eu2VarM1796t;
        w12 w12Var;
        Object objM1781M;
        Object objM1781M2 = AbstractC3062yw.f20057g;
        if (mo1795s()) {
            do {
                Object obj3 = f1977a.get(this);
                if (obj3 instanceof dw1) {
                    if (obj3 instanceof w12) {
                        if (w12.f18012b.get((w12) obj3) == 1) {
                        }
                    }
                    objM1781M2 = m1781M(obj3, new i40(m1790n(obj), false));
                }
                objM1781M2 = AbstractC3062yw.f20057g;
                break;
            } while (objM1781M2 == AbstractC3062yw.f20059i);
            if (objM1781M2 != AbstractC3062yw.f20058h) {
                if (objM1781M2 == AbstractC3062yw.f20057g) {
                    thM1790n = null;
                    loop1: while (true) {
                        atomicReferenceFieldUpdater = f1977a;
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof w12) {
                            synchronized (obj2) {
                                if (w12.f18014d.get((w12) obj2) == AbstractC3062yw.f20061k) {
                                    po5Var = AbstractC3062yw.f20060j;
                                } else {
                                    boolean zM10814d = ((w12) obj2).m10814d();
                                    if (thM1790n == null) {
                                        thM1790n = m1790n(obj);
                                    }
                                    ((w12) obj2).m10812b(thM1790n);
                                    thM10813c = zM10814d ? null : ((w12) obj2).m10813c();
                                    if (thM10813c != null) {
                                        m1774D(((w12) obj2).f18015a, thM10813c);
                                    }
                                    po5Var = AbstractC3062yw.f20057g;
                                }
                            }
                        } else if (obj2 instanceof dw1) {
                            if (thM1790n == null) {
                                thM1790n = m1790n(obj);
                            }
                            dw1Var = (dw1) obj2;
                            if (dw1Var.isActive()) {
                                eu2VarM1796t = m1796t(dw1Var);
                                if (eu2VarM1796t == null) {
                                    continue;
                                } else {
                                    w12Var = new w12(eu2VarM1796t, thM1790n);
                                    while (true) {
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, dw1Var, w12Var)) {
                                            m1774D(eu2VarM1796t, thM1790n);
                                            po5Var = AbstractC3062yw.f20057g;
                                        } else if (atomicReferenceFieldUpdater.get(this) != dw1Var) {
                                        }
                                    }
                                }
                            } else {
                                objM1781M = m1781M(obj2, new i40(thM1790n, false));
                                if (objM1781M != AbstractC3062yw.f20057g) {
                                    ff0.m3611f(obj2, "Cannot happen in ");
                                    return false;
                                }
                                if (objM1781M != AbstractC3062yw.f20059i) {
                                    objM1781M2 = objM1781M;
                                    break;
                                }
                            }
                        } else {
                            po5Var = AbstractC3062yw.f20060j;
                        }
                        objM1781M2 = po5Var;
                        break;
                    }
                }
                if (objM1781M2 != AbstractC3062yw.f20057g && objM1781M2 != AbstractC3062yw.f20058h) {
                    if (objM1781M2 == AbstractC3062yw.f20060j) {
                        return false;
                    }
                    mo1239e(objM1781M2);
                    return true;
                }
            }
        } else {
            if (objM1781M2 == AbstractC3062yw.f20057g) {
                thM1790n = null;
                loop1: while (true) {
                    atomicReferenceFieldUpdater = f1977a;
                    obj2 = atomicReferenceFieldUpdater.get(this);
                    if (obj2 instanceof w12) {
                        synchronized (obj2) {
                            if (w12.f18014d.get((w12) obj2) == AbstractC3062yw.f20061k) {
                                po5Var = AbstractC3062yw.f20060j;
                            } else {
                                boolean zM10814d2 = ((w12) obj2).m10814d();
                                if (thM1790n == null) {
                                    thM1790n = m1790n(obj);
                                }
                                ((w12) obj2).m10812b(thM1790n);
                                if (zM10814d2) {
                                }
                                if (thM10813c != null) {
                                    m1774D(((w12) obj2).f18015a, thM10813c);
                                }
                                po5Var = AbstractC3062yw.f20057g;
                            }
                        }
                    } else if (obj2 instanceof dw1) {
                        if (thM1790n == null) {
                            thM1790n = m1790n(obj);
                        }
                        dw1Var = (dw1) obj2;
                        if (dw1Var.isActive()) {
                            eu2VarM1796t = m1796t(dw1Var);
                            if (eu2VarM1796t == null) {
                                continue;
                            } else {
                                w12Var = new w12(eu2VarM1796t, thM1790n);
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, dw1Var, w12Var)) {
                                        m1774D(eu2VarM1796t, thM1790n);
                                        po5Var = AbstractC3062yw.f20057g;
                                    } else if (atomicReferenceFieldUpdater.get(this) != dw1Var) {
                                    }
                                }
                            }
                        } else {
                            objM1781M = m1781M(obj2, new i40(thM1790n, false));
                            if (objM1781M != AbstractC3062yw.f20057g) {
                                ff0.m3611f(obj2, "Cannot happen in ");
                                return false;
                            }
                            if (objM1781M != AbstractC3062yw.f20059i) {
                                objM1781M2 = objM1781M;
                                break;
                            }
                        }
                    } else {
                        po5Var = AbstractC3062yw.f20060j;
                    }
                    objM1781M2 = po5Var;
                    break;
                }
            }
            if (objM1781M2 != AbstractC3062yw.f20057g) {
                if (objM1781M2 == AbstractC3062yw.f20060j) {
                    return false;
                }
                mo1239e(objM1781M2);
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public void mo1785i(CancellationException cancellationException) {
        m1784h(cancellationException);
    }

    @Override // p000.f12
    public final on0 invokeOnCompletion(boolean z, boolean z2, n91 n91Var) {
        return m1800x(z2, z ? new f02(n91Var) : new pn0(n91Var, 1));
    }

    @Override // p000.f12
    public boolean isActive() {
        Object obj = f1977a.get(this);
        return (obj instanceof dw1) && ((dw1) obj).isActive();
    }

    @Override // p000.f12
    public final boolean isCancelled() {
        Object obj = f1977a.get(this);
        if (obj instanceof i40) {
            return true;
        }
        return (obj instanceof w12) && ((w12) obj).m10814d();
    }

    @Override // p000.f12
    public final boolean isCompleted() {
        return !(f1977a.get(this) instanceof dw1);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1786j(Throwable th) {
        if (mo1241y()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        InterfaceC2721qy interfaceC2721qy = (InterfaceC2721qy) f1978b.get(this);
        if (interfaceC2721qy == null || interfaceC2721qy == hu2.f6807a) {
            return z;
        }
        return interfaceC2721qy.mo4566b(th) || z;
    }

    @Override // p000.f12
    public final Object join(Continuation continuation) {
        Object obj;
        do {
            obj = f1977a.get(this);
            if (!(obj instanceof dw1)) {
                g36.m4019e(continuation.getContext());
                return Unit.INSTANCE;
            }
        } while (m1780J(obj) < 0);
        C2891uv c2891uv = new C2891uv(1, uz1.intercepted(continuation));
        c2891uv.m10478r();
        c2891uv.m10481u(new C2630ov(g36.m4025k(this, true, new C2677py(c2891uv, 1)), 2));
        Object objM10477q = c2891uv.m10477q();
        if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
            continuation.getClass();
        }
        if (objM10477q != vz1.getCOROUTINE_SUSPENDED()) {
            objM10477q = Unit.INSTANCE;
        }
        return objM10477q == vz1.getCOROUTINE_SUSPENDED() ? objM10477q : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: k */
    public String mo1787k() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: l */
    public boolean mo1788l(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m1784h(th) && mo1794r();
    }

    /* JADX INFO: renamed from: m */
    public final void m1789m(dw1 dw1Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1978b;
        InterfaceC2721qy interfaceC2721qy = (InterfaceC2721qy) atomicReferenceFieldUpdater.get(this);
        if (interfaceC2721qy != null) {
            interfaceC2721qy.dispose();
            atomicReferenceFieldUpdater.set(this, hu2.f6807a);
        }
        j40 j40Var = null;
        i40 i40Var = obj instanceof i40 ? (i40) obj : null;
        Throwable th = i40Var != null ? i40Var.f6952a : null;
        if (dw1Var instanceof t12) {
            try {
                ((t12) dw1Var).mo3503j(th);
                return;
            } catch (Throwable th2) {
                mo1798v(new j40("Exception in completion handler " + dw1Var + " for " + this, th2, 0));
                return;
            }
        }
        eu2 eu2VarMo2801a = dw1Var.mo2801a();
        if (eu2VarMo2801a != null) {
            eu2VarMo2801a.m1902c(new b82(1), 1);
            Object obj2 = cb2.f2154a.get(eu2VarMo2801a);
            obj2.getClass();
            for (cb2 cb2VarM1905f = (cb2) obj2; !cb2VarM1905f.equals(eu2VarMo2801a); cb2VarM1905f = cb2VarM1905f.m1905f()) {
                if (cb2VarM1905f instanceof t12) {
                    try {
                        ((t12) cb2VarM1905f).mo3503j(th);
                    } catch (Throwable th3) {
                        if (j40Var != null) {
                            dc0.m2966G(j40Var, th3);
                        } else {
                            j40Var = new j40("Exception in completion handler " + cb2VarM1905f + " for " + this, th3, 0);
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
            }
            if (j40Var != null) {
                mo1798v(j40Var);
            }
        }
    }

    @Override // p000.fa0
    public final fa0 minusKey(ea0 ea0Var) {
        return rl5.m9598r(this, ea0Var);
    }

    /* JADX INFO: renamed from: n */
    public final Throwable m1790n(Object obj) {
        Throwable thM10813c;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        c22 c22Var = (c22) obj;
        Object obj2 = f1977a.get(c22Var);
        if (obj2 instanceof w12) {
            thM10813c = ((w12) obj2).m10813c();
        } else if (obj2 instanceof i40) {
            thM10813c = ((i40) obj2).f6952a;
        } else {
            if (obj2 instanceof dw1) {
                ff0.m3611f(obj2, "Cannot be cancelling child in this state: ");
                return null;
            }
            thM10813c = null;
        }
        CancellationException cancellationException = thM10813c instanceof CancellationException ? (CancellationException) thM10813c : null;
        return cancellationException == null ? new g12("Parent job is ".concat(m1771K(obj2)), thM10813c, c22Var) : cancellationException;
    }

    /* JADX INFO: renamed from: o */
    public final Object m1791o(w12 w12Var, Object obj) {
        boolean zM10814d;
        Throwable thM1793q;
        i40 i40Var = obj instanceof i40 ? (i40) obj : null;
        Throwable th = i40Var != null ? i40Var.f6952a : null;
        synchronized (w12Var) {
            zM10814d = w12Var.m10814d();
            ArrayList<Throwable> arrayListM10815e = w12Var.m10815e(th);
            thM1793q = m1793q(w12Var, arrayListM10815e);
            if (thM1793q != null && arrayListM10815e.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListM10815e.size()));
                for (Throwable th2 : arrayListM10815e) {
                    if (th2 != thM1793q && th2 != thM1793q && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        dc0.m2966G(thM1793q, th2);
                    }
                }
            }
        }
        if (thM1793q != null && thM1793q != th) {
            obj = new i40(thM1793q, false);
        }
        if (thM1793q != null && (m1786j(thM1793q) || mo1797u(thM1793q))) {
            obj.getClass();
            i40.f6951b.compareAndSet((i40) obj, 0, 1);
        }
        if (!zM10814d) {
            mo1775E(thM1793q);
        }
        mo1776F(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1977a;
        Object ew1Var = obj instanceof dw1 ? new ew1((dw1) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, w12Var, ew1Var) && atomicReferenceFieldUpdater.get(this) == w12Var) {
        }
        m1789m(w12Var, obj);
        return obj;
    }

    /* JADX INFO: renamed from: p */
    public final Object m1792p() throws Throwable {
        Object obj = f1977a.get(this);
        if (obj instanceof dw1) {
            C0522cg.m1953m("This job has not completed yet");
            return null;
        }
        if (obj instanceof i40) {
            throw ((i40) obj).f6952a;
        }
        return AbstractC3062yw.m11767A(obj);
    }

    @Override // p000.fa0
    public final fa0 plus(fa0 fa0Var) {
        return rl5.m9600t(this, fa0Var);
    }

    /* JADX INFO: renamed from: q */
    public final Throwable m1793q(w12 w12Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (w12Var.m10814d()) {
                return new g12(mo1787k(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof af4) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof af4)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* JADX INFO: renamed from: r */
    public boolean mo1794r() {
        return true;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo1795s() {
        return this instanceof e40;
    }

    @Override // p000.f12
    public final boolean start() {
        int iM1780J;
        do {
            iM1780J = m1780J(f1977a.get(this));
            if (iM1780J == 0) {
                return false;
            }
        } while (iM1780J != 1);
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final eu2 m1796t(dw1 dw1Var) {
        eu2 eu2VarMo2801a = dw1Var.mo2801a();
        if (eu2VarMo2801a != null) {
            return eu2VarMo2801a;
        }
        if (dw1Var instanceof hr0) {
            return new eu2();
        }
        if (dw1Var instanceof t12) {
            m1779I((t12) dw1Var);
            return null;
        }
        ff0.m3611f(dw1Var, "State should have list: ");
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo1444B() + '{' + m1771K(f1977a.get(this)) + '}');
        sb.append('@');
        sb.append(lh0.m7241z(this));
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public boolean mo1797u(Throwable th) {
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final void m1799w(f12 f12Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1978b;
        hu2 hu2Var = hu2.f6807a;
        if (f12Var == null) {
            atomicReferenceFieldUpdater.set(this, hu2Var);
            return;
        }
        f12Var.start();
        InterfaceC2721qy interfaceC2721qyAttachChild = f12Var.attachChild(this);
        atomicReferenceFieldUpdater.set(this, interfaceC2721qyAttachChild);
        if (isCompleted()) {
            interfaceC2721qyAttachChild.dispose();
            atomicReferenceFieldUpdater.set(this, hu2Var);
        }
    }

    /* JADX INFO: renamed from: x */
    public final on0 m1800x(boolean z, t12 t12Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z2;
        boolean zM1902c;
        t12Var.f15792d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f1977a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj instanceof hr0;
            hu2 hu2Var = hu2.f6807a;
            z2 = true;
            if (!z3) {
                if (!(obj instanceof dw1)) {
                    z2 = false;
                    break;
                }
                dw1 dw1Var = (dw1) obj;
                eu2 eu2VarMo2801a = dw1Var.mo2801a();
                if (eu2VarMo2801a == null) {
                    m1779I((t12) obj);
                } else {
                    if (t12Var.mo3502i()) {
                        w12 w12Var = dw1Var instanceof w12 ? (w12) dw1Var : null;
                        Throwable thM10813c = w12Var != null ? w12Var.m10813c() : null;
                        if (thM10813c == null) {
                            zM1902c = eu2VarMo2801a.m1902c(t12Var, 5);
                        } else if (z) {
                            t12Var.mo3503j(thM10813c);
                            return hu2Var;
                        }
                    } else {
                        zM1902c = eu2VarMo2801a.m1902c(t12Var, 1);
                    }
                    if (zM1902c) {
                        break;
                    }
                }
            } else {
                hr0 hr0Var = (hr0) obj;
                if (hr0Var.f6753a) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, t12Var)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    m1778H(hr0Var);
                }
            }
            return hu2Var;
        }
        if (z2) {
            return t12Var;
        }
        if (z) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            i40 i40Var = obj2 instanceof i40 ? (i40) obj2 : null;
            t12Var.mo3503j(i40Var != null ? i40Var.f6952a : null);
        }
        return hu2Var;
    }

    /* JADX INFO: renamed from: y */
    public boolean mo1241y() {
        return this instanceof C2927vp;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m1801z(Object obj) {
        Object objM1781M;
        do {
            objM1781M = m1781M(f1977a.get(this), obj);
            if (objM1781M == AbstractC3062yw.f20057g) {
                return false;
            }
            if (objM1781M == AbstractC3062yw.f20058h) {
                return true;
            }
        } while (objM1781M == AbstractC3062yw.f20059i);
        mo1239e(objM1781M);
        return true;
    }

    /* JADX INFO: renamed from: G */
    public void mo1777G() {
    }

    @Override // p000.f12
    public final on0 invokeOnCompletion(n91 n91Var) {
        return m1800x(true, new pn0(n91Var, 1));
    }

    /* JADX INFO: renamed from: E */
    public void mo1775E(Throwable th) {
    }

    /* JADX INFO: renamed from: F */
    public void mo1776F(Object obj) {
    }

    /* JADX INFO: renamed from: e */
    public void mo1239e(Object obj) {
    }

    /* JADX INFO: renamed from: v */
    public void mo1798v(j40 j40Var) {
        throw j40Var;
    }
}
