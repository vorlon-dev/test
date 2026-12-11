package p000;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zt3 {

    /* JADX INFO: renamed from: a */
    public static final Class f20741a;

    /* JADX INFO: renamed from: b */
    public static final ko4 f20742b;

    /* JADX INFO: renamed from: c */
    public static final ko4 f20743c;

    static {
        Class<?> cls;
        Class<?> cls2;
        nh3 nh3Var = nh3.f11159c;
        ko4 ko4Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f20741a = cls;
        try {
            nh3 nh3Var2 = nh3.f11159c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                ko4Var = (ko4) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f20742b = ko4Var;
        f20743c = new ko4();
    }

    /* JADX INFO: renamed from: a */
    public static int m12054a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1739j = 0;
        for (int i = 0; i < size; i++) {
            iM1739j += c10.m1739j(((Integer) list.get(i)).intValue());
        }
        return iM1739j;
    }

    /* JADX INFO: renamed from: b */
    public static int m12055b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (c10.m1737h(i) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static int m12056c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (c10.m1737h(i) + 8) * size;
    }

    /* JADX INFO: renamed from: d */
    public static int m12057d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1739j = 0;
        for (int i = 0; i < size; i++) {
            iM1739j += c10.m1739j(((Integer) list.get(i)).intValue());
        }
        return iM1739j;
    }

    /* JADX INFO: renamed from: e */
    public static int m12058e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1739j = 0;
        for (int i = 0; i < size; i++) {
            iM1739j += c10.m1739j(((Long) list.get(i)).longValue());
        }
        return iM1739j;
    }

    /* JADX INFO: renamed from: f */
    public static int m12059f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1738i = 0;
        for (int i = 0; i < size; i++) {
            int iIntValue = ((Integer) list.get(i)).intValue();
            iM1738i += c10.m1738i((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iM1738i;
    }

    /* JADX INFO: renamed from: g */
    public static int m12060g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1739j = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iM1739j += c10.m1739j((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iM1739j;
    }

    /* JADX INFO: renamed from: h */
    public static int m12061h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1738i = 0;
        for (int i = 0; i < size; i++) {
            iM1738i += c10.m1738i(((Integer) list.get(i)).intValue());
        }
        return iM1738i;
    }

    /* JADX INFO: renamed from: i */
    public static int m12062i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1739j = 0;
        for (int i = 0; i < size; i++) {
            iM1739j += c10.m1739j(((Long) list.get(i)).longValue());
        }
        return iM1739j;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: k */
    public static void m12064k(ko4 ko4Var, Object obj, Object obj2) {
        ko4Var.getClass();
        kb1 kb1Var = (kb1) obj;
        jo4 jo4Var = kb1Var.unknownFields;
        jo4 jo4Var2 = ((kb1) obj2).unknownFields;
        jo4 jo4Var3 = jo4.f8592f;
        if (!jo4Var3.equals(jo4Var2)) {
            if (jo4Var3.equals(jo4Var)) {
                int i = jo4Var.f8593a + jo4Var2.f8593a;
                int[] iArrCopyOf = Arrays.copyOf(jo4Var.f8594b, i);
                System.arraycopy(jo4Var2.f8594b, 0, iArrCopyOf, jo4Var.f8593a, jo4Var2.f8593a);
                Object[] objArrCopyOf = Arrays.copyOf(jo4Var.f8595c, i);
                System.arraycopy(jo4Var2.f8595c, 0, objArrCopyOf, jo4Var.f8593a, jo4Var2.f8593a);
                jo4Var = new jo4(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                jo4Var.getClass();
                if (!jo4Var2.equals(jo4Var3)) {
                    if (!jo4Var.f8597e) {
                        qg1.m9196d();
                        return;
                    }
                    int i2 = jo4Var.f8593a + jo4Var2.f8593a;
                    jo4Var.m6556a(i2);
                    System.arraycopy(jo4Var2.f8594b, 0, jo4Var.f8594b, jo4Var.f8593a, jo4Var2.f8593a);
                    System.arraycopy(jo4Var2.f8595c, 0, jo4Var.f8595c, jo4Var.f8593a, jo4Var2.f8593a);
                    jo4Var.f8593a = i2;
                }
            }
        }
        kb1Var.unknownFields = jo4Var;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m12065l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static void m12066m(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c10Var.m1755o(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = c10.f1936f;
            i3++;
        }
        c10Var.m1743D(i3);
        while (i2 < list.size()) {
            c10Var.m1753m(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m12067n(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                c10Var.getClass();
                c10Var.m1760t(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = c10.f1936f;
            i3 += 8;
        }
        c10Var.m1743D(i3);
        while (i2 < list.size()) {
            c10Var.m1761u(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m12068o(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c10Var.m1762v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int iM1739j = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM1739j += c10.m1739j(((Integer) list.get(i3)).intValue());
        }
        c10Var.m1743D(iM1739j);
        while (i2 < list.size()) {
            c10Var.m1763w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m12069p(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c10Var.m1758r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = c10.f1936f;
            i3 += 4;
        }
        c10Var.m1743D(i3);
        while (i2 < list.size()) {
            c10Var.m1759s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m12070q(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c10Var.m1760t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = c10.f1936f;
            i3 += 8;
        }
        c10Var.m1743D(i3);
        while (i2 < list.size()) {
            c10Var.m1761u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m12071r(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                c10Var.getClass();
                c10Var.m1758r(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = c10.f1936f;
            i3 += 4;
        }
        c10Var.m1743D(i3);
        while (i2 < list.size()) {
            c10Var.m1759s(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m12072s(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c10Var.m1762v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int iM1739j = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM1739j += c10.m1739j(((Integer) list.get(i3)).intValue());
        }
        c10Var.m1743D(iM1739j);
        while (i2 < list.size()) {
            c10Var.m1763w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m12073t(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c10Var.m1744E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int iM1739j = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM1739j += c10.m1739j(((Long) list.get(i3)).longValue());
        }
        c10Var.m1743D(iM1739j);
        while (i2 < list.size()) {
            c10Var.m1745F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m12074u(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c10Var.m1758r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = c10.f1936f;
            i3 += 4;
        }
        c10Var.m1743D(i3);
        while (i2 < list.size()) {
            c10Var.m1759s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m12075v(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c10Var.m1760t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = c10.f1936f;
            i3 += 8;
        }
        c10Var.m1743D(i3);
        while (i2 < list.size()) {
            c10Var.m1761u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m12076w(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                c10Var.m1742C(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int iM1738i = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iM1738i += c10.m1738i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c10Var.m1743D(iM1738i);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            c10Var.m1743D((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i2++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m12077x(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                c10Var.m1744E(i, (jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int iM1739j = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iM1739j += c10.m1739j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c10Var.m1743D(iM1739j);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            c10Var.m1745F((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i2++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m12078y(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c10Var.m1742C(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int iM1738i = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM1738i += c10.m1738i(((Integer) list.get(i3)).intValue());
        }
        c10Var.m1743D(iM1738i);
        while (i2 < list.size()) {
            c10Var.m1743D(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m12079z(int i, List list, r55 r55Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c10 c10Var = (c10) r55Var.f14600b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c10Var.m1744E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c10Var.m1741B(i, 2);
        int iM1739j = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM1739j += c10.m1739j(((Long) list.get(i3)).longValue());
        }
        c10Var.m1743D(iM1739j);
        while (i2 < list.size()) {
            c10Var.m1745F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: j */
    public static Object m12063j(Object obj, int i, ky1 ky1Var, Object obj2, ko4 ko4Var) {
        return obj2;
    }
}
