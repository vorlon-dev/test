package p000;

import androidx.media3.common.C0104C;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.flac.FlacConstants;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import com.google.protobuf.DescriptorProtos;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yh5 implements gi5 {

    /* JADX INFO: renamed from: j */
    public static final int[] f19678j = new int[0];

    /* JADX INFO: renamed from: k */
    public static final Unsafe f19679k = ti5.m10052f();

    /* JADX INFO: renamed from: a */
    public final int[] f19680a;

    /* JADX INFO: renamed from: b */
    public final Object[] f19681b;

    /* JADX INFO: renamed from: c */
    public final int f19682c;

    /* JADX INFO: renamed from: d */
    public final int f19683d;

    /* JADX INFO: renamed from: e */
    public final sg5 f19684e;

    /* JADX INFO: renamed from: f */
    public final boolean f19685f;

    /* JADX INFO: renamed from: g */
    public final int[] f19686g;

    /* JADX INFO: renamed from: h */
    public final int f19687h;

    /* JADX INFO: renamed from: i */
    public final int f19688i;

    public yh5(int[] iArr, Object[] objArr, int i, int i2, sg5 sg5Var, int[] iArr2, int i3, int i4, jk4 jk4Var) {
        this.f19680a = iArr;
        this.f19681b = objArr;
        this.f19682c = i;
        this.f19683d = i2;
        this.f19685f = sg5Var instanceof mh5;
        this.f19686g = iArr2;
        this.f19687h = i3;
        this.f19688i = i4;
        this.f19684e = sg5Var;
    }

    /* JADX INFO: renamed from: H */
    public static void m11602H(Object obj) {
        if (m11603I(obj)) {
            return;
        }
        C0522cg.m1952l("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    /* JADX INFO: renamed from: I */
    public static boolean m11603I(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof mh5) {
            return ((mh5) obj).m7497s();
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static int m11604k(long j, Object obj) {
        return ((Integer) ti5.m10058l(j, obj)).intValue();
    }

    /* JADX INFO: renamed from: o */
    public static Field m11605o(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbM10666s = vc4.m10666s("Field ", str, " for ", name, " not found. Known fields are ");
            sbM10666s.append(string);
            throw new RuntimeException(sbM10666s.toString(), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0258  */
    /* JADX WARN: Code duplicated, block: B:126:0x025b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0278  */
    /* JADX WARN: Code duplicated, block: B:131:0x027d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0336  */
    /* JADX WARN: Code duplicated, block: B:183:0x038a  */
    /* JADX INFO: renamed from: p */
    public static yh5 m11606p(hi5 hi5Var, jk4 jk4Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        int i10;
        char cCharAt2;
        int i11;
        char cCharAt3;
        int i12;
        char cCharAt4;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        char cCharAt7;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        Field fieldM11605o;
        int i22;
        char cCharAt8;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldM11605o2;
        int i26;
        Object obj2;
        Field fieldM11605o3;
        int i27;
        char cCharAt9;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        if (f19679k == null) {
            gu0.m4315f("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
            return null;
        }
        if (!(hi5Var instanceof hi5)) {
            xh2.m11303i();
            return null;
        }
        String str = hi5Var.f6626b;
        int length = str.length();
        int i31 = 55296;
        if (str.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (str.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i34 = iCharAt2 & 8191;
            int i35 = 13;
            while (true) {
                i30 = i33 + 1;
                cCharAt12 = str.charAt(i33);
                if (cCharAt12 < 55296) {
                    break;
                }
                i34 |= (cCharAt12 & 8191) << i35;
                i35 += 13;
                i33 = i30;
            }
            iCharAt2 = i34 | (cCharAt12 << i35);
            i33 = i30;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            i6 = 0;
            iCharAt = 0;
            i3 = 0;
            i5 = 0;
            i8 = 0;
            iArr = f19678j;
            i7 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt3 = str.charAt(i33);
            if (iCharAt3 >= 55296) {
                int i37 = iCharAt3 & 8191;
                int i38 = 13;
                while (true) {
                    i15 = i36 + 1;
                    cCharAt7 = str.charAt(i36);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt7 & 8191) << i38;
                    i38 += 13;
                    i36 = i15;
                }
                iCharAt3 = i37 | (cCharAt7 << i38);
                i36 = i15;
            }
            int i39 = i36 + 1;
            int iCharAt4 = str.charAt(i36);
            if (iCharAt4 >= 55296) {
                int i40 = iCharAt4 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    cCharAt6 = str.charAt(i39);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt6 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                iCharAt4 = i40 | (cCharAt6 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int iCharAt5 = str.charAt(i39);
            if (iCharAt5 >= 55296) {
                int i43 = iCharAt5 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    cCharAt5 = str.charAt(i42);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt5 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                iCharAt5 = i43 | (cCharAt5 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            int iCharAt6 = str.charAt(i42);
            if (iCharAt6 >= 55296) {
                int i46 = iCharAt6 & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    cCharAt4 = str.charAt(i45);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt4 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                iCharAt6 = i46 | (cCharAt4 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            iCharAt = str.charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    cCharAt3 = str.charAt(i48);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt3 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                iCharAt = i49 | (cCharAt3 << i50);
                i48 = i11;
            }
            int i51 = i48 + 1;
            int iCharAt7 = str.charAt(i48);
            if (iCharAt7 >= 55296) {
                int i52 = iCharAt7 & 8191;
                int i53 = 13;
                while (true) {
                    i10 = i51 + 1;
                    cCharAt2 = str.charAt(i51);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt2 & 8191) << i53;
                    i53 += 13;
                    i51 = i10;
                }
                iCharAt7 = i52 | (cCharAt2 << i53);
                i51 = i10;
            }
            int i54 = i51 + 1;
            if (str.charAt(i51) >= 55296) {
                while (true) {
                    i9 = i54 + 1;
                    if (str.charAt(i54) < 55296) {
                        break;
                    }
                    i54 = i9;
                }
                i54 = i9;
            }
            int i55 = i54 + 1;
            int iCharAt8 = str.charAt(i54);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i2 = i55 + 1;
                    cCharAt = str.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i55 = i2;
                }
                iCharAt8 = i56 | (cCharAt << i57);
            } else {
                i2 = i55;
            }
            int[] iArr2 = new int[iCharAt8 + iCharAt7 + iCharAt3];
            int i58 = (iCharAt3 << 1) + iCharAt4;
            int i59 = iCharAt7;
            i3 = iCharAt5;
            i4 = i59;
            i5 = iCharAt6;
            i6 = i58;
            iArr = iArr2;
            i7 = iCharAt3;
            i33 = i2;
            i8 = iCharAt8;
        }
        Unsafe unsafe = f19679k;
        Object[] objArr = hi5Var.f6627c;
        Class<?> cls = hi5Var.f6625a.getClass();
        int i60 = 1;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt << 1];
        int i61 = i8 + i4;
        int i62 = i61;
        int i63 = i8;
        int i64 = 0;
        int i65 = 0;
        while (i33 < length) {
            int i66 = i33 + 1;
            int iCharAt9 = str.charAt(i33);
            if (iCharAt9 >= i31) {
                int i67 = iCharAt9 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i29 = i68 + 1;
                    cCharAt11 = str.charAt(i68);
                    i16 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt11 & 8191) << i69;
                    i69 += 13;
                    i68 = i29;
                    length = i16;
                }
                iCharAt9 = i67 | (cCharAt11 << i69);
                i17 = i29;
            } else {
                i16 = length;
                i17 = i66;
            }
            int i70 = i17 + 1;
            int iCharAt10 = str.charAt(i17);
            Object[] objArr3 = objArr;
            char c = 55296;
            if (iCharAt10 >= 55296) {
                int i71 = iCharAt10 & 8191;
                int i72 = 13;
                while (true) {
                    i28 = i70 + 1;
                    cCharAt10 = str.charAt(i70);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i71 |= (cCharAt10 & 8191) << i72;
                    i72 += 13;
                    i70 = i28;
                    c = 55296;
                }
                iCharAt10 = i71 | (cCharAt10 << i72);
                i70 = i28;
            }
            int i73 = iCharAt10 & 255;
            int i74 = iCharAt9;
            if ((iCharAt10 & 1024) != 0) {
                iArr[i65] = i64;
                i65++;
            }
            int[] iArr4 = iArr3;
            if (i73 >= 51) {
                int i75 = i70 + 1;
                int iCharAt11 = str.charAt(i70);
                char c2 = 55296;
                if (iCharAt11 >= 55296) {
                    int i76 = iCharAt11 & 8191;
                    int i77 = 13;
                    while (true) {
                        i27 = i75 + 1;
                        cCharAt9 = str.charAt(i75);
                        if (cCharAt9 < c2) {
                            break;
                        }
                        i76 |= (cCharAt9 & 8191) << i77;
                        i77 += 13;
                        i75 = i27;
                        c2 = 55296;
                    }
                    iCharAt11 = i76 | (cCharAt9 << i77);
                    i75 = i27;
                }
                int i78 = i73 - 51;
                i20 = i75;
                if (i78 == 9 || i78 == 17) {
                    int i79 = i60;
                    i24 = i6 + 1;
                    objArr2[((i64 / 3) << i79) + i79] = objArr3[i6];
                } else {
                    if (i78 == 12) {
                        int i80 = i60;
                        if (ba0.m1364c(hi5Var.m4523a(), i80) || (iCharAt10 & 2048) != 0) {
                            i24 = i6 + 1;
                            objArr2[((i64 / 3) << i80) + i80] = objArr3[i6];
                        }
                    }
                    i25 = iCharAt11 << 1;
                    obj = objArr3[i25];
                    if (obj instanceof Field) {
                        fieldM11605o2 = (Field) obj;
                    } else {
                        fieldM11605o2 = m11605o(cls, (String) obj);
                        objArr3[i25] = fieldM11605o2;
                        iArr[i62] = i64;
                        i62++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM11605o2);
                    i26 = i25 + 1;
                    obj2 = objArr3[i26];
                    if (obj2 instanceof Field) {
                        fieldM11605o3 = (Field) obj2;
                    } else {
                        fieldM11605o3 = m11605o(cls, (String) obj2);
                        objArr3[i26] = fieldM11605o3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11605o3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i21 = 0;
                    i60 = 1;
                    i18 = i7;
                }
                i6 = i24;
                i25 = iCharAt11 << 1;
                obj = objArr3[i25];
                if (obj instanceof Field) {
                    fieldM11605o2 = (Field) obj;
                } else {
                    fieldM11605o2 = m11605o(cls, (String) obj);
                    objArr3[i25] = fieldM11605o2;
                    iArr[i62] = i64;
                    i62++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM11605o2);
                i26 = i25 + 1;
                obj2 = objArr3[i26];
                if (obj2 instanceof Field) {
                    fieldM11605o3 = (Field) obj2;
                } else {
                    fieldM11605o3 = m11605o(cls, (String) obj2);
                    objArr3[i26] = fieldM11605o3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11605o3);
                iObjectFieldOffset = iObjectFieldOffset4;
                i21 = 0;
                i60 = 1;
                i18 = i7;
            } else {
                int i81 = i6 + 1;
                Field fieldM11605o4 = m11605o(cls, (String) objArr3[i6]);
                if (i73 == 9 || i73 == 17) {
                    i18 = i7;
                    objArr2[((i64 / 3) << 1) + 1] = fieldM11605o4.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        i18 = i7;
                        i23 = i6 + 2;
                        objArr2[((i64 / 3) << 1) + 1] = objArr3[i81];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        i18 = i7;
                        if (hi5Var.m4523a() == 1 || (iCharAt10 & 2048) != 0) {
                            i23 = i6 + 2;
                            objArr2[((i64 / 3) << 1) + 1] = objArr3[i81];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11605o4);
                        if ((iCharAt10 & 4096) != 0 || i73 > 17) {
                            i60 = 1;
                            iObjectFieldOffset2 = 1048575;
                            i20 = i70;
                            i6 = i19;
                            i21 = 0;
                        } else {
                            int i82 = i70 + 1;
                            int iCharAt12 = str.charAt(i70);
                            if (iCharAt12 >= 55296) {
                                int i83 = iCharAt12 & 8191;
                                int i84 = 13;
                                while (true) {
                                    i22 = i82 + 1;
                                    cCharAt8 = str.charAt(i82);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i83 |= (cCharAt8 & 8191) << i84;
                                    i84 += 13;
                                    i82 = i22;
                                }
                                iCharAt12 = i83 | (cCharAt8 << i84);
                                i82 = i22;
                            }
                            i60 = 1;
                            int i85 = (iCharAt12 / 32) + (i18 << 1);
                            Object obj3 = objArr3[i85];
                            if (obj3 instanceof Field) {
                                fieldM11605o = (Field) obj3;
                            } else {
                                fieldM11605o = m11605o(cls, (String) obj3);
                                objArr3[i85] = fieldM11605o;
                            }
                            int i86 = i82;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11605o);
                            i21 = iCharAt12 % 32;
                            i6 = i19;
                            i20 = i86;
                        }
                    } else {
                        if (i73 == 50) {
                            int i87 = i63 + 1;
                            iArr[i63] = i64;
                            int i88 = (i64 / 3) << 1;
                            int i89 = i6 + 2;
                            objArr2[i88] = objArr3[i81];
                            if ((iCharAt10 & 2048) != 0) {
                                objArr2[i88 + 1] = objArr3[i89];
                                i18 = i7;
                                i63 = i87;
                                i19 = i6 + 3;
                            } else {
                                i18 = i7;
                                i19 = i89;
                                i63 = i87;
                            }
                        } else {
                            i18 = i7;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11605o4);
                        if ((iCharAt10 & 4096) != 0) {
                            i60 = 1;
                            iObjectFieldOffset2 = 1048575;
                            i20 = i70;
                            i6 = i19;
                            i21 = 0;
                        } else {
                            i60 = 1;
                            iObjectFieldOffset2 = 1048575;
                            i20 = i70;
                            i6 = i19;
                            i21 = 0;
                        }
                    }
                    i19 = i23;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11605o4);
                    if ((iCharAt10 & 4096) != 0) {
                        i60 = 1;
                        iObjectFieldOffset2 = 1048575;
                        i20 = i70;
                        i6 = i19;
                        i21 = 0;
                    } else {
                        i60 = 1;
                        iObjectFieldOffset2 = 1048575;
                        i20 = i70;
                        i6 = i19;
                        i21 = 0;
                    }
                }
                i19 = i81;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11605o4);
                if ((iCharAt10 & 4096) != 0) {
                    i60 = 1;
                    iObjectFieldOffset2 = 1048575;
                    i20 = i70;
                    i6 = i19;
                    i21 = 0;
                } else {
                    i60 = 1;
                    iObjectFieldOffset2 = 1048575;
                    i20 = i70;
                    i6 = i19;
                    i21 = 0;
                }
            }
            int i90 = i64 + 1;
            iArr4[i64] = i74;
            int i91 = i64 + 2;
            iArr4[i90] = ((iCharAt10 & 512) != 0 ? C0104C.BUFFER_FLAG_LAST_SAMPLE : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | ((iCharAt10 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i73 << 20) | iObjectFieldOffset;
            i64 += 3;
            iArr4[i91] = (i21 << 20) | iObjectFieldOffset2;
            objArr = objArr3;
            length = i16;
            i7 = i18;
            iArr3 = iArr4;
            str = str;
            i33 = i20;
            i31 = 55296;
        }
        return new yh5(iArr3, objArr2, i3, i5, hi5Var.f6625a, iArr, i8, i61, jk4Var);
    }

    /* JADX INFO: renamed from: w */
    public static long m11607w(long j, Object obj) {
        return ((Long) ti5.m10058l(j, obj)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final int m11608A(int i) {
        return this.f19680a[i + 1];
    }

    /* JADX WARN: Code duplicated, block: B:72:0x010f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0110 A[RETURN] */
    /* JADX INFO: renamed from: B */
    public final boolean m11609B(int i, Object obj) {
        int i2 = this.f19680a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & ti5.f16133c.m9848i(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iM11608A = m11608A(i);
        long j2 = iM11608A & 1048575;
        switch ((iM11608A & 267386880) >>> 20) {
            case 0:
                if (Double.doubleToRawLongBits(ti5.f16133c.mo9516a(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(ti5.f16133c.mo9520g(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (ti5.f16133c.m9849j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (ti5.f16133c.m9849j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (ti5.f16133c.m9848i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (ti5.f16133c.m9849j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (ti5.f16133c.m9848i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return ti5.f16133c.mo9521h(j2, obj);
            case 8:
                Object objM10058l = ti5.m10058l(j2, obj);
                if (objM10058l instanceof String) {
                    if (((String) objM10058l).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objM10058l instanceof xg5)) {
                    a73.m203n();
                    return false;
                }
                if (xg5.f18961b.equals(objM10058l)) {
                    return false;
                }
                return true;
            case 9:
                if (ti5.m10058l(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (xg5.f18961b.equals(ti5.m10058l(j2, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (ti5.f16133c.m9848i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (ti5.f16133c.m9848i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (ti5.f16133c.m9848i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (ti5.f16133c.m9849j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (ti5.f16133c.m9848i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (ti5.f16133c.m9849j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (ti5.m10058l(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                a73.m203n();
                return false;
        }
    }

    /* JADX INFO: renamed from: C */
    public final boolean m11610C(Object obj, int i, int i2) {
        return ti5.f16133c.m9848i((long) (this.f19680a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m11611D(mh5 mh5Var, mh5 mh5Var2, int i) {
        return m11609B(i, mh5Var) == m11609B(i, mh5Var2);
    }

    /* JADX INFO: renamed from: E */
    public final void m11612E(int i) {
        if (this.f19681b[((i / 3) << 1) + 1] == null) {
            return;
        }
        xh2.m11303i();
    }

    /* JADX INFO: renamed from: F */
    public final gi5 m11613F(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.f19681b;
        gi5 gi5Var = (gi5) objArr[i2];
        if (gi5Var != null) {
            return gi5Var;
        }
        gi5 gi5VarM3636a = fi5.f5076c.m3636a((Class) objArr[i2 + 1]);
        objArr[i2] = gi5VarM3636a;
        return gi5VarM3636a;
    }

    /* JADX INFO: renamed from: G */
    public final Object m11614G(int i) {
        return this.f19681b[(i / 3) << 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000.gi5
    /* JADX INFO: renamed from: a */
    public final void mo1974a(Object obj, m75 m75Var) {
        boolean z;
        int i;
        boolean z2;
        yh5 yh5Var = this;
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int[] iArr = yh5Var.f19680a;
        int length = iArr.length;
        Unsafe unsafe = f19679k;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int iM11608A = yh5Var.m11608A(i4);
            int i6 = iArr[i4];
            int i7 = (267386880 & iM11608A) >>> 20;
            if (i7 <= 17) {
                int i8 = iArr[i4 + 2];
                z = true;
                int i9 = i8 & i2;
                if (i9 != i3) {
                    i5 = i9 == i2 ? 0 : unsafe.getInt(obj, i9);
                    i3 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                z = true;
                i = 0;
            }
            long j = iM11608A & i2;
            switch (i7) {
                case 0:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        double dMo9516a = ti5.f16133c.mo9516a(obj, j);
                        xj0Var.getClass();
                        xj0Var.mo3097o(i6, Double.doubleToRawLongBits(dMo9516a));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 1:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        float fMo9520g = ti5.f16133c.mo9520g(obj, j);
                        xj0Var.getClass();
                        xj0Var.mo3096n(i6, Float.floatToRawIntBits(fMo9520g));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 2:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3105y(i6, unsafe.getLong(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 3:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3105y(i6, unsafe.getLong(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 4:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3104x(i6, unsafe.getInt(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 5:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3097o(i6, unsafe.getLong(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 6:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3096n(i6, unsafe.getInt(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 7:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3100r(i6, ti5.f16133c.mo9521h(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 8:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            xj0Var.mo3098p(i6, (String) object);
                        } else {
                            xj0Var.mo3099q(i6, (xg5) object);
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 9:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        m75Var.m7414y(i6, unsafe.getObject(obj, j), yh5Var.m11613F(i4));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 10:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3099q(i6, (xg5) unsafe.getObject(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 11:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3092J(i6, unsafe.getInt(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 12:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3104x(i6, unsafe.getInt(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 13:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3096n(i6, unsafe.getInt(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 14:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3097o(i6, unsafe.getLong(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 15:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3092J(i6, xj0.m11318K(unsafe.getInt(obj, j)));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 16:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        xj0Var.mo3105y(i6, xj0.m11317I(unsafe.getLong(obj, j)));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 17:
                    if (yh5Var.m11623u(obj, i4, i3, i5, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        xj0Var.mo3091E(i6, 3);
                        yh5Var.m11613F(i4).mo1974a((sg5) object2, m75Var);
                        xj0Var.mo3091E(i6, 4);
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 18:
                    w95.m10919N(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 19:
                    w95.m10927V(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 20:
                    w95.m10931Z(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 21:
                    w95.m10947h0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 22:
                    w95.m10929X(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 23:
                    w95.m10925T(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 24:
                    w95.m10923R(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 25:
                    w95.m10909D(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 26:
                    int i10 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    if (list != null && !list.isEmpty()) {
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            xj0Var.mo3098p(i10, (String) list.get(i11));
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 27:
                    int i12 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    gi5 gi5VarM11613F = yh5Var.m11613F(i4);
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i13 = 0; i13 < list2.size(); i13++) {
                            m75Var.m7414y(i12, list2.get(i13), gi5VarM11613F);
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 28:
                    int i14 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i15 = 0; i15 < list3.size(); i15++) {
                            xj0Var.mo3099q(i14, (xg5) list3.get(i15));
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 29:
                    z2 = false;
                    w95.m10945g0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 30:
                    z2 = false;
                    w95.m10921P(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 31:
                    z2 = false;
                    w95.m10935b0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 32:
                    z2 = false;
                    w95.m10939d0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 33:
                    z2 = false;
                    w95.m10941e0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 34:
                    z2 = false;
                    w95.m10943f0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 35:
                    w95.m10919N(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 36:
                    w95.m10927V(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 37:
                    w95.m10931Z(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    w95.m10947h0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 39:
                    w95.m10929X(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 40:
                    w95.m10925T(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    w95.m10923R(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 42:
                    w95.m10909D(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 43:
                    w95.m10945g0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    w95.m10921P(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 45:
                    w95.m10935b0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 46:
                    w95.m10939d0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 47:
                    w95.m10941e0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                    w95.m10943f0(iArr[i4], (List) unsafe.getObject(obj, j), m75Var, z);
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 49:
                    int i16 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    gi5 gi5VarM11613F2 = yh5Var.m11613F(i4);
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i17 = 0; i17 < list4.size(); i17++) {
                            sg5 sg5Var = (sg5) list4.get(i17);
                            xj0Var.mo3091E(i16, 3);
                            gi5VarM11613F2.mo1974a(sg5Var, m75Var);
                            xj0Var.mo3091E(i16, 4);
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        if (yh5Var.m11614G(i4) == null) {
                            throw new NoSuchMethodError();
                        }
                        xh2.m11303i();
                        return;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 51:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        double dDoubleValue = ((Double) ti5.m10058l(j, obj)).doubleValue();
                        xj0Var.getClass();
                        xj0Var.mo3097o(i6, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 52:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        float fFloatValue = ((Float) ti5.m10058l(j, obj)).floatValue();
                        xj0Var.getClass();
                        xj0Var.mo3096n(i6, Float.floatToRawIntBits(fFloatValue));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3105y(i6, m11607w(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 54:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3105y(i6, m11607w(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3104x(i6, m11604k(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 56:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3097o(i6, m11607w(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 57:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3096n(i6, m11604k(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 58:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3100r(i6, ((Boolean) ti5.m10058l(j, obj)).booleanValue());
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 59:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            xj0Var.mo3098p(i6, (String) object3);
                        } else {
                            xj0Var.mo3099q(i6, (xg5) object3);
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        m75Var.m7414y(i6, unsafe.getObject(obj, j), yh5Var.m11613F(i4));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 61:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3099q(i6, (xg5) unsafe.getObject(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 62:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3092J(i6, m11604k(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 63:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3104x(i6, m11604k(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 64:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3096n(i6, m11604k(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 65:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3097o(i6, m11607w(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 66:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3092J(i6, xj0.m11318K(m11604k(j, obj)));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        xj0Var.mo3105y(i6, xj0.m11317I(m11607w(j, obj)));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                case 68:
                    if (yh5Var.m11610C(obj, i6, i4)) {
                        Object object4 = unsafe.getObject(obj, j);
                        xj0Var.mo3091E(i6, 3);
                        yh5Var.m11613F(i4).mo1974a((sg5) object4, m75Var);
                        xj0Var.mo3091E(i6, 4);
                    }
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
                default:
                    i4 += 3;
                    i2 = 1048575;
                    yh5Var = this;
                    break;
            }
        }
        ((mh5) obj).zzb.m9225d(m75Var);
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: b */
    public final boolean mo1975b(Object obj) {
        int i;
        int i2;
        yh5 yh5Var;
        Object obj2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.f19687h) {
            int i6 = this.f19686g[i4];
            int iM11608A = this.m11608A(i6);
            int[] iArr = this.f19680a;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i5 = f19679k.getInt(obj, i8);
                }
                i2 = i5;
                i = i8;
            } else {
                i = i3;
                i2 = i5;
            }
            if ((268435456 & iM11608A) != 0) {
                yh5Var = this;
                obj2 = obj;
                if (!yh5Var.m11623u(obj2, i6, i, i2, i9)) {
                }
                return false;
            }
            yh5Var = this;
            obj2 = obj;
            int i10 = (267386880 & iM11608A) >>> 20;
            if (i10 == 9 || i10 == 17) {
                if (yh5Var.m11623u(obj2, i6, i, i2, i9) && !yh5Var.m11613F(i6).mo1975b(ti5.m10058l(iM11608A & 1048575, obj2))) {
                    return false;
                }
                i4++;
                this = yh5Var;
                obj = obj2;
                i3 = i;
                i5 = i2;
            } else {
                if (i10 != 27) {
                    if (i10 == 60 || i10 == 68) {
                        if (yh5Var.m11610C(obj2, iArr[i6], i6) && !yh5Var.m11613F(i6).mo1975b(ti5.m10058l(iM11608A & 1048575, obj2))) {
                            return false;
                        }
                    } else if (i10 != 49) {
                        if (i10 == 50 && !((xh5) ti5.m10058l(iM11608A & 1048575, obj2)).isEmpty()) {
                            if (yh5Var.m11614G(i6) == null) {
                                throw new NoSuchMethodError();
                            }
                            xh2.m11303i();
                            return false;
                        }
                    }
                    i4++;
                    this = yh5Var;
                    obj = obj2;
                    i3 = i;
                    i5 = i2;
                }
                List list = (List) ti5.m10058l(iM11608A & 1048575, obj2);
                if (list.isEmpty()) {
                    continue;
                } else {
                    gi5 gi5VarM11613F = yh5Var.m11613F(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!gi5VarM11613F.mo1975b(list.get(i11))) {
                            return false;
                        }
                    }
                }
                i4++;
                this = yh5Var;
                obj = obj2;
                i3 = i;
                i5 = i2;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088 A[SYNTHETIC] */
    @Override // p000.gi5
    /* JADX INFO: renamed from: c */
    public final void mo1976c(Object obj) {
        if (m11603I(obj)) {
            if (obj instanceof mh5) {
                mh5 mh5Var = (mh5) obj;
                mh5Var.m7491j(Integer.MAX_VALUE);
                mh5Var.zza = 0;
                mh5Var.m7496r();
            }
            int[] iArr = this.f19680a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iM11608A = m11608A(i);
                long j = 1048575 & iM11608A;
                int i2 = (iM11608A & 267386880) >>> 20;
                if (i2 != 9) {
                    if (i2 != 60 && i2 != 68) {
                        switch (i2) {
                            case 17:
                                if (m11609B(i, obj)) {
                                    m11613F(i).mo1976c(f19679k.getObject(obj, j));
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
                                ei5 ei5Var = (ei5) ((ph5) ti5.m10058l(j, obj));
                                if (ei5Var.f4423a) {
                                    ei5Var.f4423a = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = f19679k;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((xh5) object).f18987a = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (m11610C(obj, iArr[i], i)) {
                        m11613F(i).mo1976c(f19679k.getObject(obj, j));
                    }
                } else if (m11609B(i, obj)) {
                    m11613F(i).mo1976c(f19679k.getObject(obj, j));
                }
            }
            qi5 qi5Var = ((mh5) obj).zzb;
            if (qi5Var.f14184e) {
                qi5Var.f14184e = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    @Override // p000.gi5
    /* JADX INFO: renamed from: d */
    public final boolean mo1977d(mh5 mh5Var, mh5 mh5Var2) {
        int[] iArr = this.f19680a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zM10914I = true;
            if (i < length) {
                int iM11608A = m11608A(i);
                int i2 = (267386880 & iM11608A) >>> 20;
                if (i2 <= 50 || i2 >= 69) {
                    long j = iM11608A & 1048575;
                    switch (i2) {
                        case 0:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var = ti5.f16133c;
                                if (Double.doubleToLongBits(si5Var.mo9516a(mh5Var, j)) != Double.doubleToLongBits(si5Var.mo9516a(mh5Var2, j))) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 1:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var2 = ti5.f16133c;
                                if (Float.floatToIntBits(si5Var2.mo9520g(mh5Var, j)) != Float.floatToIntBits(si5Var2.mo9520g(mh5Var2, j))) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 2:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var3 = ti5.f16133c;
                                if (si5Var3.m9849j(j, mh5Var) != si5Var3.m9849j(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 3:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var4 = ti5.f16133c;
                                if (si5Var4.m9849j(j, mh5Var) != si5Var4.m9849j(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 4:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var5 = ti5.f16133c;
                                if (si5Var5.m9848i(j, mh5Var) != si5Var5.m9848i(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 5:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var6 = ti5.f16133c;
                                if (si5Var6.m9849j(j, mh5Var) != si5Var6.m9849j(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 6:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var7 = ti5.f16133c;
                                if (si5Var7.m9848i(j, mh5Var) != si5Var7.m9848i(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 7:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var8 = ti5.f16133c;
                                if (si5Var8.mo9521h(j, mh5Var) != si5Var8.mo9521h(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 8:
                            if (!m11611D(mh5Var, mh5Var2, i) || !w95.m10914I(ti5.m10058l(j, mh5Var), ti5.m10058l(j, mh5Var2))) {
                                zM10914I = false;
                            }
                            break;
                        case 9:
                            if (!m11611D(mh5Var, mh5Var2, i) || !w95.m10914I(ti5.m10058l(j, mh5Var), ti5.m10058l(j, mh5Var2))) {
                                zM10914I = false;
                            }
                            break;
                        case 10:
                            if (!m11611D(mh5Var, mh5Var2, i) || !w95.m10914I(ti5.m10058l(j, mh5Var), ti5.m10058l(j, mh5Var2))) {
                                zM10914I = false;
                            }
                            break;
                        case 11:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var9 = ti5.f16133c;
                                if (si5Var9.m9848i(j, mh5Var) != si5Var9.m9848i(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 12:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var10 = ti5.f16133c;
                                if (si5Var10.m9848i(j, mh5Var) != si5Var10.m9848i(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 13:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var11 = ti5.f16133c;
                                if (si5Var11.m9848i(j, mh5Var) != si5Var11.m9848i(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 14:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var12 = ti5.f16133c;
                                if (si5Var12.m9849j(j, mh5Var) != si5Var12.m9849j(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 15:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var13 = ti5.f16133c;
                                if (si5Var13.m9848i(j, mh5Var) != si5Var13.m9848i(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 16:
                            if (!m11611D(mh5Var, mh5Var2, i)) {
                                zM10914I = false;
                            } else {
                                si5 si5Var14 = ti5.f16133c;
                                if (si5Var14.m9849j(j, mh5Var) != si5Var14.m9849j(j, mh5Var2)) {
                                    zM10914I = false;
                                }
                            }
                            break;
                        case 17:
                            if (!m11611D(mh5Var, mh5Var2, i) || !w95.m10914I(ti5.m10058l(j, mh5Var), ti5.m10058l(j, mh5Var2))) {
                                zM10914I = false;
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
                            zM10914I = w95.m10914I(ti5.m10058l(j, mh5Var), ti5.m10058l(j, mh5Var2));
                            break;
                        case 50:
                            zM10914I = w95.m10914I(ti5.m10058l(j, mh5Var), ti5.m10058l(j, mh5Var2));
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
                            long j2 = 1048575 & iArr[i + 2];
                            si5 si5Var15 = ti5.f16133c;
                            if (si5Var15.m9848i(j2, mh5Var) != si5Var15.m9848i(j2, mh5Var2) || !w95.m10914I(ti5.m10058l(j, mh5Var), ti5.m10058l(j, mh5Var2))) {
                                zM10914I = false;
                            }
                            break;
                    }
                    if (!zM10914I) {
                    }
                }
                i += 3;
            } else {
                int i3 = this.f19688i;
                while (true) {
                    int[] iArr2 = this.f19686g;
                    if (i3 < iArr2.length) {
                        int i4 = iArr2[i3];
                        long j3 = iArr[i4 + 2] & 1048575;
                        si5 si5Var16 = ti5.f16133c;
                        if (si5Var16.m9848i(j3, mh5Var) == si5Var16.m9848i(j3, mh5Var2)) {
                            if (!m11610C(mh5Var, 0, i4)) {
                                long jM11608A = m11608A(i4) & 1048575;
                                if (!w95.m10914I(ti5.m10058l(jM11608A, mh5Var), ti5.m10058l(jM11608A, mh5Var2))) {
                                }
                            }
                            i3++;
                        }
                    } else if (mh5Var.zzb.equals(mh5Var2.zzb)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: e */
    public final int mo1978e(mh5 mh5Var) {
        int i;
        int iM8140b;
        int length = this.f19680a.length;
        int iHashCode = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iM11608A = m11608A(i2);
            int i3 = (267386880 & iM11608A) >>> 20;
            if (i3 <= 50 || i3 >= 69) {
                long j = 1048575 & iM11608A;
                int iHashCode2 = 37;
                switch (i3) {
                    case 0:
                        i = iHashCode * 53;
                        iM8140b = oh5.m8140b(Double.doubleToLongBits(ti5.f16133c.mo9516a(mh5Var, j)));
                        iHashCode = i + iM8140b;
                        break;
                    case 1:
                        i = iHashCode * 53;
                        iM8140b = Float.floatToIntBits(ti5.f16133c.mo9520g(mh5Var, j));
                        iHashCode = i + iM8140b;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        iM8140b = oh5.m8140b(ti5.f16133c.m9849j(j, mh5Var));
                        iHashCode = i + iM8140b;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        iM8140b = oh5.m8140b(ti5.f16133c.m9849j(j, mh5Var));
                        iHashCode = i + iM8140b;
                        break;
                    case 4:
                        i = iHashCode * 53;
                        iM8140b = ti5.f16133c.m9848i(j, mh5Var);
                        iHashCode = i + iM8140b;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        iM8140b = oh5.m8140b(ti5.f16133c.m9849j(j, mh5Var));
                        iHashCode = i + iM8140b;
                        break;
                    case 6:
                        i = iHashCode * 53;
                        iM8140b = ti5.f16133c.m9848i(j, mh5Var);
                        iHashCode = i + iM8140b;
                        break;
                    case 7:
                        int i4 = iHashCode * 53;
                        boolean zMo9521h = ti5.f16133c.mo9521h(j, mh5Var);
                        byte[] bArr = oh5.f11836a;
                        iHashCode = i4 + (zMo9521h ? 1231 : 1237);
                        break;
                    case 8:
                        i = iHashCode * 53;
                        iM8140b = ((String) ti5.m10058l(j, mh5Var)).hashCode();
                        iHashCode = i + iM8140b;
                        break;
                    case 9:
                        Object objM10058l = ti5.m10058l(j, mh5Var);
                        if (objM10058l != null) {
                            iHashCode2 = objM10058l.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
                        break;
                    case 10:
                        i = iHashCode * 53;
                        iM8140b = ti5.m10058l(j, mh5Var).hashCode();
                        iHashCode = i + iM8140b;
                        break;
                    case 11:
                        i = iHashCode * 53;
                        iM8140b = ti5.f16133c.m9848i(j, mh5Var);
                        iHashCode = i + iM8140b;
                        break;
                    case 12:
                        i = iHashCode * 53;
                        iM8140b = ti5.f16133c.m9848i(j, mh5Var);
                        iHashCode = i + iM8140b;
                        break;
                    case 13:
                        i = iHashCode * 53;
                        iM8140b = ti5.f16133c.m9848i(j, mh5Var);
                        iHashCode = i + iM8140b;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        iM8140b = oh5.m8140b(ti5.f16133c.m9849j(j, mh5Var));
                        iHashCode = i + iM8140b;
                        break;
                    case 15:
                        i = iHashCode * 53;
                        iM8140b = ti5.f16133c.m9848i(j, mh5Var);
                        iHashCode = i + iM8140b;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        iM8140b = oh5.m8140b(ti5.f16133c.m9849j(j, mh5Var));
                        iHashCode = i + iM8140b;
                        break;
                    case 17:
                        Object objM10058l2 = ti5.m10058l(j, mh5Var);
                        if (objM10058l2 != null) {
                            iHashCode2 = objM10058l2.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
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
                        i = iHashCode * 53;
                        iM8140b = ti5.m10058l(j, mh5Var).hashCode();
                        iHashCode = i + iM8140b;
                        break;
                    case 50:
                        i = iHashCode * 53;
                        iM8140b = ti5.m10058l(j, mh5Var).hashCode();
                        iHashCode = i + iM8140b;
                        break;
                }
            }
        }
        int i5 = this.f19688i;
        while (true) {
            int[] iArr = this.f19686g;
            if (i5 >= iArr.length) {
                return mh5Var.zzb.hashCode() + (iHashCode * 53);
            }
            int i6 = iArr[i5];
            if (!m11610C(mh5Var, 0, i6)) {
                iHashCode = ti5.m10058l(m11608A(i6) & 1048575, mh5Var).hashCode() + (iHashCode * 53);
            }
            i5++;
        }
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: f */
    public final void mo1979f(Object obj, byte[] bArr, int i, int i2, r85 r85Var) {
        m11616l(obj, bArr, i, i2, 0, r85Var);
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0379  */
    /* JADX WARN: Code duplicated, block: B:226:0x0571  */
    /* JADX WARN: Code duplicated, block: B:230:0x0581  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    @Override // p000.gi5
    /* JADX INFO: renamed from: g */
    public final int mo1980g(mh5 mh5Var) {
        int i;
        int iM11316H;
        int iM11315C;
        int iM11316H2;
        int iM11315C2;
        int iM11316H3;
        int iM11316H4;
        int iM11314B;
        int iM11316H5;
        int iMo7490b;
        int iM11316H6;
        int iM10907B;
        int iM11316H7;
        int size;
        int iM10937c0;
        int iM11316H8;
        int iM11316H9;
        int size2;
        int iM11316H10;
        int iM11316H11;
        int iM11316H12;
        int iM10907B2;
        int iM11316H13;
        int iM11315C3;
        int i2;
        int iM11604k;
        mh5 mh5Var2 = mh5Var;
        Unsafe unsafe = f19679k;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int iM10670w = 0;
        while (true) {
            int[] iArr = this.f19680a;
            if (i4 >= iArr.length) {
                return mh5Var2.zzb.m9222a() + iM10670w;
            }
            int iM11608A = m11608A(i4);
            int i6 = (267386880 & iM11608A) >>> 20;
            int i7 = iArr[i4];
            int i8 = iArr[i4 + 2];
            int i9 = i8 & 1048575;
            if (i6 <= 17) {
                if (i9 != i3) {
                    i5 = i9 == 1048575 ? 0 : unsafe.getInt(mh5Var2, i9);
                    i3 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j = iM11608A & 1048575;
            if (i6 >= ih5.f7222b.f7226a) {
                int i10 = ih5.f7223c.f7226a;
            }
            int iM11316H14 = 8;
            switch (i6) {
                case 0:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        iM10670w = vc4.m10670w(i7 << 3, 8, iM10670w);
                    }
                    i4 += 3;
                    break;
                case 1:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        iM10670w = vc4.m10670w(i7 << 3, 4, iM10670w);
                    }
                    mh5Var2 = mh5Var;
                    i4 += 3;
                    break;
                case 2:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        long j2 = unsafe.getLong(mh5Var2, j);
                        iM11316H = xj0.m11316H(i7 << 3);
                        iM11315C = xj0.m11315C(j2);
                        iM10907B = iM11315C + iM11316H;
                        iM10670w += iM10907B;
                    }
                    i4 += 3;
                    break;
                case 3:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        long j3 = unsafe.getLong(mh5Var2, j);
                        iM11316H = xj0.m11316H(i7 << 3);
                        iM11315C = xj0.m11315C(j3);
                        iM10907B = iM11315C + iM11316H;
                        iM10670w += iM10907B;
                    }
                    i4 += 3;
                    break;
                case 4:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        int i11 = unsafe.getInt(mh5Var2, j);
                        iM11316H2 = xj0.m11316H(i7 << 3);
                        iM11315C2 = xj0.m11315C(i11);
                        iM11314B = iM11315C2 + iM11316H2;
                        iM10670w += iM11314B;
                    }
                    i4 += 3;
                    break;
                case 5:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        iM10670w = vc4.m10670w(i7 << 3, 8, iM10670w);
                    }
                    mh5Var2 = mh5Var;
                    i4 += 3;
                    break;
                case 6:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        iM10670w = vc4.m10670w(i7 << 3, 4, iM10670w);
                    }
                    mh5Var2 = mh5Var;
                    i4 += 3;
                    break;
                case 7:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        iM10670w = vc4.m10670w(i7 << 3, 1, iM10670w);
                    }
                    mh5Var2 = mh5Var;
                    i4 += 3;
                    break;
                case 8:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(mh5Var2, j);
                        if (object instanceof xg5) {
                            iM11314B = xj0.m11314B(i7, (xg5) object);
                            iM10670w += iM11314B;
                        } else {
                            iM11316H3 = xj0.m11316H(i7 << 3);
                            int iM4196K = gk5.m4196K((String) object);
                            iM11316H4 = xj0.m11316H(iM4196K) + iM4196K;
                            i2 = iM11316H4 + iM11316H3;
                            iM10670w += i2;
                        }
                    }
                    i4 += 3;
                    break;
                case 9:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        Object object2 = unsafe.getObject(mh5Var2, j);
                        gi5 gi5VarM11613F = m11613F(i4);
                        iM11316H5 = xj0.m11316H(i7 << 3);
                        iMo7490b = ((sg5) object2).mo7490b(gi5VarM11613F);
                        iM11316H6 = xj0.m11316H(iMo7490b);
                        i2 = iM11316H6 + iMo7490b + iM11316H5;
                        iM10670w += i2;
                    }
                    i4 += 3;
                    break;
                case 10:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        iM11314B = xj0.m11314B(i7, (xg5) unsafe.getObject(mh5Var2, j));
                        iM10670w += iM11314B;
                    }
                    i4 += 3;
                    break;
                case 11:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        iM10670w = vc4.m10670w(unsafe.getInt(mh5Var2, j), xj0.m11316H(i7 << 3), iM10670w);
                    }
                    i4 += 3;
                    break;
                case 12:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        int i12 = unsafe.getInt(mh5Var2, j);
                        iM11316H2 = xj0.m11316H(i7 << 3);
                        iM11315C2 = xj0.m11315C(i12);
                        iM11314B = iM11315C2 + iM11316H2;
                        iM10670w += iM11314B;
                    }
                    i4 += 3;
                    break;
                case 13:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        iM10670w = vc4.m10670w(i7 << 3, 4, iM10670w);
                    }
                    mh5Var2 = mh5Var;
                    i4 += 3;
                    break;
                case 14:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        iM10670w = vc4.m10670w(i7 << 3, 8, iM10670w);
                    }
                    mh5Var2 = mh5Var;
                    i4 += 3;
                    break;
                case 15:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        int i13 = unsafe.getInt(mh5Var2, j);
                        iM11316H2 = xj0.m11316H(i7 << 3);
                        iM11315C2 = xj0.m11316H(xj0.m11318K(i13));
                        iM11314B = iM11315C2 + iM11316H2;
                        iM10670w += iM11314B;
                    }
                    i4 += 3;
                    break;
                case 16:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        long j4 = unsafe.getLong(mh5Var2, j);
                        iM11316H = xj0.m11316H(i7 << 3);
                        iM11315C = xj0.m11315C(xj0.m11317I(j4));
                        iM10907B = iM11315C + iM11316H;
                        iM10670w += iM10907B;
                    }
                    i4 += 3;
                    break;
                case 17:
                    if (m11623u(mh5Var2, i4, i3, i5, i)) {
                        iM10907B = w95.m10907B(i7, (sg5) unsafe.getObject(mh5Var2, j), m11613F(i4));
                        iM10670w += iM10907B;
                    }
                    i4 += 3;
                    break;
                case 18:
                    iM10907B = w95.m10922Q(i7, (List) unsafe.getObject(mh5Var2, j));
                    iM10670w += iM10907B;
                    i4 += 3;
                    break;
                case 19:
                    iM10907B = w95.m10920O(i7, (List) unsafe.getObject(mh5Var2, j));
                    iM10670w += iM10907B;
                    i4 += 3;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(mh5Var2, j);
                    if (list.size() == 0) {
                        iM11316H7 = 0;
                    } else {
                        iM11316H7 = (xj0.m11316H(i7 << 3) * list.size()) + w95.m10926U(list);
                    }
                    iM10670w += iM11316H7;
                    i4 += 3;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(mh5Var2, j);
                    size = list2.size();
                    if (size == 0) {
                        iM11316H7 = 0;
                    } else {
                        iM10937c0 = w95.m10937c0(list2);
                        iM11316H8 = xj0.m11316H(i7 << 3);
                        iM11316H7 = (iM11316H8 * size) + iM10937c0;
                    }
                    iM10670w += iM11316H7;
                    i4 += 3;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(mh5Var2, j);
                    size = list3.size();
                    if (size == 0) {
                        iM11316H7 = 0;
                    } else {
                        iM10937c0 = w95.m10924S(list3);
                        iM11316H8 = xj0.m11316H(i7 << 3);
                        iM11316H7 = (iM11316H8 * size) + iM10937c0;
                    }
                    iM10670w += iM11316H7;
                    i4 += 3;
                    break;
                case 23:
                    iM10907B = w95.m10922Q(i7, (List) unsafe.getObject(mh5Var2, j));
                    iM10670w += iM10907B;
                    i4 += 3;
                    break;
                case 24:
                    iM10907B = w95.m10920O(i7, (List) unsafe.getObject(mh5Var2, j));
                    iM10670w += iM10907B;
                    i4 += 3;
                    break;
                case 25:
                    int size3 = ((List) unsafe.getObject(mh5Var2, j)).size();
                    iM10670w += size3 == 0 ? 0 : (xj0.m11316H(i7 << 3) + 1) * size3;
                    i4 += 3;
                    break;
                case 26:
                    List list4 = (List) unsafe.getObject(mh5Var2, j);
                    int size4 = list4.size();
                    if (size4 == 0) {
                        iM11316H7 = 0;
                    } else {
                        iM11316H7 = xj0.m11316H(i7 << 3) * size4;
                        for (int i14 = 0; i14 < size4; i14++) {
                            Object obj = list4.get(i14);
                            int iMo372b = obj instanceof xg5 ? ((xg5) obj).mo372b() : gk5.m4196K((String) obj);
                            iM11316H7 = vc4.m10670w(iMo372b, iMo372b, iM11316H7);
                        }
                    }
                    iM10670w += iM11316H7;
                    i4 += 3;
                    break;
                case 27:
                    List list5 = (List) unsafe.getObject(mh5Var2, j);
                    gi5 gi5VarM11613F2 = m11613F(i4);
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iM11316H9 = 0;
                    } else {
                        iM11316H9 = xj0.m11316H(i7 << 3) * size5;
                        for (int i15 = 0; i15 < size5; i15++) {
                            int iMo7490b2 = ((sg5) list5.get(i15)).mo7490b(gi5VarM11613F2);
                            iM11316H9 = vc4.m10670w(iMo7490b2, iMo7490b2, iM11316H9);
                        }
                    }
                    iM10670w += iM11316H9;
                    i4 += 3;
                    break;
                case 28:
                    List list6 = (List) unsafe.getObject(mh5Var2, j);
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iM11316H7 = 0;
                    } else {
                        iM11316H7 = xj0.m11316H(i7 << 3) * size6;
                        for (int i16 = 0; i16 < list6.size(); i16++) {
                            int iMo372b2 = ((xg5) list6.get(i16)).mo372b();
                            iM11316H7 = vc4.m10670w(iMo372b2, iMo372b2, iM11316H7);
                        }
                    }
                    iM10670w += iM11316H7;
                    i4 += 3;
                    break;
                case 29:
                    List list7 = (List) unsafe.getObject(mh5Var2, j);
                    size = list7.size();
                    if (size == 0) {
                        iM11316H7 = 0;
                    } else {
                        iM10937c0 = w95.m10933a0(list7);
                        iM11316H8 = xj0.m11316H(i7 << 3);
                        iM11316H7 = (iM11316H8 * size) + iM10937c0;
                    }
                    iM10670w += iM11316H7;
                    i4 += 3;
                    break;
                case 30:
                    List list8 = (List) unsafe.getObject(mh5Var2, j);
                    size = list8.size();
                    if (size == 0) {
                        iM11316H7 = 0;
                    } else {
                        iM10937c0 = w95.m10915J(list8);
                        iM11316H8 = xj0.m11316H(i7 << 3);
                        iM11316H7 = (iM11316H8 * size) + iM10937c0;
                    }
                    iM10670w += iM11316H7;
                    i4 += 3;
                    break;
                case 31:
                    iM10907B = w95.m10920O(i7, (List) unsafe.getObject(mh5Var2, j));
                    iM10670w += iM10907B;
                    i4 += 3;
                    break;
                case 32:
                    iM10907B = w95.m10922Q(i7, (List) unsafe.getObject(mh5Var2, j));
                    iM10670w += iM10907B;
                    i4 += 3;
                    break;
                case 33:
                    List list9 = (List) unsafe.getObject(mh5Var2, j);
                    size = list9.size();
                    if (size == 0) {
                        iM11316H7 = 0;
                    } else {
                        iM10937c0 = w95.m10928W(list9);
                        iM11316H8 = xj0.m11316H(i7 << 3);
                        iM11316H7 = (iM11316H8 * size) + iM10937c0;
                    }
                    iM10670w += iM11316H7;
                    i4 += 3;
                    break;
                case 34:
                    List list10 = (List) unsafe.getObject(mh5Var2, j);
                    size = list10.size();
                    if (size == 0) {
                        iM11316H7 = 0;
                    } else {
                        iM10937c0 = w95.m10930Y(list10);
                        iM11316H8 = xj0.m11316H(i7 << 3);
                        iM11316H7 = (iM11316H8 * size) + iM10937c0;
                    }
                    iM10670w += iM11316H7;
                    i4 += 3;
                    break;
                case 35:
                    size2 = ((List) unsafe.getObject(mh5Var2, j)).size() << 3;
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case 36:
                    size2 = ((List) unsafe.getObject(mh5Var2, j)).size() << 2;
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case 37:
                    size2 = w95.m10926U((List) unsafe.getObject(mh5Var2, j));
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    size2 = w95.m10937c0((List) unsafe.getObject(mh5Var2, j));
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case 39:
                    size2 = w95.m10924S((List) unsafe.getObject(mh5Var2, j));
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case 40:
                    size2 = ((List) unsafe.getObject(mh5Var2, j)).size() << 3;
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    size2 = ((List) unsafe.getObject(mh5Var2, j)).size() << 2;
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case 42:
                    size2 = ((List) unsafe.getObject(mh5Var2, j)).size();
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case 43:
                    size2 = w95.m10933a0((List) unsafe.getObject(mh5Var2, j));
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    size2 = w95.m10915J((List) unsafe.getObject(mh5Var2, j));
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case 45:
                    size2 = ((List) unsafe.getObject(mh5Var2, j)).size() << 2;
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case 46:
                    size2 = ((List) unsafe.getObject(mh5Var2, j)).size() << 3;
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case 47:
                    size2 = w95.m10928W((List) unsafe.getObject(mh5Var2, j));
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                    size2 = w95.m10930Y((List) unsafe.getObject(mh5Var2, j));
                    if (size2 > 0) {
                        iM11316H10 = xj0.m11316H(i7 << 3);
                        iM11316H11 = xj0.m11316H(size2);
                        iM11316H12 = iM11316H11 + iM11316H10 + size2;
                        iM10670w += iM11316H12;
                    }
                    i4 += 3;
                    break;
                case 49:
                    List list11 = (List) unsafe.getObject(mh5Var2, j);
                    gi5 gi5VarM11613F3 = m11613F(i4);
                    int size7 = list11.size();
                    if (size7 == 0) {
                        iM10907B2 = 0;
                    } else {
                        iM10907B2 = 0;
                        for (int i17 = 0; i17 < size7; i17++) {
                            iM10907B2 += w95.m10907B(i7, (sg5) list11.get(i17), gi5VarM11613F3);
                        }
                    }
                    iM10670w += iM10907B2;
                    i4 += 3;
                    break;
                case 50:
                    xh5 xh5Var = (xh5) unsafe.getObject(mh5Var2, j);
                    if (m11614G(i4) != null) {
                        xh2.m11303i();
                        return 0;
                    }
                    if (xh5Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = xh5Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw new NoSuchMethodError();
                        }
                    }
                    i4 += 3;
                    break;
                case 51:
                    if (m11610C(mh5Var2, i7, i4)) {
                        iM11604k = i7 << 3;
                        iM10670w = vc4.m10670w(iM11604k, iM11316H14, iM10670w);
                    }
                    i4 += 3;
                    break;
                case 52:
                    if (m11610C(mh5Var2, i7, i4)) {
                        iM10670w = vc4.m10670w(i7 << 3, 4, iM10670w);
                    }
                    i4 += 3;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    if (m11610C(mh5Var2, i7, i4)) {
                        long jM11607w = m11607w(j, mh5Var2);
                        iM11316H3 = xj0.m11316H(i7 << 3);
                        iM11316H4 = xj0.m11315C(jM11607w);
                        i2 = iM11316H4 + iM11316H3;
                        iM10670w += i2;
                    }
                    i4 += 3;
                    break;
                case 54:
                    if (m11610C(mh5Var2, i7, i4)) {
                        long jM11607w2 = m11607w(j, mh5Var2);
                        iM11316H3 = xj0.m11316H(i7 << 3);
                        iM11316H4 = xj0.m11315C(jM11607w2);
                        i2 = iM11316H4 + iM11316H3;
                        iM10670w += i2;
                    }
                    i4 += 3;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    if (m11610C(mh5Var2, i7, i4)) {
                        int iM11604k2 = m11604k(j, mh5Var2);
                        iM11316H13 = xj0.m11316H(i7 << 3);
                        iM11315C3 = xj0.m11315C(iM11604k2);
                        iM10907B = iM11315C3 + iM11316H13;
                        iM10670w += iM10907B;
                    }
                    i4 += 3;
                    break;
                case 56:
                    if (m11610C(mh5Var2, i7, i4)) {
                        iM11604k = i7 << 3;
                        iM10670w = vc4.m10670w(iM11604k, iM11316H14, iM10670w);
                    }
                    i4 += 3;
                    break;
                case 57:
                    if (m11610C(mh5Var2, i7, i4)) {
                        iM10670w = vc4.m10670w(i7 << 3, 4, iM10670w);
                    }
                    i4 += 3;
                    break;
                case 58:
                    if (m11610C(mh5Var2, i7, i4)) {
                        iM10670w = vc4.m10670w(i7 << 3, 1, iM10670w);
                    }
                    i4 += 3;
                    break;
                case 59:
                    if (m11610C(mh5Var2, i7, i4)) {
                        Object object3 = unsafe.getObject(mh5Var2, j);
                        if (object3 instanceof xg5) {
                            iM10907B = xj0.m11314B(i7, (xg5) object3);
                            iM10670w += iM10907B;
                        } else {
                            int iM11316H15 = xj0.m11316H(i7 << 3);
                            int iM4196K2 = gk5.m4196K((String) object3);
                            iM11316H12 = xj0.m11316H(iM4196K2) + iM4196K2 + iM11316H15;
                            iM10670w += iM11316H12;
                        }
                    }
                    i4 += 3;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    if (m11610C(mh5Var2, i7, i4)) {
                        Object object4 = unsafe.getObject(mh5Var2, j);
                        gi5 gi5VarM11613F4 = m11613F(i4);
                        iM11316H5 = xj0.m11316H(i7 << 3);
                        iMo7490b = ((sg5) object4).mo7490b(gi5VarM11613F4);
                        iM11316H6 = xj0.m11316H(iMo7490b);
                        i2 = iM11316H6 + iMo7490b + iM11316H5;
                        iM10670w += i2;
                    }
                    i4 += 3;
                    break;
                case 61:
                    if (m11610C(mh5Var2, i7, i4)) {
                        iM10907B = xj0.m11314B(i7, (xg5) unsafe.getObject(mh5Var2, j));
                        iM10670w += iM10907B;
                    }
                    i4 += 3;
                    break;
                case 62:
                    if (m11610C(mh5Var2, i7, i4)) {
                        iM11604k = m11604k(j, mh5Var2);
                        iM11316H14 = xj0.m11316H(i7 << 3);
                        iM10670w = vc4.m10670w(iM11604k, iM11316H14, iM10670w);
                    }
                    i4 += 3;
                    break;
                case 63:
                    if (m11610C(mh5Var2, i7, i4)) {
                        int iM11604k3 = m11604k(j, mh5Var2);
                        iM11316H13 = xj0.m11316H(i7 << 3);
                        iM11315C3 = xj0.m11315C(iM11604k3);
                        iM10907B = iM11315C3 + iM11316H13;
                        iM10670w += iM10907B;
                    }
                    i4 += 3;
                    break;
                case 64:
                    if (m11610C(mh5Var2, i7, i4)) {
                        iM10670w = vc4.m10670w(i7 << 3, 4, iM10670w);
                    }
                    i4 += 3;
                    break;
                case 65:
                    if (m11610C(mh5Var2, i7, i4)) {
                        iM11604k = i7 << 3;
                        iM10670w = vc4.m10670w(iM11604k, iM11316H14, iM10670w);
                    }
                    i4 += 3;
                    break;
                case 66:
                    if (m11610C(mh5Var2, i7, i4)) {
                        int iM11604k4 = m11604k(j, mh5Var2);
                        iM11316H13 = xj0.m11316H(i7 << 3);
                        iM11315C3 = xj0.m11316H(xj0.m11318K(iM11604k4));
                        iM10907B = iM11315C3 + iM11316H13;
                        iM10670w += iM10907B;
                    }
                    i4 += 3;
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (m11610C(mh5Var2, i7, i4)) {
                        long jM11607w3 = m11607w(j, mh5Var2);
                        iM11316H3 = xj0.m11316H(i7 << 3);
                        iM11316H4 = xj0.m11315C(xj0.m11317I(jM11607w3));
                        i2 = iM11316H4 + iM11316H3;
                        iM10670w += i2;
                    }
                    i4 += 3;
                    break;
                case 68:
                    if (m11610C(mh5Var2, i7, i4)) {
                        iM10907B = w95.m10907B(i7, (sg5) unsafe.getObject(mh5Var2, j), m11613F(i4));
                        iM10670w += iM10907B;
                    }
                    i4 += 3;
                    break;
                default:
                    i4 += 3;
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    @Override // p000.gi5
    /* JADX INFO: renamed from: h */
    public final void mo1981h(Object obj, Object obj2) {
        Object obj3;
        m11602H(obj);
        byte[] bArr = oh5.f11836a;
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f19680a;
            if (i >= iArr.length) {
                w95.m10911F(obj, obj2);
                return;
            }
            int iM11608A = m11608A(i);
            long j = 1048575 & iM11608A;
            int i2 = iArr[i];
            switch ((iM11608A & 267386880) >>> 20) {
                case 0:
                    if (!m11609B(i, obj2)) {
                        obj3 = obj;
                    } else {
                        si5 si5Var = ti5.f16133c;
                        obj3 = obj;
                        si5Var.mo9517b(obj3, j, si5Var.mo9516a(obj2, j));
                        m11625x(i, obj3);
                    }
                    break;
                case 1:
                    if (m11609B(i, obj2)) {
                        si5 si5Var2 = ti5.f16133c;
                        si5Var2.mo9518c(obj, j, si5Var2.mo9520g(obj2, j));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m11609B(i, obj2)) {
                        ti5.m10049c(obj, j, ti5.f16133c.m9849j(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m11609B(i, obj2)) {
                        ti5.m10049c(obj, j, ti5.f16133c.m9849j(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m11609B(i, obj2)) {
                        ti5.m10048b(obj, j, ti5.f16133c.m9848i(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m11609B(i, obj2)) {
                        ti5.m10049c(obj, j, ti5.f16133c.m9849j(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m11609B(i, obj2)) {
                        ti5.m10048b(obj, j, ti5.f16133c.m9848i(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m11609B(i, obj2)) {
                        si5 si5Var3 = ti5.f16133c;
                        si5Var3.mo9519f(obj, j, si5Var3.mo9521h(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m11609B(i, obj2)) {
                        ti5.m10050d(obj, j, ti5.m10058l(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m11622t(obj, obj2, i);
                    obj3 = obj;
                    break;
                case 10:
                    if (m11609B(i, obj2)) {
                        ti5.m10050d(obj, j, ti5.m10058l(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m11609B(i, obj2)) {
                        ti5.m10048b(obj, j, ti5.f16133c.m9848i(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m11609B(i, obj2)) {
                        ti5.m10048b(obj, j, ti5.f16133c.m9848i(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m11609B(i, obj2)) {
                        ti5.m10048b(obj, j, ti5.f16133c.m9848i(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m11609B(i, obj2)) {
                        ti5.m10049c(obj, j, ti5.f16133c.m9849j(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m11609B(i, obj2)) {
                        ti5.m10048b(obj, j, ti5.f16133c.m9848i(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m11609B(i, obj2)) {
                        ti5.m10049c(obj, j, ti5.f16133c.m9849j(j, obj2));
                        m11625x(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m11622t(obj, obj2, i);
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
                    ph5 ph5VarM3415b = (ph5) ti5.m10058l(j, obj);
                    ph5 ph5Var = (ph5) ti5.m10058l(j, obj2);
                    int i3 = ((ei5) ph5VarM3415b).f4425c;
                    int i4 = ((ei5) ph5Var).f4425c;
                    if (i3 > 0 && i4 > 0) {
                        if (!((ei5) ph5VarM3415b).f4423a) {
                            ph5VarM3415b = ((ei5) ph5VarM3415b).m3415b(i4 + i3);
                        }
                        ((ei5) ph5VarM3415b).addAll(ph5Var);
                    }
                    if (i3 > 0) {
                        ph5Var = ph5VarM3415b;
                    }
                    ti5.m10050d(obj, j, ph5Var);
                    obj3 = obj;
                    break;
                case 50:
                    ti5.m10050d(obj, j, oq4.m8586Z(ti5.m10058l(j, obj), ti5.m10058l(j, obj2)));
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
                    if (m11610C(obj2, i2, i)) {
                        ti5.m10050d(obj, j, ti5.m10058l(j, obj2));
                        m11627z(obj, i2, i);
                    }
                    obj3 = obj;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    m11626y(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (m11610C(obj2, i2, i)) {
                        ti5.m10050d(obj, j, ti5.m10058l(j, obj2));
                        m11627z(obj, i2, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m11626y(i, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:135:0x05d0 A[LOOP:5: B:134:0x05ce->B:135:0x05d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x05da  */
    @Override // p000.gi5
    /* JADX INFO: renamed from: i */
    public final void mo1982i(Object obj, a10 a10Var, hh5 hh5Var) {
        int[] iArr = this.f19686g;
        int i = this.f19688i;
        int i2 = this.f19687h;
        byte[] bArr = oh5.f11836a;
        hh5Var.getClass();
        m11602H(obj);
        qi5 qi5VarM6377A = null;
        while (true) {
            try {
                int iM50f0 = a10Var.m50f0();
                int iM11615j = (iM50f0 < this.f19682c || iM50f0 > this.f19683d) ? -1 : m11615j(iM50f0, 0);
                if (iM11615j >= 0) {
                    int iM11608A = m11608A(iM11615j);
                    boolean z = true;
                    switch ((267386880 & iM11608A) >>> 20) {
                        case 0:
                            a10Var.m44c0(1);
                            ti5.f16133c.mo9517b(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1487l());
                            m11625x(iM11615j, obj);
                            continue;
                        case 1:
                            a10Var.m44c0(5);
                            ti5.f16133c.mo9518c(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1489p());
                            m11625x(iM11615j, obj);
                            continue;
                        case 2:
                            a10Var.m44c0(0);
                            ti5.m10049c(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1472K());
                            m11625x(iM11615j, obj);
                            continue;
                        case 3:
                            a10Var.m44c0(0);
                            ti5.m10049c(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1475S());
                            m11625x(iM11615j, obj);
                            continue;
                        case 4:
                            a10Var.m44c0(0);
                            ti5.m10048b(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1466A());
                            m11625x(iM11615j, obj);
                            continue;
                        case 5:
                            a10Var.m44c0(1);
                            ti5.m10049c(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1471I());
                            m11625x(iM11615j, obj);
                            continue;
                        case 6:
                            a10Var.m44c0(5);
                            ti5.m10048b(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1495z());
                            m11625x(iM11615j, obj);
                            continue;
                        case 7:
                            a10Var.m44c0(0);
                            ti5.f16133c.mo9519f(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1480d0());
                            m11625x(iM11615j, obj);
                            continue;
                        case 8:
                            m11619q(iM11608A, a10Var, obj);
                            m11625x(iM11615j, obj);
                            continue;
                        case 9:
                            Object obj2 = (sg5) m11617m(iM11615j, obj);
                            gi5 gi5VarM11613F = m11613F(iM11615j);
                            a10Var.m44c0(2);
                            a10Var.m56i0(obj2, gi5VarM11613F, hh5Var);
                            m11624v(iM11615j, obj, obj2);
                            continue;
                        case 10:
                            ti5.m10050d(obj, iM11608A & 1048575, a10Var.m82v0());
                            m11625x(iM11615j, obj);
                            continue;
                        case 11:
                            a10Var.m44c0(0);
                            ti5.m10048b(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1470H());
                            m11625x(iM11615j, obj);
                            continue;
                        case 12:
                            a10Var.m44c0(0);
                            int iMo1493w = ((y85) a10Var.f24e).mo1493w();
                            m11612E(iM11615j);
                            ti5.m10048b(obj, iM11608A & 1048575, iMo1493w);
                            m11625x(iM11615j, obj);
                            continue;
                        case 13:
                            a10Var.m44c0(5);
                            ti5.m10048b(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1467C());
                            m11625x(iM11615j, obj);
                            continue;
                        case 14:
                            a10Var.m44c0(1);
                            ti5.m10049c(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1473N());
                            m11625x(iM11615j, obj);
                            continue;
                        case 15:
                            a10Var.m44c0(0);
                            ti5.m10048b(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1468E());
                            m11625x(iM11615j, obj);
                            continue;
                        case 16:
                            a10Var.m44c0(0);
                            ti5.m10049c(obj, iM11608A & 1048575, ((y85) a10Var.f24e).mo1474P());
                            m11625x(iM11615j, obj);
                            continue;
                        case 17:
                            Object obj3 = (sg5) m11617m(iM11615j, obj);
                            gi5 gi5VarM11613F2 = m11613F(iM11615j);
                            a10Var.m44c0(3);
                            a10Var.m52g0(obj3, gi5VarM11613F2, hh5Var);
                            m11624v(iM11615j, obj, obj3);
                            continue;
                        case 18:
                            a10Var.m54h0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 19:
                            a10Var.m64m0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 20:
                            a10Var.m68o0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 21:
                            a10Var.m88y0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 22:
                            a10Var.m66n0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 23:
                            a10Var.m62l0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 24:
                            a10Var.m60k0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 25:
                            a10Var.m37Y(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 26:
                            if ((536870912 & iM11608A) == 0) {
                                z = false;
                            }
                            if (!z) {
                                a10Var.m78t0(ym4.m11683P(iM11608A & 1048575, obj));
                                continue;
                            } else {
                                a10Var.m80u0(ym4.m11683P(iM11608A & 1048575, obj));
                            }
                            break;
                        case 27:
                            a10Var.m48e0(ym4.m11683P(iM11608A & 1048575, obj), m11613F(iM11615j), hh5Var);
                            continue;
                        case 28:
                            a10Var.m46d0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 29:
                            a10Var.m84w0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 30:
                            a10Var.m58j0(ym4.m11683P(iM11608A & 1048575, obj));
                            m11612E(iM11615j);
                            continue;
                        case 31:
                            a10Var.m70p0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 32:
                            a10Var.m72q0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 33:
                            a10Var.m74r0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 34:
                            a10Var.m76s0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 35:
                            a10Var.m54h0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 36:
                            a10Var.m64m0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 37:
                            a10Var.m68o0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                            a10Var.m88y0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 39:
                            a10Var.m66n0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 40:
                            a10Var.m62l0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                            a10Var.m60k0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 42:
                            a10Var.m37Y(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 43:
                            a10Var.m84w0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                            a10Var.m58j0(ym4.m11683P(iM11608A & 1048575, obj));
                            m11612E(iM11615j);
                            continue;
                        case 45:
                            a10Var.m70p0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 46:
                            a10Var.m72q0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 47:
                            a10Var.m74r0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                            a10Var.m76s0(ym4.m11683P(iM11608A & 1048575, obj));
                            continue;
                        case 49:
                            a10Var.m38Z(ym4.m11683P(iM11608A & 1048575, obj), m11613F(iM11615j), hh5Var);
                            continue;
                        case 50:
                            Object objM11614G = m11614G(iM11615j);
                            long jM11608A = m11608A(iM11615j) & 1048575;
                            Object objM10058l = ti5.m10058l(jM11608A, obj);
                            if (objM10058l == null) {
                                objM10058l = xh5.f18986b.m11312c();
                                ti5.m10050d(obj, jM11608A, objM10058l);
                            } else if (!((xh5) objM10058l).f18987a) {
                                xh5 xh5VarM11312c = xh5.f18986b.m11312c();
                                oq4.m8586Z(xh5VarM11312c, objM10058l);
                                ti5.m10050d(obj, jM11608A, xh5VarM11312c);
                                objM10058l = xh5VarM11312c;
                            }
                            oq4.m8597f0(objM10058l);
                            if (objM11614G != null) {
                                throw new ClassCastException();
                            }
                            throw new NoSuchMethodError();
                        case 51:
                            a10Var.m44c0(1);
                            ti5.m10050d(obj, iM11608A & 1048575, Double.valueOf(((y85) a10Var.f24e).mo1487l()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 52:
                            a10Var.m44c0(5);
                            ti5.m10050d(obj, iM11608A & 1048575, Float.valueOf(((y85) a10Var.f24e).mo1489p()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                            a10Var.m44c0(0);
                            ti5.m10050d(obj, iM11608A & 1048575, Long.valueOf(((y85) a10Var.f24e).mo1472K()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 54:
                            a10Var.m44c0(0);
                            ti5.m10050d(obj, iM11608A & 1048575, Long.valueOf(((y85) a10Var.f24e).mo1475S()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                            a10Var.m44c0(0);
                            ti5.m10050d(obj, iM11608A & 1048575, Integer.valueOf(((y85) a10Var.f24e).mo1466A()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 56:
                            a10Var.m44c0(1);
                            ti5.m10050d(obj, iM11608A & 1048575, Long.valueOf(((y85) a10Var.f24e).mo1471I()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 57:
                            a10Var.m44c0(5);
                            ti5.m10050d(obj, iM11608A & 1048575, Integer.valueOf(((y85) a10Var.f24e).mo1495z()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 58:
                            a10Var.m44c0(0);
                            ti5.m10050d(obj, iM11608A & 1048575, Boolean.valueOf(((y85) a10Var.f24e).mo1480d0()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 59:
                            m11619q(iM11608A, a10Var, obj);
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                            Object obj4 = (sg5) m11618n(obj, iM50f0, iM11615j);
                            gi5 gi5VarM11613F3 = m11613F(iM11615j);
                            a10Var.m44c0(2);
                            a10Var.m56i0(obj4, gi5VarM11613F3, hh5Var);
                            m11620r(obj, iM50f0, iM11615j, obj4);
                            continue;
                        case 61:
                            ti5.m10050d(obj, iM11608A & 1048575, a10Var.m82v0());
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 62:
                            a10Var.m44c0(0);
                            ti5.m10050d(obj, iM11608A & 1048575, Integer.valueOf(((y85) a10Var.f24e).mo1470H()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 63:
                            a10Var.m44c0(0);
                            int iMo1493w2 = ((y85) a10Var.f24e).mo1493w();
                            m11612E(iM11615j);
                            ti5.m10050d(obj, iM11608A & 1048575, Integer.valueOf(iMo1493w2));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 64:
                            a10Var.m44c0(5);
                            ti5.m10050d(obj, iM11608A & 1048575, Integer.valueOf(((y85) a10Var.f24e).mo1467C()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 65:
                            a10Var.m44c0(1);
                            ti5.m10050d(obj, iM11608A & 1048575, Long.valueOf(((y85) a10Var.f24e).mo1473N()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 66:
                            a10Var.m44c0(0);
                            ti5.m10050d(obj, iM11608A & 1048575, Integer.valueOf(((y85) a10Var.f24e).mo1468E()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                            a10Var.m44c0(0);
                            ti5.m10050d(obj, iM11608A & 1048575, Long.valueOf(((y85) a10Var.f24e).mo1474P()));
                            m11627z(obj, iM50f0, iM11615j);
                            continue;
                        case 68:
                            Object obj5 = (sg5) m11618n(obj, iM50f0, iM11615j);
                            gi5 gi5VarM11613F4 = m11613F(iM11615j);
                            a10Var.m44c0(3);
                            a10Var.m52g0(obj5, gi5VarM11613F4, hh5Var);
                            m11620r(obj, iM50f0, iM11615j, obj5);
                            continue;
                        default:
                            if (qi5VarM6377A == null) {
                                try {
                                    qi5VarM6377A = jc4.m6377A(obj);
                                } catch (vh5 unused) {
                                    if (qi5VarM6377A == null) {
                                        qi5VarM6377A = jc4.m6377A(obj);
                                    }
                                    if (!jc4.m6379z(0, a10Var, qi5VarM6377A)) {
                                        while (i2 < i) {
                                            m11621s(obj, iArr[i2], qi5VarM6377A);
                                            i2++;
                                        }
                                        if (qi5VarM6377A != null) {
                                            ((mh5) obj).zzb = qi5VarM6377A;
                                            return;
                                        }
                                        return;
                                    }
                                }
                                break;
                            }
                            if (!jc4.m6379z(0, a10Var, qi5VarM6377A)) {
                                while (i2 < i) {
                                    m11621s(obj, iArr[i2], qi5VarM6377A);
                                    i2++;
                                }
                                if (qi5VarM6377A != null) {
                                    ((mh5) obj).zzb = qi5VarM6377A;
                                    return;
                                }
                                return;
                            }
                            break;
                            break;
                    }
                    while (i2 < i) {
                        m11621s(obj, iArr[i2], qi5VarM6377A);
                        i2++;
                    }
                    if (qi5VarM6377A != null) {
                        ((mh5) obj).zzb = qi5VarM6377A;
                    }
                    throw th;
                }
                if (iM50f0 == Integer.MAX_VALUE) {
                    while (i2 < i) {
                        m11621s(obj, iArr[i2], qi5VarM6377A);
                        i2++;
                    }
                    if (qi5VarM6377A != null) {
                        ((mh5) obj).zzb = qi5VarM6377A;
                        return;
                    }
                    return;
                }
                if (qi5VarM6377A == null) {
                    qi5VarM6377A = jc4.m6377A(obj);
                }
                if (!jc4.m6379z(0, a10Var, qi5VarM6377A)) {
                    while (i2 < i) {
                        m11621s(obj, iArr[i2], qi5VarM6377A);
                        i2++;
                    }
                    if (qi5VarM6377A != null) {
                        ((mh5) obj).zzb = qi5VarM6377A;
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                while (i2 < i) {
                    m11621s(obj, iArr[i2], qi5VarM6377A);
                    i2++;
                }
                if (qi5VarM6377A != null) {
                    ((mh5) obj).zzb = qi5VarM6377A;
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m11615j(int i, int i2) {
        int[] iArr = this.f19680a;
        int length = (iArr.length / 3) - 1;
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

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 28161. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: l */
    public final int m11616l(java.lang.Object r33, byte[] r34, int r35, int r36, int r37, p000.r85 r38) {
        /*
            Method dump skipped, instruction units count: 2816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.yh5.m11616l(java.lang.Object, byte[], int, int, int, r85):int");
    }

    /* JADX INFO: renamed from: m */
    public final Object m11617m(int i, Object obj) {
        gi5 gi5VarM11613F = m11613F(i);
        long jM11608A = m11608A(i) & 1048575;
        if (!m11609B(i, obj)) {
            return gi5VarM11613F.zza();
        }
        Object object = f19679k.getObject(obj, jM11608A);
        if (m11603I(object)) {
            return object;
        }
        mh5 mh5VarZza = gi5VarM11613F.zza();
        if (object != null) {
            gi5VarM11613F.mo1981h(mh5VarZza, object);
        }
        return mh5VarZza;
    }

    /* JADX INFO: renamed from: n */
    public final Object m11618n(Object obj, int i, int i2) {
        gi5 gi5VarM11613F = m11613F(i2);
        if (!m11610C(obj, i, i2)) {
            return gi5VarM11613F.zza();
        }
        Object object = f19679k.getObject(obj, m11608A(i2) & 1048575);
        if (m11603I(object)) {
            return object;
        }
        mh5 mh5VarZza = gi5VarM11613F.zza();
        if (object != null) {
            gi5VarM11613F.mo1981h(mh5VarZza, object);
        }
        return mh5VarZza;
    }

    /* JADX INFO: renamed from: q */
    public final void m11619q(int i, a10 a10Var, Object obj) {
        if ((536870912 & i) != 0) {
            a10Var.m44c0(2);
            ti5.m10050d(obj, i & 1048575, ((y85) a10Var.f24e).mo1478Y());
        } else if (!this.f19685f) {
            ti5.m10050d(obj, i & 1048575, a10Var.m82v0());
        } else {
            a10Var.m44c0(2);
            ti5.m10050d(obj, i & 1048575, ((y85) a10Var.f24e).mo1477W());
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m11620r(Object obj, int i, int i2, Object obj2) {
        f19679k.putObject(obj, m11608A(i2) & 1048575, obj2);
        m11627z(obj, i, i2);
    }

    /* JADX INFO: renamed from: s */
    public final void m11621s(Object obj, int i, Object obj2) {
        int i2 = this.f19680a[i];
        if (ti5.m10058l(m11608A(i) & 1048575, obj) == null) {
            return;
        }
        m11612E(i);
    }

    /* JADX INFO: renamed from: t */
    public final void m11622t(Object obj, Object obj2, int i) {
        if (m11609B(i, obj2)) {
            long jM11608A = m11608A(i) & 1048575;
            Unsafe unsafe = f19679k;
            Object object = unsafe.getObject(obj2, jM11608A);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f19680a[i] + " is present but null: " + String.valueOf(obj2));
            }
            gi5 gi5VarM11613F = m11613F(i);
            if (!m11609B(i, obj)) {
                if (m11603I(object)) {
                    mh5 mh5VarZza = gi5VarM11613F.zza();
                    gi5VarM11613F.mo1981h(mh5VarZza, object);
                    unsafe.putObject(obj, jM11608A, mh5VarZza);
                } else {
                    unsafe.putObject(obj, jM11608A, object);
                }
                m11625x(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM11608A);
            if (!m11603I(object2)) {
                mh5 mh5VarZza2 = gi5VarM11613F.zza();
                gi5VarM11613F.mo1981h(mh5VarZza2, object2);
                unsafe.putObject(obj, jM11608A, mh5VarZza2);
                object2 = mh5VarZza2;
            }
            gi5VarM11613F.mo1981h(object2, object);
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m11623u(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return m11609B(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX INFO: renamed from: v */
    public final void m11624v(int i, Object obj, Object obj2) {
        f19679k.putObject(obj, m11608A(i) & 1048575, obj2);
        m11625x(i, obj);
    }

    /* JADX INFO: renamed from: x */
    public final void m11625x(int i, Object obj) {
        int i2 = this.f19680a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        ti5.m10048b(obj, j, (1 << (i2 >>> 20)) | ti5.f16133c.m9848i(j, obj));
    }

    /* JADX INFO: renamed from: y */
    public final void m11626y(int i, Object obj, Object obj2) {
        int[] iArr = this.f19680a;
        int i2 = iArr[i];
        if (m11610C(obj2, i2, i)) {
            long jM11608A = m11608A(i) & 1048575;
            Unsafe unsafe = f19679k;
            Object object = unsafe.getObject(obj2, jM11608A);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + String.valueOf(obj2));
            }
            gi5 gi5VarM11613F = m11613F(i);
            if (!m11610C(obj, i2, i)) {
                if (m11603I(object)) {
                    mh5 mh5VarZza = gi5VarM11613F.zza();
                    gi5VarM11613F.mo1981h(mh5VarZza, object);
                    unsafe.putObject(obj, jM11608A, mh5VarZza);
                } else {
                    unsafe.putObject(obj, jM11608A, object);
                }
                m11627z(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM11608A);
            if (!m11603I(object2)) {
                mh5 mh5VarZza2 = gi5VarM11613F.zza();
                gi5VarM11613F.mo1981h(mh5VarZza2, object2);
                unsafe.putObject(obj, jM11608A, mh5VarZza2);
                object2 = mh5VarZza2;
            }
            gi5VarM11613F.mo1981h(object2, object);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m11627z(Object obj, int i, int i2) {
        ti5.m10048b(obj, this.f19680a[i2 + 2] & 1048575, i);
    }

    @Override // p000.gi5
    public final mh5 zza() {
        return ((mh5) this.f19684e).m7494p();
    }
}
