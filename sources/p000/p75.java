package p000;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p75 extends AbstractMap {

    /* JADX INFO: renamed from: f */
    public static final h15 f13206f = new h15(4);

    /* JADX INFO: renamed from: a */
    public final Object[] f13207a;

    /* JADX INFO: renamed from: b */
    public final int[] f13208b;

    /* JADX INFO: renamed from: c */
    public final n75 f13209c;

    /* JADX INFO: renamed from: d */
    public Integer f13210d;

    /* JADX INFO: renamed from: e */
    public String f13211e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractMap, p75] */
    /* JADX WARN: Type inference failed for: r0v1, types: [p75] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public p75(p75 p75Var, p75 p75Var2) {
        Object obj;
        Object[] objArr;
        ?? abstractMap = new AbstractMap();
        abstractMap.f13209c = new n75(abstractMap, -1);
        abstractMap.f13210d = null;
        abstractMap.f13211e = null;
        int size = p75Var2.size() + p75Var.size();
        int i = p75Var.f13208b[p75Var.size()] + p75Var2.f13208b[p75Var2.size()];
        int i2 = size + 1;
        Object[] objArr2 = new Object[i];
        int[] iArr = new int[i2];
        int i3 = 0;
        iArr[0] = size;
        Map.Entry entryM8764c = p75Var.m8764c(0);
        Map.Entry entryM8764c2 = p75Var2.m8764c(0);
        int i4 = 0;
        int i5 = 0;
        int iM8763a = size;
        int i6 = 0;
        while (true) {
            if (entryM8764c == null && entryM8764c2 == null) {
                break;
            }
            i6++;
            if (entryM8764c != null) {
                if (entryM8764c2 != null) {
                    int iCompareTo = ((String) entryM8764c.getKey()).compareTo((String) entryM8764c2.getKey());
                    if (iCompareTo == 0) {
                        int i7 = i4 + 1;
                        int i8 = i5 + 1;
                        objArr2[i6] = new AbstractMap.SimpleImmutableEntry((String) entryM8764c.getKey(), new n75(abstractMap, i6));
                        n75 n75Var = (n75) entryM8764c.getValue();
                        n75 n75Var2 = (n75) entryM8764c2.getValue();
                        int i9 = 0;
                        int i10 = 0;
                        abstractMap = abstractMap;
                        while (true) {
                            int iM7680b = n75Var.m7680b();
                            p75 p75Var3 = n75Var.f11015b;
                            if (i9 >= iM7680b - n75Var.m7679a() && i10 >= n75Var2.m7680b() - n75Var2.m7679a()) {
                                break;
                            }
                            int iCompare = i9 == n75Var.m7680b() - n75Var.m7679a() ? 1 : i10 == n75Var2.m7680b() - n75Var2.m7679a() ? -1 : 0;
                            if (iCompare == 0) {
                                h15 h15Var = s75.f15237b;
                                iCompare = s75.f15237b.compare(p75Var3.f13207a[n75Var.m7679a() + i9], n75Var2.f11015b.f13207a[n75Var2.m7679a() + i10]);
                            }
                            if (iCompare < 0) {
                                i9++;
                                obj = p75Var3.f13207a[n75Var.m7679a() + i9];
                            } else {
                                int i11 = i10 + 1;
                                Object obj2 = n75Var2.f11015b.f13207a[n75Var2.m7679a() + i10];
                                if (iCompare == 0) {
                                    i10 = i11;
                                    obj = obj2;
                                    i9++;
                                } else {
                                    i10 = i11;
                                    obj = obj2;
                                    i9 = i9;
                                }
                            }
                            objArr2[iM8763a] = obj;
                            abstractMap = this;
                            iM8763a++;
                        }
                        iArr[i6] = iM8763a;
                        entryM8764c = p75Var.m8764c(i8);
                        entryM8764c2 = p75Var2.m8764c(i7);
                        i5 = i8;
                        i4 = i7;
                        i3 = 0;
                    } else {
                        if (iCompareTo < 0) {
                        }
                        i3 = 0;
                        abstractMap = this;
                    }
                }
                i5++;
                iM8763a = m8763a(entryM8764c, i6, iM8763a, objArr2, iArr);
                entryM8764c = p75Var.m8764c(i5);
                i3 = 0;
                abstractMap = this;
            }
            Map.Entry entry = entryM8764c;
            i4++;
            int iM8763a2 = m8763a(entryM8764c2, i6, iM8763a, objArr2, iArr);
            entryM8764c2 = p75Var2.m8764c(i4);
            iM8763a = iM8763a2;
            entryM8764c = entry;
            i3 = 0;
            abstractMap = this;
        }
        int i12 = iArr[i3];
        int i13 = i12 - i6;
        if (i13 != 0) {
            for (int i14 = i3; i14 <= i6; i14++) {
                iArr[i14] = iArr[i14] - i13;
            }
            int i15 = iArr[i6];
            int i16 = i15 - i6;
            if (m8762b(i, i15)) {
                objArr = new Object[i15];
                System.arraycopy(objArr2, i3, objArr, i3, i6);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i12, objArr, i6, i16);
            objArr2 = objArr;
        }
        abstractMap.f13207a = objArr2;
        int i17 = iArr[i3] + 1;
        abstractMap.f13208b = m8762b(i2, i17) ? Arrays.copyOf(iArr, i17) : iArr;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8762b(int i, int i2) {
        return i > 16 && i * 9 > i2 * 10;
    }

    /* JADX INFO: renamed from: a */
    public final int m8763a(Map.Entry entry, int i, int i2, Object[] objArr, int[] iArr) {
        n75 n75Var = (n75) entry.getValue();
        int iM7680b = n75Var.m7680b() - n75Var.m7679a();
        System.arraycopy(n75Var.f11015b.f13207a, n75Var.m7679a(), objArr, i2, iM7680b);
        objArr[i] = new AbstractMap.SimpleImmutableEntry((String) entry.getKey(), new n75(this, i));
        int i3 = i2 + iM7680b;
        iArr[i + 1] = i3;
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry m8764c(int i) {
        if (i < this.f13208b[0]) {
            return (Map.Entry) this.f13207a[i];
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.f13209c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.f13210d == null) {
            this.f13210d = Integer.valueOf(super.hashCode());
        }
        return this.f13210d.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.f13211e == null) {
            this.f13211e = super.toString();
        }
        return this.f13211e;
    }

    public p75() {
        List list = Collections.EMPTY_LIST;
        this.f13209c = new n75(this, -1);
        this.f13210d = null;
        this.f13211e = null;
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.f13207a = m8762b(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.f13208b = iArr;
                return;
            } else {
                it2.next().getClass();
                xh2.m11303i();
                throw null;
            }
        }
        it.next().getClass();
        xh2.m11303i();
        throw null;
    }
}
