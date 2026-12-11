package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: fu */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C1454fu implements Iterable, Serializable {

    /* JADX INFO: renamed from: c */
    public static final C1454fu f5401c = new C1454fu(ly1.f10267b);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1286cu f5402d;

    /* JADX INFO: renamed from: a */
    public int f5403a = 0;

    /* JADX INFO: renamed from: b */
    public final byte[] f5404b;

    static {
        f5402d = AbstractC2451l8.m7108a() ? new xp0(10) : new sn5(9);
    }

    public C1454fu(byte[] bArr) {
        bArr.getClass();
        this.f5404b = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static int m3893b(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            C0522cg.m1949i(vc4.m10662o(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            C0522cg.m1949i(n32.m7628d(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        C0522cg.m1949i(n32.m7628d(i2, i3, "End index: ", " >= "));
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static C1454fu m3894c(byte[] bArr, int i, int i2) {
        m3893b(i, i + i2, bArr.length);
        return new C1454fu(f5402d.copyFrom(bArr, i, i2));
    }

    /* JADX INFO: renamed from: a */
    public byte mo1646a(int i) {
        return this.f5404b[i];
    }

    /* JADX INFO: renamed from: d */
    public void mo1647d(int i, byte[] bArr) {
        System.arraycopy(this.f5404b, 0, bArr, 0, i);
    }

    /* JADX INFO: renamed from: e */
    public int mo1648e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C1454fu) && size() == ((C1454fu) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof C1454fu)) {
                return obj.equals(this);
            }
            C1454fu c1454fu = (C1454fu) obj;
            int i = this.f5403a;
            int i2 = c1454fu.f5403a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > c1454fu.size()) {
                    nl5.m7794b(size, size());
                    return false;
                }
                if (size > c1454fu.size()) {
                    StringBuilder sbM7639o = n32.m7639o(size, "Ran off end of other: 0, ", ", ");
                    sbM7639o.append(c1454fu.size());
                    throw new IllegalArgumentException(sbM7639o.toString());
                }
                byte[] bArr = c1454fu.f5404b;
                int iMo1648e = mo1648e() + size;
                int iMo1648e2 = mo1648e();
                int iMo1648e3 = c1454fu.mo1648e();
                while (iMo1648e2 < iMo1648e) {
                    if (this.f5404b[iMo1648e2] == bArr[iMo1648e3]) {
                        iMo1648e2++;
                        iMo1648e3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public byte mo1649f(int i) {
        return this.f5404b[i];
    }

    public final int hashCode() {
        int i = this.f5403a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int iMo1648e = mo1648e();
        int i2 = size;
        for (int i3 = iMo1648e; i3 < iMo1648e + size; i3++) {
            i2 = (i2 * 31) + this.f5404b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.f5403a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2916vf(this);
    }

    public int size() {
        return this.f5404b.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = ym4.m11697l(this);
        } else {
            int iM3893b = m3893b(0, 47, size());
            strConcat = ym4.m11697l(iM3893b == 0 ? f5401c : new C0494bu(this.f5404b, mo1648e(), iM3893b)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return vc4.m10665r(sb, strConcat, "\">");
    }
}
