package p000;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dw3 extends C1545hu {

    /* JADX INFO: renamed from: e */
    public final transient byte[][] f3937e;

    /* JADX INFO: renamed from: f */
    public final transient int[] f3938f;

    public dw3(byte[][] bArr, int[] iArr) {
        super(C1545hu.f6799d.f6800a);
        this.f3937e = bArr;
        this.f3938f = iArr;
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: a */
    public final String mo3211a() {
        throw null;
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: c */
    public final C1545hu mo3212c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f3937e;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f3938f;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new C1545hu(bArrDigest);
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: d */
    public final int mo3213d() {
        return this.f3938f[this.f3937e.length - 1];
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: e */
    public final String mo3214e() {
        return m3226u().mo3214e();
    }

    @Override // p000.C1545hu
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1545hu) {
            C1545hu c1545hu = (C1545hu) obj;
            if (c1545hu.mo3213d() == mo3213d() && mo3219l(0, c1545hu, mo3213d())) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: f */
    public final int mo3215f(int i, byte[] bArr) {
        bArr.getClass();
        return m3226u().mo3215f(i, bArr);
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: h */
    public final byte[] mo3216h() {
        return mo3224r();
    }

    @Override // p000.C1545hu
    public final int hashCode() {
        int i = this.f6801b;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.f3937e;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.f3938f;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.f6801b = i3;
        return i3;
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: i */
    public final byte mo3217i(int i) {
        byte[][] bArr = this.f3937e;
        int length = bArr.length - 1;
        int[] iArr = this.f3938f;
        AbstractC2606oe.m8082f(iArr[length], i, 1L);
        int iM11790u = AbstractC3062yw.m11790u(this, i);
        return bArr[iM11790u][(i - (iM11790u == 0 ? 0 : iArr[iM11790u - 1])) + iArr[bArr.length + iM11790u]];
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: j */
    public final int mo3218j(byte[] bArr) {
        bArr.getClass();
        return m3226u().mo3218j(bArr);
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: l */
    public final boolean mo3219l(int i, C1545hu c1545hu, int i2) {
        c1545hu.getClass();
        if (i >= 0 && i <= mo3213d() - i2) {
            int i3 = i2 + i;
            int iM11790u = AbstractC3062yw.m11790u(this, i);
            int i4 = 0;
            while (i < i3) {
                int[] iArr = this.f3938f;
                int i5 = iM11790u == 0 ? 0 : iArr[iM11790u - 1];
                int i6 = iArr[iM11790u] - i5;
                byte[][] bArr = this.f3937e;
                int i7 = iArr[bArr.length + iM11790u];
                int iMin = Math.min(i3, i6 + i5) - i;
                if (c1545hu.mo3220m(i4, bArr[iM11790u], (i - i5) + i7, iMin)) {
                    i4 += iMin;
                    i += iMin;
                    iM11790u++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: m */
    public final boolean mo3220m(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i < 0 || i > mo3213d() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iM11790u = AbstractC3062yw.m11790u(this, i);
        while (i < i4) {
            int[] iArr = this.f3938f;
            int i5 = iM11790u == 0 ? 0 : iArr[iM11790u - 1];
            int i6 = iArr[iM11790u] - i5;
            byte[][] bArr2 = this.f3937e;
            int i7 = iArr[bArr2.length + iM11790u];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!AbstractC2606oe.m8076c(bArr2[iM11790u], (i - i5) + i7, i2, bArr, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iM11790u++;
        }
        return true;
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: n */
    public final String mo3221n(Charset charset) {
        charset.getClass();
        return m3226u().mo3221n(charset);
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: o */
    public final C1545hu mo3222o(int i, int i2) {
        if (i2 == -1234567890) {
            i2 = mo3213d();
        }
        if (i < 0) {
            C0522cg.m1951k(vc4.m10662o(i, "beginIndex=", " < 0"));
            return null;
        }
        if (i2 > mo3213d()) {
            StringBuilder sbM7639o = n32.m7639o(i2, "endIndex=", " > length(");
            sbM7639o.append(mo3213d());
            sbM7639o.append(')');
            throw new IllegalArgumentException(sbM7639o.toString().toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            C0522cg.m1951k(n32.m7628d(i2, i, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i == 0 && i2 == mo3213d()) {
            return this;
        }
        if (i == i2) {
            return C1545hu.f6799d;
        }
        int iM11790u = AbstractC3062yw.m11790u(this, i);
        int iM11790u2 = AbstractC3062yw.m11790u(this, i2 - 1);
        byte[][] bArr = this.f3937e;
        byte[][] bArr2 = (byte[][]) AbstractC2606oe.m8099o(bArr, iM11790u, iM11790u2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f3938f;
        if (iM11790u <= iM11790u2) {
            int i4 = iM11790u;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(iArr2[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr2.length] = iArr2[bArr.length + i4];
                if (i4 == iM11790u2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iM11790u != 0 ? iArr2[iM11790u - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i7) + iArr[length];
        return new dw3(bArr2, iArr);
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: q */
    public final C1545hu mo3223q() {
        return m3226u().mo3223q();
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: r */
    public final byte[] mo3224r() {
        byte[] bArr = new byte[mo3213d()];
        byte[][] bArr2 = this.f3937e;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.f3938f;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            AbstractC2606oe.m8090j(bArr2[i], i3, i4, bArr, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // p000.C1545hu
    /* JADX INFO: renamed from: t */
    public final void mo3225t(C2714qs c2714qs, int i) {
        int iM11790u = AbstractC3062yw.m11790u(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.f3938f;
            int i3 = iM11790u == 0 ? 0 : iArr[iM11790u - 1];
            int i4 = iArr[iM11790u] - i3;
            byte[][] bArr = this.f3937e;
            int i5 = iArr[bArr.length + iM11790u];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            yv3 yv3Var = new yv3(bArr[iM11790u], i6, i6 + iMin, true, false);
            yv3 yv3Var2 = c2714qs.f14364a;
            if (yv3Var2 == null) {
                yv3Var.f20047g = yv3Var;
                yv3Var.f20046f = yv3Var;
                c2714qs.f14364a = yv3Var;
            } else {
                yv3 yv3Var3 = yv3Var2.f20047g;
                yv3Var3.getClass();
                yv3Var3.m11763b(yv3Var);
            }
            i2 += iMin;
            iM11790u++;
        }
        c2714qs.f14365b += (long) i;
    }

    @Override // p000.C1545hu
    public final String toString() {
        return m3226u().toString();
    }

    /* JADX INFO: renamed from: u */
    public final C1545hu m3226u() {
        return new C1545hu(mo3224r());
    }
}
