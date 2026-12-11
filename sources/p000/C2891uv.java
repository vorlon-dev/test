package p000;

import androidx.media3.common.C0104C;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: uv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class C2891uv extends cn0 implements InterfaceC2810sv, ra0, mt4 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f17261f = AtomicIntegerFieldUpdater.newUpdater(C2891uv.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f17262v = AtomicReferenceFieldUpdater.newUpdater(C2891uv.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f17263w = AtomicReferenceFieldUpdater.newUpdater(C2891uv.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d */
    public final Continuation f17264d;

    /* JADX INFO: renamed from: e */
    public final fa0 f17265e;

    public C2891uv(int i, Continuation continuation) {
        super(i);
        this.f17264d = continuation;
        this.f17265e = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C2903v5.f17469a;
    }

    /* JADX INFO: renamed from: B */
    public static Object m10468B(ku2 ku2Var, Object obj, int i, da1 da1Var) {
        if (obj instanceof i40) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (da1Var != null || (ku2Var instanceof InterfaceC2674pv)) {
            return new g40(obj, ku2Var instanceof InterfaceC2674pv ? (InterfaceC2674pv) ku2Var : null, da1Var, (Throwable) null, 16);
        }
        return obj;
    }

    /* JADX INFO: renamed from: w */
    public static void m10469w(ku2 ku2Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + ku2Var + ", already has " + obj).toString());
    }

    /* JADX INFO: renamed from: A */
    public final void m10470A(ha0 ha0Var, Unit unit) throws zm0 {
        Continuation continuation = this.f17264d;
        an0 an0Var = continuation instanceof an0 ? (an0) continuation : null;
        m10484z(unit, (an0Var != null ? an0Var.f438d : null) == ha0Var ? 4 : this.f2360c, null);
    }

    /* JADX INFO: renamed from: C */
    public final po5 m10471C(Object obj, da1 da1Var) {
        po5 po5Var = jd1.f8344b;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17262v;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof ku2)) {
                return null;
            }
            Object objM10468B = m10468B((ku2) obj2, obj, this.f2360c, da1Var);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objM10468B)) {
                    if (!m10482v()) {
                        m10475n();
                    }
                    return po5Var;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // p000.InterfaceC2810sv
    /* JADX INFO: renamed from: a */
    public final po5 mo3439a(Object obj, da1 da1Var) {
        return m10471C(obj, da1Var);
    }

    @Override // p000.mt4
    /* JADX INFO: renamed from: b */
    public final void mo3440b(zv3 zv3Var, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f17261f;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                C0522cg.m1953m("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        m10481u(zv3Var);
    }

    @Override // p000.InterfaceC2810sv
    /* JADX INFO: renamed from: c */
    public final void mo3441c(Object obj, da1 da1Var) throws zm0 {
        m10484z(obj, this.f2360c, da1Var);
    }

    @Override // p000.InterfaceC2810sv
    public final boolean cancel(Throwable th) {
        Throwable cancellationException;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17262v;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof ku2)) {
                return false;
            }
            boolean z = (obj instanceof InterfaceC2674pv) || (obj instanceof zv3);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            C2976wv c2976wv = new C2976wv(cancellationException, z);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c2976wv)) {
                    ku2 ku2Var = (ku2) obj;
                    if (ku2Var instanceof InterfaceC2674pv) {
                        m10472k((InterfaceC2674pv) obj, th);
                    } else if (ku2Var instanceof zv3) {
                        m10474m((zv3) obj, th);
                    }
                    if (!m10482v()) {
                        m10475n();
                    }
                    m10476o(this.f2360c);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // p000.InterfaceC2810sv
    /* JADX INFO: renamed from: d */
    public final void mo3442d(Object obj) throws zm0 {
        m10476o(this.f2360c);
    }

    @Override // p000.cn0
    /* JADX INFO: renamed from: e */
    public final void mo2015e(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17262v;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof ku2) {
                C0522cg.m1953m("Not completed");
                return;
            }
            if (obj instanceof i40) {
                return;
            }
            if (!(obj instanceof g40)) {
                cancellationException2 = cancellationException;
                g40 g40Var = new g40(obj, (InterfaceC2674pv) null, (da1) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, g40Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            g40 g40Var2 = (g40) obj;
            if (g40Var2.f5604e != null) {
                C0522cg.m1953m("Must be called at most once");
                return;
            }
            g40 g40VarM4044a = g40.m4044a(g40Var2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, g40VarM4044a)) {
                    InterfaceC2674pv interfaceC2674pv = g40Var2.f5601b;
                    if (interfaceC2674pv != null) {
                        m10472k(interfaceC2674pv, cancellationException);
                    }
                    da1 da1Var = g40Var2.f5602c;
                    if (da1Var != null) {
                        m10473l(da1Var, cancellationException, g40Var2.f5600a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // p000.cn0
    /* JADX INFO: renamed from: f */
    public final Continuation mo419f() {
        return this.f17264d;
    }

    @Override // p000.cn0
    /* JADX INFO: renamed from: g */
    public final Throwable mo2016g(Object obj) {
        Throwable thMo2016g = super.mo2016g(obj);
        if (thMo2016g != null) {
            return thMo2016g;
        }
        return null;
    }

    @Override // p000.ra0
    public final ra0 getCallerFrame() {
        Continuation continuation = this.f17264d;
        if (continuation instanceof ra0) {
            return (ra0) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final fa0 getContext() {
        return this.f17265e;
    }

    @Override // p000.cn0
    /* JADX INFO: renamed from: h */
    public final Object mo2017h(Object obj) {
        return obj instanceof g40 ? ((g40) obj).f5600a : obj;
    }

    @Override // p000.InterfaceC2810sv
    public final boolean isCancelled() {
        return f17262v.get(this) instanceof C2976wv;
    }

    @Override // p000.cn0
    /* JADX INFO: renamed from: j */
    public final Object mo420j() {
        return f17262v.get(this);
    }

    /* JADX INFO: renamed from: k */
    public final void m10472k(InterfaceC2674pv interfaceC2674pv, Throwable th) {
        try {
            interfaceC2674pv.mo7531a(th);
        } catch (Throwable th2) {
            pd6.m8885y(this.f17265e, new j40("Exception in invokeOnCancellation handler for " + this, th2, 0));
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m10473l(da1 da1Var, Throwable th, Object obj) {
        fa0 fa0Var = this.f17265e;
        try {
            da1Var.invoke(th, obj, fa0Var);
        } catch (Throwable th2) {
            pd6.m8885y(fa0Var, new j40("Exception in resume onCancellation handler for " + this, th2, 0));
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m10474m(zv3 zv3Var, Throwable th) {
        fa0 fa0Var = this.f17265e;
        int i = f17261f.get(this) & 536870911;
        if (i == 536870911) {
            C0522cg.m1953m("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            zv3Var.mo3470h(i, fa0Var);
        } catch (Throwable th2) {
            pd6.m8885y(fa0Var, new j40("Exception in invokeOnCancellation handler for " + this, th2, 0));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m10475n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17263w;
        on0 on0Var = (on0) atomicReferenceFieldUpdater.get(this);
        if (on0Var == null) {
            return;
        }
        on0Var.dispose();
        atomicReferenceFieldUpdater.set(this, hu2.f6807a);
    }

    /* JADX INFO: renamed from: o */
    public final void m10476o(int i) throws zm0 {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f17261f;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    C0522cg.m1953m("Already resumed");
                    return;
                }
                boolean z = i == 4;
                Continuation continuation = this.f17264d;
                if (!z && (continuation instanceof an0)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.f2360c;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        an0 an0Var = (an0) continuation;
                        ha0 ha0Var = an0Var.f438d;
                        fa0 context = an0Var.f439e.getContext();
                        if (oq4.m8574N(ha0Var, context)) {
                            oq4.m8573M(ha0Var, context, this);
                            return;
                        }
                        ht0 ht0VarM1922a = cd4.m1922a();
                        if (ht0VarM1922a.f6781b >= 4294967296L) {
                            ht0VarM1922a.m4555S(this);
                            return;
                        }
                        ht0VarM1922a.m4556T(true);
                        try {
                            im4.m5001t(this, continuation, true);
                            do {
                            } while (ht0VarM1922a.m4558V());
                        } catch (Throwable th) {
                            try {
                                m2018i(th);
                            } finally {
                                ht0VarM1922a.m4554Q(true);
                            }
                        }
                        return;
                    }
                }
                im4.m5001t(this, continuation, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    /* JADX INFO: renamed from: p */
    public Throwable mo10239p(c22 c22Var) {
        return c22Var.getCancellationException();
    }

    /* JADX INFO: renamed from: q */
    public final Object m10477q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        f12 f12Var;
        boolean zM10482v = m10482v();
        do {
            atomicIntegerFieldUpdater = f17261f;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    C0522cg.m1953m("Already suspended");
                    return null;
                }
                if (zM10482v) {
                    m10483y();
                }
                Object obj = f17262v.get(this);
                if (obj instanceof i40) {
                    throw ((i40) obj).f6952a;
                }
                int i3 = this.f2360c;
                if ((i3 != 1 && i3 != 2) || (f12Var = (f12) this.f17265e.get(xp0.f19105d)) == null || f12Var.isActive()) {
                    return mo2017h(obj);
                }
                CancellationException cancellationException = f12Var.getCancellationException();
                mo2015e(cancellationException);
                throw cancellationException;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, C0104C.BUFFER_FLAG_LAST_SAMPLE + (536870911 & i)));
        if (((on0) f17263w.get(this)) == null) {
            m10479s();
        }
        if (zM10482v) {
            m10483y();
        }
        return vz1.getCOROUTINE_SUSPENDED();
    }

    /* JADX INFO: renamed from: r */
    public final void m10478r() {
        on0 on0VarM10479s = m10479s();
        if (on0VarM10479s == null || (f17262v.get(this) instanceof ku2)) {
            return;
        }
        on0VarM10479s.dispose();
        f17263w.set(this, hu2.f6807a);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(obj);
        if (thM12276exceptionOrNullimpl != null) {
            obj = new i40(thM12276exceptionOrNullimpl, false);
        }
        m10484z(obj, this.f2360c, null);
    }

    /* JADX INFO: renamed from: s */
    public final on0 m10479s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        f12 f12Var = (f12) this.f17265e.get(xp0.f19105d);
        if (f12Var == null) {
            return null;
        }
        on0 on0VarM4025k = g36.m4025k(f12Var, true, new C2677py(this, 0));
        do {
            atomicReferenceFieldUpdater = f17263w;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, on0VarM4025k)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return on0VarM4025k;
    }

    /* JADX INFO: renamed from: t */
    public final void m10480t(n91 n91Var) {
        m10481u(new C2630ov(n91Var, 1));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(mo10240x());
        sb.append('(');
        sb.append(lh0.m7213N(this.f17264d));
        sb.append("){");
        Object obj = f17262v.get(this);
        if (obj instanceof ku2) {
            str = "Active";
        } else {
            str = obj instanceof C2976wv ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(lh0.m7241z(this));
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m10481u(ku2 ku2Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17262v;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C2903v5) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ku2Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof InterfaceC2674pv) || (obj instanceof zv3)) {
                m10469w(ku2Var, obj);
                throw null;
            }
            if (obj instanceof i40) {
                i40 i40Var = (i40) obj;
                if (!i40.f6951b.compareAndSet(i40Var, 0, 1)) {
                    m10469w(ku2Var, obj);
                    throw null;
                }
                if (obj instanceof C2976wv) {
                    Throwable th = i40Var.f6952a;
                    if (ku2Var instanceof InterfaceC2674pv) {
                        m10472k((InterfaceC2674pv) ku2Var, th);
                        return;
                    } else {
                        m10474m((zv3) ku2Var, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof g40)) {
                if (ku2Var instanceof zv3) {
                    return;
                }
                g40 g40Var = new g40(obj, (InterfaceC2674pv) ku2Var, (da1) null, (Throwable) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, g40Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            g40 g40Var2 = (g40) obj;
            if (g40Var2.f5601b != null) {
                m10469w(ku2Var, obj);
                throw null;
            }
            if (ku2Var instanceof zv3) {
                return;
            }
            InterfaceC2674pv interfaceC2674pv = (InterfaceC2674pv) ku2Var;
            Throwable th2 = g40Var2.f5604e;
            if (th2 != null) {
                m10472k(interfaceC2674pv, th2);
                return;
            }
            g40 g40VarM4044a = g40.m4044a(g40Var2, interfaceC2674pv, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, g40VarM4044a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m10482v() {
        if (this.f2360c != 2) {
            return false;
        }
        Continuation continuation = this.f17264d;
        continuation.getClass();
        return an0.f437w.get((an0) continuation) != null;
    }

    /* JADX INFO: renamed from: x */
    public String mo10240x() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: y */
    public final void m10483y() {
        Continuation continuation = this.f17264d;
        Throwable th = null;
        an0 an0Var = continuation instanceof an0 ? (an0) continuation : null;
        if (an0Var != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = an0.f437w;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(an0Var);
                po5 po5Var = oq4.f12852b;
                if (obj != po5Var) {
                    if (!(obj instanceof Throwable)) {
                        ff0.m3611f(obj, "Inconsistent state ");
                        return;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(an0Var, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(an0Var) != obj) {
                            C0522cg.m1952l("Failed requirement.");
                            return;
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(an0Var, po5Var, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(an0Var) == po5Var);
            }
            if (th == null) {
                return;
            }
            m10475n();
            cancel(th);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m10484z(Object obj, int i, da1 da1Var) throws zm0 {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17262v;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof ku2)) {
                if (obj2 instanceof C2976wv) {
                    C2976wv c2976wv = (C2976wv) obj2;
                    if (C2976wv.f18560c.compareAndSet(c2976wv, 0, 1)) {
                        if (da1Var != null) {
                            m10473l(da1Var, c2976wv.f6952a, obj);
                            return;
                        }
                        return;
                    }
                }
                ff0.m3611f(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object objM10468B = m10468B((ku2) obj2, obj, i, da1Var);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objM10468B)) {
                    if (!m10482v()) {
                        m10475n();
                    }
                    m10476o(i);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }
}
