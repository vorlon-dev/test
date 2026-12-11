package p000;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kk3 {

    /* JADX INFO: renamed from: a */
    public final String f9308a;

    /* JADX INFO: renamed from: b */
    public final a10 f9309b;

    /* JADX INFO: renamed from: c */
    public final int f9310c;

    /* JADX INFO: renamed from: d */
    public final int f9311d;

    /* JADX INFO: renamed from: e */
    public final boolean f9312e;

    /* JADX INFO: renamed from: f */
    public String f9313f;

    /* JADX INFO: renamed from: g */
    public int f9314g;

    /* JADX INFO: renamed from: h */
    public final ArrayDeque f9315h = new ArrayDeque();

    public kk3(String str, a10 a10Var, int i, boolean z) {
        this.f9308a = str;
        this.f9309b = a10Var;
        this.f9311d = i;
        int i2 = a10Var.f22c;
        int i3 = 0;
        while (true) {
            kx1 kx1Var = ((kx1[]) a10Var.f24e)[i2];
            int i4 = kx1Var.f9516a;
            if (i4 != 3) {
                if (i4 == 4) {
                    i3 |= kx1Var.f9518c;
                } else if (i4 == 5) {
                    i3 = -1;
                    break;
                } else if (i4 != 7) {
                    break;
                }
            }
            i2 = kx1Var.f9517b;
        }
        this.f9310c = i3;
        this.f9312e = z;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:116:0x020d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0210  */
    /* JADX WARN: Code duplicated, block: B:121:0x0220  */
    /* JADX WARN: Code duplicated, block: B:123:0x0225  */
    /* JADX WARN: Code duplicated, block: B:125:0x0233  */
    /* JADX WARN: Code duplicated, block: B:134:0x0251  */
    /* JADX WARN: Code duplicated, block: B:139:0x0260  */
    /* JADX WARN: Code duplicated, block: B:141:0x0264  */
    /* JADX WARN: Code duplicated, block: B:147:0x0279  */
    /* JADX WARN: Code duplicated, block: B:150:0x0280  */
    /* JADX WARN: Code duplicated, block: B:152:0x028a  */
    /* JADX WARN: Code duplicated, block: B:155:0x028f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0297  */
    /* JADX WARN: Code duplicated, block: B:159:0x029d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x02a0 A[LOOP:3: B:158:0x029b->B:161:0x02a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:177:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:179:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:183:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:184:0x0309  */
    /* JADX WARN: Code duplicated, block: B:186:0x031e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0331  */
    /* JADX WARN: Code duplicated, block: B:192:0x0335  */
    /* JADX WARN: Code duplicated, block: B:193:0x0337  */
    /* JADX WARN: Code duplicated, block: B:198:0x0343  */
    /* JADX WARN: Code duplicated, block: B:201:0x0351  */
    /* JADX WARN: Code duplicated, block: B:204:0x035b  */
    /* JADX WARN: Code duplicated, block: B:234:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:235:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:245:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0360 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0266 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x02b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x019e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v23, types: [int] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r19v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r8v1, types: [df2] */
    /* JADX WARN: Type inference failed for: r8v14, types: [df2] */
    /* JADX WARN: Type inference failed for: r8v15, types: [df2] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v22, types: [df2] */
    /* JADX WARN: Type inference failed for: r8v23, types: [df2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v5, types: [df2] */
    /* JADX WARN: Type inference failed for: r8v6, types: [df2] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /* JADX WARN: Type inference failed for: r9v63 */
    /* JADX WARN: Type inference failed for: r9v64 */
    /* JADX WARN: Type inference failed for: r9v9, types: [df2] */
    /* JADX INFO: renamed from: a */
    public final boolean m6854a(gr3 gr3Var, int i, int i2, int i3, int[] iArr, int i4) {
        df2 df2Var;
        int i5;
        int i6;
        boolean z;
        u96 u96Var;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        u96 u96Var2;
        int i13;
        int iM11174a;
        int i14;
        boolean z2;
        int i15;
        ?? r19;
        ?? r9;
        int i16;
        int i17;
        cf2[] cf2VarArr;
        a10 a10Var;
        kk3 kk3Var;
        u96 u96Var3;
        u96 u96Var4;
        ?? r12;
        int i18;
        int i19;
        int i20;
        cf2 cf2VarM3072a;
        int i21;
        kx1 kx1Var;
        a10 a10Var2;
        kk3 kk3Var2;
        u96 u96Var5;
        ?? r8;
        u96 u96Var6;
        boolean z3;
        int i22;
        char c;
        int[] iArr2;
        ?? r2;
        int[] iArr3;
        int length;
        ?? r5;
        int i23;
        int i24;
        int[] iArr4;
        int i25;
        int i26;
        int iM6418Z;
        ?? r10;
        ?? r11;
        boolean z4;
        boolean z5;
        CharSequence charSequence;
        int iIndexOf;
        boolean z6;
        boolean z7;
        ?? r13;
        int i27 = i;
        boolean z8 = false;
        if (i27 > i2) {
            return false;
        }
        C2990x7 c2990x7 = new C2990x7((CharSequence) gr3Var.f6099b, i2, 3);
        int i28 = 2;
        int i29 = i4 * 2;
        synchronized (this) {
            try {
                df2Var = !this.f9315h.isEmpty() ? (df2) this.f9315h.remove() : new df2(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        df2 df2Var2 = df2Var;
        df2Var2.f3644i = i29;
        if (i29 > df2Var2.f3643h.length) {
            for (int i30 = 0; i30 < df2Var2.f3641f; i30++) {
                df2Var2.f3640e[i30].f2224a = new int[i29];
            }
            df2Var2.f3643h = new int[i29];
        } else {
            for (int i31 = 0; i31 < df2Var2.f3641f; i31++) {
                Arrays.fill(df2Var2.f3640e[i31].f2224a, 0, i29, 0);
            }
        }
        a10 a10Var3 = df2Var2.f3637b;
        kk3 kk3Var3 = df2Var2.f3636a;
        int i32 = kk3Var3.f9310c;
        int[] iArrCopyOf = null;
        if (i32 != -1 && (!(i3 == 1 || i3 == 2) || i27 == 0)) {
            df2Var2.f3642g = false;
            Arrays.fill(df2Var2.f3643h, 0, a10Var3.f23d, -1);
            u96 u96Var7 = df2Var2.f3638c;
            u96 u96Var8 = df2Var2.f3639d;
            int iM11177f = c2990x7.m11177f(i27);
            int i33 = iM11177f >> 3;
            int i34 = iM11177f & 7;
            int i35 = 1;
            if (iM11177f != -8) {
                int iM11177f2 = c2990x7.m11177f(i27 + i34);
                i6 = iM11177f2 >> 3;
                i5 = iM11177f2 & 7;
            } else {
                i5 = 0;
                i6 = -1;
            }
            int iM2975Q = i27 == 0 ? dc0.m2975Q(-1, i33) : c2990x7.m11174a(i27);
            u96 u96Var9 = u96Var8;
            int i36 = i34;
            ?? r14 = df2Var2;
            while (true) {
                if (u96Var7.f16848b != 0) {
                    i28 = i28;
                    z = z8 ? 1 : 0;
                    u96Var = u96Var7;
                    i7 = i27;
                    i8 = i5;
                    i9 = i33;
                    i10 = i6;
                    i11 = i36;
                    if (r14.f3642g && (i7 == 0 || i3 == 0)) {
                        if (r14.f3644i > 0) {
                            r14.f3643h[z ? 1 : 0] = i7;
                        }
                        i12 = i10;
                        u96 u96Var10 = u96Var;
                        r14.m3072a(u96Var10, a10Var3.f22c, i7, r14.f3643h, iM2975Q, null);
                        u96Var2 = u96Var10;
                    } else {
                        i12 = i10;
                        u96Var2 = u96Var;
                    }
                    i13 = i7 + i11;
                    iM11174a = c2990x7.m11174a(i13);
                    if (i7 == c2990x7.f18754b) {
                        i14 = i35;
                    } else {
                        i14 = z ? 1 : 0;
                    }
                    z2 = kk3Var3.f9312e;
                    i15 = z ? 1 : 0;
                    r9 = r14;
                    r19 = z;
                    while (true) {
                        i16 = u96Var2.f16848b;
                        i17 = i8;
                        cf2VarArr = (cf2[]) u96Var2.f16849c;
                        if (i15 < i16) {
                            i20 = i15;
                            cf2VarM3072a = cf2VarArr[i20 == true ? 1 : 0];
                            if (cf2VarM3072a == null) {
                                i21 = i20 == true ? 1 : 0;
                                if (!z2 && r9.f3642g && r9.f3644i > 0) {
                                    if (r9.f3643h[r19] < cf2VarM3072a.f2224a[r19]) {
                                        r9.m3073b(cf2VarM3072a);
                                        i21 = i21 == true ? 1 : 0;
                                    }
                                    i15 = i21 + 1;
                                    z2 = z3;
                                    a10Var3 = a10Var2;
                                    kk3Var3 = kk3Var2;
                                    r19 = 0;
                                    i28 = 2;
                                    u96Var9 = u96Var6;
                                    r9 = r10;
                                    u96Var2 = u96Var5;
                                    i8 = i17;
                                }
                                kx1Var = cf2VarM3072a.f2225b;
                                switch (kx1Var.f9516a) {
                                    case 6:
                                        i21 = i21 == true ? 1 : 0;
                                        a10Var2 = a10Var3;
                                        kk3Var2 = kk3Var3;
                                        u96Var5 = u96Var2;
                                        r8 = r9;
                                        u96Var6 = u96Var9;
                                        z3 = z2;
                                        r10 = r8;
                                        if (i3 == i28 || i14 != 0) {
                                            i22 = r8.f3644i;
                                            if (i22 > 0) {
                                                if (z3 || !r8.f3642g) {
                                                    c = 1;
                                                } else {
                                                    c = 1;
                                                    if (r8.f3643h[1] < i7) {
                                                    }
                                                }
                                                int[] iArr5 = cf2VarM3072a.f2224a;
                                                iArr5[c] = i7;
                                                ?? r15 = r19;
                                                System.arraycopy(iArr5, r15 == true ? 1 : 0, r8.f3643h, r15 == true ? 1 : 0, i22);
                                            }
                                            if (!z3) {
                                                r8.m3074c(u96Var5, (i21 == true ? 1 : 0) + 1);
                                            }
                                            r8.f3642g = true;
                                            r10 = r8;
                                        }
                                        if (cf2VarM3072a != null) {
                                            r10.m3073b(cf2VarM3072a);
                                            cf2VarArr[i21] = null;
                                        }
                                        i15 = i21 + 1;
                                        z2 = z3;
                                        a10Var3 = a10Var2;
                                        kk3Var3 = kk3Var2;
                                        r19 = 0;
                                        i28 = 2;
                                        u96Var9 = u96Var6;
                                        r9 = r10;
                                        u96Var2 = u96Var5;
                                        i8 = i17;
                                        break;
                                    case 7:
                                    default:
                                        C0522cg.m1953m("bad inst");
                                        return r19;
                                    case 8:
                                        iArr2 = kx1Var.f9519d;
                                        a10Var2 = a10Var3;
                                        if (iArr2.length == 1) {
                                            i26 = iArr2[r19];
                                            if (i9 != i26) {
                                                if ((kx1Var.f9518c & 1) != 0) {
                                                    iM6418Z = jd1.m6418Z(i26);
                                                    while (true) {
                                                        if (iM6418Z != i26) {
                                                            if (i9 == iM6418Z) {
                                                                iM6418Z = jd1.m6418Z(iM6418Z);
                                                            }
                                                        }
                                                    }
                                                }
                                                kk3Var2 = kk3Var3;
                                                r11 = r9;
                                                u96Var5 = u96Var2;
                                                r10 = r11;
                                                u96Var6 = u96Var9;
                                                z3 = z2;
                                                if (cf2VarM3072a != null) {
                                                    r10.m3073b(cf2VarM3072a);
                                                    cf2VarArr[i21] = null;
                                                }
                                                i15 = i21 + 1;
                                                z2 = z3;
                                                a10Var3 = a10Var2;
                                                kk3Var3 = kk3Var2;
                                                r19 = 0;
                                                i28 = 2;
                                                u96Var9 = u96Var6;
                                                r9 = r10;
                                                u96Var2 = u96Var5;
                                                i8 = i17;
                                            }
                                            kk3Var2 = kk3Var3;
                                            int i37 = i7;
                                            i21 = i21;
                                            u96Var5 = u96Var2;
                                            ?? r16 = r9;
                                            u96Var6 = u96Var9;
                                            z3 = z2;
                                            cf2VarM3072a = r16.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                            i7 = i37;
                                            r10 = r16;
                                            if (cf2VarM3072a != null) {
                                                r10.m3073b(cf2VarM3072a);
                                                cf2VarArr[i21] = null;
                                            }
                                            i15 = i21 + 1;
                                            z2 = z3;
                                            a10Var3 = a10Var2;
                                            kk3Var3 = kk3Var2;
                                            r19 = 0;
                                            i28 = 2;
                                            u96Var9 = u96Var6;
                                            r9 = r10;
                                            u96Var2 = u96Var5;
                                            i8 = i17;
                                        } else {
                                            r2 = r19;
                                            while (true) {
                                                iArr3 = kx1Var.f9519d;
                                                kk3Var2 = kk3Var3;
                                                if (r2 < iArr3.length || r2 > 8) {
                                                    length = iArr3.length / 2;
                                                    r5 = r19;
                                                    r9 = r9;
                                                    while (true) {
                                                        if (r5 < length) {
                                                            i21 = i21;
                                                            r11 = r9;
                                                            u96Var5 = u96Var2;
                                                            r10 = r11;
                                                            u96Var6 = u96Var9;
                                                            z3 = z2;
                                                            if (cf2VarM3072a != null) {
                                                                r10.m3073b(cf2VarM3072a);
                                                                cf2VarArr[i21] = null;
                                                            }
                                                            i15 = i21 + 1;
                                                            z2 = z3;
                                                            a10Var3 = a10Var2;
                                                            kk3Var3 = kk3Var2;
                                                            r19 = 0;
                                                            i28 = 2;
                                                            u96Var9 = u96Var6;
                                                            r9 = r10;
                                                            u96Var2 = u96Var5;
                                                            i8 = i17;
                                                        } else {
                                                            i23 = ((length - (r5 == true ? 1 : 0)) / 2) + (r5 == true ? 1 : 0);
                                                            i24 = length;
                                                            iArr4 = kx1Var.f9519d;
                                                            i25 = i23 * 2;
                                                            if (iArr4[i25] <= i9) {
                                                                i24 = i23;
                                                            } else if (i9 <= iArr4[i25 + 1]) {
                                                                int i38 = i7;
                                                                i21 = i21;
                                                                u96Var5 = u96Var2;
                                                                ?? r17 = r9;
                                                                u96Var6 = u96Var9;
                                                                z3 = z2;
                                                                cf2VarM3072a = r17.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                                                i7 = i38;
                                                                r10 = r17;
                                                                if (cf2VarM3072a != null) {
                                                                    r10.m3073b(cf2VarM3072a);
                                                                    cf2VarArr[i21] = null;
                                                                }
                                                                i15 = i21 + 1;
                                                                z2 = z3;
                                                                a10Var3 = a10Var2;
                                                                kk3Var3 = kk3Var2;
                                                                r19 = 0;
                                                                i28 = 2;
                                                                u96Var9 = u96Var6;
                                                                r9 = r10;
                                                                u96Var2 = u96Var5;
                                                                i8 = i17;
                                                            } else {
                                                                r5 = i23 + 1;
                                                            }
                                                            z2 = z2;
                                                            i21 = i21 == true ? 1 : 0;
                                                            u96Var9 = u96Var9;
                                                            r9 = r9;
                                                            u96Var2 = u96Var2;
                                                            length = i24;
                                                            r5 = r5;
                                                        }
                                                        break;
                                                    }
                                                } else if (i9 < iArr3[r2]) {
                                                    i21 = i21;
                                                    r11 = r9;
                                                    u96Var5 = u96Var2;
                                                    r10 = r11;
                                                    u96Var6 = u96Var9;
                                                    z3 = z2;
                                                    if (cf2VarM3072a != null) {
                                                        r10.m3073b(cf2VarM3072a);
                                                        cf2VarArr[i21] = null;
                                                    }
                                                    i15 = i21 + 1;
                                                    z2 = z3;
                                                    a10Var3 = a10Var2;
                                                    kk3Var3 = kk3Var2;
                                                    r19 = 0;
                                                    i28 = 2;
                                                    u96Var9 = u96Var6;
                                                    r9 = r10;
                                                    u96Var2 = u96Var5;
                                                    i8 = i17;
                                                } else if (i9 <= iArr3[r2 + 1]) {
                                                    int i39 = i7;
                                                    i21 = i21;
                                                    u96Var5 = u96Var2;
                                                    ?? r18 = r9;
                                                    u96Var6 = u96Var9;
                                                    z3 = z2;
                                                    cf2VarM3072a = r18.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                                    i7 = i39;
                                                    r10 = r18;
                                                    if (cf2VarM3072a != null) {
                                                        r10.m3073b(cf2VarM3072a);
                                                        cf2VarArr[i21] = null;
                                                    }
                                                    i15 = i21 + 1;
                                                    z2 = z3;
                                                    a10Var3 = a10Var2;
                                                    kk3Var3 = kk3Var2;
                                                    r19 = 0;
                                                    i28 = 2;
                                                    u96Var9 = u96Var6;
                                                    r9 = r10;
                                                    u96Var2 = u96Var5;
                                                    i8 = i17;
                                                } else {
                                                    kk3Var3 = kk3Var2;
                                                    r2 += 2;
                                                }
                                            }
                                        }
                                        break;
                                    case 9:
                                        if (i9 == kx1Var.f9519d[r19]) {
                                            a10Var2 = a10Var3;
                                            kk3Var2 = kk3Var3;
                                            int i310 = i7;
                                            i21 = i21;
                                            u96Var5 = u96Var2;
                                            ?? r110 = r9;
                                            u96Var6 = u96Var9;
                                            z3 = z2;
                                            cf2VarM3072a = r110.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                            i7 = i310;
                                            r10 = r110;
                                            if (cf2VarM3072a != null) {
                                                r10.m3073b(cf2VarM3072a);
                                                cf2VarArr[i21] = null;
                                            }
                                            i15 = i21 + 1;
                                            z2 = z3;
                                            a10Var3 = a10Var2;
                                            kk3Var3 = kk3Var2;
                                            r19 = 0;
                                            i28 = 2;
                                            u96Var9 = u96Var6;
                                            r9 = r10;
                                            u96Var2 = u96Var5;
                                            i8 = i17;
                                        }
                                        a10Var2 = a10Var3;
                                        kk3Var2 = kk3Var3;
                                        r11 = r9;
                                        u96Var5 = u96Var2;
                                        r10 = r11;
                                        u96Var6 = u96Var9;
                                        z3 = z2;
                                        if (cf2VarM3072a != null) {
                                            r10.m3073b(cf2VarM3072a);
                                            cf2VarArr[i21] = null;
                                        }
                                        i15 = i21 + 1;
                                        z2 = z3;
                                        a10Var3 = a10Var2;
                                        kk3Var3 = kk3Var2;
                                        r19 = 0;
                                        i28 = 2;
                                        u96Var9 = u96Var6;
                                        r9 = r10;
                                        u96Var2 = u96Var5;
                                        i8 = i17;
                                        break;
                                    case 10:
                                        a10Var2 = a10Var3;
                                        kk3Var2 = kk3Var3;
                                        int i311 = i7;
                                        i21 = i21;
                                        u96Var5 = u96Var2;
                                        ?? r111 = r9;
                                        u96Var6 = u96Var9;
                                        z3 = z2;
                                        cf2VarM3072a = r111.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                        i7 = i311;
                                        r10 = r111;
                                        if (cf2VarM3072a != null) {
                                            r10.m3073b(cf2VarM3072a);
                                            cf2VarArr[i21] = null;
                                        }
                                        i15 = i21 + 1;
                                        z2 = z3;
                                        a10Var3 = a10Var2;
                                        kk3Var3 = kk3Var2;
                                        r19 = 0;
                                        i28 = 2;
                                        u96Var9 = u96Var6;
                                        r9 = r10;
                                        u96Var2 = u96Var5;
                                        i8 = i17;
                                        break;
                                    case 11:
                                        if (i9 != 10) {
                                            a10Var2 = a10Var3;
                                            kk3Var2 = kk3Var3;
                                            int i312 = i7;
                                            i21 = i21;
                                            u96Var5 = u96Var2;
                                            ?? r112 = r9;
                                            u96Var6 = u96Var9;
                                            z3 = z2;
                                            cf2VarM3072a = r112.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                            i7 = i312;
                                            r10 = r112;
                                            if (cf2VarM3072a != null) {
                                                r10.m3073b(cf2VarM3072a);
                                                cf2VarArr[i21] = null;
                                            }
                                            i15 = i21 + 1;
                                            z2 = z3;
                                            a10Var3 = a10Var2;
                                            kk3Var3 = kk3Var2;
                                            r19 = 0;
                                            i28 = 2;
                                            u96Var9 = u96Var6;
                                            r9 = r10;
                                            u96Var2 = u96Var5;
                                            i8 = i17;
                                        }
                                        a10Var2 = a10Var3;
                                        kk3Var2 = kk3Var3;
                                        r11 = r9;
                                        u96Var5 = u96Var2;
                                        r10 = r11;
                                        u96Var6 = u96Var9;
                                        z3 = z2;
                                        if (cf2VarM3072a != null) {
                                            r10.m3073b(cf2VarM3072a);
                                            cf2VarArr[i21] = null;
                                        }
                                        i15 = i21 + 1;
                                        z2 = z3;
                                        a10Var3 = a10Var2;
                                        kk3Var3 = kk3Var2;
                                        r19 = 0;
                                        i28 = 2;
                                        u96Var9 = u96Var6;
                                        r9 = r10;
                                        u96Var2 = u96Var5;
                                        i8 = i17;
                                        break;
                                }
                            } else {
                                i21 = i20 == true ? 1 : 0;
                            }
                            a10Var2 = a10Var3;
                            kk3Var2 = kk3Var3;
                            u96Var5 = u96Var2;
                            r10 = r9;
                            u96Var6 = u96Var9;
                            z3 = z2;
                            i15 = i21 + 1;
                            z2 = z3;
                            a10Var3 = a10Var2;
                            kk3Var3 = kk3Var2;
                            r19 = 0;
                            i28 = 2;
                            u96Var9 = u96Var6;
                            r9 = r10;
                            u96Var2 = u96Var5;
                            i8 = i17;
                        }
                    }
                    a10Var = a10Var3;
                    kk3Var = kk3Var3;
                    u96Var3 = u96Var2;
                    r14 = r9;
                    u96Var4 = u96Var9;
                    r12 = r19;
                    u96Var3.f16848b = r12 == true ? 1 : 0;
                    if (i11 != 0 && (r14.f3644i != 0 || !r14.f3642g)) {
                        i18 = i12;
                        if (i18 != -1) {
                            int iM11177f3 = c2990x7.m11177f(i13 + i17);
                            i19 = iM11177f3 >> 3;
                            i5 = iM11177f3 & 7;
                        } else {
                            i5 = i17;
                            i19 = i18;
                        }
                        i35 = 1;
                        u96Var9 = u96Var3;
                        i27 = i13;
                        z8 = r12 == true ? 1 : 0;
                        iM2975Q = iM11174a;
                        i6 = i19;
                        kk3Var3 = kk3Var;
                        i28 = 2;
                        i36 = i17;
                        i33 = i18;
                        u96Var7 = u96Var4;
                        a10Var3 = a10Var;
                        r14 = r14;
                    }
                } else if (((i32 & 4) == 0 || i27 == 0) && !r14.f3642g) {
                    if (kk3Var3.f9313f.isEmpty() || i6 == kk3Var3.f9314g) {
                        i28 = i28;
                        z = z8 ? 1 : 0;
                        u96Var = u96Var7;
                        i7 = i27;
                        i8 = i5;
                        i9 = i33;
                        i10 = i6;
                    } else {
                        CharSequence charSequence2 = (CharSequence) c2990x7.f18755c;
                        String str = kk3Var3.f9313f;
                        if (charSequence2 instanceof String) {
                            iIndexOf = ((String) charSequence2).indexOf(str, i27);
                        } else {
                            if (charSequence2 instanceof StringBuilder) {
                                iIndexOf = ((StringBuilder) charSequence2).indexOf(str, i27);
                            } else {
                                if (i27 < charSequence2.length()) {
                                    int i40 = i27 < 0 ? z8 ? 1 : 0 : i27;
                                    if (str.isEmpty()) {
                                        i27 = i27;
                                        i28 = i28;
                                        z5 = z8 ? 1 : 0;
                                        u96Var = u96Var7;
                                    } else {
                                        char cCharAt = str.charAt(z8 ? 1 : 0);
                                        int length2 = charSequence2.length() - str.length();
                                        while (true) {
                                            if (i40 <= length2) {
                                                z5 = z8 ? 1 : 0;
                                                if (charSequence2.charAt(i40) != cCharAt) {
                                                    do {
                                                        z8 = z8;
                                                        i40++;
                                                        if (i40 <= length2) {
                                                        }
                                                    } while (charSequence2.charAt(i40) != cCharAt);
                                                }
                                                if (i40 <= length2) {
                                                    int i41 = i40 + 1;
                                                    i28 = i28;
                                                    int length3 = (str.length() + i41) - 1;
                                                    i27 = i27;
                                                    int i42 = i35;
                                                    while (true) {
                                                        if (i41 < length3) {
                                                            u96Var = u96Var7;
                                                            charSequence = charSequence2;
                                                            if (charSequence2.charAt(i41) == str.charAt(i42)) {
                                                                i41++;
                                                                i42++;
                                                                charSequence2 = charSequence;
                                                                u96Var7 = u96Var;
                                                            }
                                                        } else {
                                                            charSequence = charSequence2;
                                                            u96Var = u96Var7;
                                                        }
                                                    }
                                                    if (i41 == length3) {
                                                    }
                                                } else {
                                                    i27 = i27;
                                                    i28 = i28;
                                                    charSequence = charSequence2;
                                                    u96Var = u96Var7;
                                                }
                                                i40++;
                                                i27 = i27;
                                                charSequence2 = charSequence;
                                                z8 = z5 ? 1 : 0;
                                                u96Var7 = u96Var;
                                                i28 = i28;
                                            } else {
                                                z8 = z8;
                                            }
                                        }
                                    }
                                    iIndexOf = i40;
                                    z6 = z5;
                                } else if (str.isEmpty()) {
                                    iIndexOf = z8 ? 1 : 0;
                                    z7 = iIndexOf == true ? 1 : 0;
                                    u96Var = u96Var7;
                                    z6 = z7;
                                }
                                i27 = i27;
                                i28 = i28;
                                z6 = z8;
                                u96Var = u96Var7;
                                iIndexOf = -1;
                            }
                            if (iIndexOf >= 0) {
                                iIndexOf -= i27;
                            }
                            if (iIndexOf < 0) {
                                u96Var4 = u96Var9;
                                r12 = z6 ? 1 : 0;
                            } else {
                                int i43 = i27 + iIndexOf;
                                int iM11177f4 = c2990x7.m11177f(i43);
                                int i44 = iM11177f4 >> 3;
                                i36 = iM11177f4 & 7;
                                int iM11177f5 = c2990x7.m11177f(i43 + i36);
                                int i45 = iM11177f5 >> 3;
                                i8 = iM11177f5 & 7;
                                i10 = i45;
                                i9 = i44;
                                i7 = i43;
                                z = z6;
                            }
                        }
                        z7 = z8 ? 1 : 0;
                        u96Var = u96Var7;
                        z6 = z7;
                        if (iIndexOf >= 0) {
                            iIndexOf -= i27;
                        }
                        if (iIndexOf < 0) {
                            u96Var4 = u96Var9;
                            r12 = z6 ? 1 : 0;
                        } else {
                            int i46 = i27 + iIndexOf;
                            int iM11177f6 = c2990x7.m11177f(i46);
                            int i47 = iM11177f6 >> 3;
                            i36 = iM11177f6 & 7;
                            int iM11177f7 = c2990x7.m11177f(i46 + i36);
                            int i48 = iM11177f7 >> 3;
                            i8 = iM11177f7 & 7;
                            i10 = i48;
                            i9 = i47;
                            i7 = i46;
                            z = z6;
                        }
                    }
                    i11 = i36;
                    if (r14.f3642g) {
                        i12 = i10;
                        u96Var2 = u96Var;
                    } else {
                        i12 = i10;
                        u96Var2 = u96Var;
                    }
                    i13 = i7 + i11;
                    iM11174a = c2990x7.m11174a(i13);
                    if (i7 == c2990x7.f18754b) {
                        i14 = i35;
                    } else {
                        i14 = z ? 1 : 0;
                    }
                    z2 = kk3Var3.f9312e;
                    i15 = z ? 1 : 0;
                    r9 = r14;
                    r19 = z;
                    while (true) {
                        i16 = u96Var2.f16848b;
                        i17 = i8;
                        cf2VarArr = (cf2[]) u96Var2.f16849c;
                        if (i15 < i16) {
                            i20 = i15;
                            cf2VarM3072a = cf2VarArr[i20 == true ? 1 : 0];
                            if (cf2VarM3072a == null) {
                                i21 = i20 == true ? 1 : 0;
                                if (!z2) {
                                }
                                kx1Var = cf2VarM3072a.f2225b;
                                switch (kx1Var.f9516a) {
                                    case 6:
                                        i21 = i21 == true ? 1 : 0;
                                        a10Var2 = a10Var3;
                                        kk3Var2 = kk3Var3;
                                        u96Var5 = u96Var2;
                                        r8 = r9;
                                        u96Var6 = u96Var9;
                                        z3 = z2;
                                        r10 = r8;
                                        if (i3 == i28) {
                                            i22 = r8.f3644i;
                                            if (i22 > 0) {
                                                if (z3) {
                                                    c = 1;
                                                    int[] iArr6 = cf2VarM3072a.f2224a;
                                                    iArr6[c] = i7;
                                                    ?? r113 = r19;
                                                    System.arraycopy(iArr6, r113 == true ? 1 : 0, r8.f3643h, r113 == true ? 1 : 0, i22);
                                                } else {
                                                    c = 1;
                                                    int[] iArr7 = cf2VarM3072a.f2224a;
                                                    iArr7[c] = i7;
                                                    ?? r114 = r19;
                                                    System.arraycopy(iArr7, r114 == true ? 1 : 0, r8.f3643h, r114 == true ? 1 : 0, i22);
                                                }
                                            }
                                            if (!z3) {
                                                r8.m3074c(u96Var5, (i21 == true ? 1 : 0) + 1);
                                            }
                                            r8.f3642g = true;
                                            r10 = r8;
                                        } else {
                                            i22 = r8.f3644i;
                                            if (i22 > 0) {
                                                if (z3) {
                                                    c = 1;
                                                    int[] iArr8 = cf2VarM3072a.f2224a;
                                                    iArr8[c] = i7;
                                                    ?? r115 = r19;
                                                    System.arraycopy(iArr8, r115 == true ? 1 : 0, r8.f3643h, r115 == true ? 1 : 0, i22);
                                                } else {
                                                    c = 1;
                                                    int[] iArr9 = cf2VarM3072a.f2224a;
                                                    iArr9[c] = i7;
                                                    ?? r116 = r19;
                                                    System.arraycopy(iArr9, r116 == true ? 1 : 0, r8.f3643h, r116 == true ? 1 : 0, i22);
                                                }
                                            }
                                            if (!z3) {
                                                r8.m3074c(u96Var5, (i21 == true ? 1 : 0) + 1);
                                            }
                                            r8.f3642g = true;
                                            r10 = r8;
                                        }
                                        if (cf2VarM3072a != null) {
                                            r10.m3073b(cf2VarM3072a);
                                            cf2VarArr[i21] = null;
                                        }
                                        i15 = i21 + 1;
                                        z2 = z3;
                                        a10Var3 = a10Var2;
                                        kk3Var3 = kk3Var2;
                                        r19 = 0;
                                        i28 = 2;
                                        u96Var9 = u96Var6;
                                        r9 = r10;
                                        u96Var2 = u96Var5;
                                        i8 = i17;
                                        break;
                                    case 7:
                                    default:
                                        C0522cg.m1953m("bad inst");
                                        return r19;
                                    case 8:
                                        iArr2 = kx1Var.f9519d;
                                        a10Var2 = a10Var3;
                                        if (iArr2.length == 1) {
                                            i26 = iArr2[r19];
                                            if (i9 != i26) {
                                                if ((kx1Var.f9518c & 1) != 0) {
                                                    iM6418Z = jd1.m6418Z(i26);
                                                    while (true) {
                                                        if (iM6418Z != i26) {
                                                            if (i9 == iM6418Z) {
                                                                iM6418Z = jd1.m6418Z(iM6418Z);
                                                            }
                                                        }
                                                    }
                                                }
                                                kk3Var2 = kk3Var3;
                                                r11 = r9;
                                                u96Var5 = u96Var2;
                                                r10 = r11;
                                                u96Var6 = u96Var9;
                                                z3 = z2;
                                                if (cf2VarM3072a != null) {
                                                    r10.m3073b(cf2VarM3072a);
                                                    cf2VarArr[i21] = null;
                                                }
                                                i15 = i21 + 1;
                                                z2 = z3;
                                                a10Var3 = a10Var2;
                                                kk3Var3 = kk3Var2;
                                                r19 = 0;
                                                i28 = 2;
                                                u96Var9 = u96Var6;
                                                r9 = r10;
                                                u96Var2 = u96Var5;
                                                i8 = i17;
                                            }
                                            kk3Var2 = kk3Var3;
                                            int i313 = i7;
                                            i21 = i21;
                                            u96Var5 = u96Var2;
                                            ?? r117 = r9;
                                            u96Var6 = u96Var9;
                                            z3 = z2;
                                            cf2VarM3072a = r117.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                            i7 = i313;
                                            r10 = r117;
                                            if (cf2VarM3072a != null) {
                                                r10.m3073b(cf2VarM3072a);
                                                cf2VarArr[i21] = null;
                                            }
                                            i15 = i21 + 1;
                                            z2 = z3;
                                            a10Var3 = a10Var2;
                                            kk3Var3 = kk3Var2;
                                            r19 = 0;
                                            i28 = 2;
                                            u96Var9 = u96Var6;
                                            r9 = r10;
                                            u96Var2 = u96Var5;
                                            i8 = i17;
                                        } else {
                                            r2 = r19;
                                            while (true) {
                                                iArr3 = kx1Var.f9519d;
                                                kk3Var2 = kk3Var3;
                                                if (r2 < iArr3.length) {
                                                }
                                                length = iArr3.length / 2;
                                                r5 = r19;
                                                r9 = r9;
                                                while (true) {
                                                    if (r5 < length) {
                                                        i21 = i21;
                                                        r11 = r9;
                                                        u96Var5 = u96Var2;
                                                        r10 = r11;
                                                        u96Var6 = u96Var9;
                                                        z3 = z2;
                                                        if (cf2VarM3072a != null) {
                                                            r10.m3073b(cf2VarM3072a);
                                                            cf2VarArr[i21] = null;
                                                        }
                                                        i15 = i21 + 1;
                                                        z2 = z3;
                                                        a10Var3 = a10Var2;
                                                        kk3Var3 = kk3Var2;
                                                        r19 = 0;
                                                        i28 = 2;
                                                        u96Var9 = u96Var6;
                                                        r9 = r10;
                                                        u96Var2 = u96Var5;
                                                        i8 = i17;
                                                    } else {
                                                        i23 = ((length - (r5 == true ? 1 : 0)) / 2) + (r5 == true ? 1 : 0);
                                                        i24 = length;
                                                        iArr4 = kx1Var.f9519d;
                                                        i25 = i23 * 2;
                                                        if (iArr4[i25] <= i9) {
                                                            i24 = i23;
                                                        } else if (i9 <= iArr4[i25 + 1]) {
                                                            int i314 = i7;
                                                            i21 = i21;
                                                            u96Var5 = u96Var2;
                                                            ?? r118 = r9;
                                                            u96Var6 = u96Var9;
                                                            z3 = z2;
                                                            cf2VarM3072a = r118.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                                            i7 = i314;
                                                            r10 = r118;
                                                            if (cf2VarM3072a != null) {
                                                                r10.m3073b(cf2VarM3072a);
                                                                cf2VarArr[i21] = null;
                                                            }
                                                            i15 = i21 + 1;
                                                            z2 = z3;
                                                            a10Var3 = a10Var2;
                                                            kk3Var3 = kk3Var2;
                                                            r19 = 0;
                                                            i28 = 2;
                                                            u96Var9 = u96Var6;
                                                            r9 = r10;
                                                            u96Var2 = u96Var5;
                                                            i8 = i17;
                                                        } else {
                                                            r5 = i23 + 1;
                                                        }
                                                        z2 = z2;
                                                        i21 = i21 == true ? 1 : 0;
                                                        u96Var9 = u96Var9;
                                                        r9 = r9;
                                                        u96Var2 = u96Var2;
                                                        length = i24;
                                                        r5 = r5;
                                                    }
                                                    break;
                                                }
                                                kk3Var3 = kk3Var2;
                                                r2 += 2;
                                            }
                                        }
                                        break;
                                    case 9:
                                        if (i9 == kx1Var.f9519d[r19]) {
                                            a10Var2 = a10Var3;
                                            kk3Var2 = kk3Var3;
                                            int i315 = i7;
                                            i21 = i21;
                                            u96Var5 = u96Var2;
                                            ?? r119 = r9;
                                            u96Var6 = u96Var9;
                                            z3 = z2;
                                            cf2VarM3072a = r119.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                            i7 = i315;
                                            r10 = r119;
                                            if (cf2VarM3072a != null) {
                                                r10.m3073b(cf2VarM3072a);
                                                cf2VarArr[i21] = null;
                                            }
                                            i15 = i21 + 1;
                                            z2 = z3;
                                            a10Var3 = a10Var2;
                                            kk3Var3 = kk3Var2;
                                            r19 = 0;
                                            i28 = 2;
                                            u96Var9 = u96Var6;
                                            r9 = r10;
                                            u96Var2 = u96Var5;
                                            i8 = i17;
                                        }
                                        a10Var2 = a10Var3;
                                        kk3Var2 = kk3Var3;
                                        r11 = r9;
                                        u96Var5 = u96Var2;
                                        r10 = r11;
                                        u96Var6 = u96Var9;
                                        z3 = z2;
                                        if (cf2VarM3072a != null) {
                                            r10.m3073b(cf2VarM3072a);
                                            cf2VarArr[i21] = null;
                                        }
                                        i15 = i21 + 1;
                                        z2 = z3;
                                        a10Var3 = a10Var2;
                                        kk3Var3 = kk3Var2;
                                        r19 = 0;
                                        i28 = 2;
                                        u96Var9 = u96Var6;
                                        r9 = r10;
                                        u96Var2 = u96Var5;
                                        i8 = i17;
                                        break;
                                    case 10:
                                        a10Var2 = a10Var3;
                                        kk3Var2 = kk3Var3;
                                        int i316 = i7;
                                        i21 = i21;
                                        u96Var5 = u96Var2;
                                        ?? r1110 = r9;
                                        u96Var6 = u96Var9;
                                        z3 = z2;
                                        cf2VarM3072a = r1110.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                        i7 = i316;
                                        r10 = r1110;
                                        if (cf2VarM3072a != null) {
                                            r10.m3073b(cf2VarM3072a);
                                            cf2VarArr[i21] = null;
                                        }
                                        i15 = i21 + 1;
                                        z2 = z3;
                                        a10Var3 = a10Var2;
                                        kk3Var3 = kk3Var2;
                                        r19 = 0;
                                        i28 = 2;
                                        u96Var9 = u96Var6;
                                        r9 = r10;
                                        u96Var2 = u96Var5;
                                        i8 = i17;
                                        break;
                                    case 11:
                                        if (i9 != 10) {
                                            a10Var2 = a10Var3;
                                            kk3Var2 = kk3Var3;
                                            int i317 = i7;
                                            i21 = i21;
                                            u96Var5 = u96Var2;
                                            ?? r1111 = r9;
                                            u96Var6 = u96Var9;
                                            z3 = z2;
                                            cf2VarM3072a = r1111.m3072a(u96Var6, kx1Var.f9517b, i13, cf2VarM3072a.f2224a, iM11174a, cf2VarM3072a);
                                            i7 = i317;
                                            r10 = r1111;
                                            if (cf2VarM3072a != null) {
                                                r10.m3073b(cf2VarM3072a);
                                                cf2VarArr[i21] = null;
                                            }
                                            i15 = i21 + 1;
                                            z2 = z3;
                                            a10Var3 = a10Var2;
                                            kk3Var3 = kk3Var2;
                                            r19 = 0;
                                            i28 = 2;
                                            u96Var9 = u96Var6;
                                            r9 = r10;
                                            u96Var2 = u96Var5;
                                            i8 = i17;
                                        }
                                        a10Var2 = a10Var3;
                                        kk3Var2 = kk3Var3;
                                        r11 = r9;
                                        u96Var5 = u96Var2;
                                        r10 = r11;
                                        u96Var6 = u96Var9;
                                        z3 = z2;
                                        if (cf2VarM3072a != null) {
                                            r10.m3073b(cf2VarM3072a);
                                            cf2VarArr[i21] = null;
                                        }
                                        i15 = i21 + 1;
                                        z2 = z3;
                                        a10Var3 = a10Var2;
                                        kk3Var3 = kk3Var2;
                                        r19 = 0;
                                        i28 = 2;
                                        u96Var9 = u96Var6;
                                        r9 = r10;
                                        u96Var2 = u96Var5;
                                        i8 = i17;
                                        break;
                                }
                            } else {
                                i21 = i20 == true ? 1 : 0;
                            }
                            a10Var2 = a10Var3;
                            kk3Var2 = kk3Var3;
                            u96Var5 = u96Var2;
                            r10 = r9;
                            u96Var6 = u96Var9;
                            z3 = z2;
                            i15 = i21 + 1;
                            z2 = z3;
                            a10Var3 = a10Var2;
                            kk3Var3 = kk3Var2;
                            r19 = 0;
                            i28 = 2;
                            u96Var9 = u96Var6;
                            r9 = r10;
                            u96Var2 = u96Var5;
                            i8 = i17;
                        }
                    }
                    a10Var = a10Var3;
                    kk3Var = kk3Var3;
                    u96Var3 = u96Var2;
                    r14 = r9;
                    u96Var4 = u96Var9;
                    r12 = r19;
                    u96Var3.f16848b = r12 == true ? 1 : 0;
                    if (i11 != 0) {
                        i18 = i12;
                        if (i18 != -1) {
                            int iM11177f8 = c2990x7.m11177f(i13 + i17);
                            i19 = iM11177f8 >> 3;
                            i5 = iM11177f8 & 7;
                        } else {
                            i5 = i17;
                            i19 = i18;
                        }
                        i35 = 1;
                        u96Var9 = u96Var3;
                        i27 = i13;
                        z8 = r12 == true ? 1 : 0;
                        iM2975Q = iM11174a;
                        i6 = i19;
                        kk3Var3 = kk3Var;
                        i28 = 2;
                        i36 = i17;
                        i33 = i18;
                        u96Var7 = u96Var4;
                        a10Var3 = a10Var;
                        r14 = r14;
                    }
                } else {
                    r12 = z8 ? 1 : 0;
                    u96Var4 = u96Var9;
                }
            }
            r14.m3074c(u96Var4, r12);
            z4 = r14.f3642g;
            r13 = r14;
        } else {
            z4 = false;
            r13 = df2Var2;
        }
        if (z4) {
            int i49 = r13.f3644i;
            iArrCopyOf = i49 == 0 ? dc0.f3577c : Arrays.copyOf(r13.f3643h, i49);
        }
        int[] iArr10 = iArrCopyOf;
        synchronized (this) {
            this.f9315h.add(r13);
        }
        if (iArr10 == null) {
            return false;
        }
        System.arraycopy(iArr10, 0, iArr, 0, iArr10.length);
        return true;
    }

    public final String toString() {
        return this.f9308a;
    }
}
