package p000;

import androidx.media3.container.MdtaMetadataEntry;
import com.google.protobuf.DescriptorProtos;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fa3 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final String f4909a;

    /* JADX INFO: renamed from: b */
    public final transient kk3 f4910b;

    public fa3(String str, kk3 kk3Var) {
        if (str == null) {
            C0522cg.m1954n("pattern is null");
            throw null;
        }
        this.f4909a = str;
        this.f4910b = kk3Var;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0217  */
    /* JADX WARN: Code duplicated, block: B:154:0x027e  */
    /* JADX WARN: Code duplicated, block: B:156:0x028c  */
    /* JADX WARN: Code duplicated, block: B:190:0x0330  */
    /* JADX WARN: Code duplicated, block: B:192:0x033c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0346 A[PHI: r9
  0x0346: PHI (r9v6 int) = (r9v5 int), (r9v8 int) binds: [B:191:0x033a, B:189:0x032e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:195:0x0351  */
    /* JADX WARN: Code duplicated, block: B:196:0x035c  */
    /* JADX WARN: Code duplicated, block: B:281:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:285:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:286:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:296:0x051e  */
    /* JADX WARN: Code duplicated, block: B:298:0x0522  */
    /* JADX WARN: Code duplicated, block: B:300:0x0526  */
    /* JADX WARN: Code duplicated, block: B:302:0x052b  */
    /* JADX WARN: Code duplicated, block: B:303:0x052e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v22, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX INFO: renamed from: a */
    public static fa3 m3584a(String str) {
        int i;
        ?? r14;
        sm3 sm3Var;
        String str2;
        short s;
        int i2;
        short s2;
        int i3;
        int iM7253f;
        int i4;
        int i5;
        byte b;
        int iM11199k;
        int i6;
        int iM11199k2;
        sm3 sm3VarM11208i;
        C2581nx c2581nx;
        int i7;
        C2581nx c2581nx2;
        int i8;
        int i9;
        int iM11201m;
        int i10;
        int iM7253f2;
        x93 x93Var = new x93(str, 212);
        int i11 = x93Var.f18805b;
        int i12 = i11 & 2;
        int i13 = 1;
        String str3 = x93Var.f18804a;
        if (i12 != 0) {
            sm3Var = new sm3(3);
            sm3Var.f15586b = i11;
            int length = str3.length();
            int[] iArr = new int[str3.codePointCount(0, length)];
            int iCharCount = 0;
            int i14 = 0;
            while (iCharCount < length) {
                int iCodePointAt = str3.codePointAt(iCharCount);
                iArr[i14] = iCodePointAt;
                iCharCount += Character.charCount(iCodePointAt);
                i14++;
            }
            sm3Var.f15588d = iArr;
            i = 1;
            r14 = 0;
        } else {
            lj1 lj1Var = new lj1(str3);
            int i15 = -1;
            short s3 = -1;
            int i16 = -1;
            while (true) {
                boolean zM7251d = lj1Var.m7251d();
                HashMap map = x93Var.f18809f;
                u93 u93Var = x93Var.f18806c;
                if (zM7251d) {
                    int iM7252e = lj1Var.m7252e();
                    int i17 = 16;
                    if (iM7252e == 36) {
                        str2 = str3;
                        s = s3;
                        i2 = -1;
                        if ((x93Var.f18805b & 16) != 0) {
                            x93Var.m11209j(10).f15586b |= 256;
                        } else {
                            x93Var.m11209j(8);
                        }
                        lj1Var.m7255h(1);
                    } else if (iM7252e != 46) {
                        if (iM7252e == 63) {
                            str2 = str3;
                            s2 = s3;
                            i3 = lj1Var.f9982c;
                            iM7253f = lj1Var.m7253f();
                            if (iM7253f != 42) {
                                i17 = 14;
                            } else if (iM7253f != 43) {
                                if (iM7253f != 63) {
                                    i4 = 0;
                                }
                                x93Var.m11216t(i4, i15, s2, i3, lj1Var, i16);
                                i16 = i3;
                            } else {
                                i17 = 15;
                            }
                            i4 = i17;
                            x93Var.m11216t(i4, i15, s2, i3, lj1Var, i16);
                            i16 = i3;
                        } else if (iM7252e != 94) {
                            char c = 2;
                            if (iM7252e == 91) {
                                str2 = str3;
                                s = s3;
                                i5 = -1;
                                int i18 = lj1Var.f9982c;
                                lj1Var.m7255h(1);
                                sm3 sm3VarM11208i2 = x93Var.m11208i(4);
                                sm3VarM11208i2.f15586b = x93Var.f18805b;
                                C2581nx c2581nx3 = new C2581nx(0);
                                if (lj1Var.m7251d() && lj1Var.m7249b('^')) {
                                    lj1Var.m7255h(1);
                                    if ((x93Var.f18805b & 4) == 0) {
                                        c2581nx3.m7880d(10, 10);
                                    }
                                    b = -1;
                                } else {
                                    b = 1;
                                }
                                boolean z = true;
                                while (true) {
                                    if (lj1Var.m7251d() && lj1Var.m7252e() == 93 && !z) {
                                        lj1Var.m7255h(1);
                                        c2581nx3.m7882f();
                                        if (b < 0) {
                                            int i19 = 0;
                                            int i20 = 0;
                                            int i21 = 0;
                                            while (i19 < c2581nx3.f11433b) {
                                                int[] iArr2 = c2581nx3.f11434c;
                                                int i22 = iArr2[i19];
                                                int i23 = iArr2[i19 + 1];
                                                char c2 = c;
                                                int i24 = i22 - 1;
                                                if (i21 <= i24) {
                                                    iArr2[i20] = i21;
                                                    iArr2[i20 + 1] = i24;
                                                    i20 += 2;
                                                }
                                                i21 = i23 + 1;
                                                i19 += 2;
                                                c = c2;
                                            }
                                            c2581nx3.f11433b = i20;
                                            if (i21 <= 1114111) {
                                                int i25 = i20 + 2;
                                                int[] iArr3 = c2581nx3.f11434c;
                                                if (iArr3.length < i25) {
                                                    int i26 = i20 * 2;
                                                    if (i25 < i26) {
                                                        i25 = i26;
                                                    }
                                                    int[] iArr4 = new int[i25];
                                                    System.arraycopy(iArr3, 0, iArr4, 0, i20);
                                                    c2581nx3.f11434c = iArr4;
                                                }
                                                int[] iArr5 = c2581nx3.f11434c;
                                                int i27 = c2581nx3.f11433b;
                                                int i28 = i27 + 1;
                                                c2581nx3.f11433b = i28;
                                                iArr5[i27] = i21;
                                                c2581nx3.f11433b = i27 + 2;
                                                iArr5[i28] = 1114111;
                                            }
                                        }
                                        sm3VarM11208i2.f15588d = c2581nx3.m7885j();
                                        x93Var.m11214r(sm3VarM11208i2);
                                    } else {
                                        char c3 = c;
                                        if (lj1Var.m7251d() && lj1Var.m7249b('-') && (x93Var.f18805b & 64) == 0 && !z) {
                                            String strM7254g = lj1Var.m7254g();
                                            if (strM7254g.equals("-") || !strM7254g.startsWith("-]")) {
                                                lj1Var.f9982c = i18;
                                                throw new j40("invalid character class range", lj1Var.m7254g());
                                            }
                                        }
                                        int i29 = lj1Var.f9982c;
                                        if (lj1Var.m7250c("[:")) {
                                            String strM7254g2 = lj1Var.m7254g();
                                            int iIndexOf = strM7254g2.indexOf(":]");
                                            if (iIndexOf < 0) {
                                                lj1Var.f9982c = i29;
                                                if (x93Var.m11211o(lj1Var, c2581nx3)) {
                                                    lj1Var.f9982c = i29;
                                                    iM11199k = x93.m11199k(lj1Var, i18);
                                                    if (lj1Var.m7251d()) {
                                                        i6 = -1;
                                                        iM11199k2 = iM11199k;
                                                    } else {
                                                        i6 = -1;
                                                        iM11199k2 = iM11199k;
                                                    }
                                                    if ((x93Var.f18805b & 1) == 0) {
                                                        c2581nx3.m7880d(iM11199k, iM11199k2);
                                                    } else {
                                                        c2581nx3.m7878b(iM11199k, iM11199k2);
                                                    }
                                                }
                                            } else {
                                                String strSubstring = strM7254g2.substring(0, iIndexOf + 2);
                                                lj1Var.f9982c = strSubstring.length() + lj1Var.f9982c;
                                                C2676px c2676px = (C2676px) C2676px.f13738d.get(strSubstring);
                                                if (c2676px == null) {
                                                    throw new j40("invalid character class range", strSubstring);
                                                }
                                                c2581nx3.m7879c(c2676px, (x93Var.f18805b & 1) != 0);
                                            }
                                            i6 = -1;
                                        } else if (x93Var.m11211o(lj1Var, c2581nx3) || x93Var.m11210n(lj1Var, c2581nx3)) {
                                            i6 = -1;
                                        } else {
                                            lj1Var.f9982c = i29;
                                            iM11199k = x93.m11199k(lj1Var, i18);
                                            if (lj1Var.m7251d() || !lj1Var.m7249b('-')) {
                                                i6 = -1;
                                            } else {
                                                lj1Var.m7255h(1);
                                                if (lj1Var.m7251d() && lj1Var.m7249b(']')) {
                                                    i6 = -1;
                                                    lj1Var.m7255h(-1);
                                                } else {
                                                    i6 = -1;
                                                    iM11199k2 = x93.m11199k(lj1Var, i18);
                                                    if (iM11199k2 < iM11199k) {
                                                        throw new j40("invalid character class range", lj1Var.m7248a(i29));
                                                    }
                                                }
                                                if ((x93Var.f18805b & 1) == 0) {
                                                    c2581nx3.m7880d(iM11199k, iM11199k2);
                                                } else {
                                                    c2581nx3.m7878b(iM11199k, iM11199k2);
                                                }
                                            }
                                            iM11199k2 = iM11199k;
                                            if ((x93Var.f18805b & 1) == 0) {
                                                c2581nx3.m7880d(iM11199k, iM11199k2);
                                            } else {
                                                c2581nx3.m7878b(iM11199k, iM11199k2);
                                            }
                                        }
                                        i5 = i6;
                                        c = c3;
                                        z = false;
                                    }
                                }
                            } else if (iM7252e == 92) {
                                str2 = str3;
                                s = s3;
                                i5 = -1;
                                int i30 = lj1Var.f9982c;
                                lj1Var.m7255h(1);
                                if ((x93Var.f18805b & 64) == 0 || !lj1Var.m7251d()) {
                                    sm3VarM11208i = x93Var.m11208i(4);
                                    sm3VarM11208i.f15586b = x93Var.f18805b;
                                    if (!lj1Var.m7250c("\\p") || lj1Var.m7250c("\\P")) {
                                        i7 = 0;
                                        c2581nx = new C2581nx(0);
                                        if (x93Var.m11211o(lj1Var, c2581nx)) {
                                            sm3VarM11208i.f15588d = c2581nx.m7885j();
                                            x93Var.m11214r(sm3VarM11208i);
                                        }
                                    } else {
                                        i7 = 0;
                                    }
                                    c2581nx2 = new C2581nx(i7);
                                    if (x93Var.m11210n(lj1Var, c2581nx2)) {
                                        sm3VarM11208i.f15588d = c2581nx2.m7885j();
                                        x93Var.m11214r(sm3VarM11208i);
                                    } else {
                                        lj1Var.f9982c = i30;
                                        x93Var.m11217u(sm3VarM11208i);
                                        x93Var.m11206f(x93.m11200l(lj1Var));
                                    }
                                } else {
                                    int iM7253f3 = lj1Var.m7253f();
                                    if (iM7253f3 == 81) {
                                        String strM7254g3 = lj1Var.m7254g();
                                        int iIndexOf2 = strM7254g3.indexOf("\\E");
                                        if (iIndexOf2 >= 0) {
                                            strM7254g3 = strM7254g3.substring(0, iIndexOf2);
                                        }
                                        lj1Var.f9982c = strM7254g3.length() + lj1Var.f9982c + 2;
                                        for (int i31 = 0; i31 < strM7254g3.length(); i31++) {
                                            x93Var.m11206f(strM7254g3.charAt(i31));
                                        }
                                    } else if (iM7253f3 == 98) {
                                        x93Var.m11209j(11);
                                    } else if (iM7253f3 != 122) {
                                        switch (iM7253f3) {
                                            case 65:
                                                x93Var.m11209j(9);
                                                break;
                                            case 66:
                                                x93Var.m11209j(12);
                                                break;
                                            case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                                                throw new j40("invalid escape sequence", "\\C");
                                            default:
                                                lj1Var.f9982c = i30;
                                                sm3VarM11208i = x93Var.m11208i(4);
                                                sm3VarM11208i.f15586b = x93Var.f18805b;
                                                if (lj1Var.m7250c("\\p")) {
                                                    i7 = 0;
                                                    c2581nx = new C2581nx(0);
                                                    if (x93Var.m11211o(lj1Var, c2581nx)) {
                                                        sm3VarM11208i.f15588d = c2581nx.m7885j();
                                                        x93Var.m11214r(sm3VarM11208i);
                                                    } else {
                                                        c2581nx2 = new C2581nx(i7);
                                                        if (x93Var.m11210n(lj1Var, c2581nx2)) {
                                                            sm3VarM11208i.f15588d = c2581nx2.m7885j();
                                                            x93Var.m11214r(sm3VarM11208i);
                                                        } else {
                                                            lj1Var.f9982c = i30;
                                                            x93Var.m11217u(sm3VarM11208i);
                                                            x93Var.m11206f(x93.m11200l(lj1Var));
                                                        }
                                                    }
                                                } else {
                                                    i7 = 0;
                                                    c2581nx = new C2581nx(0);
                                                    if (x93Var.m11211o(lj1Var, c2581nx)) {
                                                        sm3VarM11208i.f15588d = c2581nx.m7885j();
                                                        x93Var.m11214r(sm3VarM11208i);
                                                    } else {
                                                        c2581nx2 = new C2581nx(i7);
                                                        if (x93Var.m11210n(lj1Var, c2581nx2)) {
                                                            sm3VarM11208i.f15588d = c2581nx2.m7885j();
                                                            x93Var.m11214r(sm3VarM11208i);
                                                        } else {
                                                            lj1Var.f9982c = i30;
                                                            x93Var.m11217u(sm3VarM11208i);
                                                            x93Var.m11206f(x93.m11200l(lj1Var));
                                                        }
                                                    }
                                                }
                                                break;
                                        }
                                    } else {
                                        x93Var.m11209j(10);
                                    }
                                }
                            } else if (iM7252e != 123) {
                                if (iM7252e != 124) {
                                    switch (iM7252e) {
                                        case 40:
                                            if ((x93Var.f18805b & 64) == 0 || !lj1Var.m7250c("(?")) {
                                                sm3 sm3VarM11209j = x93Var.m11209j(20);
                                                int i32 = x93Var.f18808e + 1;
                                                x93Var.f18808e = i32;
                                                sm3VarM11209j.f15591g = i32;
                                                lj1Var.m7255h(i13);
                                            } else {
                                                int i33 = lj1Var.f9982c;
                                                String strM7254g4 = lj1Var.m7254g();
                                                if (strM7254g4.startsWith("(?P<")) {
                                                    int iIndexOf3 = strM7254g4.indexOf(62);
                                                    if (iIndexOf3 < 0) {
                                                        throw new j40("invalid named capture", strM7254g4);
                                                    }
                                                    String strSubstring2 = strM7254g4.substring(4, iIndexOf3);
                                                    lj1Var.f9982c = strSubstring2.length() + lj1Var.f9982c;
                                                    lj1Var.m7255h(5);
                                                    if (!strSubstring2.isEmpty()) {
                                                        int i34 = 0;
                                                        while (i34 < strSubstring2.length()) {
                                                            char cCharAt = strSubstring2.charAt(i34);
                                                            int i35 = i13;
                                                            if (cCharAt == '_' || dc0.m2994j0(cCharAt)) {
                                                                i34++;
                                                                i13 = i35;
                                                            }
                                                        }
                                                        sm3 sm3VarM11209j2 = x93Var.m11209j(20);
                                                        int i36 = x93Var.f18808e + 1;
                                                        x93Var.f18808e = i36;
                                                        sm3VarM11209j2.f15591g = i36;
                                                        if (map.put(strSubstring2, Integer.valueOf(i36)) != null) {
                                                            throw new j40("duplicate capture group name", strSubstring2);
                                                        }
                                                        sm3VarM11209j2.f15592h = strSubstring2;
                                                        break;
                                                    }
                                                    throw new j40("invalid named capture", strM7254g4.substring(0, iIndexOf3));
                                                }
                                                int i37 = i13;
                                                lj1Var.m7255h(2);
                                                int i38 = x93Var.f18805b;
                                                int i39 = i37;
                                                while (true) {
                                                    i10 = 0;
                                                    while (true) {
                                                        if (lj1Var.m7251d()) {
                                                            iM7253f2 = lj1Var.m7253f();
                                                            if (iM7253f2 != 41) {
                                                                if (iM7253f2 != 45) {
                                                                    if (iM7253f2 != 58) {
                                                                        if (iM7253f2 == 85) {
                                                                            i38 |= 32;
                                                                        } else if (iM7253f2 == 105) {
                                                                            i38 |= 1;
                                                                        } else if (iM7253f2 == 109) {
                                                                            i38 &= -17;
                                                                        } else if (iM7253f2 == 115) {
                                                                            i38 |= 8;
                                                                        }
                                                                        i10 = i37;
                                                                    }
                                                                } else if (i39 >= 0) {
                                                                    i38 = ~i38;
                                                                    i39 = -1;
                                                                }
                                                            }
                                                        }
                                                        throw new j40("invalid or unsupported Perl syntax", lj1Var.m7248a(i33));
                                                    }
                                                }
                                                if (i39 < 0) {
                                                    if (i10 == 0) {
                                                        throw new j40("invalid or unsupported Perl syntax", lj1Var.m7248a(i33));
                                                    }
                                                    i38 = ~i38;
                                                }
                                                if (iM7253f2 == 58) {
                                                    x93Var.m11209j(20);
                                                }
                                                x93Var.f18805b = i38;
                                            }
                                            break;
                                        case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                                            x93Var.m11205d();
                                            if (x93Var.m11218w()) {
                                                x93Var.m11212p();
                                            }
                                            x93Var.m11203a();
                                            if (u93Var.size() < 2) {
                                                throw new j40("regexp/syntax: internal error", "stack underflow");
                                            }
                                            sm3 sm3VarM11212p = x93Var.m11212p();
                                            sm3 sm3VarM11212p2 = x93Var.m11212p();
                                            if (sm3VarM11212p2.f15585a != 20) {
                                                throw new j40("missing closing )", str3);
                                            }
                                            x93Var.f18805b = sm3VarM11212p2.f15586b;
                                            if (sm3VarM11212p2.f15591g == 0) {
                                                x93Var.m11214r(sm3VarM11212p);
                                            } else {
                                                sm3VarM11212p2.f15585a = 13;
                                                sm3VarM11212p2.f15587c = new sm3[]{sm3VarM11212p};
                                                x93Var.m11214r(sm3VarM11212p2);
                                            }
                                            lj1Var.m7255h(i13);
                                            break;
                                            break;
                                        case 42:
                                        case 43:
                                            str2 = str3;
                                            s2 = s3;
                                            i3 = lj1Var.f9982c;
                                            iM7253f = lj1Var.m7253f();
                                            if (iM7253f != 42) {
                                                i17 = 14;
                                            } else if (iM7253f != 43) {
                                                if (iM7253f != 63) {
                                                    i4 = 0;
                                                }
                                                x93Var.m11216t(i4, i15, s2, i3, lj1Var, i16);
                                                i16 = i3;
                                            } else {
                                                i17 = 15;
                                            }
                                            i4 = i17;
                                            x93Var.m11216t(i4, i15, s2, i3, lj1Var, i16);
                                            i16 = i3;
                                            break;
                                        default:
                                            x93Var.m11206f(lj1Var.m7253f());
                                            break;
                                    }
                                } else {
                                    int i40 = i13;
                                    x93Var.m11205d();
                                    if (!x93Var.m11218w()) {
                                        x93Var.m11209j(21);
                                    }
                                    lj1Var.m7255h(i40);
                                }
                                str2 = str3;
                                s = s3;
                                i2 = -1;
                            } else {
                                String str4 = str3;
                                s2 = s3;
                                int i41 = i13;
                                i3 = lj1Var.f9982c;
                                if (lj1Var.m7251d() && lj1Var.m7249b('{')) {
                                    lj1Var.m7255h(i41);
                                    int iM11201m2 = x93.m11201m(lj1Var);
                                    if (iM11201m2 != -1 && lj1Var.m7251d()) {
                                        if (lj1Var.m7249b(',')) {
                                            lj1Var.m7255h(1);
                                            if (!lj1Var.m7251d()) {
                                                i9 = -1;
                                                i8 = -1;
                                            } else if (lj1Var.m7249b('}')) {
                                                iM11201m = -1;
                                            } else {
                                                iM11201m = x93.m11201m(lj1Var);
                                                i8 = -1;
                                                if (iM11201m != -1) {
                                                    if (!lj1Var.m7251d() && lj1Var.m7249b('}')) {
                                                        lj1Var.m7255h(1);
                                                        if (iM11201m2 < 0 || iM11201m2 > 1000 || iM11201m == -2 || iM11201m > 1000 || (iM11201m >= 0 && iM11201m2 > iM11201m)) {
                                                            throw new j40("invalid repeat count", lj1Var.m7248a(i3));
                                                        }
                                                        i9 = (iM11201m & 65535) | (iM11201m2 << 16);
                                                    }
                                                }
                                            }
                                        } else {
                                            iM11201m = iM11201m2;
                                        }
                                        i8 = -1;
                                        if (!lj1Var.m7251d()) {
                                        }
                                    } else {
                                        i9 = -1;
                                        i8 = -1;
                                    }
                                    if (i9 < 0) {
                                        lj1Var.f9982c = i3;
                                        x93Var.m11206f(lj1Var.m7253f());
                                        i16 = i3;
                                        str2 = str4;
                                    } else {
                                        i15 = i9 >> 16;
                                        s2 = (short) (i9 & 65535);
                                        str2 = str4;
                                        x93Var.m11216t(17, i15, s2, i3, lj1Var, i16);
                                        i16 = i3;
                                    }
                                } else {
                                    i8 = -1;
                                }
                                i9 = i8;
                                if (i9 < 0) {
                                    lj1Var.f9982c = i3;
                                    x93Var.m11206f(lj1Var.m7253f());
                                    i16 = i3;
                                    str2 = str4;
                                } else {
                                    i15 = i9 >> 16;
                                    s2 = (short) (i9 & 65535);
                                    str2 = str4;
                                    x93Var.m11216t(17, i15, s2, i3, lj1Var, i16);
                                    i16 = i3;
                                }
                            }
                            i2 = i5;
                        } else {
                            str2 = str3;
                            s = s3;
                            i2 = -1;
                            if ((x93Var.f18805b & 16) != 0) {
                                x93Var.m11209j(9);
                            } else {
                                x93Var.m11209j(7);
                            }
                            lj1Var.m7255h(1);
                        }
                        s3 = s2;
                        str3 = str2;
                        i13 = 1;
                    } else {
                        str2 = str3;
                        s = s3;
                        i2 = -1;
                        if ((x93Var.f18805b & 8) != 0) {
                            x93Var.m11209j(6);
                        } else {
                            x93Var.m11209j(5);
                        }
                        lj1Var.m7255h(1);
                    }
                    s3 = s;
                    i16 = i2;
                    str3 = str2;
                    i13 = 1;
                } else {
                    String str5 = str3;
                    x93Var.m11205d();
                    if (x93Var.m11218w()) {
                        x93Var.m11212p();
                    }
                    x93Var.m11203a();
                    i = 1;
                    if (u93Var.size() != 1) {
                        throw new j40("missing closing )", str5);
                    }
                    r14 = 0;
                    ((sm3) u93Var.get(0)).f15593i = map;
                    sm3Var = (sm3) u93Var.get(0);
                }
            }
        }
        int iM9876b = sm3Var.m9876b();
        sm3 sm3VarM9095w = q65.m9095w(sm3Var);
        gr3 gr3Var = new gr3(i, (byte) r14);
        tj3 tj3VarM4291s = gr3Var.m4291s(sm3VarM9095w);
        a10 a10Var = (a10) gr3Var.f6099b;
        a10Var.m47e(tj3VarM4291s.f16148c, gr3Var.m4293v(6).f16147b);
        a10Var.f22c = tj3VarM4291s.f16147b;
        kk3 kk3Var = new kk3(str, a10Var, iM9876b, r14);
        StringBuilder sb = new StringBuilder();
        int i42 = a10Var.f22c;
        kx1 kx1Var = ((kx1[]) a10Var.f24e)[i42];
        while (true) {
            int i43 = kx1Var.f9516a;
            if (i43 != 7 && i43 != 3) {
                if (8 <= i43 && i43 <= 11 && kx1Var.f9519d.length == 1) {
                    while (true) {
                        int i44 = kx1Var.f9516a;
                        if (8 <= i44 && i44 <= 11) {
                            int[] iArr6 = kx1Var.f9519d;
                            if (iArr6.length == 1 && (kx1Var.f9518c & 1) == 0) {
                                sb.appendCodePoint(iArr6[0]);
                                int i45 = kx1Var.f9517b;
                                kx1Var = ((kx1[]) a10Var.f24e)[i45];
                                while (true) {
                                    int i46 = kx1Var.f9516a;
                                    if (i46 == 7 || i46 == 3) {
                                        kx1Var = ((kx1[]) a10Var.f24e)[i45];
                                        i45 = kx1Var.f9517b;
                                    }
                                }
                            }
                        }
                    }
                }
                String string = sb.toString();
                kk3Var.f9313f = string;
                try {
                    string.getBytes("UTF-8");
                    if (!kk3Var.f9313f.isEmpty()) {
                        kk3Var.f9314g = kk3Var.f9313f.codePointAt(0);
                    }
                    return new fa3(str, kk3Var);
                } catch (UnsupportedEncodingException unused) {
                    C0522cg.m1953m("can't happen");
                    return null;
                }
            }
            kx1Var = ((kx1[]) a10Var.f24e)[i42];
            i42 = kx1Var.f9517b;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3585b(String str) {
        kk3 kk3Var = this.f4910b;
        int[] iArr = new int[(kk3Var.f9311d * 2) + 2];
        gr3 gr3Var = new gr3((char) 0, 16);
        gr3Var.f6099b = str;
        return kk3Var.m6854a(gr3Var, 0, str.length(), 2, iArr, 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && fa3.class == obj.getClass() && this.f4909a.equals(((fa3) obj).f4909a);
    }

    public final int hashCode() {
        return this.f4909a.hashCode() * 31;
    }

    public final String toString() {
        return this.f4909a;
    }
}
