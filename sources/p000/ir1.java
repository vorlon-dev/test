package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ir1 extends br1 implements List, RandomAccess {

    /* JADX INFO: renamed from: b */
    public static final fr1 f7484b = new fr1(0, um3.f17079e);

    /* JADX INFO: renamed from: h */
    public static um3 m5731h(int i, Object[] objArr) {
        return i == 0 ? um3.f17079e : new um3(i, objArr);
    }

    /* JADX INFO: renamed from: i */
    public static er1 m5732i() {
        return new er1(4);
    }

    /* JADX INFO: renamed from: j */
    public static er1 m5733j(int i) {
        dc0.m2970K(i, "expectedSize");
        return new er1(i);
    }

    /* JADX INFO: renamed from: k */
    public static ir1 m5734k(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return m5735l((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return um3.f17079e;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return m5738p(next);
        }
        er1 er1Var = new er1(4);
        er1Var.m12027c(next);
        while (it.hasNext()) {
            er1Var.m12027c(it.next());
        }
        return er1Var.m3438g();
    }

    /* JADX INFO: renamed from: l */
    public static ir1 m5735l(Collection collection) {
        if (!(collection instanceof br1)) {
            Object[] array = collection.toArray();
            yk3.m11646g(array.length, array);
            return m5731h(array.length, array);
        }
        ir1 ir1VarMo1612a = ((br1) collection).mo1612a();
        if (!ir1VarMo1612a.mo425f()) {
            return ir1VarMo1612a;
        }
        Object[] array2 = ir1VarMo1612a.toArray(br1.f1686a);
        return m5731h(array2.length, array2);
    }

    /* JADX INFO: renamed from: m */
    public static um3 m5736m(Object[] objArr) {
        if (objArr.length == 0) {
            return um3.f17079e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        yk3.m11646g(objArr2.length, objArr2);
        return m5731h(objArr2.length, objArr2);
    }

    /* JADX INFO: renamed from: o */
    public static um3 m5737o(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        yk3.m11646g(5, objArr);
        return m5731h(5, objArr);
    }

    /* JADX INFO: renamed from: p */
    public static um3 m5738p(Object obj) {
        Object[] objArr = {obj};
        yk3.m11646g(1, objArr);
        return m5731h(1, objArr);
    }

    /* JADX INFO: renamed from: q */
    public static um3 m5739q(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        yk3.m11646g(2, objArr);
        return m5731h(2, objArr);
    }

    /* JADX INFO: renamed from: r */
    public static um3 m5740r(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Object... objArr) {
        jd1.m6443o(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = str;
        objArr2[1] = str2;
        objArr2[2] = str3;
        objArr2[3] = str4;
        objArr2[4] = str5;
        objArr2[5] = str6;
        objArr2[6] = str7;
        objArr2[7] = str8;
        objArr2[8] = str9;
        objArr2[9] = str10;
        objArr2[10] = str11;
        objArr2[11] = str12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        yk3.m11646g(length, objArr2);
        return m5731h(length, objArr2);
    }

    /* JADX INFO: renamed from: t */
    public static um3 m5741t(Comparator comparator, List list) {
        comparator.getClass();
        if (list == null) {
            Iterator it = list.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            list = arrayList;
        }
        Object[] array = list.toArray();
        yk3.m11646g(array.length, array);
        Arrays.sort(array, comparator);
        return m5731h(array.length, array);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: b */
    public int mo1579b(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && tx3.m10184l(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (tx3.m10184l(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: g */
    public final mo4 iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final fr1 listIterator(int i) {
        jd1.m6450v(i, size());
        return isEmpty() ? f7484b : new fr1(i, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: s */
    public ir1 mo4270s() {
        return size() <= 1 ? this : new gr1(this);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ir1 subList(int i, int i2) {
        jd1.m6451w(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? um3.f17079e : new hr1(this, i, i3);
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: a */
    public final ir1 mo1612a() {
        return this;
    }
}
