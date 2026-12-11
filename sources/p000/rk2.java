package p000;

import androidx.media3.common.C0104C;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.flac.FlacConstants;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import com.google.protobuf.DescriptorProtos;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rk2 implements wt3 {

    /* JADX INFO: renamed from: n */
    public static final int[] f14832n = new int[0];

    /* JADX INFO: renamed from: o */
    public static final Unsafe f14833o = uo4.m10411i();

    /* JADX INFO: renamed from: a */
    public final int[] f14834a;

    /* JADX INFO: renamed from: b */
    public final Object[] f14835b;

    /* JADX INFO: renamed from: c */
    public final int f14836c;

    /* JADX INFO: renamed from: d */
    public final int f14837d;

    /* JADX INFO: renamed from: e */
    public final AbstractC2817t1 f14838e;

    /* JADX INFO: renamed from: f */
    public final boolean f14839f;

    /* JADX INFO: renamed from: g */
    public final int[] f14840g;

    /* JADX INFO: renamed from: h */
    public final int f14841h;

    /* JADX INFO: renamed from: i */
    public final int f14842i;

    /* JADX INFO: renamed from: j */
    public final ts2 f14843j;

    /* JADX INFO: renamed from: k */
    public final c82 f14844k;

    /* JADX INFO: renamed from: l */
    public final ko4 f14845l;

    /* JADX INFO: renamed from: m */
    public final ah2 f14846m;

    public rk2(int[] iArr, Object[] objArr, int i, int i2, AbstractC2817t1 abstractC2817t1, int[] iArr2, int i3, int i4, ts2 ts2Var, c82 c82Var, ko4 ko4Var, ev0 ev0Var, ah2 ah2Var) {
        this.f14834a = iArr;
        this.f14835b = objArr;
        this.f14836c = i;
        this.f14837d = i2;
        this.f14839f = abstractC2817t1 instanceof kb1;
        this.f14840g = iArr2;
        this.f14841h = i3;
        this.f14842i = i4;
        this.f14843j = ts2Var;
        this.f14844k = c82Var;
        this.f14845l = ko4Var;
        this.f14838e = abstractC2817t1;
        this.f14846m = ah2Var;
    }

    /* JADX INFO: renamed from: B */
    public static Field m9528B(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbM7642r = n32.m7642r("Field ", str, " for ");
            sbM7642r.append(cls.getName());
            sbM7642r.append(" not found. Known fields are ");
            sbM7642r.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbM7642r.toString());
        }
    }

    /* JADX INFO: renamed from: G */
    public static int m9529G(int i) {
        return (i & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m9530l(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof kb1) {
            return ((kb1) obj).m6713g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x025b  */
    /* JADX WARN: Code duplicated, block: B:121:0x025e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0275  */
    /* JADX WARN: Code duplicated, block: B:125:0x0278  */
    /* JADX WARN: Code duplicated, block: B:162:0x0334  */
    /* JADX WARN: Code duplicated, block: B:177:0x037e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0388  */
    /* JADX WARN: Code duplicated, block: B:183:0x0398  */
    /* JADX INFO: renamed from: s */
    public static rk2 m9531s(tk3 tk3Var, ts2 ts2Var, c82 c82Var, ko4 ko4Var, ev0 ev0Var, ah2 ah2Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        int i22;
        int i23;
        Field fieldM9528B;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldM9528B2;
        int i27;
        Object obj2;
        Field fieldM9528B3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        String str = tk3Var.f16171b;
        int length = str.length();
        int i32 = 55296;
        if (str.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (str.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i35 = iCharAt2 & 8191;
            int i36 = 13;
            while (true) {
                i31 = i34 + 1;
                cCharAt13 = str.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i31;
            }
            iCharAt2 = i35 | (cCharAt13 << i36);
            i34 = i31;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = f14832n;
            i4 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt3 = str.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = str.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt3 = i38 | (cCharAt8 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt4 = str.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = str.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt4 = i41 | (cCharAt7 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt5 = str.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = str.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt5 = i44 | (cCharAt6 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            int iCharAt6 = str.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = str.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt6 = i47 | (cCharAt5 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            iCharAt = str.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            int iCharAt7 = str.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt3 = str.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                iCharAt7 = i53 | (cCharAt3 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int iCharAt8 = str.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt2 = str.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i9;
            }
            int i58 = i55 + 1;
            int iCharAt9 = str.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i8 = i58 + 1;
                    cCharAt = str.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i8;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i61 = (iCharAt3 * 2) + iCharAt4;
            int i62 = iCharAt7;
            i2 = iCharAt5;
            i3 = i62;
            i4 = iCharAt3;
            i34 = i58;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = i61;
            i7 = iCharAt9;
        }
        Unsafe unsafe = f14833o;
        Object[] objArr = tk3Var.f16172c;
        Class<?> cls = tk3Var.f16170a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i63 = i7 + i3;
        int i64 = i63;
        int i65 = i7;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = str.charAt(i34);
            if (iCharAt10 >= i32) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i30 = i70 + 1;
                    cCharAt12 = str.charAt(i70);
                    i16 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i30;
                    length = i16;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i17 = i30;
            } else {
                i16 = length;
                i17 = i68;
            }
            int i72 = i17 + 1;
            int iCharAt11 = str.charAt(i17);
            Object[] objArr3 = objArr;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i73 = iCharAt11 & 8191;
                int i74 = 13;
                while (true) {
                    i29 = i72 + 1;
                    cCharAt11 = str.charAt(i72);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i74;
                    i74 += 13;
                    i72 = i29;
                    c = 55296;
                }
                iCharAt11 = i73 | (cCharAt11 << i74);
                i72 = i29;
            }
            int i75 = iCharAt11 & 255;
            int i76 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int[] iArr4 = iArr3;
            if (i75 >= 51) {
                int i77 = i72 + 1;
                int iCharAt12 = str.charAt(i72);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i78 = iCharAt12 & 8191;
                    int i79 = 13;
                    while (true) {
                        i28 = i77 + 1;
                        cCharAt10 = str.charAt(i77);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i78 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i77 = i28;
                        c2 = 55296;
                    }
                    iCharAt12 = i78 | (cCharAt10 << i79);
                    i77 = i28;
                }
                int i80 = i75 - 51;
                int i81 = i77;
                if (i80 == 9 || i80 == 17) {
                    i25 = i6 + 1;
                    objArr2[((i67 / 3) * 2) + 1] = objArr3[i6];
                } else {
                    if (i80 == 12 && (ba0.m1364c(tk3Var.m10068a(), 1) || (iCharAt11 & 2048) != 0)) {
                        i25 = i6 + 1;
                        objArr2[((i67 / 3) * 2) + 1] = objArr3[i6];
                    }
                    i26 = iCharAt12 * 2;
                    obj = objArr3[i26];
                    if (obj instanceof Field) {
                        fieldM9528B2 = (Field) obj;
                    } else {
                        fieldM9528B2 = m9528B(cls, (String) obj);
                        objArr3[i26] = fieldM9528B2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM9528B2);
                    i27 = i26 + 1;
                    obj2 = objArr3[i27];
                    if (obj2 instanceof Field) {
                        fieldM9528B3 = (Field) obj2;
                    } else {
                        fieldM9528B3 = m9528B(cls, (String) obj2);
                        objArr3[i27] = fieldM9528B3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM9528B3);
                    int i82 = i4;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    i23 = iObjectFieldOffset3;
                    i18 = i82;
                    i22 = i6;
                    i20 = i81;
                    i21 = 0;
                    cls = cls;
                }
                i6 = i25;
                i26 = iCharAt12 * 2;
                obj = objArr3[i26];
                if (obj instanceof Field) {
                    fieldM9528B2 = (Field) obj;
                } else {
                    fieldM9528B2 = m9528B(cls, (String) obj);
                    objArr3[i26] = fieldM9528B2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM9528B2);
                i27 = i26 + 1;
                obj2 = objArr3[i27];
                if (obj2 instanceof Field) {
                    fieldM9528B3 = (Field) obj2;
                } else {
                    fieldM9528B3 = m9528B(cls, (String) obj2);
                    objArr3[i27] = fieldM9528B3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldM9528B3);
                int i83 = i4;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                i23 = iObjectFieldOffset5;
                i18 = i83;
                i22 = i6;
                i20 = i81;
                i21 = 0;
                cls = cls;
            } else {
                int i84 = i6 + 1;
                Field fieldM9528B4 = m9528B(cls, (String) objArr3[i6]);
                if (i75 == 9 || i75 == 17) {
                    i18 = i4;
                    objArr2[((i67 / 3) * 2) + 1] = fieldM9528B4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        i18 = i4;
                        i24 = i6 + 2;
                        objArr2[((i67 / 3) * 2) + 1] = objArr3[i84];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        i18 = i4;
                        if (tk3Var.m10068a() == 1 || (iCharAt11 & 2048) != 0) {
                            i24 = i6 + 2;
                            objArr2[((i67 / 3) * 2) + 1] = objArr3[i84];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM9528B4);
                        if ((iCharAt11 & 4096) != 0 || i75 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        } else {
                            int i85 = i72 + 1;
                            int iCharAt13 = str.charAt(i72);
                            if (iCharAt13 >= 55296) {
                                int i86 = iCharAt13 & 8191;
                                int i87 = 13;
                                while (true) {
                                    i20 = i85 + 1;
                                    cCharAt9 = str.charAt(i85);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i86 |= (cCharAt9 & 8191) << i87;
                                    i87 += 13;
                                    i85 = i20;
                                }
                                iCharAt13 = i86 | (cCharAt9 << i87);
                            } else {
                                i20 = i85;
                            }
                            int i88 = (iCharAt13 / 32) + (i18 * 2);
                            Object obj3 = objArr3[i88];
                            if (obj3 instanceof Field) {
                                fieldM9528B = (Field) obj3;
                            } else {
                                fieldM9528B = m9528B(cls, (String) obj3);
                                objArr3[i88] = fieldM9528B;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM9528B);
                            i21 = iCharAt13 % 32;
                        }
                        if (i75 >= 18 || i75 > 49) {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        } else {
                            iArr[i64] = iObjectFieldOffset;
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                            i64++;
                        }
                    } else {
                        if (i75 == 50) {
                            int i89 = i65 + 1;
                            iArr[i65] = i67;
                            int i90 = (i67 / 3) * 2;
                            int i91 = i6 + 2;
                            objArr2[i90] = objArr3[i84];
                            if ((iCharAt11 & 2048) != 0) {
                                i19 = i6 + 3;
                                objArr2[i90 + 1] = objArr3[i91];
                                i18 = i4;
                                i65 = i89;
                            } else {
                                i19 = i91;
                                i65 = i89;
                                i18 = i4;
                            }
                        } else {
                            i18 = i4;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM9528B4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        }
                        if (i75 >= 18) {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        } else {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        }
                    }
                    i19 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM9528B4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i72;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i72;
                        i21 = 0;
                    }
                    if (i75 >= 18) {
                        i22 = i19;
                        i23 = iObjectFieldOffset;
                    } else {
                        i22 = i19;
                        i23 = iObjectFieldOffset;
                    }
                }
                i19 = i84;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM9528B4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i72;
                    i21 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i72;
                    i21 = 0;
                }
                if (i75 >= 18) {
                    i22 = i19;
                    i23 = iObjectFieldOffset;
                } else {
                    i22 = i19;
                    i23 = iObjectFieldOffset;
                }
            }
            int i92 = i67 + 1;
            iArr4[i67] = i76;
            int i93 = i67 + 2;
            String str2 = str;
            iArr4[i92] = ((iCharAt11 & 512) != 0 ? C0104C.BUFFER_FLAG_LAST_SAMPLE : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | i23;
            i67 += 3;
            iArr4[i93] = (i21 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr = objArr3;
            str = str2;
            length = i16;
            i4 = i18;
            i34 = i20;
            i32 = 55296;
            i6 = i22;
            iArr3 = iArr4;
        }
        return new rk2(iArr3, objArr2, i2, i5, tk3Var.f16170a, iArr, i7, i63, ts2Var, c82Var, ko4Var, ev0Var, ah2Var);
    }

    /* JADX INFO: renamed from: t */
    public static long m9532t(int i) {
        return i & 1048575;
    }

    /* JADX INFO: renamed from: u */
    public static int m9533u(Object obj, long j) {
        return ((Integer) uo4.f17104c.m10086h(obj, j)).intValue();
    }

    /* JADX INFO: renamed from: v */
    public static long m9534v(Object obj, long j) {
        return ((Long) uo4.f17104c.m10086h(obj, j)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final void m9535A(int i, a10 a10Var, Object obj) throws xz1 {
        boolean z = (536870912 & i) != 0;
        c82 c82Var = this.f14844k;
        if (z) {
            c82Var.getClass();
            a10Var.m79u(c82.m1864a(i & 1048575, obj), true);
        } else {
            c82Var.getClass();
            a10Var.m79u(c82.m1864a(i & 1048575, obj), false);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m9536C(Object obj, int i) {
        int i2 = this.f14834a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        uo4.m10415m(obj, j, (1 << (i2 >>> 20)) | uo4.f17104c.m10084f(obj, j));
    }

    /* JADX INFO: renamed from: D */
    public final void m9537D(Object obj, int i, int i2) {
        uo4.m10415m(obj, this.f14834a[i2 + 2] & 1048575, i);
    }

    /* JADX INFO: renamed from: E */
    public final void m9538E(Object obj, int i, AbstractC2817t1 abstractC2817t1) {
        f14833o.putObject(obj, m9540H(i) & 1048575, abstractC2817t1);
        m9536C(obj, i);
    }

    /* JADX INFO: renamed from: F */
    public final void m9539F(Object obj, int i, int i2, AbstractC2817t1 abstractC2817t1) {
        f14833o.putObject(obj, m9540H(i2) & 1048575, abstractC2817t1);
        m9537D(obj, i, i2);
    }

    /* JADX INFO: renamed from: H */
    public final int m9540H(int i) {
        return this.f14834a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: I */
    public final void m9541I(Object obj, r55 r55Var) throws IOException {
        int i;
        int i2;
        boolean z;
        rk2 rk2Var = this;
        int[] iArr = rk2Var.f14834a;
        int length = iArr.length;
        Unsafe unsafe = f14833o;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iM9540H = rk2Var.m9540H(i5);
            int i7 = iArr[i5];
            int iM9529G = m9529G(iM9540H);
            if (iM9529G <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j = iM9540H & i3;
            switch (iM9529G) {
                case 0:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        double dMo9619d = uo4.f17104c.mo9619d(obj, j);
                        c10 c10Var = (c10) r55Var.f14600b;
                        c10Var.getClass();
                        c10Var.m1760t(i7, Double.doubleToRawLongBits(dMo9619d));
                    }
                    break;
                case 1:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        float fMo9620e = uo4.f17104c.mo9620e(obj, j);
                        c10 c10Var2 = (c10) r55Var.f14600b;
                        c10Var2.getClass();
                        c10Var2.m1758r(i7, Float.floatToRawIntBits(fMo9620e));
                    }
                    rk2Var = this;
                    break;
                case 2:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1744E(i7, unsafe.getLong(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 3:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1744E(i7, unsafe.getLong(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 4:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1762v(i7, unsafe.getInt(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 5:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1760t(i7, unsafe.getLong(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 6:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1758r(i7, unsafe.getInt(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 7:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1755o(i7, uo4.f17104c.mo9618c(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 8:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((c10) r55Var.f14600b).m1766z(i7, (String) object);
                        } else {
                            ((c10) r55Var.f14600b).m1756p(i7, (C1454fu) object);
                        }
                    }
                    rk2Var = this;
                    break;
                case 9:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1765y(i7, (AbstractC2817t1) unsafe.getObject(obj, j), rk2Var.m9550i(i5));
                    }
                    break;
                case 10:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1756p(i7, (C1454fu) unsafe.getObject(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 11:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1742C(i7, unsafe.getInt(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 12:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1762v(i7, unsafe.getInt(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 13:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1758r(i7, unsafe.getInt(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 14:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        ((c10) r55Var.f14600b).m1760t(i7, unsafe.getLong(obj, j));
                    }
                    rk2Var = this;
                    break;
                case 15:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        int i10 = unsafe.getInt(obj, j);
                        ((c10) r55Var.f14600b).m1742C(i7, (i10 >> 31) ^ (i10 << 1));
                    }
                    rk2Var = this;
                    break;
                case 16:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((c10) r55Var.f14600b).m1744E(i7, (j2 >> 63) ^ (j2 << 1));
                    }
                    rk2Var = this;
                    break;
                case 17:
                    if (rk2Var.m9552k(obj, i5, i4, i6, i)) {
                        r55Var.m9463p(i7, unsafe.getObject(obj, j), rk2Var.m9550i(i5));
                    }
                    break;
                case 18:
                    i4 = i4;
                    zt3.m12067n(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 19:
                    i4 = i4;
                    zt3.m12071r(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 20:
                    i4 = i4;
                    zt3.m12073t(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 21:
                    i4 = i4;
                    zt3.m12079z(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 22:
                    i4 = i4;
                    zt3.m12072s(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 23:
                    i4 = i4;
                    zt3.m12070q(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 24:
                    i4 = i4;
                    zt3.m12069p(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 25:
                    i4 = i4;
                    zt3.m12066m(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 26:
                    i2 = i4;
                    int i11 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = zt3.f20741a;
                    if (list != null && !list.isEmpty()) {
                        r55Var.getClass();
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            ((c10) r55Var.f14600b).m1766z(i11, (String) list.get(i12));
                        }
                    }
                    i4 = i2;
                    break;
                case 27:
                    i2 = i4;
                    int i13 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    wt3 wt3VarM9550i = rk2Var.m9550i(i5);
                    Class cls2 = zt3.f20741a;
                    if (list2 != null && !list2.isEmpty()) {
                        r55Var.getClass();
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ((c10) r55Var.f14600b).m1765y(i13, (AbstractC2817t1) list2.get(i14), wt3VarM9550i);
                        }
                    }
                    i4 = i2;
                    break;
                case 28:
                    i2 = i4;
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = zt3.f20741a;
                    if (list3 != null && !list3.isEmpty()) {
                        r55Var.getClass();
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            ((c10) r55Var.f14600b).m1756p(i15, (C1454fu) list3.get(i16));
                        }
                    }
                    i4 = i2;
                    break;
                case 29:
                    z = false;
                    zt3.m12078y(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 30:
                    z = false;
                    zt3.m12068o(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 31:
                    z = false;
                    zt3.m12074u(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 32:
                    z = false;
                    zt3.m12075v(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 33:
                    z = false;
                    zt3.m12076w(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 34:
                    z = false;
                    zt3.m12077x(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, false);
                    i4 = i4;
                    break;
                case 35:
                    i2 = i4;
                    zt3.m12067n(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case 36:
                    i2 = i4;
                    zt3.m12071r(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case 37:
                    i2 = i4;
                    zt3.m12073t(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    i2 = i4;
                    zt3.m12079z(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case 39:
                    i2 = i4;
                    zt3.m12072s(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case 40:
                    i2 = i4;
                    zt3.m12070q(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    i2 = i4;
                    zt3.m12069p(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case 42:
                    i2 = i4;
                    zt3.m12066m(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case 43:
                    i2 = i4;
                    zt3.m12078y(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    i2 = i4;
                    zt3.m12068o(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case 45:
                    i2 = i4;
                    zt3.m12074u(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case 46:
                    i2 = i4;
                    zt3.m12075v(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case 47:
                    i2 = i4;
                    zt3.m12076w(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                    i2 = i4;
                    zt3.m12077x(iArr[i5], (List) unsafe.getObject(obj, j), r55Var, true);
                    i4 = i2;
                    break;
                case 49:
                    i2 = i4;
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    wt3 wt3VarM9550i2 = rk2Var.m9550i(i5);
                    Class cls4 = zt3.f20741a;
                    if (list4 != null && !list4.isEmpty()) {
                        r55Var.getClass();
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            r55Var.m9463p(i17, list4.get(i18), wt3VarM9550i2);
                        }
                    }
                    i4 = i2;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        int i19 = 2;
                        Object obj2 = rk2Var.f14835b[(i5 / 3) * 2];
                        rk2Var.f14846m.getClass();
                        lx4 lx4Var = ((wg2) obj2).f18306a;
                        c10 c10Var3 = (c10) r55Var.f14600b;
                        c10Var3.getClass();
                        for (Map.Entry entry : ((zg2) object2).entrySet()) {
                            c10Var3.m1741B(i7, i19);
                            c10Var3.m1743D(wg2.m11014a(lx4Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            ey0.m3480b(c10Var3, (uw4) lx4Var.f10255b, 1, key);
                            i19 = 2;
                            ey0.m3480b(c10Var3, (uw4) lx4Var.f10256c, 2, value);
                            i4 = i4;
                        }
                    }
                    i2 = i4;
                    i4 = i2;
                    break;
                case 51:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        double dDoubleValue = ((Double) uo4.f17104c.m10086h(obj, j)).doubleValue();
                        c10 c10Var4 = (c10) r55Var.f14600b;
                        c10Var4.getClass();
                        c10Var4.m1760t(i7, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        float fFloatValue = ((Float) uo4.f17104c.m10086h(obj, j)).floatValue();
                        c10 c10Var5 = (c10) r55Var.f14600b;
                        c10Var5.getClass();
                        c10Var5.m1758r(i7, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1744E(i7, m9534v(obj, j));
                    }
                    break;
                case 54:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1744E(i7, m9534v(obj, j));
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1762v(i7, m9533u(obj, j));
                    }
                    break;
                case 56:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1760t(i7, m9534v(obj, j));
                    }
                    break;
                case 57:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1758r(i7, m9533u(obj, j));
                    }
                    break;
                case 58:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1755o(i7, ((Boolean) uo4.f17104c.m10086h(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            ((c10) r55Var.f14600b).m1766z(i7, (String) object3);
                        } else {
                            ((c10) r55Var.f14600b).m1756p(i7, (C1454fu) object3);
                        }
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1765y(i7, (AbstractC2817t1) unsafe.getObject(obj, j), rk2Var.m9550i(i5));
                    }
                    break;
                case 61:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1756p(i7, (C1454fu) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1742C(i7, m9533u(obj, j));
                    }
                    break;
                case 63:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1762v(i7, m9533u(obj, j));
                    }
                    break;
                case 64:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1758r(i7, m9533u(obj, j));
                    }
                    break;
                case 65:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        ((c10) r55Var.f14600b).m1760t(i7, m9534v(obj, j));
                    }
                    break;
                case 66:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        int iM9533u = m9533u(obj, j);
                        ((c10) r55Var.f14600b).m1742C(i7, (iM9533u >> 31) ^ (iM9533u << 1));
                    }
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        long jM9534v = m9534v(obj, j);
                        ((c10) r55Var.f14600b).m1744E(i7, (jM9534v << 1) ^ (jM9534v >> 63));
                    }
                    break;
                case 68:
                    if (rk2Var.m9553m(obj, i7, i5)) {
                        r55Var.m9463p(i7, unsafe.getObject(obj, j), rk2Var.m9550i(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        rk2Var.f14845l.getClass();
        ((kb1) obj).unknownFields.m6559d(r55Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // p000.wt3
    /* JADX INFO: renamed from: a */
    public final boolean mo9542a(kb1 kb1Var, kb1 kb1Var2) {
        int[] iArr = this.f14834a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zM12065l = true;
            if (i < length) {
                int iM9540H = m9540H(i);
                long j = iM9540H & 1048575;
                switch (m9529G(iM9540H)) {
                    case 0:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var = uo4.f17104c;
                            if (Double.doubleToLongBits(to4Var.mo9619d(kb1Var, j)) != Double.doubleToLongBits(to4Var.mo9619d(kb1Var2, j))) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var2 = uo4.f17104c;
                            if (Float.floatToIntBits(to4Var2.mo9620e(kb1Var, j)) != Float.floatToIntBits(to4Var2.mo9620e(kb1Var2, j))) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 2:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var3 = uo4.f17104c;
                            if (to4Var3.m10085g(kb1Var, j) != to4Var3.m10085g(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 3:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var4 = uo4.f17104c;
                            if (to4Var4.m10085g(kb1Var, j) != to4Var4.m10085g(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 4:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var5 = uo4.f17104c;
                            if (to4Var5.m10084f(kb1Var, j) != to4Var5.m10084f(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 5:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var6 = uo4.f17104c;
                            if (to4Var6.m10085g(kb1Var, j) != to4Var6.m10085g(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 6:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var7 = uo4.f17104c;
                            if (to4Var7.m10084f(kb1Var, j) != to4Var7.m10084f(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 7:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var8 = uo4.f17104c;
                            if (to4Var8.mo9618c(kb1Var, j) != to4Var8.mo9618c(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 8:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var9 = uo4.f17104c;
                            if (!zt3.m12065l(to4Var9.m10086h(kb1Var, j), to4Var9.m10086h(kb1Var2, j))) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 9:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var10 = uo4.f17104c;
                            if (!zt3.m12065l(to4Var10.m10086h(kb1Var, j), to4Var10.m10086h(kb1Var2, j))) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 10:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var11 = uo4.f17104c;
                            if (!zt3.m12065l(to4Var11.m10086h(kb1Var, j), to4Var11.m10086h(kb1Var2, j))) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 11:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var12 = uo4.f17104c;
                            if (to4Var12.m10084f(kb1Var, j) != to4Var12.m10084f(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 12:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var13 = uo4.f17104c;
                            if (to4Var13.m10084f(kb1Var, j) != to4Var13.m10084f(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 13:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var14 = uo4.f17104c;
                            if (to4Var14.m10084f(kb1Var, j) != to4Var14.m10084f(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 14:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var15 = uo4.f17104c;
                            if (to4Var15.m10085g(kb1Var, j) != to4Var15.m10085g(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 15:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var16 = uo4.f17104c;
                            if (to4Var16.m10084f(kb1Var, j) != to4Var16.m10084f(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 16:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var17 = uo4.f17104c;
                            if (to4Var17.m10085g(kb1Var, j) != to4Var17.m10085g(kb1Var2, j)) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 17:
                        if (!m9547f(kb1Var, kb1Var2, i)) {
                            zM12065l = false;
                        } else {
                            to4 to4Var18 = uo4.f17104c;
                            if (!zt3.m12065l(to4Var18.m10086h(kb1Var, j), to4Var18.m10086h(kb1Var2, j))) {
                                zM12065l = false;
                            }
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    case 39:
                    case 40:
                    case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    case 42:
                    case 43:
                    case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    case 45:
                    case 46:
                    case 47:
                    case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                    case 49:
                        to4 to4Var19 = uo4.f17104c;
                        zM12065l = zt3.m12065l(to4Var19.m10086h(kb1Var, j), to4Var19.m10086h(kb1Var2, j));
                        break;
                    case 50:
                        to4 to4Var20 = uo4.f17104c;
                        zM12065l = zt3.m12065l(to4Var20.m10086h(kb1Var, j), to4Var20.m10086h(kb1Var2, j));
                        break;
                    case 51:
                    case 52:
                    case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    case 54:
                    case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    case 68:
                        long j2 = iArr[i + 2] & 1048575;
                        to4 to4Var21 = uo4.f17104c;
                        if (to4Var21.m10084f(kb1Var, j2) != to4Var21.m10084f(kb1Var2, j2) || !zt3.m12065l(to4Var21.m10086h(kb1Var, j), to4Var21.m10086h(kb1Var2, j))) {
                            zM12065l = false;
                        }
                        break;
                }
                if (zM12065l) {
                    i += 3;
                }
            } else {
                this.f14845l.getClass();
                if (kb1Var.unknownFields.equals(kb1Var2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // p000.wt3
    /* JADX INFO: renamed from: b */
    public final void mo9543b(java.lang.Object r19, p000.a10 r20, p000.dv0 r21) {
        /*
            Method dump skipped, instruction units count: 1922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.rk2.mo9543b(java.lang.Object, a10, dv0):void");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
  0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.wt3
    /* JADX INFO: renamed from: c */
    public final int mo9544c(kb1 kb1Var) {
        int i;
        int iM7350b;
        int i2;
        int[] iArr = this.f14834a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iM9540H = m9540H(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iM9540H;
            int i6 = 1237;
            int iHashCode = 37;
            switch (m9529G(iM9540H)) {
                case 0:
                    i = i3 * 53;
                    iM7350b = ly1.m7350b(Double.doubleToLongBits(uo4.f17104c.mo9619d(kb1Var, j)));
                    i3 = iM7350b + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iM7350b = Float.floatToIntBits(uo4.f17104c.mo9620e(kb1Var, j));
                    i3 = iM7350b + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iM7350b = ly1.m7350b(uo4.f17104c.m10085g(kb1Var, j));
                    i3 = iM7350b + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iM7350b = ly1.m7350b(uo4.f17104c.m10085g(kb1Var, j));
                    i3 = iM7350b + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iM7350b = uo4.f17104c.m10084f(kb1Var, j);
                    i3 = iM7350b + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iM7350b = ly1.m7350b(uo4.f17104c.m10085g(kb1Var, j));
                    i3 = iM7350b + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iM7350b = uo4.f17104c.m10084f(kb1Var, j);
                    i3 = iM7350b + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zMo9618c = uo4.f17104c.mo9618c(kb1Var, j);
                    Charset charset = ly1.f10266a;
                    if (zMo9618c) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iM7350b = ((String) uo4.f17104c.m10086h(kb1Var, j)).hashCode();
                    i3 = iM7350b + i;
                    break;
                case 9:
                    Object objM10086h = uo4.f17104c.m10086h(kb1Var, j);
                    if (objM10086h != null) {
                        iHashCode = objM10086h.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iM7350b = uo4.f17104c.m10086h(kb1Var, j).hashCode();
                    i3 = iM7350b + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iM7350b = uo4.f17104c.m10084f(kb1Var, j);
                    i3 = iM7350b + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iM7350b = uo4.f17104c.m10084f(kb1Var, j);
                    i3 = iM7350b + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iM7350b = uo4.f17104c.m10084f(kb1Var, j);
                    i3 = iM7350b + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iM7350b = ly1.m7350b(uo4.f17104c.m10085g(kb1Var, j));
                    i3 = iM7350b + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iM7350b = uo4.f17104c.m10084f(kb1Var, j);
                    i3 = iM7350b + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iM7350b = ly1.m7350b(uo4.f17104c.m10085g(kb1Var, j));
                    i3 = iM7350b + i;
                    break;
                case 17:
                    Object objM10086h2 = uo4.f17104c.m10086h(kb1Var, j);
                    if (objM10086h2 != null) {
                        iHashCode = objM10086h2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                case 39:
                case 40:
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                case 42:
                case 43:
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                case 45:
                case 46:
                case 47:
                case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                case 49:
                    i = i3 * 53;
                    iM7350b = uo4.f17104c.m10086h(kb1Var, j).hashCode();
                    i3 = iM7350b + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iM7350b = uo4.f17104c.m10086h(kb1Var, j).hashCode();
                    i3 = iM7350b + i;
                    break;
                case 51:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = ly1.m7350b(Double.doubleToLongBits(((Double) uo4.f17104c.m10086h(kb1Var, j)).doubleValue()));
                        i3 = iM7350b + i;
                    }
                    break;
                case 52:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = Float.floatToIntBits(((Float) uo4.f17104c.m10086h(kb1Var, j)).floatValue());
                        i3 = iM7350b + i;
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = ly1.m7350b(m9534v(kb1Var, j));
                        i3 = iM7350b + i;
                    }
                    break;
                case 54:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = ly1.m7350b(m9534v(kb1Var, j));
                        i3 = iM7350b + i;
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = m9533u(kb1Var, j);
                        i3 = iM7350b + i;
                    }
                    break;
                case 56:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = ly1.m7350b(m9534v(kb1Var, j));
                        i3 = iM7350b + i;
                    }
                    break;
                case 57:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = m9533u(kb1Var, j);
                        i3 = iM7350b + i;
                    }
                    break;
                case 58:
                    if (m9553m(kb1Var, i5, i4)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) uo4.f17104c.m10086h(kb1Var, j)).booleanValue();
                        Charset charset2 = ly1.f10266a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = ((String) uo4.f17104c.m10086h(kb1Var, j)).hashCode();
                        i3 = iM7350b + i;
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = uo4.f17104c.m10086h(kb1Var, j).hashCode();
                        i3 = iM7350b + i;
                    }
                    break;
                case 61:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = uo4.f17104c.m10086h(kb1Var, j).hashCode();
                        i3 = iM7350b + i;
                    }
                    break;
                case 62:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = m9533u(kb1Var, j);
                        i3 = iM7350b + i;
                    }
                    break;
                case 63:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = m9533u(kb1Var, j);
                        i3 = iM7350b + i;
                    }
                    break;
                case 64:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = m9533u(kb1Var, j);
                        i3 = iM7350b + i;
                    }
                    break;
                case 65:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = ly1.m7350b(m9534v(kb1Var, j));
                        i3 = iM7350b + i;
                    }
                    break;
                case 66:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = m9533u(kb1Var, j);
                        i3 = iM7350b + i;
                    }
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = ly1.m7350b(m9534v(kb1Var, j));
                        i3 = iM7350b + i;
                    }
                    break;
                case 68:
                    if (m9553m(kb1Var, i5, i4)) {
                        i = i3 * 53;
                        iM7350b = uo4.f17104c.m10086h(kb1Var, j).hashCode();
                        i3 = iM7350b + i;
                    }
                    break;
            }
        }
        this.f14845l.getClass();
        return kb1Var.unknownFields.hashCode() + (i3 * 53);
    }

    @Override // p000.wt3
    /* JADX INFO: renamed from: d */
    public final void mo9545d(Object obj, r55 r55Var) throws IOException {
        r55Var.getClass();
        m9541I(obj, r55Var);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x038c  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd  */
    @Override // p000.wt3
    /* JADX INFO: renamed from: e */
    public final int mo9546e(kb1 kb1Var) {
        int i;
        int iM1737h;
        int iM1737h2;
        int iM1737h3;
        int iM1739j;
        int iM1737h4;
        int iM1739j2;
        int iM1737h5;
        int iM1737h6;
        int iM1735f;
        int iM1737h7;
        int iMo6711a;
        int iM12056c;
        int iM1737h8;
        int size;
        int iM12062i;
        int iM1737h9;
        int iM1737h10;
        int size2;
        int iM1737h11;
        int iM1738i;
        int iM1739j3;
        int iMo6711a2;
        int iM1737h12;
        int iM1738i2;
        rk2 rk2Var = this;
        kb1 kb1Var2 = kb1Var;
        Unsafe unsafe = f14833o;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int iM1735f2 = 0;
        while (true) {
            int[] iArr = rk2Var.f14834a;
            if (i3 >= iArr.length) {
                rk2Var.f14845l.getClass();
                return kb1Var2.unknownFields.m6557b() + iM1735f2;
            }
            int iM9540H = rk2Var.m9540H(i3);
            int iM9529G = m9529G(iM9540H);
            int i5 = iArr[i3];
            int i6 = iArr[i3 + 2];
            int i7 = i6 & 1048575;
            if (iM9529G <= 17) {
                if (i7 != i2) {
                    i4 = i7 == 1048575 ? 0 : unsafe.getInt(kb1Var2, i7);
                    i2 = i7;
                }
                i = 1 << (i6 >>> 20);
            } else {
                i = 0;
            }
            long j = iM9540H & 1048575;
            if (iM9529G >= fy0.f5447b.f5451a) {
                int i8 = fy0.f5448c.f5451a;
            }
            switch (iM9529G) {
                case 0:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        iM1737h = c10.m1737h(i5);
                        iM12056c = iM1737h + 8;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 1:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        iM1737h2 = c10.m1737h(i5);
                        iM1737h6 = iM1737h2 + 4;
                        iM1735f2 += iM1737h6;
                    }
                    rk2Var = this;
                    kb1Var2 = kb1Var;
                    break;
                case 2:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        long j2 = unsafe.getLong(kb1Var2, j);
                        iM1737h3 = c10.m1737h(i5);
                        iM1739j = c10.m1739j(j2);
                        iM1735f2 += iM1739j + iM1737h3;
                    }
                    rk2Var = this;
                    break;
                case 3:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        long j3 = unsafe.getLong(kb1Var2, j);
                        iM1737h3 = c10.m1737h(i5);
                        iM1739j = c10.m1739j(j3);
                        iM1735f2 += iM1739j + iM1737h3;
                    }
                    rk2Var = this;
                    break;
                case 4:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        int i9 = unsafe.getInt(kb1Var2, j);
                        iM1737h4 = c10.m1737h(i5);
                        iM1739j2 = c10.m1739j(i9);
                        iM1735f = iM1739j2 + iM1737h4;
                        iM1735f2 += iM1735f;
                    }
                    rk2Var = this;
                    break;
                case 5:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        iM1737h5 = c10.m1737h(i5);
                        iM1737h6 = iM1737h5 + 8;
                        iM1735f2 += iM1737h6;
                    }
                    rk2Var = this;
                    kb1Var2 = kb1Var;
                    break;
                case 6:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        iM1737h2 = c10.m1737h(i5);
                        iM1737h6 = iM1737h2 + 4;
                        iM1735f2 += iM1737h6;
                    }
                    rk2Var = this;
                    kb1Var2 = kb1Var;
                    break;
                case 7:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        iM1737h6 = c10.m1737h(i5) + 1;
                        iM1735f2 += iM1737h6;
                    }
                    rk2Var = this;
                    kb1Var2 = kb1Var;
                    break;
                case 8:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        Object object = unsafe.getObject(kb1Var2, j);
                        iM1735f2 = (object instanceof C1454fu ? c10.m1735f(i5, (C1454fu) object) : c10.m1736g((String) object) + c10.m1737h(i5)) + iM1735f2;
                    }
                    rk2Var = this;
                    break;
                case 9:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        Object object2 = unsafe.getObject(kb1Var2, j);
                        wt3 wt3VarM9550i = rk2Var.m9550i(i3);
                        Class cls = zt3.f20741a;
                        int iM1737h13 = c10.m1737h(i5);
                        int iMo6711a3 = ((AbstractC2817t1) object2).mo6711a(wt3VarM9550i);
                        iM1735f2 += c10.m1738i(iMo6711a3) + iMo6711a3 + iM1737h13;
                    }
                    break;
                case 10:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        iM1735f = c10.m1735f(i5, (C1454fu) unsafe.getObject(kb1Var2, j));
                        iM1735f2 += iM1735f;
                    }
                    rk2Var = this;
                    break;
                case 11:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        int i10 = unsafe.getInt(kb1Var2, j);
                        iM1737h4 = c10.m1737h(i5);
                        iM1739j2 = c10.m1738i(i10);
                        iM1735f = iM1739j2 + iM1737h4;
                        iM1735f2 += iM1735f;
                    }
                    rk2Var = this;
                    break;
                case 12:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        int i11 = unsafe.getInt(kb1Var2, j);
                        iM1737h4 = c10.m1737h(i5);
                        iM1739j2 = c10.m1739j(i11);
                        iM1735f = iM1739j2 + iM1737h4;
                        iM1735f2 += iM1735f;
                    }
                    rk2Var = this;
                    break;
                case 13:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        iM1737h2 = c10.m1737h(i5);
                        iM1737h6 = iM1737h2 + 4;
                        iM1735f2 += iM1737h6;
                    }
                    rk2Var = this;
                    kb1Var2 = kb1Var;
                    break;
                case 14:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        iM1737h5 = c10.m1737h(i5);
                        iM1737h6 = iM1737h5 + 8;
                        iM1735f2 += iM1737h6;
                    }
                    rk2Var = this;
                    kb1Var2 = kb1Var;
                    break;
                case 15:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        int i12 = unsafe.getInt(kb1Var2, j);
                        iM1737h4 = c10.m1737h(i5);
                        iM1739j2 = c10.m1738i((i12 >> 31) ^ (i12 << 1));
                        iM1735f = iM1739j2 + iM1737h4;
                        iM1735f2 += iM1735f;
                    }
                    rk2Var = this;
                    break;
                case 16:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        long j4 = unsafe.getLong(kb1Var2, j);
                        iM1737h3 = c10.m1737h(i5);
                        iM1739j = c10.m1739j((j4 << 1) ^ (j4 >> 63));
                        iM1735f2 += iM1739j + iM1737h3;
                    }
                    rk2Var = this;
                    break;
                case 17:
                    if (rk2Var.m9552k(kb1Var2, i3, i2, i4, i)) {
                        AbstractC2817t1 abstractC2817t1 = (AbstractC2817t1) unsafe.getObject(kb1Var2, j);
                        wt3 wt3VarM9550i2 = rk2Var.m9550i(i3);
                        iM1737h7 = c10.m1737h(i5) * 2;
                        iMo6711a = abstractC2817t1.mo6711a(wt3VarM9550i2);
                        iM12056c = iMo6711a + iM1737h7;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 18:
                    iM12056c = zt3.m12056c(i5, (List) unsafe.getObject(kb1Var2, j));
                    iM1735f2 += iM12056c;
                    break;
                case 19:
                    iM12056c = zt3.m12055b(i5, (List) unsafe.getObject(kb1Var2, j));
                    iM1735f2 += iM12056c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(kb1Var2, j);
                    Class cls2 = zt3.f20741a;
                    if (list.size() == 0) {
                        iM1737h8 = 0;
                    } else {
                        iM1737h8 = (c10.m1737h(i5) * list.size()) + zt3.m12058e(list);
                    }
                    iM1735f2 += iM1737h8;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls3 = zt3.f20741a;
                    size = list2.size();
                    if (size == 0) {
                        iM1737h8 = 0;
                    } else {
                        iM12062i = zt3.m12062i(list2);
                        iM1737h9 = c10.m1737h(i5);
                        iM1737h8 = (iM1737h9 * size) + iM12062i;
                    }
                    iM1735f2 += iM1737h8;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls4 = zt3.f20741a;
                    size = list3.size();
                    if (size == 0) {
                        iM1737h8 = 0;
                    } else {
                        iM12062i = zt3.m12057d(list3);
                        iM1737h9 = c10.m1737h(i5);
                        iM1737h8 = (iM1737h9 * size) + iM12062i;
                    }
                    iM1735f2 += iM1737h8;
                    break;
                case 23:
                    iM12056c = zt3.m12056c(i5, (List) unsafe.getObject(kb1Var2, j));
                    iM1735f2 += iM12056c;
                    break;
                case 24:
                    iM12056c = zt3.m12055b(i5, (List) unsafe.getObject(kb1Var2, j));
                    iM1735f2 += iM12056c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls5 = zt3.f20741a;
                    int size3 = list4.size();
                    iM1735f2 += size3 == 0 ? 0 : (c10.m1737h(i5) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls6 = zt3.f20741a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iM1737h8 = 0;
                    } else {
                        iM1737h8 = c10.m1737h(i5) * size4;
                        for (int i13 = 0; i13 < size4; i13++) {
                            Object obj = list5.get(i13);
                            if (obj instanceof C1454fu) {
                                int size5 = ((C1454fu) obj).size();
                                iM1737h8 = c10.m1738i(size5) + size5 + iM1737h8;
                            } else {
                                iM1737h8 = c10.m1736g((String) obj) + iM1737h8;
                            }
                        }
                    }
                    iM1735f2 += iM1737h8;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(kb1Var2, j);
                    wt3 wt3VarM9550i3 = rk2Var.m9550i(i3);
                    Class cls7 = zt3.f20741a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iM1737h10 = 0;
                    } else {
                        iM1737h10 = c10.m1737h(i5) * size6;
                        for (int i14 = 0; i14 < size6; i14++) {
                            int iMo6711a4 = ((AbstractC2817t1) list6.get(i14)).mo6711a(wt3VarM9550i3);
                            iM1737h10 += c10.m1738i(iMo6711a4) + iMo6711a4;
                        }
                    }
                    iM1735f2 += iM1737h10;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls8 = zt3.f20741a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iM1737h8 = 0;
                    } else {
                        iM1737h8 = c10.m1737h(i5) * size7;
                        for (int i15 = 0; i15 < list7.size(); i15++) {
                            int size8 = ((C1454fu) list7.get(i15)).size();
                            iM1737h8 += c10.m1738i(size8) + size8;
                        }
                    }
                    iM1735f2 += iM1737h8;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls9 = zt3.f20741a;
                    size = list8.size();
                    if (size == 0) {
                        iM1737h8 = 0;
                    } else {
                        iM12062i = zt3.m12061h(list8);
                        iM1737h9 = c10.m1737h(i5);
                        iM1737h8 = (iM1737h9 * size) + iM12062i;
                    }
                    iM1735f2 += iM1737h8;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls10 = zt3.f20741a;
                    size = list9.size();
                    if (size == 0) {
                        iM1737h8 = 0;
                    } else {
                        iM12062i = zt3.m12054a(list9);
                        iM1737h9 = c10.m1737h(i5);
                        iM1737h8 = (iM1737h9 * size) + iM12062i;
                    }
                    iM1735f2 += iM1737h8;
                    break;
                case 31:
                    iM12056c = zt3.m12055b(i5, (List) unsafe.getObject(kb1Var2, j));
                    iM1735f2 += iM12056c;
                    break;
                case 32:
                    iM12056c = zt3.m12056c(i5, (List) unsafe.getObject(kb1Var2, j));
                    iM1735f2 += iM12056c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls11 = zt3.f20741a;
                    size = list10.size();
                    if (size == 0) {
                        iM1737h8 = 0;
                    } else {
                        iM12062i = zt3.m12059f(list10);
                        iM1737h9 = c10.m1737h(i5);
                        iM1737h8 = (iM1737h9 * size) + iM12062i;
                    }
                    iM1735f2 += iM1737h8;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls12 = zt3.f20741a;
                    size = list11.size();
                    if (size == 0) {
                        iM1737h8 = 0;
                    } else {
                        iM12062i = zt3.m12060g(list11);
                        iM1737h9 = c10.m1737h(i5);
                        iM1737h8 = (iM1737h9 * size) + iM12062i;
                    }
                    iM1735f2 += iM1737h8;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls13 = zt3.f20741a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls14 = zt3.f20741a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 37:
                    size2 = zt3.m12058e((List) unsafe.getObject(kb1Var2, j));
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    size2 = zt3.m12062i((List) unsafe.getObject(kb1Var2, j));
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 39:
                    size2 = zt3.m12057d((List) unsafe.getObject(kb1Var2, j));
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls15 = zt3.f20741a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    List list15 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls16 = zt3.f20741a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls17 = zt3.f20741a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 43:
                    size2 = zt3.m12061h((List) unsafe.getObject(kb1Var2, j));
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    size2 = zt3.m12054a((List) unsafe.getObject(kb1Var2, j));
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls18 = zt3.f20741a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(kb1Var2, j);
                    Class cls19 = zt3.f20741a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 47:
                    size2 = zt3.m12059f((List) unsafe.getObject(kb1Var2, j));
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                    size2 = zt3.m12060g((List) unsafe.getObject(kb1Var2, j));
                    if (size2 > 0) {
                        iM1737h11 = c10.m1737h(i5);
                        iM1738i = c10.m1738i(size2);
                        iM1739j3 = iM1738i + iM1737h11;
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(kb1Var2, j);
                    wt3 wt3VarM9550i4 = rk2Var.m9550i(i3);
                    Class cls20 = zt3.f20741a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iMo6711a2 = 0;
                    } else {
                        iMo6711a2 = 0;
                        for (int i16 = 0; i16 < size9; i16++) {
                            iMo6711a2 += ((AbstractC2817t1) list19.get(i16)).mo6711a(wt3VarM9550i4) + (c10.m1737h(i5) * 2);
                        }
                    }
                    iM1735f2 += iMo6711a2;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(kb1Var2, j);
                    Object obj2 = rk2Var.f14835b[(i3 / 3) * 2];
                    rk2Var.f14846m.getClass();
                    zg2 zg2Var = (zg2) object3;
                    wg2 wg2Var = (wg2) obj2;
                    if (zg2Var.isEmpty()) {
                        iM1737h10 = 0;
                    } else {
                        iM1737h10 = 0;
                        for (Map.Entry entry : zg2Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            wg2Var.getClass();
                            int iM1737h14 = c10.m1737h(i5);
                            int iM11014a = wg2.m11014a(wg2Var.f18306a, key, value);
                            iM1737h10 += c10.m1738i(iM11014a) + iM11014a + iM1737h14;
                        }
                    }
                    iM1735f2 += iM1737h10;
                    break;
                case 51:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        iM1737h = c10.m1737h(i5);
                        iM12056c = iM1737h + 8;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 52:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        iM1737h12 = c10.m1737h(i5);
                        iM12056c = iM1737h12 + 4;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        long jM9534v = m9534v(kb1Var2, j);
                        size2 = c10.m1737h(i5);
                        iM1739j3 = c10.m1739j(jM9534v);
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 54:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        long jM9534v2 = m9534v(kb1Var2, j);
                        size2 = c10.m1737h(i5);
                        iM1739j3 = c10.m1739j(jM9534v2);
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        int iM9533u = m9533u(kb1Var2, j);
                        iM1737h7 = c10.m1737h(i5);
                        iMo6711a = c10.m1739j(iM9533u);
                        iM12056c = iMo6711a + iM1737h7;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 56:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        iM1737h = c10.m1737h(i5);
                        iM12056c = iM1737h + 8;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 57:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        iM1737h12 = c10.m1737h(i5);
                        iM12056c = iM1737h12 + 4;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 58:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        iM12056c = c10.m1737h(i5) + 1;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 59:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        Object object4 = unsafe.getObject(kb1Var2, j);
                        iM1735f2 = (object4 instanceof C1454fu ? c10.m1735f(i5, (C1454fu) object4) : c10.m1736g((String) object4) + c10.m1737h(i5)) + iM1735f2;
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        Object object5 = unsafe.getObject(kb1Var2, j);
                        wt3 wt3VarM9550i5 = rk2Var.m9550i(i3);
                        Class cls21 = zt3.f20741a;
                        int iM1737h15 = c10.m1737h(i5);
                        int iMo6711a5 = ((AbstractC2817t1) object5).mo6711a(wt3VarM9550i5);
                        iM1738i2 = c10.m1738i(iMo6711a5) + iMo6711a5 + iM1737h15;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 61:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        iM12056c = c10.m1735f(i5, (C1454fu) unsafe.getObject(kb1Var2, j));
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 62:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        int iM9533u2 = m9533u(kb1Var2, j);
                        iM1737h7 = c10.m1737h(i5);
                        iMo6711a = c10.m1738i(iM9533u2);
                        iM12056c = iMo6711a + iM1737h7;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 63:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        int iM9533u3 = m9533u(kb1Var2, j);
                        iM1737h7 = c10.m1737h(i5);
                        iMo6711a = c10.m1739j(iM9533u3);
                        iM12056c = iMo6711a + iM1737h7;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 64:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        iM1737h12 = c10.m1737h(i5);
                        iM12056c = iM1737h12 + 4;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 65:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        iM1737h = c10.m1737h(i5);
                        iM12056c = iM1737h + 8;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case 66:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        int iM9533u4 = m9533u(kb1Var2, j);
                        iM1737h7 = c10.m1737h(i5);
                        iMo6711a = c10.m1738i((iM9533u4 >> 31) ^ (iM9533u4 << 1));
                        iM12056c = iMo6711a + iM1737h7;
                        iM1735f2 += iM12056c;
                    }
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        long jM9534v3 = m9534v(kb1Var2, j);
                        size2 = c10.m1737h(i5);
                        iM1739j3 = c10.m1739j((jM9534v3 << 1) ^ (jM9534v3 >> 63));
                        iM1738i2 = iM1739j3 + size2;
                        iM1735f2 += iM1738i2;
                    }
                    break;
                case 68:
                    if (rk2Var.m9553m(kb1Var2, i5, i3)) {
                        iM12056c = ((AbstractC2817t1) unsafe.getObject(kb1Var2, j)).mo6711a(rk2Var.m9550i(i3)) + (c10.m1737h(i5) * 2);
                        iM1735f2 += iM12056c;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9547f(kb1 kb1Var, kb1 kb1Var2, int i) {
        return m9551j(kb1Var, i) == m9551j(kb1Var2, i);
    }

    /* JADX INFO: renamed from: g */
    public final void m9548g(int i, Object obj, Object obj2) {
        int i2 = this.f14834a[i];
        if (uo4.f17104c.m10086h(obj, m9540H(i) & 1048575) == null) {
            return;
        }
        m9549h(i);
    }

    /* JADX INFO: renamed from: h */
    public final void m9549h(int i) {
        if (this.f14835b[((i / 3) * 2) + 1] == null) {
            return;
        }
        xh2.m11303i();
    }

    /* JADX INFO: renamed from: i */
    public final wt3 m9550i(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.f14835b;
        wt3 wt3Var = (wt3) objArr[i2];
        if (wt3Var != null) {
            return wt3Var;
        }
        wt3 wt3VarM7734a = nh3.f11159c.m7734a((Class) objArr[i2 + 1]);
        objArr[i2] = wt3VarM7734a;
        return wt3VarM7734a;
    }

    @Override // p000.wt3
    public final boolean isInitialized(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.f14841h) {
            int i6 = this.f14840g[i5];
            int[] iArr = this.f14834a;
            int i7 = iArr[i6];
            int iM9540H = m9540H(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = f14833o.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                int i11 = i4;
                i = i3;
                i2 = i11;
            }
            if ((268435456 & iM9540H) == 0 || m9552k(obj, i6, i, i2, i10)) {
                int iM9529G = m9529G(iM9540H);
                if (iM9529G == 9 || iM9529G == 17) {
                    if (m9552k(obj, i6, i, i2, i10)) {
                        if (!m9550i(i6).isInitialized(uo4.f17104c.m10086h(obj, iM9540H & 1048575))) {
                        }
                    } else {
                        continue;
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else {
                    if (iM9529G != 27) {
                        if (iM9529G == 60 || iM9529G == 68) {
                            if (m9553m(obj, i7, i6)) {
                                if (!m9550i(i6).isInitialized(uo4.f17104c.m10086h(obj, iM9540H & 1048575))) {
                                }
                            } else {
                                continue;
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        } else if (iM9529G != 49) {
                            if (iM9529G != 50) {
                                continue;
                            } else {
                                Object objM10086h = uo4.f17104c.m10086h(obj, iM9540H & 1048575);
                                this.f14846m.getClass();
                                zg2 zg2Var = (zg2) objM10086h;
                                if (zg2Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((uw4) ((wg2) this.f14835b[(i6 / 3) * 2]).f18306a.f10256c).f17319a != vw4.MESSAGE) {
                                        continue;
                                    } else {
                                        wt3 wt3VarM7734a = null;
                                        for (Object obj2 : zg2Var.values()) {
                                            if (wt3VarM7734a == null) {
                                                wt3VarM7734a = nh3.f11159c.m7734a(obj2.getClass());
                                            }
                                            if (!wt3VarM7734a.isInitialized(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) uo4.f17104c.m10086h(obj, iM9540H & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        wt3 wt3VarM9550i = m9550i(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (wt3VarM9550i.isInitialized(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[RETURN] */
    /* JADX INFO: renamed from: j */
    public final boolean m9551j(Object obj, int i) {
        int i2 = this.f14834a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & uo4.f17104c.m10084f(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iM9540H = m9540H(i);
        long j2 = iM9540H & 1048575;
        switch (m9529G(iM9540H)) {
            case 0:
                if (Double.doubleToRawLongBits(uo4.f17104c.mo9619d(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(uo4.f17104c.mo9620e(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (uo4.f17104c.m10085g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (uo4.f17104c.m10085g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (uo4.f17104c.m10084f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (uo4.f17104c.m10085g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (uo4.f17104c.m10084f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return uo4.f17104c.mo9618c(obj, j2);
            case 8:
                Object objM10086h = uo4.f17104c.m10086h(obj, j2);
                if (objM10086h instanceof String) {
                    return !((String) objM10086h).isEmpty();
                }
                if (objM10086h instanceof C1454fu) {
                    return !C1454fu.f5401c.equals(objM10086h);
                }
                a73.m203n();
                return false;
            case 9:
                if (uo4.f17104c.m10086h(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                return !C1454fu.f5401c.equals(uo4.f17104c.m10086h(obj, j2));
            case 11:
                if (uo4.f17104c.m10084f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (uo4.f17104c.m10084f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (uo4.f17104c.m10084f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (uo4.f17104c.m10085g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (uo4.f17104c.m10084f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (uo4.f17104c.m10085g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (uo4.f17104c.m10086h(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                a73.m203n();
                return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m9552k(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return m9551j(obj, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m9553m(Object obj, int i, int i2) {
        return uo4.f17104c.m10084f(obj, (long) (this.f14834a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    @Override // p000.wt3
    public final void makeImmutable(Object obj) {
        if (m9530l(obj)) {
            if (obj instanceof kb1) {
                kb1 kb1Var = (kb1) obj;
                kb1Var.m6716k(Integer.MAX_VALUE);
                kb1Var.memoizedHashCode = 0;
                kb1Var.m6714h();
            }
            int[] iArr = this.f14834a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iM9540H = m9540H(i);
                long j = 1048575 & iM9540H;
                int iM9529G = m9529G(iM9540H);
                if (iM9529G != 9) {
                    if (iM9529G != 60 && iM9529G != 68) {
                        switch (iM9529G) {
                            case 17:
                                if (m9551j(obj, i)) {
                                    m9550i(i).makeImmutable(f14833o.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                            case 39:
                            case 40:
                            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                            case 42:
                            case 43:
                            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                            case 45:
                            case 46:
                            case 47:
                            case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                            case 49:
                                this.f14844k.getClass();
                                oh3 oh3Var = (oh3) ((ky1) uo4.f17104c.m10086h(obj, j));
                                if (oh3Var.f11833a) {
                                    oh3Var.f11833a = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = f14833o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f14846m.getClass();
                                    ((zg2) object).f20508a = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (m9553m(obj, iArr[i], i)) {
                        m9550i(i).makeImmutable(f14833o.getObject(obj, j));
                    }
                } else if (m9551j(obj, i)) {
                    m9550i(i).makeImmutable(f14833o.getObject(obj, j));
                }
            }
            this.f14845l.getClass();
            jo4 jo4Var = ((kb1) obj).unknownFields;
            if (jo4Var.f8597e) {
                jo4Var.f8597e = false;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // p000.wt3
    public final void mergeFrom(Object obj, Object obj2) {
        Object obj3;
        if (!m9530l(obj)) {
            a73.m208s(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f14834a;
            if (i >= iArr.length) {
                zt3.m12064k(this.f14845l, obj, obj2);
                return;
            }
            int iM9540H = m9540H(i);
            long j = 1048575 & iM9540H;
            int i2 = iArr[i];
            switch (m9529G(iM9540H)) {
                case 0:
                    if (!m9551j(obj2, i)) {
                        obj3 = obj;
                    } else {
                        to4 to4Var = uo4.f17104c;
                        obj3 = obj;
                        to4Var.mo9623l(obj3, j, to4Var.mo9619d(obj2, j));
                        m9536C(obj3, i);
                    }
                    break;
                case 1:
                    if (m9551j(obj2, i)) {
                        to4 to4Var2 = uo4.f17104c;
                        to4Var2.mo9624m(obj, j, to4Var2.mo9620e(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m9551j(obj2, i)) {
                        uo4.m10416n(obj, j, uo4.f17104c.m10085g(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m9551j(obj2, i)) {
                        uo4.m10416n(obj, j, uo4.f17104c.m10085g(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m9551j(obj2, i)) {
                        uo4.m10415m(obj, j, uo4.f17104c.m10084f(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m9551j(obj2, i)) {
                        uo4.m10416n(obj, j, uo4.f17104c.m10085g(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m9551j(obj2, i)) {
                        uo4.m10415m(obj, j, uo4.f17104c.m10084f(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m9551j(obj2, i)) {
                        to4 to4Var3 = uo4.f17104c;
                        to4Var3.mo9621j(obj, j, to4Var3.mo9618c(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m9551j(obj2, i)) {
                        uo4.m10417o(obj, j, uo4.f17104c.m10086h(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m9555o(obj, obj2, i);
                    obj3 = obj;
                    break;
                case 10:
                    if (m9551j(obj2, i)) {
                        uo4.m10417o(obj, j, uo4.f17104c.m10086h(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m9551j(obj2, i)) {
                        uo4.m10415m(obj, j, uo4.f17104c.m10084f(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m9551j(obj2, i)) {
                        uo4.m10415m(obj, j, uo4.f17104c.m10084f(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m9551j(obj2, i)) {
                        uo4.m10415m(obj, j, uo4.f17104c.m10084f(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m9551j(obj2, i)) {
                        uo4.m10416n(obj, j, uo4.f17104c.m10085g(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m9551j(obj2, i)) {
                        uo4.m10415m(obj, j, uo4.f17104c.m10084f(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m9551j(obj2, i)) {
                        uo4.m10416n(obj, j, uo4.f17104c.m10085g(obj2, j));
                        m9536C(obj, i);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m9555o(obj, obj2, i);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                case 39:
                case 40:
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                case 42:
                case 43:
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                case 45:
                case 46:
                case 47:
                case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                case 49:
                    this.f14844k.getClass();
                    to4 to4Var4 = uo4.f17104c;
                    ky1 ky1VarM8138c = (ky1) to4Var4.m10086h(obj, j);
                    ky1 ky1Var = (ky1) to4Var4.m10086h(obj2, j);
                    int i3 = ((oh3) ky1VarM8138c).f11835c;
                    int i4 = ((oh3) ky1Var).f11835c;
                    if (i3 > 0 && i4 > 0) {
                        if (!((oh3) ky1VarM8138c).f11833a) {
                            ky1VarM8138c = ((oh3) ky1VarM8138c).m8138c(i4 + i3);
                        }
                        ((oh3) ky1VarM8138c).addAll(ky1Var);
                    }
                    if (i3 > 0) {
                        ky1Var = ky1VarM8138c;
                    }
                    uo4.m10417o(obj, j, ky1Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = zt3.f20741a;
                    to4 to4Var5 = uo4.f17104c;
                    Object objM10086h = to4Var5.m10086h(obj, j);
                    Object objM10086h2 = to4Var5.m10086h(obj2, j);
                    this.f14846m.getClass();
                    uo4.m10417o(obj, j, ah2.m369a(objM10086h, objM10086h2));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                case 54:
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m9553m(obj2, i2, i)) {
                        uo4.m10417o(obj, j, uo4.f17104c.m10086h(obj2, j));
                        m9537D(obj, i2, i);
                    }
                    obj3 = obj;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    m9556p(obj, obj2, i);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (m9553m(obj2, i2, i)) {
                        uo4.m10417o(obj, j, uo4.f17104c.m10086h(obj2, j));
                        m9537D(obj, i2, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m9556p(obj, obj2, i);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m9554n(Object obj, int i, Object obj2, dv0 dv0Var, a10 a10Var) throws xz1 {
        long jM9540H = m9540H(i) & 1048575;
        Object objM10086h = uo4.f17104c.m10086h(obj, jM9540H);
        ah2 ah2Var = this.f14846m;
        if (objM10086h == null) {
            ah2Var.getClass();
            objM10086h = zg2.f20507b.m11994c();
            uo4.m10417o(obj, jM9540H, objM10086h);
        } else {
            ah2Var.getClass();
            if (!((zg2) objM10086h).f20508a) {
                zg2 zg2VarM11994c = zg2.f20507b.m11994c();
                ah2.m369a(zg2VarM11994c, objM10086h);
                uo4.m10417o(obj, jM9540H, zg2VarM11994c);
                objM10086h = zg2VarM11994c;
            }
        }
        ah2Var.getClass();
        zg2 zg2Var = (zg2) objM10086h;
        lx4 lx4Var = ((wg2) obj2).f18306a;
        a10Var.m87y(2);
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) a10Var.f24e;
        int iMo6951e = abstractC2439kx.mo6951e(abstractC2439kx.mo6968v());
        Object obj3 = lx4Var.f10257d;
        Object objM59k = "";
        Object objM59k2 = obj3;
        while (true) {
            try {
                int iM41b = a10Var.m41b();
                if (iM41b == Integer.MAX_VALUE || abstractC2439kx.mo6949c()) {
                    break;
                }
                if (iM41b == 1) {
                    objM59k = a10Var.m59k((uw4) lx4Var.f10255b, null, null);
                } else if (iM41b != 2) {
                    try {
                        if (!a10Var.m89z()) {
                            throw new yz1("Unable to parse map entry.");
                        }
                    } catch (xz1 unused) {
                        if (!a10Var.m89z()) {
                            throw new yz1("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM59k2 = a10Var.m59k((uw4) lx4Var.f10256c, obj3.getClass(), dv0Var);
                }
            } catch (Throwable th) {
                abstractC2439kx.mo6950d(iMo6951e);
                throw th;
            }
        }
        zg2Var.put(objM59k, objM59k2);
        abstractC2439kx.mo6950d(iMo6951e);
    }

    @Override // p000.wt3
    public final kb1 newInstance() {
        this.f14843j.getClass();
        return ((kb1) this.f14838e).m6715i();
    }

    /* JADX INFO: renamed from: o */
    public final void m9555o(Object obj, Object obj2, int i) {
        if (m9551j(obj2, i)) {
            long jM9540H = m9540H(i) & 1048575;
            Unsafe unsafe = f14833o;
            Object object = unsafe.getObject(obj2, jM9540H);
            if (object == null) {
                a73.m197h("Source subfield ", this.f14834a[i], " is present but null: ", obj2);
                return;
            }
            wt3 wt3VarM9550i = m9550i(i);
            if (!m9551j(obj, i)) {
                if (m9530l(object)) {
                    kb1 kb1VarNewInstance = wt3VarM9550i.newInstance();
                    wt3VarM9550i.mergeFrom(kb1VarNewInstance, object);
                    unsafe.putObject(obj, jM9540H, kb1VarNewInstance);
                } else {
                    unsafe.putObject(obj, jM9540H, object);
                }
                m9536C(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM9540H);
            if (!m9530l(object2)) {
                kb1 kb1VarNewInstance2 = wt3VarM9550i.newInstance();
                wt3VarM9550i.mergeFrom(kb1VarNewInstance2, object2);
                unsafe.putObject(obj, jM9540H, kb1VarNewInstance2);
                object2 = kb1VarNewInstance2;
            }
            wt3VarM9550i.mergeFrom(object2, object);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m9556p(Object obj, Object obj2, int i) {
        int[] iArr = this.f14834a;
        int i2 = iArr[i];
        if (m9553m(obj2, i2, i)) {
            long jM9540H = m9540H(i) & 1048575;
            Unsafe unsafe = f14833o;
            Object object = unsafe.getObject(obj2, jM9540H);
            if (object == null) {
                a73.m197h("Source subfield ", iArr[i], " is present but null: ", obj2);
                return;
            }
            wt3 wt3VarM9550i = m9550i(i);
            if (!m9553m(obj, i2, i)) {
                if (m9530l(object)) {
                    kb1 kb1VarNewInstance = wt3VarM9550i.newInstance();
                    wt3VarM9550i.mergeFrom(kb1VarNewInstance, object);
                    unsafe.putObject(obj, jM9540H, kb1VarNewInstance);
                } else {
                    unsafe.putObject(obj, jM9540H, object);
                }
                m9537D(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM9540H);
            if (!m9530l(object2)) {
                kb1 kb1VarNewInstance2 = wt3VarM9550i.newInstance();
                wt3VarM9550i.mergeFrom(kb1VarNewInstance2, object2);
                unsafe.putObject(obj, jM9540H, kb1VarNewInstance2);
                object2 = kb1VarNewInstance2;
            }
            wt3VarM9550i.mergeFrom(object2, object);
        }
    }

    /* JADX INFO: renamed from: q */
    public final Object m9557q(Object obj, int i) {
        wt3 wt3VarM9550i = m9550i(i);
        long jM9540H = m9540H(i) & 1048575;
        if (!m9551j(obj, i)) {
            return wt3VarM9550i.newInstance();
        }
        Object object = f14833o.getObject(obj, jM9540H);
        if (m9530l(object)) {
            return object;
        }
        kb1 kb1VarNewInstance = wt3VarM9550i.newInstance();
        if (object != null) {
            wt3VarM9550i.mergeFrom(kb1VarNewInstance, object);
        }
        return kb1VarNewInstance;
    }

    /* JADX INFO: renamed from: r */
    public final Object m9558r(Object obj, int i, int i2) {
        wt3 wt3VarM9550i = m9550i(i2);
        if (!m9553m(obj, i, i2)) {
            return wt3VarM9550i.newInstance();
        }
        Object object = f14833o.getObject(obj, m9540H(i2) & 1048575);
        if (m9530l(object)) {
            return object;
        }
        kb1 kb1VarNewInstance = wt3VarM9550i.newInstance();
        if (object != null) {
            wt3VarM9550i.mergeFrom(kb1VarNewInstance, object);
        }
        return kb1VarNewInstance;
    }

    /* JADX INFO: renamed from: w */
    public final int m9559w(int i) {
        if (i < this.f14836c || i > this.f14837d) {
            return -1;
        }
        int[] iArr = this.f14834a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: x */
    public final void m9560x(Object obj, long j, a10 a10Var, wt3 wt3Var, dv0 dv0Var) throws xz1 {
        int iMo6967u;
        this.f14844k.getClass();
        ky1 ky1VarM1864a = c82.m1864a(j, obj);
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) a10Var.f24e;
        int i = a10Var.f21b;
        if ((i & 7) != 3) {
            throw yz1.m11816b();
        }
        do {
            kb1 kb1VarNewInstance = wt3Var.newInstance();
            a10Var.m43c(kb1VarNewInstance, wt3Var, dv0Var);
            wt3Var.makeImmutable(kb1VarNewInstance);
            ((oh3) ky1VarM1864a).add(kb1VarNewInstance);
            if (abstractC2439kx.mo6949c() || a10Var.f23d != 0) {
                return;
            } else {
                iMo6967u = abstractC2439kx.mo6967u();
            }
        } while (iMo6967u == i);
        a10Var.f23d = iMo6967u;
    }

    /* JADX INFO: renamed from: y */
    public final void m9561y(Object obj, int i, a10 a10Var, wt3 wt3Var, dv0 dv0Var) throws yz1 {
        int iMo6967u;
        this.f14844k.getClass();
        ky1 ky1VarM1864a = c82.m1864a(i & 1048575, obj);
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) a10Var.f24e;
        int i2 = a10Var.f21b;
        if ((i2 & 7) != 2) {
            throw yz1.m11816b();
        }
        do {
            kb1 kb1VarNewInstance = wt3Var.newInstance();
            a10Var.m45d(kb1VarNewInstance, wt3Var, dv0Var);
            wt3Var.makeImmutable(kb1VarNewInstance);
            ((oh3) ky1VarM1864a).add(kb1VarNewInstance);
            if (abstractC2439kx.mo6949c() || a10Var.f23d != 0) {
                return;
            } else {
                iMo6967u = abstractC2439kx.mo6967u();
            }
        } while (iMo6967u == i2);
        a10Var.f23d = iMo6967u;
    }

    /* JADX INFO: renamed from: z */
    public final void m9562z(int i, a10 a10Var, Object obj) throws xz1 {
        if ((536870912 & i) != 0) {
            a10Var.m87y(2);
            uo4.m10417o(obj, i & 1048575, ((AbstractC2439kx) a10Var.f24e).mo6966t());
        } else if (!this.f14839f) {
            uo4.m10417o(obj, i & 1048575, a10Var.m51g());
        } else {
            a10Var.m87y(2);
            uo4.m10417o(obj, i & 1048575, ((AbstractC2439kx) a10Var.f24e).mo6965s());
        }
    }
}
