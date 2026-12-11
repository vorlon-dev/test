package p000;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Unit;

/* JADX INFO: renamed from: hu */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class C1545hu implements Serializable, Comparable {
    public static final C1331du Companion = new C1331du();

    /* JADX INFO: renamed from: d */
    public static final C1545hu f6799d = new C1545hu(new byte[0]);

    /* JADX INFO: renamed from: a */
    public final byte[] f6800a;

    /* JADX INFO: renamed from: b */
    public transient int f6801b;

    /* JADX INFO: renamed from: c */
    public transient String f6802c;

    public C1545hu(byte[] bArr) {
        bArr.getClass();
        this.f6800a = bArr;
    }

    /* JADX INFO: renamed from: g */
    public static int m4561g(C1545hu c1545hu, C1545hu c1545hu2) {
        c1545hu.getClass();
        c1545hu2.getClass();
        return c1545hu.mo3215f(0, c1545hu2.mo3216h());
    }

    /* JADX INFO: renamed from: k */
    public static int m4562k(C1545hu c1545hu, C1545hu c1545hu2) {
        c1545hu.getClass();
        c1545hu2.getClass();
        return c1545hu.mo3218j(c1545hu2.mo3216h());
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ C1545hu m4563p(C1545hu c1545hu, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = -1234567890;
        }
        return c1545hu.mo3222o(i, i2);
    }

    /* JADX INFO: renamed from: a */
    public String mo3211a() {
        byte[] bArr = AbstractC0000a.f0a;
        byte[] bArr2 = this.f6800a;
        bArr2.getClass();
        bArr.getClass();
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr2[i];
            int i3 = i + 2;
            byte b2 = bArr2[i + 1];
            i += 3;
            byte b3 = bArr2[i3];
            bArr3[i2] = bArr[(b & 255) >> 2];
            bArr3[i2 + 1] = bArr[((b & 3) << 4) | ((b2 & 255) >> 4)];
            int i4 = i2 + 3;
            bArr3[i2 + 2] = bArr[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i2 += 4;
            bArr3[i4] = bArr[b3 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 == 1) {
            byte b4 = bArr2[i];
            bArr3[i2] = bArr[(b4 & 255) >> 2];
            bArr3[i2 + 1] = bArr[(b4 & 3) << 4];
            bArr3[i2 + 2] = 61;
            bArr3[i2 + 3] = 61;
        } else if (length2 == 2) {
            int i5 = i + 1;
            byte b5 = bArr2[i];
            byte b6 = bArr2[i5];
            bArr3[i2] = bArr[(b5 & 255) >> 2];
            bArr3[i2 + 1] = bArr[((b5 & 3) << 4) | ((b6 & 255) >> 4)];
            bArr3[i2 + 2] = bArr[(b6 & 15) << 2];
            bArr3[i2 + 3] = 61;
        }
        return new String(bArr3, C2542my.f10865b);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1545hu c1545hu) {
        c1545hu.getClass();
        int iMo3213d = mo3213d();
        int iMo3213d2 = c1545hu.mo3213d();
        int iMin = Math.min(iMo3213d, iMo3213d2);
        for (int i = 0; i < iMin; i++) {
            int iMo3217i = mo3217i(i) & 255;
            int iMo3217i2 = c1545hu.mo3217i(i) & 255;
            if (iMo3217i != iMo3217i2) {
                return iMo3217i < iMo3217i2 ? -1 : 1;
            }
        }
        if (iMo3213d == iMo3213d2) {
            return 0;
        }
        return iMo3213d < iMo3213d2 ? -1 : 1;
    }

    /* JADX INFO: renamed from: c */
    public C1545hu mo3212c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f6800a, 0, mo3213d());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new C1545hu(bArrDigest);
    }

    /* JADX INFO: renamed from: d */
    public int mo3213d() {
        return this.f6800a.length;
    }

    /* JADX INFO: renamed from: e */
    public String mo3214e() {
        byte[] bArr = this.f6800a;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = u30.f16713b;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1545hu) {
            C1545hu c1545hu = (C1545hu) obj;
            int iMo3213d = c1545hu.mo3213d();
            byte[] bArr = this.f6800a;
            if (iMo3213d == bArr.length && c1545hu.mo3220m(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int mo3215f(int i, byte[] bArr) {
        bArr.getClass();
        byte[] bArr2 = this.f6800a;
        int length = bArr2.length - bArr.length;
        int iMax = Math.max(i, 0);
        if (iMax > length) {
            return -1;
        }
        while (!AbstractC2606oe.m8076c(bArr2, iMax, 0, bArr, bArr.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: h */
    public byte[] mo3216h() {
        return this.f6800a;
    }

    public int hashCode() {
        int i = this.f6801b;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f6800a);
        this.f6801b = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public byte mo3217i(int i) {
        return this.f6800a[i];
    }

    /* JADX INFO: renamed from: j */
    public int mo3218j(byte[] bArr) {
        bArr.getClass();
        int iMo3213d = mo3213d();
        byte[] bArr2 = this.f6800a;
        for (int iMin = Math.min(iMo3213d, bArr2.length - bArr.length); -1 < iMin; iMin--) {
            if (AbstractC2606oe.m8076c(bArr2, iMin, 0, bArr, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo3219l(int i, C1545hu c1545hu, int i2) {
        c1545hu.getClass();
        return c1545hu.mo3220m(0, this.f6800a, i, i2);
    }

    /* JADX INFO: renamed from: m */
    public boolean mo3220m(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.f6800a;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && AbstractC2606oe.m8076c(bArr2, i, i2, bArr, i3);
    }

    /* JADX INFO: renamed from: n */
    public String mo3221n(Charset charset) {
        charset.getClass();
        return new String(this.f6800a, charset);
    }

    /* JADX INFO: renamed from: o */
    public C1545hu mo3222o(int i, int i2) {
        if (i2 == -1234567890) {
            i2 = mo3213d();
        }
        if (i < 0) {
            C0522cg.m1952l("beginIndex < 0");
            return null;
        }
        byte[] bArr = this.f6800a;
        if (i2 > bArr.length) {
            C0522cg.m1951k(ba0.m1378q(new StringBuilder("endIndex > length("), bArr.length, ')'));
            return null;
        }
        if (i2 - i >= 0) {
            return (i == 0 && i2 == bArr.length) ? this : new C1545hu(AbstractC2606oe.m8098n(bArr, i, i2));
        }
        C0522cg.m1952l("endIndex < beginIndex");
        return null;
    }

    /* JADX INFO: renamed from: q */
    public C1545hu mo3223q() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f6800a;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                bArrCopyOf[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + 32);
                    }
                }
                return new C1545hu(bArrCopyOf);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: r */
    public byte[] mo3224r() {
        byte[] bArr = this.f6800a;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: s */
    public final String m4565s() {
        String str = this.f6802c;
        if (str != null) {
            return str;
        }
        byte[] bArrMo3216h = mo3216h();
        bArrMo3216h.getClass();
        String str2 = new String(bArrMo3216h, C2542my.f10865b);
        this.f6802c = str2;
        return str2;
    }

    /* JADX INFO: renamed from: t */
    public void mo3225t(C2714qs c2714qs, int i) {
        c2714qs.write(this.f6800a, 0, i);
    }

    /* JADX WARN: Code duplicated, block: B:180:0x01bf A[EDGE_INSN: B:180:0x01bf->B:181:0x01c0 BREAK  A[LOOP:0: B:7:0x000e->B:242:0x000e]] */
    public String toString() {
        byte b;
        int i;
        C1545hu c1545hu = this;
        byte[] bArr = c1545hu.f6800a;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i2 < length) {
            byte b2 = bArr[i2];
            if (b2 < 0) {
                if ((b2 >> 5) != -2) {
                    if ((b2 >> 4) != -2) {
                        if ((b2 >> 3) != -2) {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                        int i5 = i2 + 3;
                        if (length > i5) {
                            byte b3 = bArr[i2 + 1];
                            if ((b3 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b4 = bArr[i2 + 2];
                            if ((b4 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b5 = bArr[i5];
                            if ((b5 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            int i6 = (((b5 ^ 3678080) ^ (b4 << 6)) ^ (b3 << 12)) ^ (b2 << 18);
                            if (i6 <= 1114111) {
                                if (55296 <= i6 && i6 < 57344) {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                                if (i6 >= 65536) {
                                    i = i4 + 1;
                                    if (i4 == 64) {
                                        break;
                                    }
                                    if ((i6 != 10 && i6 != 13 && ((i6 >= 0 && i6 < 32) || (127 <= i6 && i6 < 160))) || i6 == 65533) {
                                        i3 = -1;
                                        break;
                                    }
                                    i3 += i6 < 65536 ? 1 : 2;
                                    Unit unit = Unit.INSTANCE;
                                    i2 += 4;
                                    i4 = i;
                                } else {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                            } else {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    } else {
                        int i7 = i2 + 2;
                        if (length > i7) {
                            byte b6 = bArr[i2 + 1];
                            if ((b6 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b7 = bArr[i7];
                            if ((b7 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            int i8 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b2 << 12);
                            if (i8 >= 2048) {
                                if (55296 <= i8 && i8 < 57344) {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                                i = i4 + 1;
                                if (i4 == 64) {
                                    break;
                                }
                                if ((i8 != 10 && i8 != 13 && ((i8 >= 0 && i8 < 32) || (127 <= i8 && i8 < 160))) || i8 == 65533) {
                                    i3 = -1;
                                    break;
                                }
                                i3 += i8 < 65536 ? 1 : 2;
                                Unit unit2 = Unit.INSTANCE;
                                i2 += 3;
                                i4 = i;
                            } else {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    }
                } else {
                    int i9 = i2 + 1;
                    if (length > i9) {
                        byte b8 = bArr[i9];
                        if ((b8 & 192) != 128) {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                        int i10 = (b8 ^ 3968) ^ (b2 << 6);
                        if (i10 >= 128) {
                            i = i4 + 1;
                            if (i4 == 64) {
                                break;
                            }
                            if ((i10 != 10 && i10 != 13 && ((i10 >= 0 && i10 < 32) || (127 <= i10 && i10 < 160))) || i10 == 65533) {
                                i3 = -1;
                                break;
                            }
                            i3 += i10 < 65536 ? 1 : 2;
                            Unit unit3 = Unit.INSTANCE;
                            i2 += 2;
                            i4 = i;
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    } else {
                        if (i4 == 64) {
                            break;
                        }
                        i3 = -1;
                        break;
                    }
                }
            } else {
                int i11 = i4 + 1;
                if (i4 == 64) {
                    break;
                }
                if ((b2 == 10 || b2 == 13 || ((b2 < 0 || b2 >= 32) && (127 > b2 || b2 >= 160))) && b2 != 65533) {
                    i3 += b2 < 65536 ? 1 : 2;
                    i2++;
                    while (true) {
                        i4 = i11;
                        if (i2 < length && (b = bArr[i2]) >= 0) {
                            i2++;
                            i11 = i4 + 1;
                            if (i4 == 64) {
                                break loop0;
                            }
                            if ((b == 10 || b == 13 || ((b < 0 || b >= 32) && (127 > b || b >= 160))) && b != 65533) {
                                i3 += b < 65536 ? 1 : 2;
                            }
                        } else {
                            Unit unit4 = Unit.INSTANCE;
                        }
                    }
                }
                i3 = -1;
                break;
            }
        }
        if (i3 != -1) {
            String strM4565s = c1545hu.m4565s();
            String strM10603Q0 = v74.m10603Q0(v74.m10603Q0(v74.m10603Q0(strM4565s.substring(0, i3), "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i3 >= strM4565s.length()) {
                return ba0.m1371j(']', "[text=", strM10603Q0);
            }
            return "[size=" + bArr.length + " text=" + strM10603Q0 + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + c1545hu.mo3214e() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 > bArr.length) {
            C0522cg.m1951k(ba0.m1378q(new StringBuilder("endIndex > length("), bArr.length, ')'));
            return null;
        }
        if (64 != bArr.length) {
            c1545hu = new C1545hu(AbstractC2606oe.m8098n(bArr, 0, 64));
        }
        sb.append(c1545hu.mo3214e());
        sb.append("…]");
        return sb.toString();
    }
}
