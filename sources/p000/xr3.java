package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class xr3 {

    /* JADX INFO: renamed from: a */
    public static final rm3 f19144a = new rm3("\\p{Nd}[\\p{Nd}\\s,.\\uFF0C\\uFF0E]*[KkMmBbTt\\u4e07\\u842c\\u5104\\u4ebf\\u5146\\u5343\\ucc9c\\ub9cc\\uc5b5]*");

    /* JADX INFO: renamed from: b */
    public static final rm3 f19145b = new rm3("\\s+(?=[KkMmBbTt\\u4e07\\u842c\\u5104\\u4ebf\\u5146\\u5343\\ucc9c\\ub9cc\\uc5b5]$)");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7, types: [mr0] */
    /* JADX INFO: renamed from: a */
    public static final String m11378a(wr3 wr3Var) {
        ?? arrayList;
        List list;
        if (wr3Var == null || (list = wr3Var.f18515a) == null) {
            arrayList = 0;
        } else {
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(o74.m7974G1(((tr3) it.next()).f16463a).toString());
            }
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == 0) {
            arrayList = mr0.f10746a;
        }
        ?? r1 = arrayList;
        String strM11379b = m11379b(h10.m4367I0(r1, "", null, null, null, 62));
        if (strM11379b != null) {
            return strM11379b;
        }
        Iterator it2 = r1.iterator();
        while (it2.hasNext()) {
            String strM11379b2 = m11379b((String) it2.next());
            if (strM11379b2 != null) {
                return strM11379b2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final String m11379b(String str) {
        rm3 rm3Var = f19144a;
        rm3Var.getClass();
        str.getClass();
        Matcher matcher = rm3Var.f14892a.matcher(str);
        matcher.getClass();
        ph2 ph2VarM10762a = vx5.m10762a(matcher, 0, str);
        if (ph2VarM10762a == null) {
            return null;
        }
        String strGroup = ph2VarM10762a.f13441a.group();
        strGroup.getClass();
        String string = o74.m7974G1(strGroup).toString();
        if (string == null) {
            return null;
        }
        String strM9610c = f19145b.m9610c(string);
        for (int i = 0; i < strM9610c.length(); i++) {
            if (Character.isDigit(strM9610c.charAt(i))) {
                return strM9610c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final ArrayList m11380c(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                i10.m4766s0();
                throw null;
            }
            if (i % 2 == 0) {
                arrayList.add(obj);
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final ArrayList m11381d(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tr3 tr3Var = (tr3) it.next();
            if (nz1.m7903b(tr3Var.f16463a, " • ")) {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
            } else {
                arrayList2.add(tr3Var);
            }
        }
        arrayList.add(arrayList2);
        return arrayList;
    }
}
