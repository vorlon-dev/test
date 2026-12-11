package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o74 extends v74 {
    /* JADX INFO: renamed from: A1 */
    public static String m7968A1(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iM7984e1 = m7984e1(str, str2, 0, false, 6);
        return iM7984e1 == -1 ? str3 : str.substring(str2.length() + iM7984e1, str.length());
    }

    /* JADX INFO: renamed from: B1 */
    public static String m7969B1(char c, String str, String str2) {
        str.getClass();
        int iM7988i1 = m7988i1(str, 0, 6, c);
        return iM7988i1 == -1 ? str2 : str.substring(iM7988i1 + 1, str.length());
    }

    /* JADX INFO: renamed from: C1 */
    public static String m7970C1(String str, char c) {
        int iM7983d1 = m7983d1(str, c, 0, 6);
        return iM7983d1 == -1 ? str : str.substring(0, iM7983d1);
    }

    /* JADX INFO: renamed from: D1 */
    public static String m7971D1(String str, String str2) {
        str.getClass();
        str.getClass();
        int iM7984e1 = m7984e1(str, str2, 0, false, 6);
        return iM7984e1 == -1 ? str : str.substring(0, iM7984e1);
    }

    /* JADX INFO: renamed from: E1 */
    public static String m7972E1(int i, String str) {
        str.getClass();
        if (i < 0) {
            C0522cg.m1951k(vc4.m10662o(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    /* JADX INFO: renamed from: F1 */
    public static String m7973F1(int i, String str) {
        str.getClass();
        if (i < 0) {
            C0522cg.m1951k(vc4.m10662o(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(length - i);
    }

    /* JADX INFO: renamed from: G1 */
    public static CharSequence m7974G1(String str) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zM8055J = AbstractC2606oe.m8055J(str.charAt(!z ? i : length));
            if (z) {
                if (!zM8055J) {
                    break;
                }
                length--;
            } else if (zM8055J) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1);
    }

    /* JADX INFO: renamed from: V0 */
    public static boolean m7975V0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (m7984e1(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (m7982c1(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: W0 */
    public static boolean m7976W0(CharSequence charSequence, char c) {
        charSequence.getClass();
        return m7983d1(charSequence, c, 0, 2) >= 0;
    }

    /* JADX INFO: renamed from: X0 */
    public static String m7977X0(int i, String str) {
        str.getClass();
        if (i < 0) {
            C0522cg.m1951k(vc4.m10662o(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    /* JADX INFO: renamed from: Y0 */
    public static boolean m7978Y0(String str, char c) {
        str.getClass();
        return str.length() > 0 && AbstractC2606oe.m8105u(str.charAt(str.length() - 1), c, false);
    }

    /* JADX INFO: renamed from: Z0 */
    public static boolean m7979Z0(String str, CharSequence charSequence) {
        charSequence.getClass();
        return charSequence instanceof String ? v74.m10598L0((String) charSequence, str, false) : m7994o1(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    /* JADX INFO: renamed from: a1 */
    public static int m7980a1(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: b1 */
    public static final int m7981b1(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? m7982c1(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    /* JADX INFO: renamed from: c1 */
    public static final int m7982c1(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        cy1 cy1Var;
        if (z2) {
            int iM7980a1 = m7980a1(charSequence);
            if (i > iM7980a1) {
                i = iM7980a1;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            cy1.Companion.getClass();
            cy1Var = new cy1(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            cy1Var = new ey1(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = cy1Var.f3317c;
        int i4 = cy1Var.f3316b;
        int i5 = cy1Var.f3315a;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (m7994o1(charSequence4, 0, charSequence3, i5, charSequence2.length(), z5)) {
                        return i5;
                    }
                    if (i5 != i4) {
                        i5 += i3;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            int i6 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (v74.m10601O0(0, i6, str.length(), str, (String) charSequence, z6)) {
                    return i6;
                }
                if (i6 != i4) {
                    i6 += i3;
                    z = z6;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d1 */
    public static int m7983d1(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? m7985f1(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    /* JADX INFO: renamed from: e1 */
    public static /* synthetic */ int m7984e1(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m7981b1(charSequence, str, i, z);
    }

    /* JADX INFO: renamed from: f1 */
    public static final int m7985f1(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        cArr.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC2606oe.m8069X(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (AbstractC2606oe.m8105u(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: g1 */
    public static boolean m7986g1(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!AbstractC2606oe.m8055J(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h1 */
    public static int m7987h1(int i, String str, String str2) {
        int iM7980a1 = (i & 2) != 0 ? m7980a1(str) : 0;
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, iM7980a1);
    }

    /* JADX INFO: renamed from: i1 */
    public static int m7988i1(String str, int i, int i2, char c) {
        if ((i2 & 2) != 0) {
            i = m7980a1(str);
        }
        str.getClass();
        return str.lastIndexOf(c, i);
    }

    /* JADX INFO: renamed from: j1 */
    public static final int m7989j1(CharSequence charSequence, char[] cArr, int i) {
        charSequence.getClass();
        cArr.getClass();
        if (cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(AbstractC2606oe.m8069X(cArr), i);
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (AbstractC2606oe.m8105u(c, cCharAt, false)) {
                    return i;
                }
            }
            i--;
        }
        return -1;
    }

    /* JADX INFO: renamed from: k1 */
    public static List m7990k1(String str) {
        str.getClass();
        v72 v72Var = new v72(str);
        if (!v72Var.hasNext()) {
            return mr0.f10746a;
        }
        Object next = v72Var.next();
        if (!v72Var.hasNext()) {
            return jd1.m6413S(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (v72Var.hasNext()) {
            arrayList.add(v72Var.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l1 */
    public static String m7991l1(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            C0522cg.m1952l(vc4.m10662o(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            sb.append((CharSequence) str);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(' ');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: m1 */
    public static String m7992m1(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            C0522cg.m1952l(vc4.m10662o(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: n1 */
    public static wl0 m7993n1(CharSequence charSequence, String[] strArr, int i) {
        m7998s1(i);
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        return new wl0(charSequence, i, new s70(listAsList, 4));
    }

    /* JADX INFO: renamed from: o1 */
    public static final boolean m7994o1(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!AbstractC2606oe.m8105u(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p1 */
    public static String m7995p1(String str, String str2) {
        str.getClass();
        return m8003x1(str, str2, false) ? str.substring(str2.length()) : str;
    }

    /* JADX INFO: renamed from: q1 */
    public static String m7996q1(String str, String str2) {
        return m7979Z0(str2, str) ? str.substring(0, str.length() - str2.length()) : str;
    }

    /* JADX INFO: renamed from: r1 */
    public static String m7997r1(String str) {
        str.getClass();
        return (str.length() >= 2 && m8003x1(str, "\"", false) && m7979Z0("\"", str)) ? str.substring(1, str.length() - 1) : str;
    }

    /* JADX INFO: renamed from: s1 */
    public static final void m7998s1(int i) {
        if (i >= 0) {
            return;
        }
        C0522cg.m1951k(n32.m7629e(i, "Limit must be non-negative, but was "));
    }

    /* JADX INFO: renamed from: t1 */
    public static char m7999t1(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return str.charAt(0);
        }
        C0522cg.m1952l("Char sequence has more than one element.");
        return (char) 0;
    }

    /* JADX INFO: renamed from: u1 */
    public static final List m8000u1(String str, CharSequence charSequence, int i) {
        m7998s1(i);
        int iM7981b1 = m7981b1(charSequence, str, 0, false);
        if (iM7981b1 == -1 || i == 1) {
            return jd1.m6413S(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iM7981b1).toString());
            length = str.length() + iM7981b1;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iM7981b1 = m7981b1(charSequence, str, length, false);
        } while (iM7981b1 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: v1 */
    public static List m8001v1(CharSequence charSequence, String[] strArr, int i, int i2) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        charSequence.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() > 0) {
                return m8000u1(str, charSequence, i);
            }
        }
        C2518me c2518me = new C2518me(m7993n1(charSequence, strArr, i), 2);
        ArrayList arrayList = new ArrayList(j10.m6215t0(c2518me, 10));
        Iterator it = c2518me.iterator();
        while (true) {
            vl0 vl0Var = (vl0) it;
            if (!vl0Var.hasNext()) {
                return arrayList;
            }
            arrayList.add(m8004y1(charSequence, (ey1) vl0Var.next()));
        }
    }

    /* JADX INFO: renamed from: w1 */
    public static List m8002w1(String str, char[] cArr) {
        str.getClass();
        if (cArr.length == 1) {
            return m8000u1(String.valueOf(cArr[0]), str, 0);
        }
        m7998s1(0);
        C2518me c2518me = new C2518me(new wl0(str, 0, new s70(cArr, 3)), 2);
        ArrayList arrayList = new ArrayList(j10.m6215t0(c2518me, 10));
        Iterator it = c2518me.iterator();
        while (true) {
            vl0 vl0Var = (vl0) it;
            if (!vl0Var.hasNext()) {
                return arrayList;
            }
            arrayList.add(m8004y1(str, (ey1) vl0Var.next()));
        }
    }

    /* JADX INFO: renamed from: x1 */
    public static boolean m8003x1(CharSequence charSequence, String str, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? m7994o1(charSequence, 0, str, 0, str.length(), z) : v74.m10604R0((String) charSequence, str, false);
    }

    /* JADX INFO: renamed from: y1 */
    public static final String m8004y1(CharSequence charSequence, ey1 ey1Var) {
        charSequence.getClass();
        ey1Var.getClass();
        return charSequence.subSequence(ey1Var.f3315a, ey1Var.f3316b + 1).toString();
    }

    /* JADX INFO: renamed from: z1 */
    public static String m8005z1(String str, ey1 ey1Var) {
        ey1Var.getClass();
        return str.substring(ey1Var.f3315a, ey1Var.f3316b + 1);
    }
}
