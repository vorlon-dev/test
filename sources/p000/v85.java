package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v85 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final u85 f17534b = new u85(ka5.f9056a);

    /* JADX INFO: renamed from: a */
    public int f17535a;

    static {
        int i = q85.f13994a;
    }

    /* JADX INFO: renamed from: h */
    public static u85 m10618h(byte[] bArr, int i, int i2) {
        try {
            return m10619i(bArr, i, i2);
        } catch (pa5 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    /* JADX INFO: renamed from: i */
    public static u85 m10619i(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return f17534b;
        }
        m10620k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new u85(bArr2);
    }

    /* JADX INFO: renamed from: k */
    public static int m10620k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ boolean m10621l(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i + i3;
        m10620k(i, i4, bArr.length);
        m10620k(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public abstract byte mo9761a(int i);

    /* JADX INFO: renamed from: b */
    public abstract int mo9762b();

    /* JADX INFO: renamed from: c */
    public abstract t85 mo9763c(int i, int i2);

    /* JADX INFO: renamed from: d */
    public abstract void mo9764d(int i, byte[] bArr);

    /* JADX INFO: renamed from: e */
    public abstract void mo9765e(j95 j95Var);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v85)) {
            return false;
        }
        v85 v85Var = (v85) obj;
        int iMo9762b = mo9762b();
        if (iMo9762b != v85Var.mo9762b()) {
            return false;
        }
        if (iMo9762b == 0) {
            return true;
        }
        int i = this.f17535a;
        int i2 = v85Var.f17535a;
        if (i == 0 || i2 == 0 || i == i2) {
            return mo9766f(v85Var);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo9766f(v85 v85Var);

    /* JADX INFO: renamed from: g */
    public abstract int mo9767g(int i, int i2);

    public final int hashCode() {
        int iMo9767g = this.f17535a;
        if (iMo9767g == 0) {
            int iMo9762b = mo9762b();
            iMo9767g = mo9767g(iMo9762b, iMo9762b);
            if (iMo9767g == 0) {
                iMo9767g = 1;
            }
            this.f17535a = iMo9767g;
        }
        return iMo9767g;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C2916vf(this);
    }

    /* JADX INFO: renamed from: j */
    public final byte[] m10622j() {
        int iMo9762b = mo9762b();
        if (iMo9762b == 0) {
            return ka5.f9056a;
        }
        byte[] bArr = new byte[iMo9762b];
        mo9764d(iMo9762b, bArr);
        return bArr;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iMo9762b = mo9762b();
        String strM8087h0 = mo9762b() <= 50 ? AbstractC2606oe.m8087h0(m10622j()) : AbstractC2606oe.m8087h0(mo9763c(0, 47).m10622j()).concat("...");
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iMo9762b);
        sb.append(" contents=\"");
        return vc4.m10665r(sb, strM8087h0, "\">");
    }
}
