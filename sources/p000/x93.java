package p000;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x93 {

    /* JADX INFO: renamed from: g */
    public static final int[][] f18803g = {new int[]{0, 1114111, 1}};

    /* JADX INFO: renamed from: a */
    public final String f18804a;

    /* JADX INFO: renamed from: b */
    public int f18805b;

    /* JADX INFO: renamed from: d */
    public sm3 f18807d;

    /* JADX INFO: renamed from: c */
    public final u93 f18806c = new u93();

    /* JADX INFO: renamed from: e */
    public int f18808e = 0;

    /* JADX INFO: renamed from: f */
    public final HashMap f18809f = new HashMap();

    public x93(String str, int i) {
        this.f18804a = str;
        this.f18805b = i;
    }

    /* JADX INFO: renamed from: b */
    public static void m11196b(sm3 sm3Var) {
        if (sm3Var.f15585a == 4) {
            int[] iArr = sm3Var.f15588d;
            int length = iArr.length;
            if (length >= 4) {
                C2581nx.m7876h(0, length - 2, iArr);
                int i = 2;
                for (int i2 = 2; i2 < length; i2 += 2) {
                    int i3 = iArr[i2];
                    int i4 = iArr[i2 + 1];
                    int i5 = i - 1;
                    int i6 = iArr[i5];
                    if (i3 > i6 + 1) {
                        iArr[i] = i3;
                        iArr[i + 1] = i4;
                        i += 2;
                    } else if (i4 > i6) {
                        iArr[i5] = i4;
                    }
                }
                length = i;
            }
            if (length != iArr.length) {
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                iArr = iArr2;
            }
            sm3Var.f15588d = iArr;
            if (iArr.length == 2 && iArr[0] == 0 && iArr[1] == 1114111) {
                sm3Var.f15588d = null;
                sm3Var.f15585a = 6;
            } else if (iArr.length == 4 && iArr[0] == 0 && iArr[1] == 9 && iArr[2] == 11 && iArr[3] == 1114111) {
                sm3Var.f15588d = null;
                sm3Var.f15585a = 5;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m11197e(sm3 sm3Var) {
        int i = sm3Var.f15585a;
        return (i == 3 && sm3Var.f15588d.length == 1) || i == 4 || i == 5 || i == 6;
    }

    /* JADX INFO: renamed from: h */
    public static void m11198h(sm3 sm3Var, sm3 sm3Var2) {
        int iM1357C = ba0.m1357C(sm3Var.f15585a);
        int i = 0;
        if (iM1357C == 2) {
            int i2 = sm3Var2.f15588d[0];
            int i3 = sm3Var.f15588d[0];
            if (i2 == i3 && sm3Var2.f15586b == sm3Var.f15586b) {
                return;
            }
            sm3Var.f15585a = 4;
            C2581nx c2581nx = new C2581nx(0);
            if ((sm3Var.f15586b & 1) != 0) {
                c2581nx.m7878b(i3, i3);
            } else {
                c2581nx.m7880d(i3, i3);
            }
            int i4 = sm3Var2.f15588d[0];
            if ((sm3Var2.f15586b & 1) != 0) {
                c2581nx.m7878b(i4, i4);
            } else {
                c2581nx.m7880d(i4, i4);
            }
            sm3Var.f15588d = c2581nx.m7885j();
            return;
        }
        if (iM1357C == 3) {
            int i5 = sm3Var2.f15585a;
            int[] iArr = sm3Var.f15588d;
            if (i5 == 3) {
                C2581nx c2581nx2 = new C2581nx(iArr);
                int i6 = sm3Var2.f15588d[0];
                if ((sm3Var2.f15586b & 1) != 0) {
                    c2581nx2.m7878b(i6, i6);
                } else {
                    c2581nx2.m7880d(i6, i6);
                }
                sm3Var.f15588d = c2581nx2.m7885j();
                return;
            }
            C2581nx c2581nx3 = new C2581nx(iArr);
            int[] iArr2 = sm3Var2.f15588d;
            while (i < iArr2.length) {
                c2581nx3.m7880d(iArr2[i], iArr2[i + 1]);
                i += 2;
            }
            sm3Var.f15588d = c2581nx3.m7885j();
            return;
        }
        if (iM1357C != 4) {
            return;
        }
        int iM1357C2 = ba0.m1357C(sm3Var2.f15585a);
        if (iM1357C2 == 2) {
            int[] iArr3 = sm3Var2.f15588d;
            if (iArr3.length != 1 || iArr3[0] != 10) {
                return;
            }
        } else if (iM1357C2 == 3) {
            while (true) {
                int[] iArr4 = sm3Var2.f15588d;
                if (i >= iArr4.length) {
                    return;
                }
                if (iArr4[i] > 10 || 10 > iArr4[i + 1]) {
                    i += 2;
                }
            }
        } else if (iM1357C2 == 4 || iM1357C2 != 5) {
            return;
        }
        sm3Var.f15585a = 6;
    }

    /* JADX INFO: renamed from: k */
    public static int m11199k(lj1 lj1Var, int i) {
        if (lj1Var.m7251d()) {
            return lj1Var.m7249b('\\') ? m11200l(lj1Var) : lj1Var.m7253f();
        }
        throw new j40("missing closing ]", lj1Var.m7248a(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004a, code lost:
    
        if (r6.m7252e() <= 55) goto L29;
     */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m11200l(p000.lj1 r6) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.x93.m11200l(lj1):int");
    }

    /* JADX INFO: renamed from: m */
    public static int m11201m(lj1 lj1Var) {
        int iM7252e;
        int i = lj1Var.f9982c;
        while (lj1Var.m7251d() && (iM7252e = lj1Var.m7252e()) >= 48 && iM7252e <= 57) {
            lj1Var.m7255h(1);
        }
        String strM7248a = lj1Var.m7248a(i);
        if (strM7248a.isEmpty()) {
            return -1;
        }
        if (strM7248a.length() > 1 && strM7248a.charAt(0) == '0') {
            return -1;
        }
        if (strM7248a.length() > 8) {
            return -2;
        }
        return Integer.valueOf(strM7248a, 10).intValue();
    }

    /* JADX INFO: renamed from: v */
    public static sm3[] m11202v(sm3[] sm3VarArr, int i, int i2) {
        sm3[] sm3VarArr2 = new sm3[i2 - i];
        for (int i3 = i; i3 < i2; i3++) {
            sm3VarArr2[i3 - i] = sm3VarArr[i3];
        }
        return sm3VarArr2;
    }

    /* JADX INFO: renamed from: a */
    public final void m11203a() {
        sm3[] sm3VarArrM11213q = m11213q();
        if (sm3VarArrM11213q.length > 0) {
            m11196b(sm3VarArrM11213q[sm3VarArrM11213q.length - 1]);
        }
        if (sm3VarArrM11213q.length == 0) {
            m11214r(m11208i(1));
        } else {
            m11214r(m11204c(sm3VarArrM11213q, 19));
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x019f  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX INFO: renamed from: c */
    public final sm3 m11204c(sm3[] sm3VarArr, int i) {
        int i2;
        int i3;
        sm3 sm3Var;
        int i4;
        int length;
        int[] iArr;
        int i5;
        int i6 = 0;
        int i7 = 1;
        if (sm3VarArr.length == 1) {
            return sm3VarArr[0];
        }
        int length2 = 0;
        for (sm3 sm3Var2 : sm3VarArr) {
            length2 += sm3Var2.f15585a == i ? sm3Var2.f15587c.length : 1;
        }
        sm3[] sm3VarArrM11202v = new sm3[length2];
        int length3 = 0;
        for (sm3 sm3Var3 : sm3VarArr) {
            if (sm3Var3.f15585a == i) {
                sm3[] sm3VarArr2 = sm3Var3.f15587c;
                System.arraycopy(sm3VarArr2, 0, sm3VarArrM11202v, length3, sm3VarArr2.length);
                length3 += sm3Var3.f15587c.length;
                m11217u(sm3Var3);
            } else {
                sm3VarArrM11202v[length3] = sm3Var3;
                length3++;
            }
        }
        sm3 sm3VarM11208i = m11208i(i);
        sm3VarM11208i.f15587c = sm3VarArrM11202v;
        if (i == 19) {
            if (length2 < 2) {
                i2 = 0;
            } else {
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int[] iArr2 = null;
                while (i8 <= length2) {
                    int i13 = i6;
                    if (i8 < length2) {
                        sm3 sm3Var4 = sm3VarArrM11202v[i8];
                        i4 = i7;
                        if (sm3Var4.f15585a == 18) {
                            sm3[] sm3VarArr3 = sm3Var4.f15587c;
                            if (sm3VarArr3.length > 0) {
                                sm3Var4 = sm3VarArr3[i13];
                            }
                        }
                        if (sm3Var4.f15585a == 3) {
                            iArr = sm3Var4.f15588d;
                            length = iArr.length;
                            i6 = sm3Var4.f15586b & 1;
                        } else {
                            i6 = i13;
                            length = i6;
                            iArr = null;
                        }
                        if (i6 == i10) {
                            int i14 = i13;
                            while (i14 < i11 && i14 < length && iArr2[i14] == iArr[i14]) {
                                i14++;
                            }
                            if (i14 > 0) {
                                i11 = i14;
                            }
                        }
                        i8++;
                        i6 = i13;
                        i7 = i4;
                    } else {
                        i4 = i7;
                        length = i6;
                        iArr = null;
                    }
                    if (i8 != i12) {
                        if (i8 == i12 + 1) {
                            i5 = i9 + 1;
                            sm3VarArrM11202v[i9] = sm3VarArrM11202v[i12];
                        } else {
                            sm3 sm3VarM11208i2 = m11208i(3);
                            sm3VarM11208i2.f15586b = i10;
                            int[] iArr3 = new int[i11];
                            for (int i15 = i13; i15 < i11; i15++) {
                                iArr3[i15] = iArr2[i15];
                            }
                            sm3VarM11208i2.f15588d = iArr3;
                            for (int i16 = i12; i16 < i8; i16++) {
                                sm3VarArrM11202v[i16] = m11215s(sm3VarArrM11202v[i16], i11);
                            }
                            sm3 sm3VarM11204c = m11204c(m11202v(sm3VarArrM11202v, i12, i8), 19);
                            sm3 sm3VarM11208i3 = m11208i(18);
                            sm3VarM11208i3.f15587c = new sm3[]{sm3VarM11208i2, sm3VarM11204c};
                            i5 = i9 + 1;
                            sm3VarArrM11202v[i9] = sm3VarM11208i3;
                        }
                        i9 = i5;
                    }
                    iArr2 = iArr;
                    i10 = i6;
                    i11 = length;
                    i12 = i8;
                    i8++;
                    i6 = i13;
                    i7 = i4;
                }
                int i17 = i6;
                int i18 = i7;
                int i19 = i17;
                int i20 = i19;
                int i21 = i20;
                sm3 sm3Var5 = null;
                while (i19 <= i9) {
                    if (i19 < i9) {
                        sm3Var = sm3VarArrM11202v[i19];
                        int i22 = sm3Var.f15585a;
                        if (i22 == 2) {
                            sm3Var = null;
                        } else if (i22 == 18) {
                            sm3[] sm3VarArr4 = sm3Var.f15587c;
                            if (sm3VarArr4.length > 0) {
                                sm3Var = sm3VarArr4[i17];
                                if (sm3Var.f15585a == 2) {
                                    sm3Var = null;
                                }
                            }
                        }
                        if (sm3Var5 == null || !sm3Var5.equals(sm3Var) || (!m11197e(sm3Var5) && (sm3Var5.f15585a != 17 || sm3Var5.f15589e != sm3Var5.f15590f || !m11197e(sm3Var5.f15587c[i17])))) {
                        }
                        i19++;
                        i18 = 1;
                    } else {
                        sm3Var = null;
                    }
                    if (i19 != i21) {
                        if (i19 == i21 + 1) {
                            sm3VarArrM11202v[i20] = sm3VarArrM11202v[i21];
                            i20++;
                        } else {
                            int i23 = i21;
                            while (i23 < i19) {
                                int i24 = i23 != i21 ? i18 : i17;
                                sm3 sm3VarM11208i4 = sm3VarArrM11202v[i23];
                                if (sm3VarM11208i4.f15585a == 18) {
                                    sm3[] sm3VarArr5 = sm3VarM11208i4.f15587c;
                                    if (sm3VarArr5.length > 0) {
                                        if (i24 != 0) {
                                            m11217u(sm3VarArr5[i17]);
                                        }
                                        sm3[] sm3VarArr6 = sm3VarM11208i4.f15587c;
                                        int i25 = i18;
                                        sm3[] sm3VarArrM11202v2 = m11202v(sm3VarArr6, i25, sm3VarArr6.length);
                                        sm3VarM11208i4.f15587c = sm3VarArrM11202v2;
                                        int length4 = sm3VarArrM11202v2.length;
                                        if (length4 == 0) {
                                            sm3VarM11208i4.f15585a = 2;
                                            sm3VarM11208i4.f15587c = sm3.f15584j;
                                        } else if (length4 == i25) {
                                            sm3 sm3Var6 = sm3VarArrM11202v2[i17];
                                            m11217u(sm3VarM11208i4);
                                            sm3VarM11208i4 = sm3Var6;
                                        }
                                    } else {
                                        if (i24 != 0) {
                                            m11217u(sm3VarM11208i4);
                                        }
                                        sm3VarM11208i4 = m11208i(2);
                                    }
                                } else {
                                    if (i24 != 0) {
                                        m11217u(sm3VarM11208i4);
                                    }
                                    sm3VarM11208i4 = m11208i(2);
                                }
                                sm3VarArrM11202v[i23] = sm3VarM11208i4;
                                i23++;
                                i18 = 1;
                            }
                            sm3 sm3VarM11204c2 = m11204c(m11202v(sm3VarArrM11202v, i21, i19), 19);
                            sm3 sm3VarM11208i5 = m11208i(18);
                            sm3VarM11208i5.f15587c = new sm3[]{sm3Var5, sm3VarM11204c2};
                            sm3VarArrM11202v[i20] = sm3VarM11208i5;
                            i20++;
                        }
                    }
                    i21 = i19;
                    sm3Var5 = sm3Var;
                    i19++;
                    i18 = 1;
                }
                int i26 = i17;
                int i27 = i26;
                int i28 = i27;
                while (i26 <= i20) {
                    if (i26 >= i20 || !m11197e(sm3VarArrM11202v[i26])) {
                        if (i26 != i28) {
                            int i29 = i28 + 1;
                            if (i26 == i29) {
                                i3 = i27 + 1;
                                sm3VarArrM11202v[i27] = sm3VarArrM11202v[i28];
                            } else {
                                int i30 = i28;
                                for (int i31 = i29; i31 < i26; i31++) {
                                    sm3 sm3Var7 = sm3VarArrM11202v[i30];
                                    sm3 sm3Var8 = sm3VarArrM11202v[i31];
                                    if (ba0.m1357C(sm3Var7.f15585a) < ba0.m1357C(sm3Var8.f15585a) || (sm3Var7.f15585a == sm3Var8.f15585a && sm3Var7.f15588d.length < sm3Var8.f15588d.length)) {
                                        i30 = i31;
                                    }
                                }
                                sm3 sm3Var9 = sm3VarArrM11202v[i28];
                                sm3VarArrM11202v[i28] = sm3VarArrM11202v[i30];
                                sm3VarArrM11202v[i30] = sm3Var9;
                                while (i29 < i26) {
                                    m11198h(sm3VarArrM11202v[i28], sm3VarArrM11202v[i29]);
                                    m11217u(sm3VarArrM11202v[i29]);
                                    i29++;
                                }
                                m11196b(sm3VarArrM11202v[i28]);
                                i3 = i27 + 1;
                                sm3VarArrM11202v[i27] = sm3VarArrM11202v[i28];
                            }
                            i27 = i3;
                        }
                        if (i26 < i20) {
                            sm3VarArrM11202v[i27] = sm3VarArrM11202v[i26];
                            i27++;
                        }
                        i28 = i26 + 1;
                    }
                    i26++;
                }
                int i32 = i17;
                int i33 = i32;
                while (i32 < i27) {
                    int i34 = i32 + 1;
                    if (i34 >= i27 || sm3VarArrM11202v[i32].f15585a != 2 || sm3VarArrM11202v[i34].f15585a != 2) {
                        sm3VarArrM11202v[i33] = sm3VarArrM11202v[i32];
                        i33++;
                    }
                    i32 = i34;
                }
                i2 = i17;
                sm3VarArrM11202v = m11202v(sm3VarArrM11202v, i2, i33);
            }
            sm3VarM11208i.f15587c = sm3VarArrM11202v;
            if (sm3VarArrM11202v.length == 1) {
                sm3 sm3Var10 = sm3VarArrM11202v[i2];
                m11217u(sm3VarM11208i);
                return sm3Var10;
            }
        }
        return sm3VarM11208i;
    }

    /* JADX INFO: renamed from: d */
    public final void m11205d() {
        m11207g(-1, 0);
        sm3[] sm3VarArrM11213q = m11213q();
        if (sm3VarArrM11213q.length == 0) {
            m11214r(m11208i(2));
        } else {
            m11214r(m11204c(sm3VarArrM11213q, 18));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11206f(int i) {
        int i2 = this.f18805b;
        sm3 sm3VarM11208i = m11208i(3);
        sm3VarM11208i.f15586b = i2;
        if ((i2 & 1) != 0 && i >= 65 && i <= 66639) {
            int i3 = i;
            for (int iM6418Z = jd1.m6418Z(i); iM6418Z != i; iM6418Z = jd1.m6418Z(iM6418Z)) {
                if (i3 > iM6418Z) {
                    i3 = iM6418Z;
                }
            }
            i = i3;
        }
        sm3VarM11208i.f15588d = new int[]{i};
        m11214r(sm3VarM11208i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final boolean m11207g(int i, int i2) {
        u93 u93Var = this.f18806c;
        int size = u93Var.size();
        if (size >= 2) {
            sm3 sm3Var = (sm3) u93Var.get(size - 1);
            sm3 sm3Var2 = (sm3) u93Var.get(size - 2);
            if (sm3Var.f15585a == 3 && sm3Var2.f15585a == 3 && (sm3Var.f15586b & 1) == (sm3Var2.f15586b & 1)) {
                int[] iArr = sm3Var2.f15588d;
                int[] iArr2 = sm3Var.f15588d;
                int[] iArr3 = new int[iArr.length + iArr2.length];
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
                sm3Var2.f15588d = iArr3;
                if (i >= 0) {
                    sm3Var.f15588d = new int[]{i};
                    sm3Var.f15586b = i2;
                    return true;
                }
                m11212p();
                m11217u(sm3Var);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final sm3 m11208i(int i) {
        sm3[] sm3VarArr;
        sm3 sm3Var = this.f18807d;
        if (sm3Var == null || (sm3VarArr = sm3Var.f15587c) == null || sm3VarArr.length <= 0) {
            return new sm3(i);
        }
        this.f18807d = sm3VarArr[0];
        sm3Var.f15586b = 0;
        sm3Var.f15587c = sm3.f15584j;
        sm3Var.f15588d = null;
        sm3Var.f15590f = 0;
        sm3Var.f15589e = 0;
        sm3Var.f15591g = 0;
        sm3Var.f15592h = null;
        sm3Var.f15585a = i;
        return sm3Var;
    }

    /* JADX INFO: renamed from: j */
    public final sm3 m11209j(int i) {
        sm3 sm3VarM11208i = m11208i(i);
        sm3VarM11208i.f15586b = this.f18805b;
        return m11214r(sm3VarM11208i);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m11210n(lj1 lj1Var, C2581nx c2581nx) {
        int i = lj1Var.f9982c;
        if ((this.f18805b & 64) != 0 && lj1Var.m7251d() && lj1Var.m7253f() == 92 && lj1Var.m7251d()) {
            lj1Var.m7253f();
            C2676px c2676px = (C2676px) C2676px.f13737c.get(lj1Var.m7248a(i));
            if (c2676px != null) {
                c2581nx.m7879c(c2676px, (this.f18805b & 1) != 0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m11211o(lj1 lj1Var, C2581nx c2581nx) {
        String strSubstring;
        wx4 wx4Var;
        wx4 wx4Var2;
        int i = lj1Var.f9982c;
        if ((this.f18805b & 128) == 0 || !(lj1Var.m7250c("\\p") || lj1Var.m7250c("\\P"))) {
            return false;
        }
        lj1Var.m7255h(1);
        int i2 = lj1Var.m7253f() == 80 ? -1 : 1;
        if (!lj1Var.m7251d()) {
            lj1Var.f9982c = i;
            throw new j40("invalid character class range", lj1Var.m7254g());
        }
        int iM7253f = lj1Var.m7253f();
        if (iM7253f != 123) {
            char c = (char) iM7253f;
            strSubstring = iM7253f == c ? String.valueOf(c) : new String(Character.toChars(c));
        } else {
            String strM7254g = lj1Var.m7254g();
            int iIndexOf = strM7254g.indexOf(125);
            if (iIndexOf < 0) {
                lj1Var.f9982c = i;
                throw new j40("invalid character class range", lj1Var.m7254g());
            }
            strSubstring = strM7254g.substring(0, iIndexOf);
            lj1Var.f9982c = strSubstring.length() + lj1Var.f9982c;
            lj1Var.m7255h(1);
        }
        if (!strSubstring.isEmpty() && strSubstring.charAt(0) == '^') {
            i2 = -i2;
            strSubstring = strSubstring.substring(1);
        }
        int i3 = 12;
        if (strSubstring.equals("Any")) {
            int[][] iArr = f18803g;
            wx4Var = new wx4(i3, iArr, iArr);
        } else {
            int[][] iArr2 = (int[][]) fo4.f5169D1.get(strSubstring);
            if (iArr2 != null) {
                wx4Var2 = new wx4(i3, iArr2, fo4.f5199N1.get(strSubstring));
            } else {
                int[][] iArr3 = (int[][]) fo4.f5172E1.get(strSubstring);
                if (iArr3 != null) {
                    wx4Var2 = new wx4(i3, iArr3, fo4.f5184I1.get(strSubstring));
                } else {
                    wx4Var = null;
                }
            }
            wx4Var = wx4Var2;
        }
        if (wx4Var == null) {
            throw new j40("invalid character class range", lj1Var.m7248a(i));
        }
        int[][] iArr4 = (int[][]) wx4Var.f18595b;
        int[][] iArr5 = (int[][]) wx4Var.f18596c;
        if ((this.f18805b & 1) != 0 && iArr5 != null) {
            C2581nx c2581nx2 = new C2581nx(0);
            c2581nx2.m7881e(iArr4);
            c2581nx2.m7881e(iArr5);
            c2581nx2.m7882f();
            c2581nx.m7877a(i2, c2581nx2.m7885j());
            return true;
        }
        if (i2 >= 0) {
            c2581nx.m7881e(iArr4);
            return true;
        }
        int i4 = 0;
        for (int[] iArr6 : iArr4) {
            int i5 = iArr6[0];
            int i6 = iArr6[1];
            int i7 = iArr6[2];
            if (i7 == 1) {
                int i8 = i5 - 1;
                if (i4 <= i8) {
                    c2581nx.m7880d(i4, i8);
                }
                i4 = i6 + 1;
            } else {
                while (i5 <= i6) {
                    int i9 = i5 - 1;
                    if (i4 <= i9) {
                        c2581nx.m7880d(i4, i9);
                    }
                    i4 = i5 + 1;
                    i5 += i7;
                }
            }
        }
        if (i4 <= 1114111) {
            c2581nx.m7880d(i4, 1114111);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final sm3 m11212p() {
        u93 u93Var = this.f18806c;
        return (sm3) u93Var.remove(u93Var.size() - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public final sm3[] m11213q() {
        u93 u93Var = this.f18806c;
        int size = u93Var.size();
        int i = size;
        while (i > 0 && ba0.m1357C(((sm3) u93Var.get(i - 1)).f15585a) < 19) {
            i--;
        }
        sm3[] sm3VarArr = (sm3[]) u93Var.subList(i, size).toArray(new sm3[size - i]);
        u93Var.removeRange(i, size);
        return sm3VarArr;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX INFO: renamed from: r */
    public final sm3 m11214r(sm3 sm3Var) {
        int[] iArr;
        int i;
        int iM6418Z;
        int i2;
        int[] iArr2;
        int i3;
        int i4;
        int i5 = sm3Var.f15585a;
        if (i5 == 4) {
            int[] iArr3 = sm3Var.f15588d;
            if (iArr3.length == 2 && (i4 = iArr3[0]) == iArr3[1]) {
                if (m11207g(i4, this.f18805b & (-2))) {
                    return null;
                }
                sm3Var.f15585a = 3;
                sm3Var.f15588d = new int[]{sm3Var.f15588d[0]};
                sm3Var.f15586b = this.f18805b & (-2);
            } else if (i5 == 4) {
                iArr2 = sm3Var.f15588d;
                if (iArr2.length != 4 && (i3 = iArr2[0]) == iArr2[1] && iArr2[2] == iArr2[3]) {
                    int iM6418Z2 = jd1.m6418Z(i3);
                    int i6 = sm3Var.f15588d[2];
                    if (iM6418Z2 != i6 || jd1.m6418Z(i6) != sm3Var.f15588d[0]) {
                        if (sm3Var.f15585a == 4) {
                            iArr = sm3Var.f15588d;
                            if (iArr.length == 2) {
                                i = iArr[0];
                                if (i + 1 == iArr[1]) {
                                    iM6418Z = jd1.m6418Z(i);
                                    i2 = sm3Var.f15588d[1];
                                    if (iM6418Z != i2) {
                                    }
                                }
                            }
                        }
                        m11207g(-1, 0);
                    } else {
                        if (m11207g(sm3Var.f15588d[0], this.f18805b | 1)) {
                            return null;
                        }
                        sm3Var.f15585a = 3;
                        sm3Var.f15588d = new int[]{sm3Var.f15588d[0]};
                        sm3Var.f15586b = this.f18805b | 1;
                    }
                } else {
                    if (sm3Var.f15585a == 4) {
                        iArr = sm3Var.f15588d;
                        if (iArr.length == 2) {
                            i = iArr[0];
                            if (i + 1 == iArr[1]) {
                                iM6418Z = jd1.m6418Z(i);
                                i2 = sm3Var.f15588d[1];
                                if (iM6418Z != i2 && jd1.m6418Z(i2) == sm3Var.f15588d[0]) {
                                    if (m11207g(sm3Var.f15588d[0], this.f18805b | 1)) {
                                        return null;
                                    }
                                    sm3Var.f15585a = 3;
                                    sm3Var.f15588d = new int[]{sm3Var.f15588d[0]};
                                    sm3Var.f15586b = this.f18805b | 1;
                                }
                            }
                        }
                    }
                    m11207g(-1, 0);
                }
            } else {
                if (sm3Var.f15585a == 4) {
                    iArr = sm3Var.f15588d;
                    if (iArr.length == 2) {
                        i = iArr[0];
                        if (i + 1 == iArr[1]) {
                            iM6418Z = jd1.m6418Z(i);
                            i2 = sm3Var.f15588d[1];
                            if (iM6418Z != i2) {
                            }
                        }
                    }
                }
                m11207g(-1, 0);
            }
        } else if (i5 == 4) {
            iArr2 = sm3Var.f15588d;
            if (iArr2.length != 4) {
                if (sm3Var.f15585a == 4) {
                    iArr = sm3Var.f15588d;
                    if (iArr.length == 2) {
                        i = iArr[0];
                        if (i + 1 == iArr[1]) {
                            iM6418Z = jd1.m6418Z(i);
                            i2 = sm3Var.f15588d[1];
                            if (iM6418Z != i2) {
                            }
                        }
                    }
                }
                m11207g(-1, 0);
            } else {
                if (sm3Var.f15585a == 4) {
                    iArr = sm3Var.f15588d;
                    if (iArr.length == 2) {
                        i = iArr[0];
                        if (i + 1 == iArr[1]) {
                            iM6418Z = jd1.m6418Z(i);
                            i2 = sm3Var.f15588d[1];
                            if (iM6418Z != i2) {
                            }
                        }
                    }
                }
                m11207g(-1, 0);
            }
        } else {
            if (sm3Var.f15585a == 4) {
                iArr = sm3Var.f15588d;
                if (iArr.length == 2) {
                    i = iArr[0];
                    if (i + 1 == iArr[1]) {
                        iM6418Z = jd1.m6418Z(i);
                        i2 = sm3Var.f15588d[1];
                        if (iM6418Z != i2) {
                        }
                    }
                }
            }
            m11207g(-1, 0);
        }
        this.f18806c.add(sm3Var);
        return sm3Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[LOOP:0: B:22:0x0047->B:23:0x0049, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX INFO: renamed from: s */
    public final sm3 m11215s(sm3 sm3Var, int i) {
        int[] iArr;
        int length;
        int i2;
        int[] iArr2;
        int i3;
        int i4 = sm3Var.f15585a;
        if (i4 == 18) {
            sm3[] sm3VarArr = sm3Var.f15587c;
            if (sm3VarArr.length > 0) {
                sm3 sm3VarM11215s = m11215s(sm3VarArr[0], i);
                sm3Var.f15587c[0] = sm3VarM11215s;
                if (sm3VarM11215s.f15585a == 2) {
                    m11217u(sm3VarM11215s);
                    sm3[] sm3VarArr2 = sm3Var.f15587c;
                    int length2 = sm3VarArr2.length;
                    if (length2 == 0 || length2 == 1) {
                        sm3Var.f15585a = 2;
                        sm3Var.f15587c = null;
                        return sm3Var;
                    }
                    if (length2 != 2) {
                        sm3Var.f15587c = m11202v(sm3VarArr2, 1, sm3VarArr2.length);
                        return sm3Var;
                    }
                    sm3 sm3Var2 = sm3VarArr2[1];
                    m11217u(sm3Var);
                    return sm3Var2;
                }
            } else if (i4 == 3) {
                iArr = sm3Var.f15588d;
                length = iArr.length;
                i2 = length - i;
                iArr2 = new int[i2];
                for (i3 = i; i3 < length; i3++) {
                    iArr2[i3 - i] = iArr[i3];
                }
                sm3Var.f15588d = iArr2;
                if (i2 == 0) {
                    sm3Var.f15585a = 2;
                }
            }
        } else if (i4 == 3) {
            iArr = sm3Var.f15588d;
            length = iArr.length;
            i2 = length - i;
            iArr2 = new int[i2];
            while (i3 < length) {
                iArr2[i3 - i] = iArr[i3];
            }
            sm3Var.f15588d = iArr2;
            if (i2 == 0) {
                sm3Var.f15585a = 2;
            }
        }
        return sm3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m11216t(int i, int i2, int i3, int i4, lj1 lj1Var, int i5) {
        int i6 = this.f18805b;
        if ((i6 & 64) != 0) {
            if (lj1Var.m7251d() && lj1Var.m7249b('?')) {
                lj1Var.m7255h(1);
                i6 ^= 32;
            }
            if (i5 != -1) {
                throw new j40("invalid nested repetition operator", lj1Var.m7248a(i5));
            }
        }
        u93 u93Var = this.f18806c;
        int size = u93Var.size();
        if (size == 0) {
            throw new j40("missing argument to repetition operator", lj1Var.m7248a(i4));
        }
        int i7 = size - 1;
        sm3 sm3Var = (sm3) u93Var.get(i7);
        if (ba0.m1357C(sm3Var.f15585a) >= 19) {
            throw new j40("missing argument to repetition operator", lj1Var.m7248a(i4));
        }
        sm3 sm3VarM11208i = m11208i(i);
        sm3VarM11208i.f15589e = i2;
        sm3VarM11208i.f15590f = i3;
        sm3VarM11208i.f15586b = i6;
        sm3VarM11208i.f15587c = new sm3[]{sm3Var};
        u93Var.set(i7, sm3VarM11208i);
    }

    /* JADX INFO: renamed from: u */
    public final void m11217u(sm3 sm3Var) {
        sm3[] sm3VarArr = sm3Var.f15587c;
        if (sm3VarArr != null && sm3VarArr.length > 0) {
            sm3VarArr[0] = this.f18807d;
        }
        this.f18807d = sm3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public final boolean m11218w() {
        u93 u93Var = this.f18806c;
        int size = u93Var.size();
        if (size >= 3 && ((sm3) u93Var.get(size - 2)).f15585a == 21) {
            int i = size - 1;
            if (m11197e((sm3) u93Var.get(i))) {
                int i2 = size - 3;
                if (m11197e((sm3) u93Var.get(i2))) {
                    sm3 sm3Var = (sm3) u93Var.get(i);
                    sm3 sm3Var2 = (sm3) u93Var.get(i2);
                    if (ba0.m1357C(sm3Var.f15585a) > ba0.m1357C(sm3Var2.f15585a)) {
                        u93Var.set(i2, sm3Var);
                    } else {
                        sm3Var2 = sm3Var;
                        sm3Var = sm3Var2;
                    }
                    m11198h(sm3Var, sm3Var2);
                    m11217u(sm3Var2);
                    m11212p();
                    return true;
                }
            }
        }
        if (size < 2) {
            return false;
        }
        int i3 = size - 1;
        sm3 sm3Var3 = (sm3) u93Var.get(i3);
        int i4 = size - 2;
        sm3 sm3Var4 = (sm3) u93Var.get(i4);
        if (sm3Var4.f15585a != 21) {
            return false;
        }
        if (size >= 3) {
            m11196b((sm3) u93Var.get(size - 3));
        }
        u93Var.set(i4, sm3Var3);
        u93Var.set(i3, sm3Var4);
        return true;
    }
}
