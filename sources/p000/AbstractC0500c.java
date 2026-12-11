package p000;

import java.io.EOFException;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0500c {

    /* JADX INFO: renamed from: a */
    public static final C1545hu f1914a;

    /* JADX INFO: renamed from: b */
    public static final C1545hu f1915b;

    /* JADX INFO: renamed from: c */
    public static final C1545hu f1916c;

    /* JADX INFO: renamed from: d */
    public static final C1545hu f1917d;

    /* JADX INFO: renamed from: e */
    public static final C1545hu f1918e;

    static {
        C1545hu.Companion.getClass();
        f1914a = C1331du.m3192c("/");
        f1915b = C1331du.m3192c("\\");
        f1916c = C1331du.m3192c("/\\");
        f1917d = C1331du.m3192c(".");
        f1918e = C1331du.m3192c("..");
    }

    /* JADX INFO: renamed from: a */
    public static final int m1721a(da3 da3Var) {
        C1545hu c1545hu = da3Var.f3548a;
        if (c1545hu.mo3213d() != 0) {
            if (c1545hu.mo3217i(0) != 47) {
                if (c1545hu.mo3217i(0) == 92) {
                    if (c1545hu.mo3213d() > 2 && c1545hu.mo3217i(1) == 92) {
                        C1545hu c1545hu2 = f1915b;
                        c1545hu2.getClass();
                        int iMo3215f = c1545hu.mo3215f(2, c1545hu2.mo3216h());
                        return iMo3215f == -1 ? c1545hu.mo3213d() : iMo3215f;
                    }
                } else if (c1545hu.mo3213d() > 2 && c1545hu.mo3217i(1) == 58 && c1545hu.mo3217i(2) == 92) {
                    char cMo3217i = (char) c1545hu.mo3217i(0);
                    if ('a' <= cMo3217i && cMo3217i < '{') {
                        return 3;
                    }
                    if ('A' <= cMo3217i && cMo3217i < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static final da3 m1722b(da3 da3Var, da3 da3Var2, boolean z) {
        da3Var2.getClass();
        if (m1721a(da3Var2) != -1 || da3Var2.m2947e() != null) {
            return da3Var2;
        }
        C1545hu c1545huM1723c = m1723c(da3Var);
        if (c1545huM1723c == null && (c1545huM1723c = m1723c(da3Var2)) == null) {
            c1545huM1723c = m1726f(da3.f3547b);
        }
        C2714qs c2714qs = new C2714qs();
        c2714qs.m9336b0(da3Var.f3548a);
        if (c2714qs.f14365b > 0) {
            c2714qs.m9336b0(c1545huM1723c);
        }
        c2714qs.m9336b0(da3Var2.f3548a);
        return m1724d(c2714qs, z);
    }

    /* JADX INFO: renamed from: c */
    public static final C1545hu m1723c(da3 da3Var) {
        C1545hu c1545hu = da3Var.f3548a;
        C1545hu c1545hu2 = f1914a;
        if (C1545hu.m4561g(c1545hu, c1545hu2) != -1) {
            return c1545hu2;
        }
        C1545hu c1545hu3 = da3Var.f3548a;
        C1545hu c1545hu4 = f1915b;
        if (C1545hu.m4561g(c1545hu3, c1545hu4) != -1) {
            return c1545hu4;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0294  */
    /* JADX WARN: Code duplicated, block: B:226:0x0298 A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final da3 m1724d(C2714qs c2714qs, boolean z) throws EOFException {
        da3 da3Var;
        int i;
        long j;
        long j2;
        long j3;
        long j4;
        byte b;
        C1545hu c1545hu;
        char cM9347z;
        C1545hu c1545hu2;
        C1545hu c1545huMo1218A;
        int i2;
        long j5;
        yv3 yv3Var;
        long j6;
        int i3;
        C2714qs c2714qs2 = new C2714qs();
        int i4 = 0;
        C1545hu c1545huM1725e = null;
        while (true) {
            C1545hu c1545hu3 = f1914a;
            c1545hu3.getClass();
            int iMo3213d = c1545hu3.mo3213d();
            long j7 = 1;
            if (iMo3213d < 0) {
                j3 = 1;
                j2 = 0;
                da3Var = null;
                i = 0;
                j = -1;
            } else {
                da3Var = null;
                i = 0;
                long j8 = iMo3213d;
                j = -1;
                if (j8 <= c2714qs.f14365b && iMo3213d <= c1545hu3.mo3213d()) {
                    if (iMo3213d != 0) {
                        byte[] bArr = AbstractC0453b.f1233a;
                        AbstractC2606oe.m8082f(c1545hu3.mo3213d(), 0L, j8);
                        if (iMo3213d <= 0) {
                            C0522cg.m1952l("byteCount == 0");
                            return null;
                        }
                        long j9 = c2714qs.f14365b;
                        long j10 = 1 > j9 ? j9 : 1L;
                        if (0 == j10) {
                            j3 = 1;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            yv3 yv3Var2 = c2714qs.f14364a;
                            if (yv3Var2 == null) {
                                j3 = 1;
                            } else {
                                if (j9 < 0) {
                                    while (j9 > 0) {
                                        yv3Var2 = yv3Var2.f20047g;
                                        yv3Var2.getClass();
                                        j9 -= (long) (yv3Var2.f20043c - yv3Var2.f20042b);
                                        j7 = j7;
                                    }
                                    j3 = j7;
                                    byte[] bArrMo3216h = c1545hu3.mo3216h();
                                    byte b2 = bArrMo3216h[0];
                                    long j11 = j9;
                                    long jMin = Math.min(j10, (c2714qs.f14365b - j8) + j3);
                                    long j12 = 0;
                                    while (true) {
                                        if (j11 < jMin) {
                                            byte[] bArr2 = yv3Var2.f20041a;
                                            long j13 = jMin;
                                            int iMin = (int) Math.min(yv3Var2.f20043c, (((long) yv3Var2.f20042b) + j13) - j11);
                                            for (int i5 = (int) ((((long) yv3Var2.f20042b) + j12) - j11); i5 < iMin; i5++) {
                                                if (bArr2[i5] == b2 && AbstractC0453b.m1300a(yv3Var2, i5 + 1, bArrMo3216h, 1, iMo3213d)) {
                                                    j4 = ((long) (i5 - yv3Var2.f20042b)) + j11;
                                                    break;
                                                }
                                            }
                                            j12 = j11 + ((long) (yv3Var2.f20043c - yv3Var2.f20042b));
                                            yv3Var2 = yv3Var2.f20046f;
                                            yv3Var2.getClass();
                                            j11 = j12;
                                            jMin = j13;
                                        }
                                    }
                                } else {
                                    j3 = 1;
                                    long j14 = 0;
                                    while (true) {
                                        long j15 = ((long) (yv3Var2.f20043c - yv3Var2.f20042b)) + j14;
                                        if (j15 > 0) {
                                            break;
                                        }
                                        yv3Var2 = yv3Var2.f20046f;
                                        yv3Var2.getClass();
                                        j14 = j15;
                                    }
                                    byte[] bArrMo3216h2 = c1545hu3.mo3216h();
                                    byte b3 = bArrMo3216h2[0];
                                    long jMin2 = Math.min(j10, (c2714qs.f14365b - j8) + 1);
                                    long j16 = 0;
                                    while (true) {
                                        if (j14 < jMin2) {
                                            byte[] bArr3 = yv3Var2.f20041a;
                                            long j17 = j14;
                                            long j18 = jMin2;
                                            int iMin2 = (int) Math.min(yv3Var2.f20043c, (((long) yv3Var2.f20042b) + j18) - j17);
                                            for (int i6 = (int) ((((long) yv3Var2.f20042b) + j16) - j17); i6 < iMin2; i6++) {
                                                if (bArr3[i6] == b3 && AbstractC0453b.m1300a(yv3Var2, i6 + 1, bArrMo3216h2, 1, iMo3213d)) {
                                                    j4 = ((long) (i6 - yv3Var2.f20042b)) + j17;
                                                    break;
                                                }
                                            }
                                            j16 = j17 + ((long) (yv3Var2.f20043c - yv3Var2.f20042b));
                                            yv3Var2 = yv3Var2.f20046f;
                                            yv3Var2.getClass();
                                            j14 = j16;
                                            jMin2 = j18;
                                        }
                                    }
                                }
                                if (j4 == -1) {
                                }
                            }
                        }
                        j4 = -1;
                        if (j4 == -1) {
                        }
                    }
                    b = c2714qs.readByte();
                    if (c1545huM1725e == null) {
                        c1545huM1725e = m1725e(b);
                    }
                    i4++;
                } else {
                    j3 = 1;
                    j2 = 0;
                }
            }
            c1545hu = f1915b;
            c1545hu.getClass();
            int iMo3213d2 = c1545hu.mo3213d();
            if (iMo3213d2 < 0) {
                break;
            }
            long j19 = iMo3213d2;
            if (j19 > c2714qs.f14365b || iMo3213d2 > c1545hu.mo3213d()) {
                break;
            }
            if (iMo3213d2 != 0) {
                byte[] bArr4 = AbstractC0453b.f1233a;
                AbstractC2606oe.m8082f(c1545hu.mo3213d(), 0L, j19);
                if (iMo3213d2 <= 0) {
                    C0522cg.m1952l("byteCount == 0");
                    return da3Var;
                }
                long j20 = c2714qs.f14365b;
                long j21 = j3 > j20 ? j20 : j3;
                if (j2 == j21 || (yv3Var = c2714qs.f14364a) == null) {
                    j5 = j;
                } else if (j20 < j2) {
                    while (j20 > j2) {
                        yv3Var = yv3Var.f20047g;
                        yv3Var.getClass();
                        j20 -= (long) (yv3Var.f20043c - yv3Var.f20042b);
                    }
                    byte[] bArrMo3216h3 = c1545hu.mo3216h();
                    byte b4 = bArrMo3216h3[i];
                    j6 = j20;
                    long jMin3 = Math.min(j21, (c2714qs.f14365b - j19) + j3);
                    long j22 = j2;
                    while (true) {
                        if (j6 < jMin3) {
                            byte[] bArr5 = yv3Var.f20041a;
                            long j23 = jMin3;
                            int iMin3 = (int) Math.min(yv3Var.f20043c, (((long) yv3Var.f20042b) + j23) - j6);
                            i3 = (int) ((((long) yv3Var.f20042b) + j22) - j6);
                            while (true) {
                                if (i3 >= iMin3) {
                                    j22 = j6 + ((long) (yv3Var.f20043c - yv3Var.f20042b));
                                    yv3Var = yv3Var.f20046f;
                                    yv3Var.getClass();
                                    j6 = j22;
                                    jMin3 = j23;
                                } else if (bArr5[i3] == b4 && AbstractC0453b.m1300a(yv3Var, i3 + 1, bArrMo3216h3, 1, iMo3213d2)) {
                                    j5 = ((long) (i3 - yv3Var.f20042b)) + j6;
                                } else {
                                    i3++;
                                }
                            }
                        } else {
                            j5 = j;
                        }
                    }
                } else {
                    long j24 = j2;
                    while (true) {
                        long j25 = ((long) (yv3Var.f20043c - yv3Var.f20042b)) + j24;
                        if (j25 > j2) {
                            break;
                        }
                        yv3Var = yv3Var.f20046f;
                        yv3Var.getClass();
                        j24 = j25;
                    }
                    byte[] bArrMo3216h4 = c1545hu.mo3216h();
                    byte b5 = bArrMo3216h4[i];
                    j6 = j24;
                    long jMin4 = Math.min(j21, (c2714qs.f14365b - j19) + j3);
                    long j26 = j2;
                    while (true) {
                        if (j6 < jMin4) {
                            byte[] bArr6 = yv3Var.f20041a;
                            long j27 = jMin4;
                            int iMin4 = (int) Math.min(yv3Var.f20043c, (((long) yv3Var.f20042b) + j27) - j6);
                            i3 = (int) ((((long) yv3Var.f20042b) + j26) - j6);
                            while (true) {
                                if (i3 >= iMin4) {
                                    j26 = j6 + ((long) (yv3Var.f20043c - yv3Var.f20042b));
                                    yv3Var = yv3Var.f20046f;
                                    yv3Var.getClass();
                                    j6 = j26;
                                    jMin4 = j27;
                                } else if (bArr6[i3] == b5 && AbstractC0453b.m1300a(yv3Var, i3 + 1, bArrMo3216h4, 1, iMo3213d2)) {
                                    j5 = ((long) (i3 - yv3Var.f20042b)) + j6;
                                } else {
                                    i3++;
                                }
                            }
                        } else {
                            j5 = j;
                        }
                    }
                }
                if (j5 == j) {
                    break;
                }
            }
            b = c2714qs.readByte();
            if (c1545huM1725e == null) {
                c1545huM1725e = m1725e(b);
            }
            i4++;
        }
        int i7 = (i4 < 2 || !nz1.m7903b(c1545huM1725e, c1545hu)) ? i : 1;
        C1545hu c1545hu4 = f1916c;
        if (i7 != 0) {
            c1545huM1725e.getClass();
            c2714qs2.m9336b0(c1545huM1725e);
            c2714qs2.m9336b0(c1545huM1725e);
        } else if (i4 > 0) {
            c1545huM1725e.getClass();
            c2714qs2.m9336b0(c1545huM1725e);
        } else {
            long jMo1226n = c2714qs.mo1226n(c1545hu4);
            if (c1545huM1725e == null) {
                c1545huM1725e = jMo1226n == j ? m1726f(da3.f3547b) : m1725e(c2714qs.m9347z(jMo1226n));
            }
            if (nz1.m7903b(c1545huM1725e, c1545hu) && c2714qs.f14365b >= 2 && c2714qs.m9347z(j3) == 58 && (('a' <= (cM9347z = (char) c2714qs.m9347z(j2)) && cM9347z < '{') || ('A' <= cM9347z && cM9347z < '['))) {
                if (jMo1226n == 2) {
                    c2714qs2.mo3071v(3L, c2714qs);
                } else {
                    c2714qs2.mo3071v(2L, c2714qs);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        int i8 = c2714qs2.f14365b > 0 ? 1 : i;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean zMo1224e = c2714qs.mo1224e();
            c1545hu2 = f1917d;
            if (zMo1224e) {
                break;
            }
            long jMo1226n2 = c2714qs.mo1226n(c1545hu4);
            if (jMo1226n2 == j) {
                c1545huMo1218A = c2714qs.mo1218A(c2714qs.f14365b);
            } else {
                c1545huMo1218A = c2714qs.mo1218A(jMo1226n2);
                c2714qs.readByte();
            }
            C1545hu c1545hu5 = f1918e;
            if (nz1.m7903b(c1545huMo1218A, c1545hu5)) {
                if (i8 == 0 || !arrayList.isEmpty()) {
                    if (!z || (i8 == 0 && (arrayList.isEmpty() || nz1.m7903b(h10.m4368J0(arrayList), c1545hu5)))) {
                        arrayList.add(c1545huMo1218A);
                    } else {
                        if (i7 != 0) {
                            i2 = 1;
                            if (arrayList.size() != 1) {
                            }
                        } else {
                            i2 = 1;
                        }
                        if (!arrayList.isEmpty()) {
                            arrayList.remove(arrayList.size() - i2);
                        }
                    }
                }
            } else if (!nz1.m7903b(c1545huMo1218A, c1545hu2) && !nz1.m7903b(c1545huMo1218A, C1545hu.f6799d)) {
                arrayList.add(c1545huMo1218A);
            }
        }
        int size = arrayList.size();
        for (int i9 = i; i9 < size; i9++) {
            if (i9 > 0) {
                c2714qs2.m9336b0(c1545huM1725e);
            }
            c2714qs2.m9336b0((C1545hu) arrayList.get(i9));
        }
        if (c2714qs2.f14365b == 0) {
            c2714qs2.m9336b0(c1545hu2);
        }
        return new da3(c2714qs2.mo1218A(c2714qs2.f14365b));
    }

    /* JADX INFO: renamed from: e */
    public static final C1545hu m1725e(byte b) {
        if (b == 47) {
            return f1914a;
        }
        if (b == 92) {
            return f1915b;
        }
        C0522cg.m1952l(n32.m7629e(b, "not a directory separator: "));
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final C1545hu m1726f(String str) {
        if (nz1.m7903b(str, "/")) {
            return f1914a;
        }
        if (nz1.m7903b(str, "\\")) {
            return f1915b;
        }
        C0522cg.m1952l(n32.m7632h("not a directory separator: ", str));
        return null;
    }
}
