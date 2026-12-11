package p000;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: xf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2998xf implements Iterable, Cloneable {

    /* JADX INFO: renamed from: a */
    public int f18924a = 0;

    /* JADX INFO: renamed from: b */
    public String[] f18925b = new String[3];

    /* JADX INFO: renamed from: c */
    public Object[] f18926c = new Object[3];

    /* JADX INFO: renamed from: d */
    public static String m11274d(Object obj) {
        return obj == null ? "" : (String) obj;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m11275l(String str) {
        return str.length() > 1 && str.charAt(0) == '/';
    }

    /* JADX INFO: renamed from: a */
    public final void m11276a(String str, Serializable serializable) {
        m11277c(this.f18924a + 1);
        String[] strArr = this.f18925b;
        int i = this.f18924a;
        strArr[i] = str;
        this.f18926c[i] = serializable;
        this.f18924a = i + 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m11277c(int i) {
        oq4.m8615y(i >= this.f18924a);
        String[] strArr = this.f18925b;
        int length = strArr.length;
        if (length >= i) {
            return;
        }
        int i2 = length >= 3 ? this.f18924a * 2 : 3;
        if (i <= i2) {
            i = i2;
        }
        this.f18925b = (String[]) Arrays.copyOf(strArr, i);
        this.f18926c = Arrays.copyOf(this.f18926c, i);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final C2998xf clone() {
        try {
            C2998xf c2998xf = (C2998xf) super.clone();
            c2998xf.f18924a = this.f18924a;
            c2998xf.f18925b = (String[]) Arrays.copyOf(this.f18925b, this.f18924a);
            c2998xf.f18926c = Arrays.copyOf(this.f18926c, this.f18924a);
            int iM11283j = m11283j("/jsoup.userdata");
            if (iM11283j != -1) {
                this.f18926c[iM11283j] = new HashMap((Map) this.f18926c[iM11283j]);
            }
            return c2998xf;
        } catch (CloneNotSupportedException e) {
            qg1.m9205m(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2998xf.class == obj.getClass()) {
            C2998xf c2998xf = (C2998xf) obj;
            if (this.f18924a == c2998xf.f18924a) {
                for (int i = 0; i < this.f18924a; i++) {
                    int iM11283j = c2998xf.m11283j(this.f18925b[i]);
                    if (iM11283j != -1 && Objects.equals(this.f18926c[i], c2998xf.f18926c[iM11283j])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final String m11279f(String str) {
        int iM11283j = m11283j(str);
        return iM11283j == -1 ? "" : m11274d(this.f18926c[iM11283j]);
    }

    /* JADX INFO: renamed from: g */
    public final String m11280g(String str) {
        int iM11284k = m11284k(str);
        return iM11284k == -1 ? "" : m11274d(this.f18926c[iM11284k]);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m11281h(String str) {
        return m11283j(str) != -1;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f18926c) + (((this.f18924a * 31) + Arrays.hashCode(this.f18925b)) * 31);
    }

    /* JADX INFO: renamed from: i */
    public final void m11282i(i15 i15Var, tn0 tn0Var) {
        String strM10378a;
        int i = this.f18924a;
        for (int i2 = 0; i2 < i; i2++) {
            String str = this.f18925b[i2];
            if (!m11275l(str) && (strM10378a = C2871uf.m10378a(tn0Var.f16297f, str)) != null) {
                C2871uf.m10379c(strM10378a, (String) this.f18926c[i2], i15Var.mo4795a(' '), tn0Var);
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2916vf(this);
    }

    /* JADX INFO: renamed from: j */
    public final int m11283j(String str) {
        oq4.m8563C(str);
        for (int i = 0; i < this.f18924a; i++) {
            if (str.equals(this.f18925b[i])) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public final int m11284k(String str) {
        oq4.m8563C(str);
        for (int i = 0; i < this.f18924a; i++) {
            if (str.equalsIgnoreCase(this.f18925b[i])) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final void m11285m(String str, String str2) {
        oq4.m8563C(str);
        int iM11283j = m11283j(str);
        if (iM11283j != -1) {
            this.f18926c[iM11283j] = str2;
        } else {
            m11276a(str, str2);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m11286n(int i) {
        int i2 = this.f18924a;
        if (i >= i2) {
            throw new pq4("Must be false");
        }
        int i3 = (i2 - i) - 1;
        if (i3 > 0) {
            String[] strArr = this.f18925b;
            int i4 = i + 1;
            System.arraycopy(strArr, i4, strArr, i, i3);
            Object[] objArr = this.f18926c;
            System.arraycopy(objArr, i4, objArr, i, i3);
        }
        int i5 = this.f18924a - 1;
        this.f18924a = i5;
        this.f18925b[i5] = null;
        this.f18926c[i5] = null;
    }

    /* JADX INFO: renamed from: o */
    public final Map m11287o() {
        int iM11283j = m11283j("/jsoup.userdata");
        if (iM11283j != -1) {
            return (Map) this.f18926c[iM11283j];
        }
        HashMap map = new HashMap();
        m11276a("/jsoup.userdata", map);
        return map;
    }

    public final int size() {
        if (this.f18924a == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.f18924a; i2++) {
            if (!m11275l(this.f18925b[i2])) {
                i++;
            }
        }
        return i;
    }

    public final String toString() {
        StringBuilder sbM6343b = j74.m6343b();
        m11282i(i15.m4792x(sbM6343b), new tn0());
        return j74.m6352k(sbM6343b);
    }
}
