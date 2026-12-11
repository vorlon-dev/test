package p000;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bj5 implements Serializable, Map {

    /* JADX INFO: renamed from: v */
    public static final bj5 f1577v = new bj5(null, new Object[0], 0);

    /* JADX INFO: renamed from: a */
    public transient jj5 f1578a;

    /* JADX INFO: renamed from: b */
    public transient pj5 f1579b;

    /* JADX INFO: renamed from: c */
    public transient mj5 f1580c;

    /* JADX INFO: renamed from: d */
    public final transient Object f1581d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f1582e;

    /* JADX INFO: renamed from: f */
    public final transient int f1583f;

    public bj5(Object obj, Object[] objArr, int i) {
        this.f1581d = obj;
        this.f1582e = objArr;
        this.f1583f = i;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return ((m85) values()).contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        jj5 jj5Var = this.f1578a;
        if (jj5Var != null) {
            return jj5Var;
        }
        jj5 jj5Var2 = new jj5(this, this.f1582e, this.f1583f);
        this.f1578a = jj5Var2;
        return jj5Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.f1582e;
            if (this.f1583f == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.f1581d;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iM10779t = vx5.m10779t(obj.hashCode());
                    while (true) {
                        int i = iM10779t & length;
                        int i2 = bArr[i] & 255;
                        if (i2 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i2])) {
                            obj2 = objArr[i2 ^ 1];
                        } else {
                            iM10779t = i + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iM10779t2 = vx5.m10779t(obj.hashCode());
                    while (true) {
                        int i3 = iM10779t2 & length2;
                        int i4 = sArr[i3] & 65535;
                        if (i4 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[i4])) {
                            obj2 = objArr[i4 ^ 1];
                        } else {
                            iM10779t2 = i3 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iM10779t3 = vx5.m10779t(obj.hashCode());
                    while (true) {
                        int i5 = iM10779t3 & length3;
                        int i6 = iArr[i5];
                        if (i6 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i6])) {
                            obj2 = objArr[i6 ^ 1];
                        } else {
                            iM10779t3 = i5 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        Iterator it = ((zi5) entrySet()).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        pj5 pj5Var = this.f1579b;
        if (pj5Var != null) {
            return pj5Var;
        }
        pj5 pj5Var2 = new pj5(this, new mj5(this.f1582e, 0, this.f1583f));
        this.f1579b = pj5Var2;
        return pj5Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f1583f;
    }

    public final String toString() {
        int i = this.f1583f;
        if (i < 0) {
            C0522cg.m1952l(n32.m7629e(i, "size cannot be negative but was: "));
            return null;
        }
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i) << 3, 1073741824L));
        sb.append('{');
        jj5 jj5Var = (jj5) entrySet();
        id5 gj5Var = jj5Var.f20569d;
        if (gj5Var == null) {
            gj5Var = new gj5(jj5Var);
            jj5Var.f20569d = gj5Var;
        }
        zf5 zf5Var = (zf5) gj5Var.listIterator();
        boolean z = true;
        while (zf5Var.hasNext()) {
            Map.Entry entry = (Map.Entry) zf5Var.next();
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        mj5 mj5Var = this.f1580c;
        if (mj5Var != null) {
            return mj5Var;
        }
        mj5 mj5Var2 = new mj5(this.f1582e, 1, this.f1583f);
        this.f1580c = mj5Var2;
        return mj5Var2;
    }
}
