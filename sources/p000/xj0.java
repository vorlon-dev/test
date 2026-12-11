package p000;

import android.content.Context;
import android.view.View;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xj0 implements nv5 {

    /* JADX INFO: renamed from: a */
    public Object f19021a;

    public xj0(int i) {
        switch (i) {
            case 5:
                this.f19021a = new ConcurrentHashMap();
                break;
            default:
                this.f19021a = Collections.newSetFromMap(new IdentityHashMap());
                break;
        }
    }

    /* JADX INFO: renamed from: B */
    public static int m11314B(int i, xg5 xg5Var) {
        int iM11316H = m11316H(i << 3);
        int iMo372b = xg5Var.mo372b();
        return vc4.m10670w(iMo372b, iMo372b, iM11316H);
    }

    /* JADX INFO: renamed from: C */
    public static int m11315C(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: H */
    public static int m11316H(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: I */
    public static long m11317I(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* JADX INFO: renamed from: K */
    public static int m11318K(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* JADX INFO: renamed from: A */
    public abstract boolean mo6725A(long j, Object obj);

    /* JADX INFO: renamed from: D */
    public abstract void mo3090D(int i);

    /* JADX INFO: renamed from: E */
    public abstract void mo3091E(int i, int i2);

    /* JADX INFO: renamed from: F */
    public abstract void mo6726F(Object obj, long j, boolean z);

    /* JADX INFO: renamed from: G */
    public abstract float mo6727G(long j, Object obj);

    /* JADX INFO: renamed from: J */
    public abstract void mo3092J(int i, int i2);

    /* JADX INFO: renamed from: L */
    public abstract void mo6728L(Object obj, long j, float f);

    /* JADX INFO: renamed from: M */
    public abstract double mo6729M(long j, Object obj);

    /* JADX INFO: renamed from: N */
    public void mo1242N() {
        au5 au5Var = ((gu5) this.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.mo1242N();
    }

    /* JADX INFO: renamed from: O */
    public abstract void mo6730O(Object obj, long j, double d);

    @Override // p000.nv5
    /* JADX INFO: renamed from: a */
    public sl4 mo2080a() {
        throw null;
    }

    @Override // p000.nv5
    /* JADX INFO: renamed from: b */
    public cs5 mo2082b() {
        throw null;
    }

    @Override // p000.nv5
    /* JADX INFO: renamed from: c */
    public au5 mo2084c() {
        throw null;
    }

    @Override // p000.nv5
    /* JADX INFO: renamed from: d */
    public Context mo2086d() {
        throw null;
    }

    @Override // p000.nv5
    /* JADX INFO: renamed from: e */
    public jc4 mo2088e() {
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo11319g();

    /* JADX INFO: renamed from: h */
    public abstract void mo11320h();

    /* JADX INFO: renamed from: i */
    public boolean m11321i() {
        int iM6495h;
        t44 t44Var = (t44) this.f19021a;
        View view = t44Var.f15853c.mView;
        if (view != null) {
            ba0.f1401b.getClass();
            iM6495h = jg1.m6495h(view);
        } else {
            iM6495h = 0;
        }
        int i = t44Var.f15851a;
        if (iM6495h != i) {
            return (iM6495h == 2 || i == 2) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public void m11322j(Object obj, boolean z) {
        Set set = (Set) this.f19021a;
        int size = set.size();
        if (z) {
            set.add(obj);
            if (size == 0) {
                mo11319g();
                return;
            }
            return;
        }
        if (set.remove(obj) && size == 1) {
            mo11320h();
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract Object mo6745k();

    /* JADX INFO: renamed from: l */
    public abstract void mo3094l(byte b);

    /* JADX INFO: renamed from: m */
    public abstract void mo3095m(int i);

    /* JADX INFO: renamed from: n */
    public abstract void mo3096n(int i, int i2);

    /* JADX INFO: renamed from: o */
    public abstract void mo3097o(int i, long j);

    /* JADX INFO: renamed from: p */
    public abstract void mo3098p(int i, String str);

    /* JADX INFO: renamed from: q */
    public abstract void mo3099q(int i, xg5 xg5Var);

    /* JADX INFO: renamed from: r */
    public abstract void mo3100r(int i, boolean z);

    /* JADX INFO: renamed from: s */
    public abstract void mo3101s(long j);

    /* JADX INFO: renamed from: t */
    public abstract void mo6731t(Object obj, long j, byte b);

    /* JADX INFO: renamed from: u */
    public abstract void mo3102u(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: v */
    public Object m11323v(ye6 ye6Var, g36 g36Var) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f19021a;
        Object obj = concurrentHashMap.get(ye6Var);
        if (obj != null) {
            return obj;
        }
        Object objMo6745k = mo6745k();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(ye6Var, objMo6745k);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int iMo4043v = g36Var.mo4043v();
        for (int i = 0; i < iMo4043v; i++) {
            if (ke6.f9145f.equals(g36Var.mo4040C(i))) {
                g36Var.mo4041D(i);
            }
        }
        return objMo6745k;
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo3103w(int i);

    /* JADX INFO: renamed from: x */
    public abstract void mo3104x(int i, int i2);

    /* JADX INFO: renamed from: y */
    public abstract void mo3105y(int i, long j);

    /* JADX INFO: renamed from: z */
    public abstract void mo3106z(long j);

    public xj0(gu5 gu5Var) {
        lh0.m7228k(gu5Var);
        this.f19021a = gu5Var;
    }

    public xj0(Unsafe unsafe) {
        this.f19021a = unsafe;
    }

    public xj0(t44 t44Var) {
        t44Var.getClass();
        this.f19021a = t44Var;
    }
}
