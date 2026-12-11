package p000;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j92 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8280a = 0;

    /* JADX INFO: renamed from: b */
    public List f8281b;

    /* JADX INFO: renamed from: c */
    public C3045yf f8282c;

    /* JADX INFO: renamed from: d */
    public Object[][] f8283d;

    public j92(List list, C3045yf c3045yf, Object[][] objArr) {
        jd1.m6448t(list, "addresses are not set");
        this.f8281b = list;
        jd1.m6448t(c3045yf, "attrs");
        this.f8282c = c3045yf;
        jd1.m6448t(objArr, "customOptions");
        this.f8283d = objArr;
    }

    /* JADX INFO: renamed from: c */
    public static j92 m6366c() {
        j92 j92Var = new j92();
        j92Var.f8282c = C3045yf.f19635b;
        j92Var.f8283d = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        return j92Var;
    }

    /* JADX INFO: renamed from: a */
    public void m6367a(n92 n92Var) {
        Object[][] objArr;
        sn5 sn5Var;
        int length = 0;
        while (true) {
            objArr = this.f8283d;
            int length2 = objArr.length;
            sn5Var = o92.f11670c;
            if (length >= length2) {
                length = -1;
                break;
            } else if (sn5Var == objArr[length][0]) {
                break;
            } else {
                length++;
            }
        }
        if (length == -1) {
            Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length + 1, 2);
            Object[][] objArr3 = this.f8283d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f8283d = objArr2;
            length = objArr2.length - 1;
        }
        this.f8283d[length] = new Object[]{sn5Var, n92Var};
    }

    /* JADX INFO: renamed from: b */
    public Object m6368b() {
        int i = 0;
        while (true) {
            Object[][] objArr = this.f8283d;
            if (i >= objArr.length) {
                return null;
            }
            Object[] objArr2 = objArr[i];
            if (o92.f11670c == objArr2[0]) {
                return objArr2[1];
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m6369d(List list) {
        jd1.m6443o(!list.isEmpty(), "addrs is empty");
        this.f8281b = Collections.unmodifiableList(new ArrayList(list));
    }

    public String toString() {
        switch (this.f8280a) {
            case 1:
                u11 u11VarM9565A = rl5.m9565A(this);
                u11VarM9565A.m10230b(this.f8281b, "addrs");
                u11VarM9565A.m10230b(this.f8282c, "attrs");
                u11VarM9565A.m10230b(Arrays.deepToString(this.f8283d), "customOptions");
                return u11VarM9565A.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j92() {
    }
}
