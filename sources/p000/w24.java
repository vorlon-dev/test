package p000;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class w24 {

    /* JADX INFO: renamed from: a */
    public int[] f18033a;

    /* JADX INFO: renamed from: b */
    public Object[] f18034b;

    /* JADX INFO: renamed from: c */
    public int f18035c;

    public w24(int i) {
        this.f18033a = i == 0 ? im4.f7310a : new int[i];
        this.f18034b = i == 0 ? im4.f7311b : new Object[i << 1];
    }

    /* JADX INFO: renamed from: a */
    public final int m10827a(Object obj) {
        int i = this.f18035c * 2;
        Object[] objArr = this.f18034b;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final void m10828b(int i) {
        int i2 = this.f18035c;
        int[] iArr = this.f18033a;
        if (iArr.length < i) {
            this.f18033a = Arrays.copyOf(iArr, i);
            this.f18034b = Arrays.copyOf(this.f18034b, i * 2);
        }
        if (this.f18035c != i2) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m10829c(int i, Object obj) {
        int i2 = this.f18035c;
        if (i2 == 0) {
            return -1;
        }
        int iM4989h = im4.m4989h(i2, i, this.f18033a);
        if (iM4989h < 0 || nz1.m7903b(obj, this.f18034b[iM4989h << 1])) {
            return iM4989h;
        }
        int i3 = iM4989h + 1;
        while (i3 < i2 && this.f18033a[i3] == i) {
            if (nz1.m7903b(obj, this.f18034b[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iM4989h - 1; i4 >= 0 && this.f18033a[i4] == i; i4--) {
            if (nz1.m7903b(obj, this.f18034b[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final void clear() {
        if (this.f18035c > 0) {
            this.f18033a = im4.f7310a;
            this.f18034b = im4.f7311b;
            this.f18035c = 0;
        }
        if (this.f18035c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m10830d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m10827a(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m10830d(Object obj) {
        return obj == null ? m10831e() : m10829c(obj.hashCode(), obj);
    }

    /* JADX INFO: renamed from: e */
    public final int m10831e() {
        int i = this.f18035c;
        if (i == 0) {
            return -1;
        }
        int iM4989h = im4.m4989h(i, 0, this.f18033a);
        if (iM4989h < 0 || this.f18034b[iM4989h << 1] == null) {
            return iM4989h;
        }
        int i2 = iM4989h + 1;
        while (i2 < i && this.f18033a[i2] == 0) {
            if (this.f18034b[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iM4989h - 1; i3 >= 0 && this.f18033a[i3] == 0; i3--) {
            if (this.f18034b[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof w24) {
                int i = this.f18035c;
                if (i != ((w24) obj).f18035c) {
                    return false;
                }
                w24 w24Var = (w24) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objM10832f = m10832f(i2);
                    Object objM10835i = m10835i(i2);
                    Object obj2 = w24Var.get(objM10832f);
                    if (objM10835i == null) {
                        if (obj2 != null || !w24Var.containsKey(objM10832f)) {
                            return false;
                        }
                    } else if (!objM10835i.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f18035c != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.f18035c;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objM10832f2 = m10832f(i4);
                Object objM10835i2 = m10835i(i4);
                Object obj3 = ((Map) obj).get(objM10832f2);
                if (objM10835i2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objM10832f2)) {
                        return false;
                    }
                } else if (!objM10835i2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Object m10832f(int i) {
        if (i >= 0 && i < this.f18035c) {
            return this.f18034b[i << 1];
        }
        C0522cg.m1951k(n32.m7629e(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Object m10833g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f18035c)) {
            C0522cg.m1951k(n32.m7629e(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        Object[] objArr = this.f18034b;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.f18033a;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                AbstractC2606oe.m8086h(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.f18034b;
                AbstractC2606oe.m8088i(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f18034b;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.f18033a = Arrays.copyOf(iArr, i7);
            this.f18034b = Arrays.copyOf(this.f18034b, i7 << 1);
            if (i2 != this.f18035c) {
                throw new ConcurrentModificationException();
            }
            if (i > 0) {
                AbstractC2606oe.m8086h(0, 0, i, iArr, this.f18033a);
                AbstractC2606oe.m8088i(0, 0, i3, objArr, this.f18034b);
            }
            if (i < i4) {
                int i8 = i + 1;
                AbstractC2606oe.m8086h(i, i8, i2, iArr, this.f18033a);
                AbstractC2606oe.m8088i(i3, i8 << 1, i2 << 1, objArr, this.f18034b);
            }
        }
        if (i2 != this.f18035c) {
            throw new ConcurrentModificationException();
        }
        this.f18035c = i4;
        return obj;
    }

    public Object get(Object obj) {
        int iM10830d = m10830d(obj);
        if (iM10830d >= 0) {
            return this.f18034b[(iM10830d << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iM10830d = m10830d(obj);
        return iM10830d >= 0 ? this.f18034b[(iM10830d << 1) + 1] : obj2;
    }

    /* JADX INFO: renamed from: h */
    public final Object m10834h(int i, Object obj) {
        if (i < 0 || i >= this.f18035c) {
            C0522cg.m1951k(n32.m7629e(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f18034b;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.f18033a;
        Object[] objArr = this.f18034b;
        int i = this.f18035c;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final Object m10835i(int i) {
        if (i >= 0 && i < this.f18035c) {
            return this.f18034b[(i << 1) + 1];
        }
        C0522cg.m1951k(n32.m7629e(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final boolean isEmpty() {
        return this.f18035c <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.f18035c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iM10829c = obj != null ? m10829c(iHashCode, obj) : m10831e();
        if (iM10829c >= 0) {
            int i2 = (iM10829c << 1) + 1;
            Object[] objArr = this.f18034b;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iM10829c;
        int[] iArr = this.f18033a;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.f18033a = Arrays.copyOf(iArr, i4);
            this.f18034b = Arrays.copyOf(this.f18034b, i4 << 1);
            if (i != this.f18035c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.f18033a;
            int i5 = i3 + 1;
            AbstractC2606oe.m8086h(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.f18034b;
            AbstractC2606oe.m8088i(i5 << 1, i3 << 1, this.f18035c << 1, objArr2, objArr2);
        }
        int i6 = this.f18035c;
        if (i == i6) {
            int[] iArr3 = this.f18033a;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.f18034b;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.f18035c = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iM10830d = m10830d(obj);
        if (iM10830d < 0 || !nz1.m7903b(obj2, m10835i(iM10830d))) {
            return false;
        }
        m10833g(iM10830d);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iM10830d = m10830d(obj);
        if (iM10830d < 0 || !nz1.m7903b(obj2, m10835i(iM10830d))) {
            return false;
        }
        m10834h(iM10830d, obj3);
        return true;
    }

    public final int size() {
        return this.f18035c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f18035c * 28);
        sb.append('{');
        int i = this.f18035c;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objM10832f = m10832f(i2);
            if (objM10832f != sb) {
                sb.append(objM10832f);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objM10835i = m10835i(i2);
            if (objM10835i != sb) {
                sb.append(objM10835i);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public Object remove(Object obj) {
        int iM10830d = m10830d(obj);
        if (iM10830d >= 0) {
            return m10833g(iM10830d);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iM10830d = m10830d(obj);
        if (iM10830d >= 0) {
            return m10834h(iM10830d, obj2);
        }
        return null;
    }
}
