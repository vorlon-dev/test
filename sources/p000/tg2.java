package p000;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tg2 implements Map, Serializable, k42 {

    /* JADX INFO: renamed from: C */
    public static final tg2 f16090C;
    public static final pg2 Companion = new pg2();

    /* JADX INFO: renamed from: A */
    public ug2 f16091A;

    /* JADX INFO: renamed from: B */
    public boolean f16092B;

    /* JADX INFO: renamed from: a */
    public Object[] f16093a;

    /* JADX INFO: renamed from: b */
    public Object[] f16094b;

    /* JADX INFO: renamed from: c */
    public int[] f16095c;

    /* JADX INFO: renamed from: d */
    public int[] f16096d;

    /* JADX INFO: renamed from: e */
    public int f16097e;

    /* JADX INFO: renamed from: f */
    public int f16098f;

    /* JADX INFO: renamed from: v */
    public int f16099v;

    /* JADX INFO: renamed from: w */
    public int f16100w;

    /* JADX INFO: renamed from: x */
    public int f16101x;

    /* JADX INFO: renamed from: y */
    public ug2 f16102y;

    /* JADX INFO: renamed from: z */
    public vg2 f16103z;

    static {
        tg2 tg2Var = new tg2(0);
        tg2Var.f16092B = true;
        f16090C = tg2Var;
    }

    public tg2(int i) {
        if (i < 0) {
            C0522cg.m1952l("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        Companion.getClass();
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.f16093a = objArr;
        this.f16094b = null;
        this.f16095c = iArr;
        this.f16096d = new int[iHighestOneBit];
        this.f16097e = 2;
        this.f16098f = 0;
        this.f16099v = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    /* JADX INFO: renamed from: a */
    public final int m10024a(Object obj) {
        m10026c();
        while (true) {
            int iM10032i = m10032i(obj);
            int i = this.f16097e * 2;
            int length = this.f16096d.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.f16096d;
                int i3 = iArr[iM10032i];
                if (i3 == 0) {
                    int i4 = this.f16098f;
                    Object[] objArr = this.f16093a;
                    if (i4 >= objArr.length) {
                        m10029f(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.f16098f = i5;
                    objArr[i4] = obj;
                    this.f16095c[i4] = iM10032i;
                    iArr[iM10032i] = i5;
                    this.f16101x++;
                    this.f16100w++;
                    if (i2 > this.f16097e) {
                        this.f16097e = i2;
                    }
                    return i4;
                }
                if (nz1.m7903b(this.f16093a[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    m10033j(this.f16096d.length * 2);
                    break;
                }
                iM10032i = iM10032i == 0 ? this.f16096d.length - 1 : iM10032i - 1;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final tg2 m10025b() {
        m10026c();
        this.f16092B = true;
        if (this.f16101x > 0) {
            return this;
        }
        tg2 tg2Var = f16090C;
        tg2Var.getClass();
        return tg2Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m10026c() {
        if (this.f16092B) {
            qg1.m9196d();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        m10026c();
        int i = this.f16098f - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.f16095c;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.f16096d[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        q65.m9092t(this.f16093a, 0, this.f16098f);
        Object[] objArr = this.f16094b;
        if (objArr != null) {
            q65.m9092t(objArr, 0, this.f16098f);
        }
        this.f16101x = 0;
        this.f16098f = 0;
        this.f16100w++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return m10030g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m10031h(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m10027d(boolean z) {
        int i;
        Object[] objArr = this.f16094b;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.f16098f;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.f16095c;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.f16093a;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.f16096d[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        q65.m9092t(this.f16093a, i3, i);
        if (objArr != null) {
            q65.m9092t(objArr, i3, this.f16098f);
        }
        this.f16098f = i3;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10028e(Collection collection) {
        boolean zM7903b;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iM10030g = m10030g(entry.getKey());
                    if (iM10030g < 0) {
                        zM7903b = false;
                    } else {
                        Object[] objArr = this.f16094b;
                        objArr.getClass();
                        zM7903b = nz1.m7903b(objArr[iM10030g], entry.getValue());
                    }
                    if (!zM7903b) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        ug2 ug2Var = this.f16091A;
        if (ug2Var != null) {
            return ug2Var;
        }
        ug2 ug2Var2 = new ug2(this, 0);
        this.f16091A = ug2Var2;
        return ug2Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f16101x == map.size() && m10028e(map.entrySet());
    }

    /* JADX INFO: renamed from: f */
    public final void m10029f(int i) {
        Object[] objArr = this.f16093a;
        int length = objArr.length;
        int i2 = this.f16098f;
        int i3 = length - i2;
        int i4 = i2 - this.f16101x;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            m10027d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            C0003a1 c0003a1 = AbstractC1340e1.Companion;
            int length2 = objArr.length;
            c0003a1.getClass();
            int iM10e = C0003a1.m10e(length2, i5);
            Object[] objArr2 = this.f16093a;
            objArr2.getClass();
            this.f16093a = Arrays.copyOf(objArr2, iM10e);
            Object[] objArr3 = this.f16094b;
            this.f16094b = objArr3 != null ? Arrays.copyOf(objArr3, iM10e) : null;
            this.f16095c = Arrays.copyOf(this.f16095c, iM10e);
            Companion.getClass();
            int iHighestOneBit = Integer.highestOneBit((iM10e >= 1 ? iM10e : 1) * 3);
            if (iHighestOneBit > this.f16096d.length) {
                m10033j(iHighestOneBit);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m10030g(Object obj) {
        int iM10032i = m10032i(obj);
        int i = this.f16097e;
        while (true) {
            int i2 = this.f16096d[iM10032i];
            if (i2 == 0) {
                return -1;
            }
            int i3 = i2 - 1;
            if (nz1.m7903b(this.f16093a[i3], obj)) {
                return i3;
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iM10032i = iM10032i == 0 ? this.f16096d.length - 1 : iM10032i - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iM10030g = m10030g(obj);
        if (iM10030g < 0) {
            return null;
        }
        Object[] objArr = this.f16094b;
        objArr.getClass();
        return objArr[iM10030g];
    }

    /* JADX INFO: renamed from: h */
    public final int m10031h(Object obj) {
        int i = this.f16098f;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.f16095c[i] >= 0) {
                Object[] objArr = this.f16094b;
                objArr.getClass();
                if (nz1.m7903b(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        qg2 qg2Var = new qg2(this, 0);
        int i = 0;
        while (qg2Var.hasNext()) {
            int i2 = qg2Var.f15433a;
            tg2 tg2Var = (tg2) qg2Var.f15436d;
            if (i2 >= tg2Var.f16098f) {
                qg1.m9207o();
                return 0;
            }
            qg2Var.f15433a = i2 + 1;
            qg2Var.f15434b = i2;
            Object obj = tg2Var.f16093a[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = tg2Var.f16094b;
            objArr.getClass();
            Object obj2 = objArr[qg2Var.f15434b];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            qg2Var.m9838e();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    /* JADX INFO: renamed from: i */
    public final int m10032i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f16099v;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f16101x == 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m10033j(int i) {
        int[] iArr;
        this.f16100w++;
        int i2 = 0;
        if (this.f16098f > this.f16101x) {
            m10027d(false);
        }
        this.f16096d = new int[i];
        Companion.getClass();
        this.f16099v = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.f16098f) {
            int i3 = i2 + 1;
            int iM10032i = m10032i(this.f16093a[i2]);
            int i4 = this.f16097e;
            while (true) {
                iArr = this.f16096d;
                if (iArr[iM10032i] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    C0522cg.m1953m("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                iM10032i = iM10032i == 0 ? iArr.length - 1 : iM10032i - 1;
            }
            iArr[iM10032i] = i3;
            this.f16095c[i2] = iM10032i;
            i2 = i3;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m10034k(int i) {
        int i2;
        int i3;
        int iM10032i;
        int[] iArr;
        Object[] objArr = this.f16093a;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.f16094b;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.f16095c[i];
        loop0: while (true) {
            int i4 = length;
            int i5 = 0;
            do {
                length = length == 0 ? this.f16096d.length - 1 : length - 1;
                int[] iArr2 = this.f16096d;
                i2 = iArr2[length];
                i5++;
                if (i5 > this.f16097e) {
                    iArr2[i4] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i4] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    iM10032i = m10032i(this.f16093a[i3]) - length;
                    iArr = this.f16096d;
                }
            } while ((iM10032i & (iArr.length - 1)) < i5);
            iArr[i4] = i2;
            this.f16095c[i3] = i4;
        }
        this.f16095c[i] = -1;
        this.f16101x--;
        this.f16100w++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        ug2 ug2Var = this.f16102y;
        if (ug2Var != null) {
            return ug2Var;
        }
        ug2 ug2Var2 = new ug2(this, 1);
        this.f16102y = ug2Var2;
        return ug2Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        m10026c();
        int iM10024a = m10024a(obj);
        Object[] objArr = this.f16094b;
        if (objArr == null) {
            int length = this.f16093a.length;
            if (length < 0) {
                C0522cg.m1952l("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.f16094b = objArr;
        }
        if (iM10024a >= 0) {
            objArr[iM10024a] = obj2;
            return null;
        }
        int i = (-iM10024a) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        m10026c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        m10029f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iM10024a = m10024a(entry.getKey());
            Object[] objArr = this.f16094b;
            if (objArr == null) {
                int length = this.f16093a.length;
                if (length < 0) {
                    C0522cg.m1952l("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.f16094b = objArr;
                }
            }
            if (iM10024a >= 0) {
                objArr[iM10024a] = entry.getValue();
            } else {
                int i = (-iM10024a) - 1;
                if (!nz1.m7903b(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        m10026c();
        int iM10030g = m10030g(obj);
        if (iM10030g < 0) {
            return null;
        }
        Object[] objArr = this.f16094b;
        objArr.getClass();
        Object obj2 = objArr[iM10030g];
        m10034k(iM10030g);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f16101x;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f16101x * 3) + 2);
        sb.append("{");
        int i = 0;
        qg2 qg2Var = new qg2(this, 0);
        while (qg2Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = qg2Var.f15433a;
            tg2 tg2Var = (tg2) qg2Var.f15436d;
            if (i2 >= tg2Var.f16098f) {
                qg1.m9207o();
                return null;
            }
            qg2Var.f15433a = i2 + 1;
            qg2Var.f15434b = i2;
            Object obj = tg2Var.f16093a[i2];
            if (obj == tg2Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = tg2Var.f16094b;
            objArr.getClass();
            Object obj2 = objArr[qg2Var.f15434b];
            if (obj2 == tg2Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            qg2Var.m9838e();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        vg2 vg2Var = this.f16103z;
        if (vg2Var != null) {
            return vg2Var;
        }
        vg2 vg2Var2 = new vg2(this);
        this.f16103z = vg2Var2;
        return vg2Var2;
    }

    public tg2() {
        this(8);
    }
}
