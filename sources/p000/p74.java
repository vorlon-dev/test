package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p74 extends dc0 {
    /* JADX INFO: renamed from: D0 */
    public static String m8760D0(String str) throws IOException {
        int length;
        List listM7990k1 = o74.m7990k1(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM7990k1) {
            if (!o74.m7986g1((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!AbstractC2606oe.m8055J(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Integer num = (Integer) h10.m4370L0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listM7990k1.size();
        int size = listM7990k1.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listM7990k1.iterator();
        while (true) {
            if (!it2.hasNext()) {
                StringBuilder sb = new StringBuilder(length3);
                h10.m4366H0(arrayList3, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next = it2.next();
            int i = length + 1;
            if (length < 0) {
                i10.m4766s0();
                throw null;
            }
            String str3 = (String) next;
            String strM7977X0 = ((length == 0 || length == size) && o74.m7986g1(str3)) ? null : o74.m7977X0(iIntValue, str3);
            if (strM7977X0 != null) {
                arrayList3.add(strM7977X0);
            }
            length = i;
        }
    }

    /* JADX INFO: renamed from: E0 */
    public static String m8761E0(String str) throws IOException {
        if (o74.m7986g1("|")) {
            C0522cg.m1952l("marginPrefix must be non-blank string.");
            return null;
        }
        List listM7990k1 = o74.m7990k1(str);
        int length = str.length();
        listM7990k1.size();
        int size = listM7990k1.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listM7990k1) {
            int i2 = i + 1;
            if (i < 0) {
                i10.m4766s0();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && o74.m7986g1(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!AbstractC2606oe.m8055J(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && v74.m10605S0(false, str2, i3, "|")) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        h10.m4366H0(arrayList, sb, "\n", null, 124);
        return sb.toString();
    }
}
