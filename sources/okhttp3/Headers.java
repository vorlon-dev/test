package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilCommonKt;
import p000.AbstractC2606oe;
import p000.C0455b1;
import p000.c93;
import p000.h42;
import p000.mr0;
import p000.o74;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Headers implements Iterable<c93>, h42 {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: b */
    public static final Headers f12021b = new Headers(new String[0]);

    /* JADX INFO: renamed from: a */
    public final String[] f12022a;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public final ArrayList f12023a = new ArrayList(20);

        /* JADX INFO: renamed from: a */
        public final void m8209a(String str) {
            int iM7983d1 = o74.m7983d1(str, ':', 1, 4);
            if (iM7983d1 != -1) {
                _HeadersCommonKt.m8251a(this, str.substring(0, iM7983d1), str.substring(iM7983d1 + 1));
            } else if (str.charAt(0) == ':') {
                _HeadersCommonKt.m8251a(this, "", str.substring(1));
            } else {
                _HeadersCommonKt.m8251a(this, "", str);
            }
        }

        /* JADX INFO: renamed from: b */
        public final Headers m8210b() {
            return new Headers((String[]) this.f12023a.toArray(new String[0]));
        }

        /* JADX INFO: renamed from: c */
        public final String m8211c(String str) {
            str.getClass();
            ArrayList arrayList = this.f12023a;
            int size = arrayList.size() - 2;
            int iM11701p = ym4.m11701p(size, 0, -2);
            if (iM11701p > size) {
                return null;
            }
            while (!str.equalsIgnoreCase((String) arrayList.get(size))) {
                if (size == iM11701p) {
                    return null;
                }
                size -= 2;
            }
            return (String) arrayList.get(size + 1);
        }

        /* JADX INFO: renamed from: d */
        public final void m8212d(String str) {
            str.getClass();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.f12023a;
                if (i >= arrayList.size()) {
                    return;
                }
                if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                    arrayList.remove(i);
                    arrayList.remove(i);
                    i -= 2;
                }
                i += 2;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    public Headers(String[] strArr) {
        strArr.getClass();
        this.f12022a = strArr;
    }

    /* JADX INFO: renamed from: a */
    public final String m8203a(String str) {
        str.getClass();
        String[] strArr = this.f12022a;
        strArr.getClass();
        int length = strArr.length - 2;
        int iM11701p = ym4.m11701p(length, 0, -2);
        if (iM11701p > length) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[length])) {
            if (length == iM11701p) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    /* JADX INFO: renamed from: b */
    public final String m8204b(int i) {
        String str = (String) AbstractC2606oe.m8048C(i * 2, this.f12022a);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i + ']');
    }

    /* JADX INFO: renamed from: c */
    public final Builder m8205c() {
        Builder builder = new Builder();
        ArrayList arrayList = builder.f12023a;
        arrayList.getClass();
        String[] strArr = this.f12022a;
        strArr.getClass();
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        arrayList.addAll(listAsList);
        return builder;
    }

    /* JADX INFO: renamed from: d */
    public final TreeMap m8206d() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeMap treeMap = new TreeMap(comparator);
        int size = size();
        for (int i = 0; i < size; i++) {
            String strM8204b = m8204b(i);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strM8204b.toLowerCase(locale);
            lowerCase.getClass();
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(m8207e(i));
        }
        return treeMap;
    }

    /* JADX INFO: renamed from: e */
    public final String m8207e(int i) {
        String str = (String) AbstractC2606oe.m8048C((i * 2) + 1, this.f12022a);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i + ']');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Headers) {
            return Arrays.equals(this.f12022a, ((Headers) obj).f12022a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final List m8208f(String str) {
        str.getClass();
        int size = size();
        List listUnmodifiableList = null;
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(m8204b(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m8207e(i));
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        }
        return listUnmodifiableList == null ? mr0.f10746a : listUnmodifiableList;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12022a);
    }

    @Override // java.lang.Iterable
    public final Iterator<c93> iterator() {
        int size = size();
        c93[] c93VarArr = new c93[size];
        for (int i = 0; i < size; i++) {
            c93VarArr[i] = new c93(m8204b(i), m8207e(i));
        }
        return new C0455b1(c93VarArr);
    }

    public final int size() {
        return this.f12022a.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strM8204b = m8204b(i);
            String strM8207e = m8207e(i);
            sb.append(strM8204b);
            sb.append(": ");
            if (_UtilCommonKt.m8268m(strM8204b)) {
                strM8207e = "██";
            }
            sb.append(strM8207e);
            sb.append("\n");
        }
        return sb.toString();
    }
}
