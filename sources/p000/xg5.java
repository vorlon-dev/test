package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xg5 implements Serializable, Iterable {

    /* JADX INFO: renamed from: b */
    public static final ah5 f18961b = new ah5(oh5.f11836a);

    /* JADX INFO: renamed from: c */
    public static final qb4 f18962c = new qb4(8);

    /* JADX INFO: renamed from: a */
    public int f18963a;

    /* JADX INFO: renamed from: c */
    public static int m11292c(int i, int i2, int i3) {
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

    /* JADX INFO: renamed from: e */
    public static ah5 m11293e(byte[] bArr, int i, int i2) {
        try {
            return m11295i(bArr, i, i2);
        } catch (th5 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ boolean m11294h(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i + i3;
        m11292c(i, i4, bArr.length);
        m11292c(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static ah5 m11295i(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return f18961b;
        }
        m11292c(i, i + i2, bArr.length);
        f18962c.getClass();
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new ah5(bArr2);
    }

    /* JADX INFO: renamed from: a */
    public abstract byte mo371a(int i);

    /* JADX INFO: renamed from: b */
    public abstract int mo372b();

    /* JADX INFO: renamed from: d */
    public abstract zg5 mo373d(int i, int i2);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xg5)) {
            return false;
        }
        xg5 xg5Var = (xg5) obj;
        int iMo372b = mo372b();
        if (iMo372b != xg5Var.mo372b()) {
            return false;
        }
        if (iMo372b == 0) {
            return true;
        }
        int i = this.f18963a;
        int i2 = xg5Var.f18963a;
        if (i == 0 || i2 == 0 || i == i2) {
            return mo375g(xg5Var);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo374f(int i, byte[] bArr);

    /* JADX INFO: renamed from: g */
    public abstract boolean mo375g(xg5 xg5Var);

    public final int hashCode() {
        int iMo377k = this.f18963a;
        if (iMo377k == 0) {
            int iMo372b = mo372b();
            iMo377k = mo377k(iMo372b, iMo372b);
            if (iMo377k == 0) {
                iMo377k = 1;
            }
            this.f18963a = iMo377k;
        }
        return iMo377k;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C2916vf(this);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo376j(xj0 xj0Var);

    /* JADX INFO: renamed from: k */
    public abstract int mo377k(int i, int i2);

    /* JADX INFO: renamed from: l */
    public abstract bh5 mo378l();

    /* JADX INFO: renamed from: m */
    public final byte[] m11296m() {
        int iMo372b = mo372b();
        if (iMo372b == 0) {
            return oh5.f11836a;
        }
        byte[] bArr = new byte[iMo372b];
        mo374f(iMo372b, bArr);
        return bArr;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iMo372b = mo372b();
        String strM4768B = mo372b() <= 50 ? i15.m4768B(m11296m()) : i15.m4768B(mo373d(0, 47).m11296m()).concat("...");
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iMo372b);
        sb.append(" contents=\"");
        return vc4.m10665r(sb, strM4768B, "\">");
    }
}
