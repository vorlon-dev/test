package p000;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y30 extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: y */
    public static final Object f19348y = new Object();

    /* JADX INFO: renamed from: a */
    public transient Object f19349a;

    /* JADX INFO: renamed from: b */
    public transient int[] f19350b;

    /* JADX INFO: renamed from: c */
    public transient Object[] f19351c;

    /* JADX INFO: renamed from: d */
    public transient Object[] f19352d;

    /* JADX INFO: renamed from: e */
    public transient int f19353e;

    /* JADX INFO: renamed from: f */
    public transient int f19354f;

    /* JADX INFO: renamed from: v */
    public transient w30 f19355v;

    /* JADX INFO: renamed from: w */
    public transient w30 f19356w;

    /* JADX INFO: renamed from: x */
    public transient C2857u1 f19357x;

    /* JADX INFO: renamed from: a */
    public static y30 m11467a() {
        y30 y30Var = new y30();
        y30Var.f19353e = Math.min(Math.max(3, 1), 1073741823);
        return y30Var;
    }

    /* JADX INFO: renamed from: b */
    public static y30 m11468b(int i) {
        y30 y30Var = new y30();
        jd1.m6443o(i >= 0, "Expected size must be >= 0");
        y30Var.f19353e = Math.min(Math.max(i, 1), 1073741823);
        return y30Var;
    }

    /* JADX INFO: renamed from: c */
    public final Map m11469c() {
        Object obj = this.f19349a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (m11473g()) {
            return;
        }
        this.f19353e += 32;
        Map mapM11469c = m11469c();
        if (mapM11469c != null) {
            this.f19353e = Math.min(Math.max(size(), 3), 1073741823);
            mapM11469c.clear();
            this.f19349a = null;
            this.f19354f = 0;
            return;
        }
        Arrays.fill(m11476j(), 0, this.f19354f, (Object) null);
        Arrays.fill(m11477k(), 0, this.f19354f, (Object) null);
        Object obj = this.f19349a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(m11475i(), 0, this.f19354f, 0);
        this.f19354f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapM11469c = m11469c();
        if (mapM11469c != null) {
            return mapM11469c.containsKey(obj);
        }
        return m11471e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapM11469c = m11469c();
        if (mapM11469c != null) {
            return mapM11469c.containsValue(obj);
        }
        for (int i = 0; i < this.f19354f; i++) {
            if (tx3.m10184l(obj, m11477k()[i])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final int m11470d() {
        return (1 << (this.f19353e & 31)) - 1;
    }

    /* JADX INFO: renamed from: e */
    public final int m11471e(Object obj) {
        if (m11473g()) {
            return -1;
        }
        int iM10776q = vx5.m10776q(obj);
        int iM11470d = m11470d();
        Object obj2 = this.f19349a;
        Objects.requireNonNull(obj2);
        int iM9990y = t93.m9990y(iM10776q & iM11470d, obj2);
        if (iM9990y == 0) {
            return -1;
        }
        int i = ~iM11470d;
        int i2 = iM10776q & i;
        do {
            int i3 = iM9990y - 1;
            int i4 = m11475i()[i3];
            if ((i4 & i) == i2 && tx3.m10184l(obj, m11476j()[i3])) {
                return i3;
            }
            iM9990y = i4 & iM11470d;
        } while (iM9990y != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        w30 w30Var = this.f19356w;
        if (w30Var != null) {
            return w30Var;
        }
        w30 w30Var2 = new w30(this, 0);
        this.f19356w = w30Var2;
        return w30Var2;
    }

    /* JADX INFO: renamed from: f */
    public final void m11472f(int i, int i2) {
        Object obj = this.f19349a;
        Objects.requireNonNull(obj);
        int[] iArrM11475i = m11475i();
        Object[] objArrM11476j = m11476j();
        Object[] objArrM11477k = m11477k();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrM11476j[i] = null;
            objArrM11477k[i] = null;
            iArrM11475i[i] = 0;
            return;
        }
        Object obj2 = objArrM11476j[i3];
        objArrM11476j[i] = obj2;
        objArrM11477k[i] = objArrM11477k[i3];
        objArrM11476j[i3] = null;
        objArrM11477k[i3] = null;
        iArrM11475i[i] = iArrM11475i[i3];
        iArrM11475i[i3] = 0;
        int iM10776q = vx5.m10776q(obj2) & i2;
        int iM9990y = t93.m9990y(iM10776q, obj);
        if (iM9990y == size) {
            t93.m9991z(obj, iM10776q, i + 1);
            return;
        }
        while (true) {
            int i4 = iM9990y - 1;
            int i5 = iArrM11475i[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrM11475i[i4] = t93.m9986u(i5, i + 1, i2);
                return;
            }
            iM9990y = i6;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m11473g() {
        return this.f19349a == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapM11469c = m11469c();
        if (mapM11469c != null) {
            return mapM11469c.get(obj);
        }
        int iM11471e = m11471e(obj);
        if (iM11471e == -1) {
            return null;
        }
        return m11477k()[iM11471e];
    }

    /* JADX INFO: renamed from: h */
    public final Object m11474h(Object obj) {
        if (!m11473g()) {
            int iM11470d = m11470d();
            Object obj2 = this.f19349a;
            Objects.requireNonNull(obj2);
            int iM9989x = t93.m9989x(obj, null, iM11470d, obj2, m11475i(), m11476j(), null);
            if (iM9989x != -1) {
                Object obj3 = m11477k()[iM9989x];
                m11472f(iM9989x, iM11470d);
                this.f19354f--;
                this.f19353e += 32;
                return obj3;
            }
        }
        return f19348y;
    }

    /* JADX INFO: renamed from: i */
    public final int[] m11475i() {
        int[] iArr = this.f19350b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final Object[] m11476j() {
        Object[] objArr = this.f19351c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: k */
    public final Object[] m11477k() {
        Object[] objArr = this.f19352d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        w30 w30Var = this.f19355v;
        if (w30Var != null) {
            return w30Var;
        }
        w30 w30Var2 = new w30(this, 1);
        this.f19355v = w30Var2;
        return w30Var2;
    }

    /* JADX INFO: renamed from: l */
    public final int m11478l(int i, int i2, int i3, int i4) {
        Object objM9975j = t93.m9975j(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            t93.m9991z(objM9975j, i3 & i5, i4 + 1);
        }
        Object obj = this.f19349a;
        Objects.requireNonNull(obj);
        int[] iArrM11475i = m11475i();
        for (int i6 = 0; i6 <= i; i6++) {
            int iM9990y = t93.m9990y(i6, obj);
            while (iM9990y != 0) {
                int i7 = iM9990y - 1;
                int i8 = iArrM11475i[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iM9990y2 = t93.m9990y(i10, objM9975j);
                t93.m9991z(objM9975j, i10, iM9990y);
                iArrM11475i[i7] = t93.m9986u(i9, iM9990y2, i5);
                iM9990y = i8 & i;
            }
        }
        this.f19349a = objM9975j;
        this.f19353e = t93.m9986u(this.f19353e, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:42:0x0100 A[LOOP:1: B:39:0x00e9->B:42:0x0100, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4 A[EDGE_INSN: B:63:0x00e4->B:37:0x00e4 BREAK  A[LOOP:1: B:39:0x00e9->B:42:0x0100], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fe -> B:37:0x00e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r23, java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.y30.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapM11469c = m11469c();
        if (mapM11469c != null) {
            return mapM11469c.remove(obj);
        }
        Object objM11474h = m11474h(obj);
        if (objM11474h == f19348y) {
            return null;
        }
        return objM11474h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapM11469c = m11469c();
        return mapM11469c != null ? mapM11469c.size() : this.f19354f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C2857u1 c2857u1 = this.f19357x;
        if (c2857u1 != null) {
            return c2857u1;
        }
        C2857u1 c2857u2 = new C2857u1(this, 2);
        this.f19357x = c2857u2;
        return c2857u2;
    }
}
