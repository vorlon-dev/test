package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fl2 {

    /* JADX INFO: renamed from: c */
    public static final Logger f5119c = Logger.getLogger(fl2.class.getName());

    /* JADX INFO: renamed from: d */
    public static final jg1 f5120d = new jg1(21);

    /* JADX INFO: renamed from: e */
    public static final C2752rn f5121e;

    /* JADX INFO: renamed from: a */
    public Object[] f5122a;

    /* JADX INFO: renamed from: b */
    public int f5123b;

    static {
        C2752rn c2752rn = C2840tn.f16285e;
        if (c2752rn.f16289b != null) {
            c2752rn = new C2752rn(c2752rn.f16288a, (Character) null);
        }
        f5121e = c2752rn;
    }

    /* JADX INFO: renamed from: a */
    public final void m3663a(cl2 cl2Var) {
        if (this.f5123b == 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = this.f5123b;
            if (i >= i3) {
                Arrays.fill(this.f5122a, i2 * 2, i3 * 2, (Object) null);
                this.f5123b = i2;
                return;
            }
            if (!Arrays.equals(cl2Var.f2352b, m3667e(i))) {
                byte[] bArrM3667e = m3667e(i);
                Object[] objArr = this.f5122a;
                int i4 = i2 * 2;
                objArr[i4] = bArrM3667e;
                Object obj = objArr[(i * 2) + 1];
                if (objArr instanceof byte[][]) {
                    m3664b(objArr.length);
                }
                this.f5122a[i4 + 1] = obj;
                i2++;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3664b(int i) {
        Object[] objArr = new Object[i];
        int i2 = this.f5123b;
        if (i2 != 0) {
            System.arraycopy(this.f5122a, 0, objArr, 0, i2 * 2);
        }
        this.f5122a = objArr;
    }

    /* JADX INFO: renamed from: c */
    public final Object m3665c(cl2 cl2Var) {
        int i = this.f5123b;
        do {
            i--;
            if (i < 0) {
                return null;
            }
        } while (!Arrays.equals(cl2Var.f2352b, m3667e(i)));
        Object obj = this.f5122a[(i * 2) + 1];
        if (obj instanceof byte[]) {
            return cl2Var.mo398a((byte[]) obj);
        }
        obj.getClass();
        xh2.m11303i();
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m3666d(fl2 fl2Var) {
        int i = fl2Var.f5123b;
        if (i == 0) {
            return;
        }
        Object[] objArr = this.f5122a;
        int length = objArr != null ? objArr.length : 0;
        int i2 = this.f5123b;
        int i3 = length - (i2 * 2);
        if (i2 == 0 || i3 < i * 2) {
            m3664b((i * 2) + (i2 * 2));
        }
        System.arraycopy(fl2Var.f5122a, 0, this.f5122a, this.f5123b * 2, fl2Var.f5123b * 2);
        this.f5123b += fl2Var.f5123b;
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m3667e(int i) {
        return (byte[]) this.f5122a[i * 2];
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX INFO: renamed from: f */
    public final void m3668f(cl2 cl2Var, Object obj) {
        jd1.m6448t(cl2Var, Constants.KEY);
        jd1.m6448t(obj, "value");
        int i = this.f5123b;
        int i2 = i * 2;
        if (i2 == 0) {
            m3664b(Math.max(i * 4, 8));
        } else {
            Object[] objArr = this.f5122a;
            if (i2 == (objArr != null ? objArr.length : 0)) {
                m3664b(Math.max(i * 4, 8));
            }
        }
        int i3 = this.f5123b;
        this.f5122a[i3 * 2] = cl2Var.f2352b;
        this.f5122a[(i3 * 2) + 1] = cl2Var.mo399b(obj);
        this.f5123b++;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i = 0; i < this.f5123b; i++) {
            if (i != 0) {
                sb.append(',');
            }
            byte[] bArrM3667e = m3667e(i);
            Charset charset = AbstractC2582ny.f11451a;
            String str = new String(bArrM3667e, charset);
            sb.append(str);
            sb.append('=');
            boolean zEndsWith = str.endsWith("-bin");
            Object[] objArr = this.f5122a;
            if (zEndsWith) {
                Object obj = objArr[(i * 2) + 1];
                if (!(obj instanceof byte[])) {
                    ba0.m1387z(obj);
                    throw null;
                }
                sb.append(f5121e.m10072c((byte[]) obj));
            } else {
                Object obj2 = objArr[(i * 2) + 1];
                if (!(obj2 instanceof byte[])) {
                    ba0.m1387z(obj2);
                    throw null;
                }
                sb.append(new String((byte[]) obj2, charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
