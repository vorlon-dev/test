package p000;

import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h10 extends l10 {
    /* JADX INFO: renamed from: A0 */
    public static final boolean m4359A0(Collection collection, n91 n91Var, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) n91Var.invoke(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: B0 */
    public static ArrayList m4360B0(Collection collection) {
        collection.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C0 */
    public static Object m4361C0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: D0 */
    public static Object m4362D0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: E0 */
    public static Object m4363E0(Set set) {
        if (set instanceof List) {
            List list = (List) set;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public static Object m4364F0(int i, List list) {
        list.getClass();
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    /* JADX INFO: renamed from: G0 */
    public static final void m4365G0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, n91 n91Var) throws IOException {
        iterable.getClass();
        charSequence.getClass();
        appendable.append(charSequence2);
        int i = 0;
        for (Object obj : iterable) {
            i++;
            if (i > 1) {
                appendable.append(charSequence);
            }
            dc0.m2967H(appendable, obj, n91Var);
        }
        appendable.append(charSequence3);
    }

    /* JADX INFO: renamed from: H0 */
    public static /* synthetic */ void m4366H0(List list, Appendable appendable, String str, n91 n91Var, int i) throws IOException {
        if ((i & 2) != 0) {
            str = ", ";
        }
        String str2 = str;
        if ((i & 64) != 0) {
            n91Var = null;
        }
        m4365G0(list, appendable, str2, "", "", "...", n91Var);
    }

    /* JADX INFO: renamed from: I0 */
    public static String m4367I0(Iterable iterable, String str, String str2, String str3, n91 n91Var, int i) throws IOException {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            n91Var = null;
        }
        iterable.getClass();
        StringBuilder sb = new StringBuilder();
        m4365G0(iterable, sb, str4, str5, str6, "...", n91Var);
        return sb.toString();
    }

    /* JADX INFO: renamed from: J0 */
    public static Object m4368J0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: K0 */
    public static Object m4369K0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: L0 */
    public static Comparable m4370L0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M0 */
    public static ArrayList m4371M0(C1500gy c1500gy, C1500gy c1500gy2) {
        if (c1500gy instanceof Collection) {
            return m4372N0(c1500gy2, (Collection) c1500gy);
        }
        ArrayList arrayList = new ArrayList();
        m4392v0(c1500gy, arrayList);
        m4392v0(c1500gy2, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: N0 */
    public static ArrayList m4372N0(Iterable iterable, Collection collection) {
        collection.getClass();
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            m4392v0(iterable, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: O0 */
    public static ArrayList m4373O0(Collection collection, Object obj) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: P0 */
    public static ArrayList m4374P0(List list, Object[] objArr) {
        objArr.getClass();
        ArrayList arrayList = new ArrayList(list.size() + objArr.length);
        arrayList.addAll(list);
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        arrayList.addAll(listAsList);
        return arrayList;
    }

    /* JADX INFO: renamed from: Q0 */
    public static void m4375Q0(List list, n91 n91Var) {
        int size;
        list.getClass();
        if (!(list instanceof RandomAccess)) {
            if (!(list instanceof h42) || (list instanceof i42)) {
                m4359A0(list, n91Var, true);
                return;
            } else {
                im4.m5002u(list, "kotlin.collections.MutableIterable");
                throw null;
            }
        }
        int size2 = list.size() - 1;
        int i = 0;
        if (size2 >= 0) {
            int i2 = 0;
            while (true) {
                Object obj = list.get(i);
                if (!((Boolean) n91Var.invoke(obj)).booleanValue()) {
                    if (i2 != i) {
                        list.set(i2, obj);
                    }
                    i2++;
                }
                if (i == size2) {
                    break;
                } else {
                    i++;
                }
            }
            i = i2;
        }
        if (i >= list.size() || i > (size = list.size() - 1)) {
            return;
        }
        while (true) {
            list.remove(size);
            if (size == i) {
                return;
            } else {
                size--;
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    public static List m4376R0(List list) {
        list.getClass();
        if (list.size() <= 1) {
            return m4386b1(list);
        }
        List listM4389e1 = m4389e1(list);
        Collections.reverse(listM4389e1);
        return listM4389e1;
    }

    /* JADX INFO: renamed from: S0 */
    public static Object m4377S0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return m4378T0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        C0522cg.m1952l("Collection has more than one element.");
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public static Object m4378T0(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        C0522cg.m1952l("List has more than one element.");
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public static Object m4379U0(List list) {
        list.getClass();
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public static List m4380V0(List list) {
        list.getClass();
        if (list.size() <= 1) {
            return m4386b1(list);
        }
        Object[] array = list.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        array.getClass();
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    /* JADX INFO: renamed from: W0 */
    public static List m4381W0(Iterable iterable, Comparator comparator) {
        iterable.getClass();
        comparator.getClass();
        if (!(iterable instanceof Collection)) {
            List listM4389e1 = m4389e1(iterable);
            if (((ArrayList) listM4389e1).size() > 1) {
                Collections.sort(listM4389e1, comparator);
            }
            return listM4389e1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m4386b1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        array.getClass();
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    /* JADX INFO: renamed from: X0 */
    public static List m4382X0(int i, List list) {
        list.getClass();
        if (i < 0) {
            C0522cg.m1951k(vc4.m10662o(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return mr0.f10746a;
        }
        if (i >= list.size()) {
            return m4386b1(list);
        }
        if (i == 1) {
            return jd1.m6413S(m4361C0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return i10.m4765r0(arrayList);
    }

    /* JADX INFO: renamed from: Y0 */
    public static byte[] m4383Y0(ArrayList arrayList) {
        byte[] bArr = new byte[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            bArr[i] = ((Number) it.next()).byteValue();
            i++;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: Z0 */
    public static final void m4384Z0(Iterable iterable, AbstractCollection abstractCollection) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: a1 */
    public static int[] m4385a1(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b1 */
    public static List m4386b1(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return i10.m4765r0(m4389e1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return mr0.f10746a;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return jd1.m6413S(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: c1 */
    public static long[] m4387c1(List list) {
        list.getClass();
        long[] jArr = new long[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = ((Number) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: d1 */
    public static ArrayList m4388d1(Collection collection) {
        collection.getClass();
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: e1 */
    public static final List m4389e1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        m4384Z0(iterable, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: f1 */
    public static Set m4390f1(Collection collection) {
        collection.getClass();
        return new LinkedHashSet(collection);
    }

    /* JADX INFO: renamed from: g1 */
    public static Set m4391g1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return i15.m4788t(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(jh2.m6505K(collection.size()));
                m4384Z0(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            m4384Z0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : i15.m4788t(linkedHashSet2.iterator().next());
            }
        }
        return pr0.f13592a;
    }

    /* JADX INFO: renamed from: v0 */
    public static void m4392v0(Iterable iterable, Collection collection) {
        collection.getClass();
        iterable.getClass();
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: w0 */
    public static boolean m4393w0(Iterable iterable) {
        iterable.getClass();
        return iterable instanceof Collection ? !((Collection) iterable).isEmpty() : iterable.iterator().hasNext();
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m4394x0(Iterable iterable, Object obj) {
        int iIndexOf;
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i = 0;
            for (Object obj2 : iterable) {
                if (i < 0) {
                    i10.m4766s0();
                    throw null;
                }
                if (nz1.m7903b(obj, obj2)) {
                    iIndexOf = i;
                } else {
                    i++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    /* JADX INFO: renamed from: y0 */
    public static List m4395y0(List list) {
        list.getClass();
        int size = list.size() - 1;
        if (size <= 0) {
            return mr0.f10746a;
        }
        if (size == 1) {
            return jd1.m6413S(m4368J0(list));
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            for (int i = 1; i < size2; i++) {
                arrayList.add(list.get(i));
            }
        } else {
            ListIterator listIterator = list.listIterator(1);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z0 */
    public static List m4396z0(List list) {
        list.getClass();
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return m4382X0(size, list);
    }
}
