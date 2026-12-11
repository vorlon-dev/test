package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i10 extends jd1 {
    /* JADX INFO: renamed from: o0 */
    public static int m4762o0(List list) {
        list.getClass();
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: p0 */
    public static List m4763p0(Object... objArr) {
        if (objArr.length <= 0) {
            return mr0.f10746a;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    /* JADX INFO: renamed from: q0 */
    public static ArrayList m4764q0(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C2698qd(objArr, true));
    }

    /* JADX INFO: renamed from: r0 */
    public static final List m4765r0(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : jd1.m6413S(list.get(0));
        }
        return mr0.f10746a;
    }

    /* JADX INFO: renamed from: s0 */
    public static void m4766s0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
