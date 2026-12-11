package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zb5 {

    /* JADX INFO: renamed from: a */
    public static final xp0 f20423a;

    static {
        int i = q85.f13994a;
        f20423a = new xp0(6);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m11913a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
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
    /* JADX INFO: renamed from: b */
    public static void m11914b(Object obj, Object obj2) {
        aa5 aa5Var = (aa5) obj;
        hc5 hc5Var = aa5Var.zzc;
        hc5 hc5Var2 = ((aa5) obj2).zzc;
        hc5 hc5Var3 = hc5.f6502f;
        if (!hc5Var3.equals(hc5Var2)) {
            if (hc5Var3.equals(hc5Var)) {
                int i = hc5Var.f6503a + hc5Var2.f6503a;
                int[] iArrCopyOf = Arrays.copyOf(hc5Var.f6504b, i);
                System.arraycopy(hc5Var2.f6504b, 0, iArrCopyOf, hc5Var.f6503a, hc5Var2.f6503a);
                Object[] objArrCopyOf = Arrays.copyOf(hc5Var.f6505c, i);
                System.arraycopy(hc5Var2.f6505c, 0, objArrCopyOf, hc5Var.f6503a, hc5Var2.f6503a);
                hc5Var = new hc5(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                hc5Var.getClass();
                if (!hc5Var2.equals(hc5Var3)) {
                    if (!hc5Var.f6507e) {
                        qg1.m9196d();
                        return;
                    }
                    int i2 = hc5Var.f6503a + hc5Var2.f6503a;
                    hc5Var.m4481e(i2);
                    System.arraycopy(hc5Var2.f6504b, 0, hc5Var.f6504b, hc5Var.f6503a, hc5Var2.f6503a);
                    System.arraycopy(hc5Var2.f6505c, 0, hc5Var.f6505c, hc5Var.f6503a, hc5Var2.f6503a);
                    hc5Var.f6503a = i2;
                }
            }
        }
        aa5Var.zzc = hc5Var;
    }

    /* JADX INFO: renamed from: c */
    public static Object m11915c(Object obj, int i, ma5 ma5Var, j85 j85Var, Object obj2, xp0 xp0Var) {
        if (j85Var == null) {
            return obj2;
        }
        if (ma5Var == null) {
            Iterator it = ma5Var.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!j85Var.m6357a(iIntValue)) {
                    if (obj2 == null) {
                        xp0Var.getClass();
                        obj2 = xp0.m11358k(obj);
                    }
                    xp0Var.getClass();
                    ((hc5) obj2).m4480d(i << 3, Long.valueOf(iIntValue));
                    it.remove();
                }
            }
            return obj2;
        }
        int size = ma5Var.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) ma5Var.get(i3);
            int iIntValue2 = num.intValue();
            if (j85Var.m6357a(iIntValue2)) {
                if (i3 != i2) {
                    ma5Var.set(i2, num);
                }
                i2++;
            } else {
                if (obj2 == null) {
                    xp0Var.getClass();
                    obj2 = xp0.m11358k(obj);
                }
                xp0Var.getClass();
                ((hc5) obj2).m4480d(i << 3, Long.valueOf(iIntValue2));
            }
        }
        if (i2 != size) {
            ma5Var.subList(i2, size).clear();
        }
        return obj2;
    }

    /* JADX INFO: renamed from: d */
    public static void m11916d(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                j95Var.mo252i(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        j95Var.mo261r(i3);
        while (i2 < list.size()) {
            j95Var.mo264u(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m11917e(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                j95Var.mo250g(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        j95Var.mo261r(i3);
        while (i2 < list.size()) {
            j95Var.mo262s(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m11918f(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof sa5)) {
            if (!z) {
                while (i2 < list.size()) {
                    j95Var.mo251h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int iM6371b = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM6371b += j95.m6371b(((Long) list.get(i3)).longValue());
            }
            j95Var.mo261r(iM6371b);
            while (i2 < list.size()) {
                j95Var.mo263t(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sa5 sa5Var = (sa5) list;
        if (!z) {
            while (i2 < sa5Var.f15310c) {
                j95Var.mo251h(i, sa5Var.m9784b(i2));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int iM6371b2 = 0;
        for (int i4 = 0; i4 < sa5Var.f15310c; i4++) {
            iM6371b2 += j95.m6371b(sa5Var.m9784b(i4));
        }
        j95Var.mo261r(iM6371b2);
        while (i2 < sa5Var.f15310c) {
            j95Var.mo263t(sa5Var.m9784b(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m11919g(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof sa5)) {
            if (!z) {
                while (i2 < list.size()) {
                    j95Var.mo251h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int iM6371b = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM6371b += j95.m6371b(((Long) list.get(i3)).longValue());
            }
            j95Var.mo261r(iM6371b);
            while (i2 < list.size()) {
                j95Var.mo263t(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sa5 sa5Var = (sa5) list;
        if (!z) {
            while (i2 < sa5Var.f15310c) {
                j95Var.mo251h(i, sa5Var.m9784b(i2));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int iM6371b2 = 0;
        for (int i4 = 0; i4 < sa5Var.f15310c; i4++) {
            iM6371b2 += j95.m6371b(sa5Var.m9784b(i4));
        }
        j95Var.mo261r(iM6371b2);
        while (i2 < sa5Var.f15310c) {
            j95Var.mo263t(sa5Var.m9784b(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m11920h(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof sa5)) {
            if (!z) {
                while (i2 < list.size()) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    j95Var.mo251h(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int iM6371b = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iM6371b += j95.m6371b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            j95Var.mo261r(iM6371b);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                j95Var.mo263t((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        sa5 sa5Var = (sa5) list;
        if (!z) {
            while (i2 < sa5Var.f15310c) {
                long jM9784b = sa5Var.m9784b(i2);
                j95Var.mo251h(i, (jM9784b >> 63) ^ (jM9784b + jM9784b));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int iM6371b2 = 0;
        for (int i4 = 0; i4 < sa5Var.f15310c; i4++) {
            long jM9784b2 = sa5Var.m9784b(i4);
            iM6371b2 += j95.m6371b((jM9784b2 >> 63) ^ (jM9784b2 + jM9784b2));
        }
        j95Var.mo261r(iM6371b2);
        while (i2 < sa5Var.f15310c) {
            long jM9784b3 = sa5Var.m9784b(i2);
            j95Var.mo263t((jM9784b3 >> 63) ^ (jM9784b3 + jM9784b3));
            i2++;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m11921i(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof sa5)) {
            if (!z) {
                while (i2 < list.size()) {
                    j95Var.mo252i(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            j95Var.mo261r(i3);
            while (i2 < list.size()) {
                j95Var.mo264u(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sa5 sa5Var = (sa5) list;
        if (!z) {
            while (i2 < sa5Var.f15310c) {
                j95Var.mo252i(i, sa5Var.m9784b(i2));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < sa5Var.f15310c; i6++) {
            sa5Var.m9784b(i6);
            i5 += 8;
        }
        j95Var.mo261r(i5);
        while (i2 < sa5Var.f15310c) {
            j95Var.mo264u(sa5Var.m9784b(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m11922j(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof sa5)) {
            if (!z) {
                while (i2 < list.size()) {
                    j95Var.mo252i(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            j95Var.mo261r(i3);
            while (i2 < list.size()) {
                j95Var.mo264u(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sa5 sa5Var = (sa5) list;
        if (!z) {
            while (i2 < sa5Var.f15310c) {
                j95Var.mo252i(i, sa5Var.m9784b(i2));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < sa5Var.f15310c; i6++) {
            sa5Var.m9784b(i6);
            i5 += 8;
        }
        j95Var.mo261r(i5);
        while (i2 < sa5Var.f15310c) {
            j95Var.mo264u(sa5Var.m9784b(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m11923k(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof ca5)) {
            if (!z) {
                while (i2 < list.size()) {
                    j95Var.mo248e(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int iM6371b = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM6371b += j95.m6371b(((Integer) list.get(i3)).intValue());
            }
            j95Var.mo261r(iM6371b);
            while (i2 < list.size()) {
                j95Var.mo260q(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ca5 ca5Var = (ca5) list;
        if (!z) {
            while (i2 < ca5Var.f2148c) {
                j95Var.mo248e(i, ca5Var.m1894c(i2));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int iM6371b2 = 0;
        for (int i4 = 0; i4 < ca5Var.f2148c; i4++) {
            iM6371b2 += j95.m6371b(ca5Var.m1894c(i4));
        }
        j95Var.mo261r(iM6371b2);
        while (i2 < ca5Var.f2148c) {
            j95Var.mo260q(ca5Var.m1894c(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m11924l(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof ca5)) {
            if (!z) {
                while (i2 < list.size()) {
                    j95Var.mo249f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int iM6370a = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM6370a += j95.m6370a(((Integer) list.get(i3)).intValue());
            }
            j95Var.mo261r(iM6370a);
            while (i2 < list.size()) {
                j95Var.mo261r(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ca5 ca5Var = (ca5) list;
        if (!z) {
            while (i2 < ca5Var.f2148c) {
                j95Var.mo249f(i, ca5Var.m1894c(i2));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int iM6370a2 = 0;
        for (int i4 = 0; i4 < ca5Var.f2148c; i4++) {
            iM6370a2 += j95.m6370a(ca5Var.m1894c(i4));
        }
        j95Var.mo261r(iM6370a2);
        while (i2 < ca5Var.f2148c) {
            j95Var.mo261r(ca5Var.m1894c(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m11925m(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof ca5)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    j95Var.mo249f(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int iM6370a = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iM6370a += j95.m6370a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            j95Var.mo261r(iM6370a);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                j95Var.mo261r((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        ca5 ca5Var = (ca5) list;
        if (!z) {
            while (i2 < ca5Var.f2148c) {
                int iM1894c = ca5Var.m1894c(i2);
                j95Var.mo249f(i, (iM1894c >> 31) ^ (iM1894c + iM1894c));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int iM6370a2 = 0;
        for (int i4 = 0; i4 < ca5Var.f2148c; i4++) {
            int iM1894c2 = ca5Var.m1894c(i4);
            iM6370a2 += j95.m6370a((iM1894c2 >> 31) ^ (iM1894c2 + iM1894c2));
        }
        j95Var.mo261r(iM6370a2);
        while (i2 < ca5Var.f2148c) {
            int iM1894c3 = ca5Var.m1894c(i2);
            j95Var.mo261r((iM1894c3 >> 31) ^ (iM1894c3 + iM1894c3));
            i2++;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m11926n(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof ca5)) {
            if (!z) {
                while (i2 < list.size()) {
                    j95Var.mo250g(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            j95Var.mo261r(i3);
            while (i2 < list.size()) {
                j95Var.mo262s(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ca5 ca5Var = (ca5) list;
        if (!z) {
            while (i2 < ca5Var.f2148c) {
                j95Var.mo250g(i, ca5Var.m1894c(i2));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < ca5Var.f2148c; i6++) {
            ca5Var.m1894c(i6);
            i5 += 4;
        }
        j95Var.mo261r(i5);
        while (i2 < ca5Var.f2148c) {
            j95Var.mo262s(ca5Var.m1894c(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m11927o(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof ca5)) {
            if (!z) {
                while (i2 < list.size()) {
                    j95Var.mo250g(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            j95Var.mo261r(i3);
            while (i2 < list.size()) {
                j95Var.mo262s(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ca5 ca5Var = (ca5) list;
        if (!z) {
            while (i2 < ca5Var.f2148c) {
                j95Var.mo250g(i, ca5Var.m1894c(i2));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < ca5Var.f2148c; i6++) {
            ca5Var.m1894c(i6);
            i5 += 4;
        }
        j95Var.mo261r(i5);
        while (i2 < ca5Var.f2148c) {
            j95Var.mo262s(ca5Var.m1894c(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m11928p(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!(list instanceof ca5)) {
            if (!z) {
                while (i2 < list.size()) {
                    j95Var.mo248e(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            j95Var.mo247d(i, 2);
            int iM6371b = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM6371b += j95.m6371b(((Integer) list.get(i3)).intValue());
            }
            j95Var.mo261r(iM6371b);
            while (i2 < list.size()) {
                j95Var.mo260q(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ca5 ca5Var = (ca5) list;
        if (!z) {
            while (i2 < ca5Var.f2148c) {
                j95Var.mo248e(i, ca5Var.m1894c(i2));
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int iM6371b2 = 0;
        for (int i4 = 0; i4 < ca5Var.f2148c; i4++) {
            iM6371b2 += j95.m6371b(ca5Var.m1894c(i4));
        }
        j95Var.mo261r(iM6371b2);
        while (i2 < ca5Var.f2148c) {
            j95Var.mo260q(ca5Var.m1894c(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m11929q(int i, List list, l95 l95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j95 j95Var = (j95) l95Var.f9750b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                j95Var.mo253j(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        j95Var.mo247d(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        j95Var.mo261r(i3);
        while (i2 < list.size()) {
            j95Var.mo259p(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static int m11930r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof sa5)) {
            int iM6371b = 0;
            while (i < size) {
                iM6371b += j95.m6371b(((Long) list.get(i)).longValue());
                i++;
            }
            return iM6371b;
        }
        sa5 sa5Var = (sa5) list;
        int iM6371b2 = 0;
        while (i < size) {
            iM6371b2 += j95.m6371b(sa5Var.m9784b(i));
            i++;
        }
        return iM6371b2;
    }

    /* JADX INFO: renamed from: s */
    public static int m11931s(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof sa5)) {
            int iM6371b = 0;
            while (i < size) {
                iM6371b += j95.m6371b(((Long) list.get(i)).longValue());
                i++;
            }
            return iM6371b;
        }
        sa5 sa5Var = (sa5) list;
        int iM6371b2 = 0;
        while (i < size) {
            iM6371b2 += j95.m6371b(sa5Var.m9784b(i));
            i++;
        }
        return iM6371b2;
    }

    /* JADX INFO: renamed from: t */
    public static int m11932t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof sa5)) {
            int iM6371b = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iM6371b += j95.m6371b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iM6371b;
        }
        sa5 sa5Var = (sa5) list;
        int iM6371b2 = 0;
        while (i < size) {
            long jM9784b = sa5Var.m9784b(i);
            iM6371b2 += j95.m6371b((jM9784b >> 63) ^ (jM9784b + jM9784b));
            i++;
        }
        return iM6371b2;
    }

    /* JADX INFO: renamed from: u */
    public static int m11933u(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ca5)) {
            int iM6371b = 0;
            while (i < size) {
                iM6371b += j95.m6371b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM6371b;
        }
        ca5 ca5Var = (ca5) list;
        int iM6371b2 = 0;
        while (i < size) {
            iM6371b2 += j95.m6371b(ca5Var.m1894c(i));
            i++;
        }
        return iM6371b2;
    }

    /* JADX INFO: renamed from: v */
    public static int m11934v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ca5)) {
            int iM6371b = 0;
            while (i < size) {
                iM6371b += j95.m6371b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM6371b;
        }
        ca5 ca5Var = (ca5) list;
        int iM6371b2 = 0;
        while (i < size) {
            iM6371b2 += j95.m6371b(ca5Var.m1894c(i));
            i++;
        }
        return iM6371b2;
    }

    /* JADX INFO: renamed from: w */
    public static int m11935w(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ca5)) {
            int iM6370a = 0;
            while (i < size) {
                iM6370a += j95.m6370a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM6370a;
        }
        ca5 ca5Var = (ca5) list;
        int iM6370a2 = 0;
        while (i < size) {
            iM6370a2 += j95.m6370a(ca5Var.m1894c(i));
            i++;
        }
        return iM6370a2;
    }

    /* JADX INFO: renamed from: x */
    public static int m11936x(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ca5)) {
            int iM6370a = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iM6370a += j95.m6370a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iM6370a;
        }
        ca5 ca5Var = (ca5) list;
        int iM6370a2 = 0;
        while (i < size) {
            int iM1894c = ca5Var.m1894c(i);
            iM6370a2 += j95.m6370a((iM1894c >> 31) ^ (iM1894c + iM1894c));
            i++;
        }
        return iM6370a2;
    }

    /* JADX INFO: renamed from: y */
    public static int m11937y(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (j95.m6370a(i << 3) + 4) * size;
    }

    /* JADX INFO: renamed from: z */
    public static int m11938z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (j95.m6370a(i << 3) + 8) * size;
    }
}
