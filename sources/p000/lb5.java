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
public final class lb5 implements yb5 {

    /* JADX INFO: renamed from: k */
    public static final int[] f9774k = new int[0];

    /* JADX INFO: renamed from: l */
    public static final Unsafe f9775l = mc5.m7462l();

    /* JADX INFO: renamed from: a */
    public final int[] f9776a;

    /* JADX INFO: renamed from: b */
    public final Object[] f9777b;

    /* JADX INFO: renamed from: c */
    public final int f9778c;

    /* JADX INFO: renamed from: d */
    public final int f9779d;

    /* JADX INFO: renamed from: e */
    public final o85 f9780e;

    /* JADX INFO: renamed from: f */
    public final boolean f9781f;

    /* JADX INFO: renamed from: g */
    public final int[] f9782g;

    /* JADX INFO: renamed from: h */
    public final int f9783h;

    /* JADX INFO: renamed from: i */
    public final int f9784i;

    /* JADX INFO: renamed from: j */
    public final xp0 f9785j;

    public lb5(int[] iArr, Object[] objArr, int i, int i2, o85 o85Var, int[] iArr2, int i3, int i4, xp0 xp0Var, dl4 dl4Var) {
        this.f9776a = iArr;
        this.f9777b = objArr;
        this.f9778c = i;
        this.f9779d = i2;
        this.f9781f = o85Var instanceof aa5;
        this.f9782g = iArr2;
        this.f9783h = i3;
        this.f9784i = i4;
        this.f9785j = xp0Var;
        this.f9780e = o85Var;
    }

    /* JADX INFO: renamed from: j */
    public static int m7141j(int i) {
        return (i >>> 20) & 255;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m7142k(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof aa5) {
            return ((aa5) obj).m278g();
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static void m7143l(Object obj) {
        if (m7142k(obj)) {
            return;
        }
        C0522cg.m1952l("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    /* JADX INFO: renamed from: m */
    public static int m7144m(long j, Object obj) {
        return ((Integer) mc5.m7459i(j, obj)).intValue();
    }

    /* JADX INFO: renamed from: n */
    public static long m7145n(long j, Object obj) {
        return ((Long) mc5.m7459i(j, obj)).longValue();
    }

    /* JADX INFO: renamed from: v */
    public static final int m7146v(byte[] bArr, int i, int i2, sc5 sc5Var, Class cls, r85 r85Var) throws pa5 {
        sc5 sc5Var2 = sc5.f15359c;
        switch (sc5Var.ordinal()) {
            case 0:
                int i3 = i + 8;
                r85Var.f14655c = Double.valueOf(Double.longBitsToDouble(rl5.m9574K(i, bArr)));
                return i3;
            case 1:
                int i4 = i + 4;
                r85Var.f14655c = Float.valueOf(Float.intBitsToFloat(rl5.m9573J(i, bArr)));
                return i4;
            case 2:
            case 3:
                int iM9572I = rl5.m9572I(bArr, i, r85Var);
                r85Var.f14655c = Long.valueOf(r85Var.f14654b);
                return iM9572I;
            case 4:
            case 12:
            case 13:
                int iM9567D = rl5.m9567D(bArr, i, r85Var);
                r85Var.f14655c = Integer.valueOf(r85Var.f14653a);
                return iM9567D;
            case 5:
            case 15:
                int i5 = i + 8;
                r85Var.f14655c = Long.valueOf(rl5.m9574K(i, bArr));
                return i5;
            case 6:
            case 14:
                int i6 = i + 4;
                r85Var.f14655c = Integer.valueOf(rl5.m9573J(i, bArr));
                return i6;
            case 7:
                int iM9572I2 = rl5.m9572I(bArr, i, r85Var);
                r85Var.f14655c = Boolean.valueOf(r85Var.f14654b != 0);
                return iM9572I2;
            case 8:
                return rl5.m9576M(bArr, i, r85Var);
            case 9:
            default:
                gu0.m4315f("unsupported field type.");
                return 0;
            case 10:
                yb5 yb5VarM10008a = tb5.f16027c.m10008a(cls);
                aa5 aa5VarZza = yb5VarM10008a.zza();
                int iM9579P = rl5.m9579P(aa5VarZza, yb5VarM10008a, bArr, i, i2, r85Var);
                yb5VarM10008a.mo7166h(aa5VarZza);
                r85Var.f14655c = aa5VarZza;
                return iM9579P;
            case 11:
                return rl5.m9578O(bArr, i, r85Var);
            case 16:
                int iM9567D2 = rl5.m9567D(bArr, i, r85Var);
                r85Var.f14655c = Integer.valueOf(y85.m11535j(r85Var.f14653a));
                return iM9567D2;
            case 17:
                int iM9572I3 = rl5.m9572I(bArr, i, r85Var);
                r85Var.f14655c = Long.valueOf(y85.m11536k(r85Var.f14654b));
                return iM9572I3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0262  */
    /* JADX WARN: Code duplicated, block: B:125:0x0265  */
    /* JADX WARN: Code duplicated, block: B:128:0x0284  */
    /* JADX WARN: Code duplicated, block: B:129:0x0287  */
    /* JADX WARN: Code duplicated, block: B:169:0x0354  */
    /* JADX WARN: Code duplicated, block: B:184:0x03ab  */
    /* JADX INFO: renamed from: x */
    public static lb5 m7147x(wb5 wb5Var, xp0 xp0Var, dl4 dl4Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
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
        Object[] objArr;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i18;
        int i19;
        int i20;
        int i21;
        Field fieldM7148y;
        int i22;
        char cCharAt8;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldM7148y2;
        int i28;
        Object obj2;
        Field fieldM7148y3;
        int i29;
        char cCharAt9;
        int i30;
        char cCharAt10;
        int i31;
        char cCharAt11;
        int i32;
        char cCharAt12;
        if (!(wb5Var instanceof wb5)) {
            xh2.m11303i();
            return null;
        }
        String str = wb5Var.f18208b;
        int length = str.length();
        int i33 = 55296;
        if (str.charAt(0) >= 55296) {
            int i34 = 1;
            while (true) {
                i = i34 + 1;
                if (str.charAt(i34) < 55296) {
                    break;
                }
                i34 = i;
            }
        } else {
            i = 1;
        }
        int i35 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i36 = iCharAt2 & 8191;
            int i37 = 13;
            while (true) {
                i32 = i35 + 1;
                cCharAt12 = str.charAt(i35);
                if (cCharAt12 < 55296) {
                    break;
                }
                i36 |= (cCharAt12 & 8191) << i37;
                i37 += 13;
                i35 = i32;
            }
            iCharAt2 = i36 | (cCharAt12 << i37);
            i35 = i32;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = f9774k;
            i4 = 0;
        } else {
            int i38 = i35 + 1;
            int iCharAt3 = str.charAt(i35);
            if (iCharAt3 >= 55296) {
                int i39 = iCharAt3 & 8191;
                int i40 = 13;
                while (true) {
                    i15 = i38 + 1;
                    cCharAt7 = str.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i15;
                }
                iCharAt3 = i39 | (cCharAt7 << i40);
                i38 = i15;
            }
            int i41 = i38 + 1;
            int iCharAt4 = str.charAt(i38);
            if (iCharAt4 >= 55296) {
                int i42 = iCharAt4 & 8191;
                int i43 = 13;
                while (true) {
                    i14 = i41 + 1;
                    cCharAt6 = str.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i14;
                }
                iCharAt4 = i42 | (cCharAt6 << i43);
                i41 = i14;
            }
            int i44 = i41 + 1;
            int iCharAt5 = str.charAt(i41);
            if (iCharAt5 >= 55296) {
                int i45 = iCharAt5 & 8191;
                int i46 = 13;
                while (true) {
                    i13 = i44 + 1;
                    cCharAt5 = str.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i13;
                }
                iCharAt5 = i45 | (cCharAt5 << i46);
                i44 = i13;
            }
            int i47 = i44 + 1;
            int iCharAt6 = str.charAt(i44);
            if (iCharAt6 >= 55296) {
                int i48 = iCharAt6 & 8191;
                int i49 = 13;
                while (true) {
                    i12 = i47 + 1;
                    cCharAt4 = str.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i12;
                }
                iCharAt6 = i48 | (cCharAt4 << i49);
                i47 = i12;
            }
            int i50 = i47 + 1;
            iCharAt = str.charAt(i47);
            if (iCharAt >= 55296) {
                int i51 = iCharAt & 8191;
                int i52 = 13;
                while (true) {
                    i11 = i50 + 1;
                    cCharAt3 = str.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i11;
                }
                iCharAt = i51 | (cCharAt3 << i52);
                i50 = i11;
            }
            int i53 = i50 + 1;
            int iCharAt7 = str.charAt(i50);
            if (iCharAt7 >= 55296) {
                int i54 = iCharAt7 & 8191;
                int i55 = 13;
                while (true) {
                    i10 = i53 + 1;
                    cCharAt2 = str.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i10;
                }
                iCharAt7 = i54 | (cCharAt2 << i55);
                i53 = i10;
            }
            int i56 = i53 + 1;
            if (str.charAt(i53) >= 55296) {
                while (true) {
                    i9 = i56 + 1;
                    if (str.charAt(i56) < 55296) {
                        break;
                    }
                    i56 = i9;
                }
                i56 = i9;
            }
            int i57 = i56 + 1;
            int iCharAt8 = str.charAt(i56);
            if (iCharAt8 >= 55296) {
                int i58 = iCharAt8 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    cCharAt = str.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                iCharAt8 = i58 | (cCharAt << i59);
                i57 = i8;
            }
            int i60 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt8 + iCharAt7 + iCharAt3];
            int i61 = iCharAt7;
            i2 = iCharAt5;
            i3 = i61;
            iArr = iArr2;
            i4 = iCharAt3;
            i35 = i57;
            i5 = iCharAt6;
            i6 = i60;
            i7 = iCharAt8;
        }
        Unsafe unsafe = f9775l;
        Object[] objArr2 = wb5Var.f18209c;
        Class<?> cls = wb5Var.f18207a.getClass();
        int i62 = i7 + i3;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[i63];
        int i64 = i62;
        int i65 = i7;
        int i66 = 0;
        int i67 = 0;
        while (i35 < length) {
            int i68 = i35 + 1;
            int iCharAt9 = str.charAt(i35);
            if (iCharAt9 >= i33) {
                int i69 = iCharAt9 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    cCharAt11 = str.charAt(i70);
                    i16 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt11 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                    length = i16;
                }
                iCharAt9 = i69 | (cCharAt11 << i71);
                i17 = i31;
            } else {
                i16 = length;
                i17 = i68;
            }
            int i72 = i17 + 1;
            int iCharAt10 = str.charAt(i17);
            Object[] objArr4 = objArr2;
            char c = 55296;
            if (iCharAt10 >= 55296) {
                int i73 = iCharAt10 & 8191;
                int i74 = 13;
                while (true) {
                    i30 = i72 + 1;
                    cCharAt10 = str.charAt(i72);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i73 |= (cCharAt10 & 8191) << i74;
                    i74 += 13;
                    i72 = i30;
                    c = 55296;
                }
                iCharAt10 = i73 | (cCharAt10 << i74);
                i72 = i30;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i75 = iCharAt10 & 255;
            int i76 = iCharAt9;
            int i77 = iCharAt10 & 2048;
            if (i75 >= 51) {
                int i78 = i72 + 1;
                int iCharAt11 = str.charAt(i72);
                char c2 = 55296;
                if (iCharAt11 >= 55296) {
                    int i79 = iCharAt11 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i29 = i80 + 1;
                        cCharAt9 = str.charAt(i80);
                        if (cCharAt9 < c2) {
                            break;
                        }
                        i79 |= (cCharAt9 & 8191) << i81;
                        i81 += 13;
                        i80 = i29;
                        c2 = 55296;
                    }
                    iCharAt11 = i79 | (cCharAt9 << i81);
                    i24 = i29;
                } else {
                    i24 = i78;
                }
                int i82 = i24;
                int i83 = i75 - 51;
                int i84 = iCharAt11;
                if (i83 == 9 || i83 == 17) {
                    i25 = i6 + 1;
                    int i85 = i67 / 3;
                    objArr3[i85 + i85 + 1] = objArr4[i6];
                } else {
                    if (i83 != 12) {
                        i26 = i77;
                    } else if (wb5Var.m10975a() == 1 || i77 != 0) {
                        i25 = i6 + 1;
                        int i86 = i67 / 3;
                        objArr3[i86 + i86 + 1] = objArr4[i6];
                    } else {
                        i26 = 0;
                    }
                    i27 = i84 + i84;
                    int i87 = i26;
                    obj = objArr4[i27];
                    if (obj instanceof Field) {
                        fieldM7148y2 = (Field) obj;
                    } else {
                        fieldM7148y2 = m7148y(cls, (String) obj);
                        objArr4[i27] = fieldM7148y2;
                        iArr[i64] = i67;
                        i64++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM7148y2);
                    i28 = i27 + 1;
                    obj2 = objArr4[i28];
                    if (obj2 instanceof Field) {
                        fieldM7148y3 = (Field) obj2;
                    } else {
                        fieldM7148y3 = m7148y(cls, (String) obj2);
                        objArr4[i28] = fieldM7148y3;
                    }
                    i72 = i82;
                    i18 = iObjectFieldOffset3;
                    i21 = 0;
                    i19 = 55296;
                    objArr = objArr3;
                    i4 = i4;
                    cls = cls;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM7148y3);
                    i20 = i87;
                }
                i6 = i25;
                i26 = i77;
                i27 = i84 + i84;
                int i88 = i26;
                obj = objArr4[i27];
                if (obj instanceof Field) {
                    fieldM7148y2 = (Field) obj;
                } else {
                    fieldM7148y2 = m7148y(cls, (String) obj);
                    objArr4[i27] = fieldM7148y2;
                    iArr[i64] = i67;
                    i64++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM7148y2);
                i28 = i27 + 1;
                obj2 = objArr4[i28];
                if (obj2 instanceof Field) {
                    fieldM7148y3 = (Field) obj2;
                } else {
                    fieldM7148y3 = m7148y(cls, (String) obj2);
                    objArr4[i28] = fieldM7148y3;
                }
                i72 = i82;
                i18 = iObjectFieldOffset4;
                i21 = 0;
                i19 = 55296;
                objArr = objArr3;
                i4 = i4;
                cls = cls;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM7148y3);
                i20 = i88;
            } else {
                int i89 = i6 + 1;
                Field fieldM7148y4 = m7148y(cls, (String) objArr4[i6]);
                objArr = objArr3;
                if (i75 == 9 || i75 == 17) {
                    int i90 = i67 / 3;
                    objArr[i90 + i90 + 1] = fieldM7148y4.getType();
                } else {
                    if (i75 != 27) {
                        if (i75 == 49) {
                            i6 += 2;
                            i23 = 1;
                        } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                            i4 = i4;
                            if (wb5Var.m10975a() == 1 || i77 != 0) {
                                i6 += 2;
                                int i91 = i67 / 3;
                                objArr[i91 + i91 + 1] = objArr4[i89];
                                cls = cls;
                            } else {
                                cls = cls;
                                i6 = i89;
                                i77 = 0;
                            }
                        } else if (i75 == 50) {
                            int i92 = i6 + 2;
                            i65++;
                            iArr[i65] = i67;
                            int i93 = i67 / 3;
                            int i94 = i93 + i93;
                            objArr[i94] = objArr4[i89];
                            if (i77 != 0) {
                                i6 += 3;
                                objArr[i94 + 1] = objArr4[i92];
                            } else {
                                i6 = i92;
                                i77 = 0;
                            }
                            i4 = i4;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM7148y4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt10 & 4096) != 0 || i75 > 17) {
                            i18 = iObjectFieldOffset;
                            i19 = 55296;
                            i20 = i77;
                            i21 = 0;
                        } else {
                            int i95 = i72 + 1;
                            int iCharAt12 = str.charAt(i72);
                            if (iCharAt12 >= 55296) {
                                int i96 = iCharAt12 & 8191;
                                int i97 = 13;
                                while (true) {
                                    i22 = i95 + 1;
                                    cCharAt8 = str.charAt(i95);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i96 |= (cCharAt8 & 8191) << i97;
                                    i97 += 13;
                                    i95 = i22;
                                }
                                iCharAt12 = i96 | (cCharAt8 << i97);
                                i95 = i22;
                            }
                            int i98 = (iCharAt12 / 32) + i4 + i4;
                            Object obj3 = objArr4[i98];
                            if (obj3 instanceof Field) {
                                fieldM7148y = (Field) obj3;
                            } else {
                                fieldM7148y = m7148y(cls, (String) obj3);
                                objArr4[i98] = fieldM7148y;
                            }
                            i18 = iObjectFieldOffset;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM7148y);
                            i21 = iCharAt12 % 32;
                            i72 = i95;
                            i20 = i77;
                            i19 = 55296;
                        }
                    } else {
                        i23 = 1;
                        i6 += 2;
                    }
                    int i99 = i67 / 3;
                    objArr[i99 + i99 + i23] = objArr4[i89];
                    cls = cls;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM7148y4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt10 & 4096) != 0) {
                        i18 = iObjectFieldOffset;
                        i19 = 55296;
                        i20 = i77;
                        i21 = 0;
                    } else {
                        i18 = iObjectFieldOffset;
                        i19 = 55296;
                        i20 = i77;
                        i21 = 0;
                    }
                }
                cls = cls;
                i6 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM7148y4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & 4096) != 0) {
                    i18 = iObjectFieldOffset;
                    i19 = 55296;
                    i20 = i77;
                    i21 = 0;
                } else {
                    i18 = iObjectFieldOffset;
                    i19 = 55296;
                    i20 = i77;
                    i21 = 0;
                }
            }
            int i100 = i67 + 1;
            iArr3[i67] = i76;
            int i101 = i67 + 2;
            iArr3[i100] = ((iCharAt10 & 512) != 0 ? C0104C.BUFFER_FLAG_LAST_SAMPLE : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | (i20 != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | i18;
            i67 += 3;
            iArr3[i101] = (i21 << 20) | iObjectFieldOffset2;
            i35 = i72;
            cls = cls;
            objArr2 = objArr4;
            i33 = i19;
            length = i16;
            objArr3 = objArr;
            i4 = i4;
            str = str;
        }
        return new lb5(iArr3, objArr3, i2, i5, wb5Var.f18207a, iArr, i7, i62, xp0Var, dl4Var);
    }

    /* JADX INFO: renamed from: y */
    public static Field m7148y(Class cls, String str) {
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
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            ba0.m1356B(sb, "Field ", str, " for ", name);
            xh2.m11308n(vc4.m10665r(sb, " not found. Known fields are ", string), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m7149A(int i, Object obj, Object obj2) {
        int[] iArr = this.f9776a;
        int i2 = iArr[i];
        if (m7172s(obj2, i2, i)) {
            int iM7167i = m7167i(i) & 1048575;
            Unsafe unsafe = f9775l;
            long j = iM7167i;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = iArr[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            yb5 yb5VarM7150B = m7150B(i);
            if (!m7172s(obj, i2, i)) {
                if (m7142k(object)) {
                    aa5 aa5VarZza = yb5VarM7150B.zza();
                    yb5VarM7150B.mo7164f(aa5VarZza, object);
                    unsafe.putObject(obj, j, aa5VarZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                m7173t(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!m7142k(object2)) {
                aa5 aa5VarZza2 = yb5VarM7150B.zza();
                yb5VarM7150B.mo7164f(aa5VarZza2, object2);
                unsafe.putObject(obj, j, aa5VarZza2);
                object2 = aa5VarZza2;
            }
            yb5VarM7150B.mo7164f(object2, object);
        }
    }

    /* JADX INFO: renamed from: B */
    public final yb5 m7150B(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.f9777b;
        yb5 yb5Var = (yb5) objArr[i3];
        if (yb5Var != null) {
            return yb5Var;
        }
        yb5 yb5VarM10008a = tb5.f16027c.m10008a((Class) objArr[i3 + 1]);
        objArr[i3] = yb5VarM10008a;
        return yb5VarM10008a;
    }

    /* JADX INFO: renamed from: C */
    public final Object m7151C(int i) {
        int i2 = i / 3;
        return this.f9777b[i2 + i2];
    }

    /* JADX INFO: renamed from: D */
    public final j85 m7152D(int i) {
        int i2 = i / 3;
        return (j85) this.f9777b[i2 + i2 + 1];
    }

    /* JADX INFO: renamed from: E */
    public final Object m7153E(int i, Object obj) {
        yb5 yb5VarM7150B = m7150B(i);
        int iM7167i = m7167i(i) & 1048575;
        if (!m7170q(i, obj)) {
            return yb5VarM7150B.zza();
        }
        Object object = f9775l.getObject(obj, iM7167i);
        if (m7142k(object)) {
            return object;
        }
        aa5 aa5VarZza = yb5VarM7150B.zza();
        if (object != null) {
            yb5VarM7150B.mo7164f(aa5VarZza, object);
        }
        return aa5VarZza;
    }

    /* JADX INFO: renamed from: F */
    public final void m7154F(int i, Object obj, Object obj2) {
        f9775l.putObject(obj, m7167i(i) & 1048575, obj2);
        m7171r(i, obj);
    }

    /* JADX INFO: renamed from: G */
    public final Object m7155G(Object obj, int i, int i2) {
        yb5 yb5VarM7150B = m7150B(i2);
        if (!m7172s(obj, i, i2)) {
            return yb5VarM7150B.zza();
        }
        Object object = f9775l.getObject(obj, m7167i(i2) & 1048575);
        if (m7142k(object)) {
            return object;
        }
        aa5 aa5VarZza = yb5VarM7150B.zza();
        if (object != null) {
            yb5VarM7150B.mo7164f(aa5VarZza, object);
        }
        return aa5VarZza;
    }

    /* JADX INFO: renamed from: H */
    public final void m7156H(Object obj, int i, int i2, Object obj2) {
        f9775l.putObject(obj, m7167i(i2) & 1048575, obj2);
        m7173t(obj, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x02dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x01af  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01da  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:70:0x0201  */
    /* JADX WARN: Code duplicated, block: B:71:0x020d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0211  */
    /* JADX WARN: Code duplicated, block: B:75:0x021e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0226  */
    /* JADX WARN: Code duplicated, block: B:77:0x0233  */
    /* JADX WARN: Code duplicated, block: B:78:0x023c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0240  */
    /* JADX WARN: Code duplicated, block: B:81:0x024b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0256  */
    /* JADX WARN: Code duplicated, block: B:83:0x025d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0264  */
    /* JADX WARN: Code duplicated, block: B:85:0x026b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0277  */
    /* JADX WARN: Code duplicated, block: B:87:0x0282  */
    /* JADX WARN: Code duplicated, block: B:88:0x028d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0294  */
    /* JADX WARN: Code duplicated, block: B:94:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c1  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Iterative traversal limit reached: limit: 575, visitor: jadx.core.dex.visitors.regions.IfRegionVisitor$RemoveRedundantElseVisitor, blocks count: 115
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:51)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:46)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX INFO: renamed from: I */
    public final java.lang.Object m7157I(java.lang.Object r23, int r24, java.lang.Object r25, p000.xp0 r26, java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lb5.m7157I(java.lang.Object, int, java.lang.Object, xp0, java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: J */
    public final void m7158J(int i, a10 a10Var, Object obj) {
        y85 y85Var = (y85) a10Var.f24e;
        long j = i & 1048575;
        if ((536870912 & i) != 0) {
            a10Var.m31Q(2);
            mc5.m7460j(obj, j, y85Var.mo10860M());
        } else if (!this.f9781f) {
            mc5.m7460j(obj, j, a10Var.m86x0());
        } else {
            a10Var.m31Q(2);
            mc5.m7460j(obj, j, y85Var.mo10859L());
        }
    }

    @Override // p000.yb5
    /* JADX INFO: renamed from: a */
    public final int mo7159a(aa5 aa5Var) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int iHashCode = 0;
        for (int i5 = 0; i5 < this.f9776a.length; i5 += 3) {
            int iM7167i = m7167i(i5);
            int iM7141j = m7141j(iM7167i);
            if (iM7141j <= 50 || iM7141j >= 69) {
                long j = iM7167i & 1048575;
                int iHashCode2 = 37;
                switch (iM7141j) {
                    case 0:
                        i = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(mc5.f10494c.mo6729M(j, aa5Var));
                        byte[] bArr = ka5.f9056a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 1:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(mc5.f10494c.mo6727G(j, aa5Var));
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        jDoubleToLongBits = mc5.m7457g(j, aa5Var);
                        byte[] bArr2 = ka5.f9056a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        jDoubleToLongBits = mc5.m7457g(j, aa5Var);
                        byte[] bArr3 = ka5.f9056a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 4:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = mc5.m7455e(aa5Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        jDoubleToLongBits = mc5.m7457g(j, aa5Var);
                        byte[] bArr4 = ka5.f9056a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 6:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = mc5.m7455e(aa5Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        boolean zMo6725A = mc5.f10494c.mo6725A(j, aa5Var);
                        byte[] bArr5 = ka5.f9056a;
                        i3 = zMo6725A ? 1231 : 1237;
                        iHashCode = i + i3;
                        break;
                    case 8:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = ((String) mc5.m7459i(j, aa5Var)).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 9:
                        i4 = iHashCode * 53;
                        Object objM7459i = mc5.m7459i(j, aa5Var);
                        if (objM7459i != null) {
                            iHashCode2 = objM7459i.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
                        break;
                    case 10:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = mc5.m7459i(j, aa5Var).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 11:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = mc5.m7455e(aa5Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 12:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = mc5.m7455e(aa5Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 13:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = mc5.m7455e(aa5Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        jDoubleToLongBits = mc5.m7457g(j, aa5Var);
                        byte[] bArr6 = ka5.f9056a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 15:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = mc5.m7455e(aa5Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        jDoubleToLongBits = mc5.m7457g(j, aa5Var);
                        byte[] bArr7 = ka5.f9056a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 17:
                        i4 = iHashCode * 53;
                        Object objM7459i2 = mc5.m7459i(j, aa5Var);
                        if (objM7459i2 != null) {
                            iHashCode2 = objM7459i2.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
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
                        i2 = iHashCode * 53;
                        iFloatToIntBits = mc5.m7459i(j, aa5Var).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 50:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = mc5.m7459i(j, aa5Var).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i6 = this.f9784i;
        while (true) {
            int[] iArr = this.f9782g;
            if (i6 >= iArr.length) {
                return aa5Var.zzc.hashCode() + (iHashCode * 53);
            }
            int i7 = iArr[i6];
            if (!m7172s(aa5Var, 0, i7)) {
                iHashCode = mc5.m7459i(m7167i(i7) & 1048575, aa5Var).hashCode() + (iHashCode * 53);
            }
            i6++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0371  */
    /* JADX WARN: Code duplicated, block: B:135:0x037d  */
    /* JADX WARN: Code duplicated, block: B:136:0x038f  */
    /* JADX WARN: Code duplicated, block: B:137:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:139:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:141:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:143:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:144:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:145:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:146:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:148:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:151:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:152:0x0402  */
    /* JADX WARN: Code duplicated, block: B:153:0x040b  */
    /* JADX WARN: Code duplicated, block: B:155:0x040f  */
    /* JADX WARN: Code duplicated, block: B:156:0x041a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0425  */
    /* JADX WARN: Code duplicated, block: B:158:0x042d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0434  */
    /* JADX WARN: Code duplicated, block: B:160:0x043b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0447  */
    /* JADX WARN: Code duplicated, block: B:162:0x0452  */
    /* JADX WARN: Code duplicated, block: B:163:0x045d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0464  */
    /* JADX WARN: Code duplicated, block: B:220:0x0645 A[PHI: r22 r24
  0x0645: PHI (r22v21 int) = (r22v3 int), (r22v4 int), (r22v10 int), (r22v12 int), (r22v13 int), (r22v14 int), (r22v18 int), (r22v22 int) binds: [B:276:0x07f0, B:272:0x07d0, B:254:0x0751, B:240:0x06e5, B:236:0x06c5, B:232:0x06a7, B:225:0x0667, B:219:0x0643] A[DONT_GENERATE, DONT_INLINE]
  0x0645: PHI (r24v20 int) = (r24v3 int), (r24v4 int), (r24v10 int), (r24v12 int), (r24v13 int), (r24v14 int), (r24v17 int), (r24v21 int) binds: [B:276:0x07f0, B:272:0x07d0, B:254:0x0751, B:240:0x06e5, B:236:0x06c5, B:232:0x06a7, B:225:0x0667, B:219:0x0643] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:266:0x0791 A[PHI: r22 r24
  0x0791: PHI (r22v8 int) = (r22v2 int), (r22v9 int) binds: [B:280:0x0810, B:265:0x078f] A[DONT_GENERATE, DONT_INLINE]
  0x0791: PHI (r24v8 int) = (r24v2 int), (r24v9 int) binds: [B:280:0x0810, B:265:0x078f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:327:0x0958  */
    /* JADX WARN: Code duplicated, block: B:330:0x0963  */
    /* JADX WARN: Code duplicated, block: B:351:0x0379 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    @Override // p000.yb5
    /* JADX INFO: renamed from: b */
    public final int mo7160b(o85 o85Var) {
        int i;
        int iM6370a;
        int iM6371b;
        int i2;
        int i3;
        int iM6370a2;
        int iM9495b;
        int iM6370a3;
        int iMo276c;
        int i4;
        int iM6370a4;
        int i5;
        int i6;
        int iMo276c2;
        int iM11938z;
        int i7;
        int i8;
        int iM6370a5;
        int size;
        int iM11931s;
        int iM6370a6;
        int iM6370a7;
        int iM6370a8;
        int size2;
        int iM6370a9;
        int iMo276c3;
        int iM10660m;
        int iM6371b2;
        int iM9495b2;
        int iM6370a10;
        int iM6370a11;
        int i9;
        int iM6370a12;
        int iM6371b3;
        int iM9495b3;
        int iM6370a13;
        int iM6370a14;
        int iM6371b4;
        int iM6370a15;
        int iM9495b4;
        int iM7144m;
        int iM6370a16;
        Unsafe unsafe = f9775l;
        int i10 = 1048575;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int iM10660m2 = 0;
        while (true) {
            int[] iArr = this.f9776a;
            if (i12 >= iArr.length) {
                return ((aa5) o85Var).zzc.m4479c() + iM10660m2;
            }
            int iM7167i = m7167i(i12);
            int iM7141j = m7141j(iM7167i);
            int i14 = iArr[i12];
            int i15 = iArr[i12 + 2];
            int i16 = i15 & i10;
            int i17 = 1;
            if (iM7141j <= 17) {
                if (i16 != i11) {
                    i13 = i16 == i10 ? 0 : unsafe.getInt(o85Var, i16);
                    i11 = i16;
                }
                i = 1 << (i15 >>> 20);
            } else {
                i = 0;
            }
            int i18 = iM7167i & i10;
            if (iM7141j >= v95.f17549b.f17553a) {
                v95.f17550c.getClass();
            }
            long j = i18;
            char c = '?';
            int i19 = 4;
            int i20 = 8;
            switch (iM7141j) {
                case 0:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        i2 = i14 << 3;
                        i3 = 8;
                        iM10660m2 = vc4.m10659l(i2, i3, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 1:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        i2 = i14 << 3;
                        i3 = 4;
                        iM10660m2 = vc4.m10659l(i2, i3, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 2:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        long j2 = unsafe.getLong(o85Var, j);
                        iM6370a = j95.m6370a(i14 << 3);
                        iM6371b = j95.m6371b(j2);
                        i5 = iM6371b + iM6370a;
                        iM10660m2 += i5;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 3:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        long j3 = unsafe.getLong(o85Var, j);
                        iM6370a = j95.m6370a(i14 << 3);
                        iM6371b = j95.m6371b(j3);
                        i5 = iM6371b + iM6370a;
                        iM10660m2 += i5;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 4:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        long j4 = unsafe.getInt(o85Var, j);
                        iM6370a = j95.m6370a(i14 << 3);
                        iM6371b = j95.m6371b(j4);
                        i5 = iM6371b + iM6370a;
                        iM10660m2 += i5;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 5:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        i2 = i14 << 3;
                        i3 = 8;
                        iM10660m2 = vc4.m10659l(i2, i3, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 6:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        i2 = i14 << 3;
                        i3 = 4;
                        iM10660m2 = vc4.m10659l(i2, i3, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 7:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        i2 = i14 << 3;
                        i3 = 1;
                        iM10660m2 = vc4.m10659l(i2, i3, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 8:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        int i21 = i14 << 3;
                        Object object = unsafe.getObject(o85Var, j);
                        if (object instanceof v85) {
                            iM6370a2 = j95.m6370a(i21);
                            iM9495b = ((v85) object).mo9762b();
                        } else {
                            iM6370a2 = j95.m6370a(i21);
                            iM9495b = rc5.m9495b((String) object);
                        }
                        iM10660m2 = vc4.m10660m(iM9495b, iM9495b, iM6370a2, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 9:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        Object object2 = unsafe.getObject(o85Var, j);
                        yb5 yb5VarM7150B = m7150B(i12);
                        xp0 xp0Var = zb5.f20423a;
                        iM6370a3 = j95.m6370a(i14 << 3);
                        iMo276c = ((o85) object2).mo276c(yb5VarM7150B);
                        iM10660m2 = vc4.m10660m(iMo276c, iMo276c, iM6370a3, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 10:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        v85 v85Var = (v85) unsafe.getObject(o85Var, j);
                        iM6370a2 = j95.m6370a(i14 << 3);
                        iM9495b = v85Var.mo9762b();
                        iM10660m2 = vc4.m10660m(iM9495b, iM9495b, iM6370a2, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 11:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        i4 = unsafe.getInt(o85Var, j);
                        iM6370a4 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10659l(i4, iM6370a4, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 12:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        long j5 = unsafe.getInt(o85Var, j);
                        iM6370a = j95.m6370a(i14 << 3);
                        iM6371b = j95.m6371b(j5);
                        i5 = iM6371b + iM6370a;
                        iM10660m2 += i5;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 13:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        i2 = i14 << 3;
                        i3 = 4;
                        iM10660m2 = vc4.m10659l(i2, i3, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 14:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        i2 = i14 << 3;
                        i3 = 8;
                        iM10660m2 = vc4.m10659l(i2, i3, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 15:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        int i22 = unsafe.getInt(o85Var, j);
                        iM6370a4 = j95.m6370a(i14 << 3);
                        i4 = (i22 >> 31) ^ (i22 + i22);
                        iM10660m2 = vc4.m10659l(i4, iM6370a4, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 16:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        long j6 = unsafe.getLong(o85Var, j);
                        iM6370a = j95.m6370a(i14 << 3);
                        iM6371b = j95.m6371b((j6 >> 63) ^ (j6 + j6));
                        i5 = iM6371b + iM6370a;
                        iM10660m2 += i5;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 17:
                    if (m7169p(o85Var, i12, i11, i13, i)) {
                        o85 o85Var2 = (o85) unsafe.getObject(o85Var, j);
                        yb5 yb5VarM7150B2 = m7150B(i12);
                        xp0 xp0Var2 = zb5.f20423a;
                        int iM6370a17 = j95.m6370a(i14 << 3);
                        i6 = iM6370a17 + iM6370a17;
                        iMo276c2 = o85Var2.mo276c(yb5VarM7150B2);
                        i5 = iMo276c2 + i6;
                        iM10660m2 += i5;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 18:
                    iM11938z = zb5.m11938z(i14, (List) unsafe.getObject(o85Var, j));
                    iM10660m2 += iM11938z;
                    i11 = i11;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 19:
                    iM11938z = zb5.m11937y(i14, (List) unsafe.getObject(o85Var, j));
                    iM10660m2 += iM11938z;
                    i11 = i11;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 20:
                    i7 = i11;
                    i8 = i13;
                    List list = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var3 = zb5.f20423a;
                    if (list.size() == 0) {
                        iM6370a5 = 0;
                    } else {
                        iM6370a5 = (j95.m6370a(i14 << 3) * list.size()) + zb5.m11930r(list);
                    }
                    iM10660m2 += iM6370a5;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 21:
                    i7 = i11;
                    i8 = i13;
                    List list2 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var4 = zb5.f20423a;
                    size = list2.size();
                    if (size == 0) {
                        iM6370a7 = 0;
                    } else {
                        iM11931s = zb5.m11931s(list2);
                        iM6370a6 = j95.m6370a(i14 << 3);
                        iM6370a7 = (iM6370a6 * size) + iM11931s;
                    }
                    iM10660m2 += iM6370a7;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 22:
                    i7 = i11;
                    i8 = i13;
                    List list3 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var5 = zb5.f20423a;
                    size = list3.size();
                    if (size == 0) {
                        iM6370a7 = 0;
                    } else {
                        iM11931s = zb5.m11934v(list3);
                        iM6370a6 = j95.m6370a(i14 << 3);
                        iM6370a7 = (iM6370a6 * size) + iM11931s;
                    }
                    iM10660m2 += iM6370a7;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 23:
                    iM11938z = zb5.m11938z(i14, (List) unsafe.getObject(o85Var, j));
                    iM10660m2 += iM11938z;
                    i11 = i11;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 24:
                    iM11938z = zb5.m11937y(i14, (List) unsafe.getObject(o85Var, j));
                    iM10660m2 += iM11938z;
                    i11 = i11;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 25:
                    i7 = i11;
                    i8 = i13;
                    List list4 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var6 = zb5.f20423a;
                    int size3 = list4.size();
                    if (size3 == 0) {
                        iM6370a5 = 0;
                    } else {
                        iM6370a5 = (j95.m6370a(i14 << 3) + 1) * size3;
                    }
                    iM10660m2 += iM6370a5;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 26:
                    i7 = i11;
                    i8 = i13;
                    List list5 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var7 = zb5.f20423a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iM6370a7 = 0;
                    } else {
                        iM6370a7 = j95.m6370a(i14 << 3) * size4;
                        for (int i23 = 0; i23 < size4; i23++) {
                            Object obj = list5.get(i23);
                            int iMo9762b = obj instanceof v85 ? ((v85) obj).mo9762b() : rc5.m9495b((String) obj);
                            iM6370a7 = vc4.m10659l(iMo9762b, iMo9762b, iM6370a7);
                        }
                    }
                    iM10660m2 += iM6370a7;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 27:
                    i7 = i11;
                    i8 = i13;
                    List list6 = (List) unsafe.getObject(o85Var, j);
                    yb5 yb5VarM7150B3 = m7150B(i12);
                    xp0 xp0Var8 = zb5.f20423a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iM6370a8 = 0;
                    } else {
                        iM6370a8 = j95.m6370a(i14 << 3) * size5;
                        for (int i24 = 0; i24 < size5; i24++) {
                            int iMo276c4 = ((o85) list6.get(i24)).mo276c(yb5VarM7150B3);
                            iM6370a8 = vc4.m10659l(iMo276c4, iMo276c4, iM6370a8);
                        }
                    }
                    iM10660m2 += iM6370a8;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 28:
                    i7 = i11;
                    i8 = i13;
                    List list7 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var9 = zb5.f20423a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iM6370a7 = 0;
                    } else {
                        iM6370a7 = j95.m6370a(i14 << 3) * size6;
                        for (int i25 = 0; i25 < list7.size(); i25++) {
                            int iMo9762b2 = ((v85) list7.get(i25)).mo9762b();
                            iM6370a7 = vc4.m10659l(iMo9762b2, iMo9762b2, iM6370a7);
                        }
                    }
                    iM10660m2 += iM6370a7;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 29:
                    i7 = i11;
                    i8 = i13;
                    List list8 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var10 = zb5.f20423a;
                    size = list8.size();
                    if (size == 0) {
                        iM6370a7 = 0;
                    } else {
                        iM11931s = zb5.m11935w(list8);
                        iM6370a6 = j95.m6370a(i14 << 3);
                        iM6370a7 = (iM6370a6 * size) + iM11931s;
                    }
                    iM10660m2 += iM6370a7;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 30:
                    i7 = i11;
                    i8 = i13;
                    List list9 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var11 = zb5.f20423a;
                    size = list9.size();
                    if (size == 0) {
                        iM6370a7 = 0;
                    } else {
                        iM11931s = zb5.m11933u(list9);
                        iM6370a6 = j95.m6370a(i14 << 3);
                        iM6370a7 = (iM6370a6 * size) + iM11931s;
                    }
                    iM10660m2 += iM6370a7;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 31:
                    iM11938z = zb5.m11937y(i14, (List) unsafe.getObject(o85Var, j));
                    iM10660m2 += iM11938z;
                    i11 = i11;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 32:
                    iM11938z = zb5.m11938z(i14, (List) unsafe.getObject(o85Var, j));
                    iM10660m2 += iM11938z;
                    i11 = i11;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 33:
                    i7 = i11;
                    i8 = i13;
                    List list10 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var12 = zb5.f20423a;
                    size = list10.size();
                    if (size == 0) {
                        iM6370a7 = 0;
                    } else {
                        iM11931s = zb5.m11936x(list10);
                        iM6370a6 = j95.m6370a(i14 << 3);
                        iM6370a7 = (iM6370a6 * size) + iM11931s;
                    }
                    iM10660m2 += iM6370a7;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 34:
                    i7 = i11;
                    i8 = i13;
                    List list11 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var13 = zb5.f20423a;
                    size = list11.size();
                    if (size == 0) {
                        iM6370a7 = 0;
                    } else {
                        iM11931s = zb5.m11932t(list11);
                        iM6370a6 = j95.m6370a(i14 << 3);
                        iM6370a7 = (iM6370a6 * size) + iM11931s;
                    }
                    iM10660m2 += iM6370a7;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 35:
                    i7 = i11;
                    i8 = i13;
                    List list12 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var14 = zb5.f20423a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 36:
                    i7 = i11;
                    i8 = i13;
                    List list13 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var15 = zb5.f20423a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 37:
                    i7 = i11;
                    i8 = i13;
                    size2 = zb5.m11930r((List) unsafe.getObject(o85Var, j));
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    i7 = i11;
                    i8 = i13;
                    size2 = zb5.m11931s((List) unsafe.getObject(o85Var, j));
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 39:
                    i7 = i11;
                    i8 = i13;
                    size2 = zb5.m11934v((List) unsafe.getObject(o85Var, j));
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 40:
                    i7 = i11;
                    i8 = i13;
                    List list14 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var16 = zb5.f20423a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    i7 = i11;
                    i8 = i13;
                    List list15 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var17 = zb5.f20423a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 42:
                    i7 = i11;
                    i8 = i13;
                    List list16 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var18 = zb5.f20423a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 43:
                    i7 = i11;
                    i8 = i13;
                    size2 = zb5.m11935w((List) unsafe.getObject(o85Var, j));
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    i7 = i11;
                    i8 = i13;
                    size2 = zb5.m11933u((List) unsafe.getObject(o85Var, j));
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 45:
                    i7 = i11;
                    i8 = i13;
                    List list17 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var19 = zb5.f20423a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 46:
                    i7 = i11;
                    i8 = i13;
                    List list18 = (List) unsafe.getObject(o85Var, j);
                    xp0 xp0Var20 = zb5.f20423a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 47:
                    i7 = i11;
                    i8 = i13;
                    size2 = zb5.m11936x((List) unsafe.getObject(o85Var, j));
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                    i7 = i11;
                    i8 = i13;
                    size2 = zb5.m11932t((List) unsafe.getObject(o85Var, j));
                    if (size2 > 0) {
                        iM6370a9 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10660m(size2, iM6370a9, size2, iM10660m2);
                    }
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 49:
                    i7 = i11;
                    i8 = i13;
                    List list19 = (List) unsafe.getObject(o85Var, j);
                    yb5 yb5VarM7150B4 = m7150B(i12);
                    xp0 xp0Var21 = zb5.f20423a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iMo276c3 = 0;
                    } else {
                        iMo276c3 = 0;
                        for (int i26 = 0; i26 < size7; i26++) {
                            o85 o85Var3 = (o85) list19.get(i26);
                            int iM6370a18 = j95.m6370a(i14 << 3);
                            iMo276c3 += o85Var3.mo276c(yb5VarM7150B4) + iM6370a18 + iM6370a18;
                        }
                    }
                    iM10660m2 += iMo276c3;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 50:
                    ya5 ya5Var = (ya5) unsafe.getObject(o85Var, j);
                    wa5 wa5Var = (wa5) m7151C(i12);
                    if (ya5Var.isEmpty()) {
                        iM10660m = 0;
                    } else {
                        Iterator it = ya5Var.entrySet().iterator();
                        iM10660m = 0;
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            char c2 = c;
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i27 = i17;
                            jf4 jf4Var = wa5Var.f18186a;
                            int i28 = i19;
                            int iM6370a19 = j95.m6370a(i14 << 3);
                            int i29 = i20;
                            sc5 sc5Var = (sc5) jf4Var.f8403b;
                            sc5 sc5Var2 = (sc5) jf4Var.f8404c;
                            int i30 = t95.f15980c;
                            int iM6370a20 = j95.m6370a(i29);
                            int i31 = i11;
                            sc5 sc5Var3 = sc5.f15360d;
                            if (sc5Var == sc5Var3) {
                                iM6370a20 += iM6370a20;
                            }
                            uc5 uc5Var = uc5.f16895a;
                            switch (sc5Var.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    iM6371b2 = i29;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i32 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i32, i32, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i33 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i33, i33, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i34 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i34, i34, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i35 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i35, i35, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i36 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i36, i36, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i37 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i37, i37, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i38 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i38, i38, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i39 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i39, i39, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i310 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i310, i310, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i311 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311, i311, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i312 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i312, i312, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i313 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i313, i313, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i314 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i314, i314, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i315 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i315, i315, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i316 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i316, i316, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i317 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i317, i317, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                                            int i318 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i318, i318, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue + jLongValue) ^ (jLongValue >> c2));
                                            int i319 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i319, i319, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 1:
                                    ((Float) key).getClass();
                                    iM6371b2 = i28;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i3110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3110, i3110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111, i3111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3112, i3112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3113, i3113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i3114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3114, i3114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3115, i3115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3116, i3116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i3117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3117, i3117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3118, i3118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i3119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3119, i3119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31110, i31110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111, i31111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i31112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31112, i31112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i31113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31113, i31113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i31114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31114, i31114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i31115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31115, i31115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue2 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
                                            int i31116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31116, i31116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue2 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue2 + jLongValue2) ^ (jLongValue2 >> c2));
                                            int i31117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31117, i31117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 2:
                                    i13 = i13;
                                    it = it;
                                    iM6371b2 = j95.m6371b(((Long) key).longValue());
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i31118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31118, i31118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i31119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31119, i31119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311110, i311110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111, i311111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i311112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311112, i311112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311113, i311113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i311114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311114, i311114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i311115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311115, i311115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311116, i311116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i311117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311117, i311117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311118, i311118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311119, i311119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i3111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111110, i3111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i3111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111, i3111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111112, i3111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111113, i3111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue3 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                                            int i3111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111114, i3111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue3 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue3 + jLongValue3) ^ (jLongValue3 >> c2));
                                            int i3111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111115, i3111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 3:
                                    i13 = i13;
                                    it = it;
                                    iM6371b2 = j95.m6371b(((Long) key).longValue());
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111116, i3111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111117, i3111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111118, i3111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111119, i3111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i31111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111110, i31111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111, i31111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111112, i31111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i31111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111113, i31111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111114, i31111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i31111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111115, i31111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111116, i31111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111117, i31111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i31111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111118, i31111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i31111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111119, i31111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111110, i311111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111, i311111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue4 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue4 >> 31) ^ (iIntValue4 + iIntValue4));
                                            int i311111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111112, i311111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue4 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue4 + jLongValue4) ^ (jLongValue4 >> c2));
                                            int i311111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111113, i311111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 4:
                                    i13 = i13;
                                    it = it;
                                    iM6371b2 = j95.m6371b(((Integer) key).intValue());
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111114, i311111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111115, i311111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111116, i311111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111117, i311111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i311111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111118, i311111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111119, i311111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111110, i3111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i3111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111, i3111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111112, i3111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i3111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111113, i3111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111114, i3111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111115, i3111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i3111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111116, i3111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i3111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111117, i3111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111118, i3111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111119, i3111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue5 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue5 >> 31) ^ (iIntValue5 + iIntValue5));
                                            int i31111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111110, i31111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue5 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue5 + jLongValue5) ^ (jLongValue5 >> c2));
                                            int i31111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111, i31111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 5:
                                    ((Long) key).getClass();
                                    iM6371b2 = i29;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111112, i31111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111113, i31111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i31111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111114, i31111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i31111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111115, i31111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i31111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111116, i31111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111117, i31111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111118, i31111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i31111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111119, i31111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111110, i311111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i311111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111, i311111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111112, i311111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111113, i311111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i311111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111114, i311111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i311111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111115, i311111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111116, i311111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111117, i311111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue6 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue6 >> 31) ^ (iIntValue6 + iIntValue6));
                                            int i311111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111118, i311111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue6 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue6 + jLongValue6) ^ (jLongValue6 >> c2));
                                            int i311111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111119, i311111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 6:
                                    ((Integer) key).getClass();
                                    iM6371b2 = i28;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111110, i3111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111, i3111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111112, i3111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111113, i3111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i3111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111114, i3111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111115, i3111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111116, i3111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i3111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111117, i3111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111118, i3111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i3111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111119, i3111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111110, i31111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111, i31111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i31111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111112, i31111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i31111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111113, i31111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111114, i31111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111115, i31111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue7 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue7 >> 31) ^ (iIntValue7 + iIntValue7));
                                            int i31111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111116, i31111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue7 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue7 + jLongValue7) ^ (jLongValue7 >> c2));
                                            int i31111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111117, i31111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 7:
                                    i13 = i13;
                                    it = it;
                                    ((Boolean) key).getClass();
                                    iM6371b2 = i27;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111118, i31111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111119, i31111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111110, i311111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111, i311111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i311111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111112, i311111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111113, i311111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111114, i311111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i311111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111115, i311111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111116, i311111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i311111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111117, i311111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111118, i311111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111119, i311111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i3111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111110, i3111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i3111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111, i3111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111112, i3111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111113, i3111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue8 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue8 >> 31) ^ (iIntValue8 + iIntValue8));
                                            int i3111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111114, i3111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue8 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue8 + jLongValue8) ^ (jLongValue8 >> c2));
                                            int i3111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111115, i3111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 8:
                                    i13 = i13;
                                    it = it;
                                    if (key instanceof v85) {
                                        iM9495b2 = ((v85) key).mo9762b();
                                        iM6370a10 = j95.m6370a(iM9495b2);
                                    } else {
                                        iM9495b2 = rc5.m9495b((String) key);
                                        iM6370a10 = j95.m6370a(iM9495b2);
                                    }
                                    iM6371b2 = iM9495b2 + iM6370a10;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111116, i3111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111117, i3111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111118, i3111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111119, i3111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i31111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111110, i31111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111, i31111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111112, i31111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i31111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111113, i31111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111114, i31111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i31111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111115, i31111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111116, i31111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111117, i31111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i31111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111118, i31111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i31111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111119, i31111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111110, i311111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111, i311111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue9 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue9 >> 31) ^ (iIntValue9 + iIntValue9));
                                            int i311111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111112, i311111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue9 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue9 + jLongValue9) ^ (jLongValue9 >> c2));
                                            int i311111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111113, i311111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 9:
                                    i13 = i13;
                                    it = it;
                                    iM6371b2 = ((aa5) ((o85) key)).m284m();
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111114, i311111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111115, i311111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111116, i311111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111117, i311111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i311111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111118, i311111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111119, i311111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111110, i3111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i3111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111, i3111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111112, i3111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i3111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111113, i3111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111114, i3111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111115, i3111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i3111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111116, i3111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i3111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111117, i3111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111118, i3111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111119, i3111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue10 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue10 >> 31) ^ (iIntValue10 + iIntValue10));
                                            int i31111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111110, i31111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue10 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue10 + jLongValue10) ^ (jLongValue10 >> c2));
                                            int i31111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111, i31111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 10:
                                    i13 = i13;
                                    it = it;
                                    iM9495b2 = ((aa5) ((o85) key)).m284m();
                                    iM6370a10 = j95.m6370a(iM9495b2);
                                    iM6371b2 = iM9495b2 + iM6370a10;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111112, i31111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111113, i31111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i31111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111114, i31111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i31111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111115, i31111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i31111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111116, i31111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111117, i31111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111118, i31111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i31111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111119, i31111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111110, i311111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i311111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111, i311111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111112, i311111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111113, i311111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i311111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111114, i311111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i311111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111115, i311111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111116, i311111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111117, i311111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue11 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue11 >> 31) ^ (iIntValue11 + iIntValue11));
                                            int i311111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111118, i311111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue11 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue11 + jLongValue11) ^ (jLongValue11 >> c2));
                                            int i311111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111119, i311111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 11:
                                    i13 = i13;
                                    it = it;
                                    if (key instanceof v85) {
                                        iM9495b2 = ((v85) key).mo9762b();
                                        iM6370a10 = j95.m6370a(iM9495b2);
                                    } else {
                                        iM9495b2 = ((byte[]) key).length;
                                        iM6370a10 = j95.m6370a(iM9495b2);
                                    }
                                    iM6371b2 = iM9495b2 + iM6370a10;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111110, i3111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111, i3111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111112, i3111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111113, i3111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i3111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111114, i3111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111115, i3111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111116, i3111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i3111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111117, i3111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111118, i3111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i3111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111119, i3111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111110, i31111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111, i31111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i31111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111112, i31111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i31111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111113, i31111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111114, i31111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111115, i31111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue12 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue12 >> 31) ^ (iIntValue12 + iIntValue12));
                                            int i31111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111116, i31111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue12 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue12 + jLongValue12) ^ (jLongValue12 >> c2));
                                            int i31111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111117, i31111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 12:
                                    i13 = i13;
                                    it = it;
                                    iM6371b2 = j95.m6370a(((Integer) key).intValue());
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111118, i31111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111119, i31111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111110, i311111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111, i311111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i311111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111112, i311111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111113, i311111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111114, i311111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i311111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111115, i311111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111116, i311111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i311111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111117, i311111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111118, i311111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111119, i311111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i3111111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111110, i3111111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i3111111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111, i3111111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111112, i3111111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111113, i3111111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue13 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue13 >> 31) ^ (iIntValue13 + iIntValue13));
                                            int i3111111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111114, i3111111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue13 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue13 + jLongValue13) ^ (jLongValue13 >> c2));
                                            int i3111111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111115, i3111111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 13:
                                    if (key instanceof ea5) {
                                        i13 = i13;
                                        it = it;
                                        iM6371b2 = j95.m6371b(((ea5) key).zza());
                                    } else {
                                        i13 = i13;
                                        it = it;
                                        iM6371b2 = j95.m6371b(((Integer) key).intValue());
                                    }
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111116, i3111111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111117, i3111111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111118, i3111111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111119, i3111111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i31111111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111110, i31111111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111, i31111111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111112, i31111111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i31111111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111113, i31111111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111114, i31111111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i31111111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111115, i31111111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111116, i31111111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111117, i31111111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i31111111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111118, i31111111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i31111111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111119, i31111111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111110, i311111111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111, i311111111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue14 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue14 >> 31) ^ (iIntValue14 + iIntValue14));
                                            int i311111111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111112, i311111111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue14 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue14 + jLongValue14) ^ (jLongValue14 >> c2));
                                            int i311111111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111113, i311111111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    iM6371b2 = i28;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111114, i311111111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111115, i311111111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111116, i311111111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111117, i311111111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i311111111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111118, i311111111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111119, i311111111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111110, i3111111111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i3111111111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111, i3111111111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111112, i3111111111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i3111111111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111113, i3111111111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111114, i3111111111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111115, i3111111111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i3111111111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111116, i3111111111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i3111111111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111117, i3111111111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111118, i3111111111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111119, i3111111111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue15 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue15 >> 31) ^ (iIntValue15 + iIntValue15));
                                            int i31111111111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111110, i31111111111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue15 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue15 + jLongValue15) ^ (jLongValue15 >> c2));
                                            int i31111111111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111, i31111111111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    iM6371b2 = i29;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111112, i31111111111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111113, i31111111111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i31111111111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111114, i31111111111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i31111111111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111115, i31111111111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i31111111111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111116, i31111111111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111117, i31111111111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111118, i31111111111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i31111111111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111119, i31111111111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111110, i311111111111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i311111111111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111, i311111111111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111112, i311111111111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111113, i311111111111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i311111111111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111114, i311111111111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i311111111111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111115, i311111111111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111111111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111116, i311111111111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111117, i311111111111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue16 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue16 >> 31) ^ (iIntValue16 + iIntValue16));
                                            int i311111111111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111118, i311111111111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue16 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue16 + jLongValue16) ^ (jLongValue16 >> c2));
                                            int i311111111111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111119, i311111111111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 16:
                                    int iIntValue17 = ((Integer) key).intValue();
                                    iM6370a11 = j95.m6370a((iIntValue17 >> 31) ^ (iIntValue17 + iIntValue17));
                                    i13 = i13;
                                    it = it;
                                    iM6371b2 = iM6370a11;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111110, i3111111111111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111111, i3111111111111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111111111111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111112, i3111111111111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i3111111111111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111113, i3111111111111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i3111111111111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111114, i3111111111111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111115, i3111111111111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111116, i3111111111111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i3111111111111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111117, i3111111111111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i3111111111111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111118, i3111111111111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i3111111111111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111119, i3111111111111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111110, i31111111111111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i31111111111111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111111, i31111111111111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i31111111111111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111112, i31111111111111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i31111111111111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111113, i31111111111111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111114, i31111111111111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111115, i31111111111111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue18 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue18 >> 31) ^ (iIntValue18 + iIntValue18));
                                            int i31111111111111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111116, i31111111111111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue17 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue17 + jLongValue17) ^ (jLongValue17 >> c2));
                                            int i31111111111111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111117, i31111111111111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 17:
                                    long jLongValue18 = ((Long) key).longValue();
                                    iM6370a11 = j95.m6371b((jLongValue18 + jLongValue18) ^ (jLongValue18 >> c2));
                                    i13 = i13;
                                    it = it;
                                    iM6371b2 = iM6370a11;
                                    i9 = iM6371b2 + iM6370a20;
                                    iM6370a12 = j95.m6370a(16);
                                    if (sc5Var2 == sc5Var3) {
                                        iM6370a12 += iM6370a12;
                                    }
                                    switch (sc5Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b3 = i29;
                                            int i31111111111111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111118, i31111111111111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b3 = i28;
                                            int i31111111111111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i31111111111111111111111111111119, i31111111111111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 2:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111111111111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111110, i311111111111111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 3:
                                            iM6371b3 = j95.m6371b(((Long) value).longValue());
                                            int i311111111111111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111111, i311111111111111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 4:
                                            iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            int i311111111111111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111112, i311111111111111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i311111111111111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111113, i311111111111111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i311111111111111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111114, i311111111111111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b3 = i27;
                                            int i311111111111111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111115, i311111111111111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = rc5.m9495b((String) value);
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111111111111111116 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111116, i311111111111111111111111111111116, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 9:
                                            iM6371b3 = ((aa5) ((o85) value)).m284m();
                                            int i311111111111111111111111111111117 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111117, i311111111111111111111111111111117, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 10:
                                            iM9495b3 = ((aa5) ((o85) value)).m284m();
                                            iM6370a13 = j95.m6370a(iM9495b3);
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111111111111111118 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111118, i311111111111111111111111111111118, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b3 = ((v85) value).mo9762b();
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            } else {
                                                iM9495b3 = ((byte[]) value).length;
                                                iM6370a13 = j95.m6370a(iM9495b3);
                                            }
                                            iM6371b3 = iM9495b3 + iM6370a13;
                                            int i311111111111111111111111111111119 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i311111111111111111111111111111119, i311111111111111111111111111111119, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 12:
                                            iM6371b3 = j95.m6370a(((Integer) value).intValue());
                                            int i3111111111111111111111111111111110 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111111110, i3111111111111111111111111111111110, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b3 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b3 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            int i3111111111111111111111111111111111 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111111111, i3111111111111111111111111111111111, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b3 = i28;
                                            int i3111111111111111111111111111111112 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111111112, i3111111111111111111111111111111112, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b3 = i29;
                                            int i3111111111111111111111111111111113 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111111113, i3111111111111111111111111111111113, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue19 = ((Integer) value).intValue();
                                            iM6371b3 = j95.m6370a((iIntValue19 >> 31) ^ (iIntValue19 + iIntValue19));
                                            int i3111111111111111111111111111111114 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111111114, i3111111111111111111111111111111114, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue19 = ((Long) value).longValue();
                                            iM6371b3 = j95.m6371b((jLongValue19 + jLongValue19) ^ (jLongValue19 >> c2));
                                            int i3111111111111111111111111111111115 = iM6371b3 + iM6370a12 + i9;
                                            iM10660m = vc4.m10660m(i3111111111111111111111111111111115, i3111111111111111111111111111111115, iM6370a19, iM10660m);
                                            c = c2;
                                            i17 = i27;
                                            i20 = i29;
                                            i19 = i28;
                                            i11 = i31;
                                            i13 = i13;
                                            it = it;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                default:
                                    gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                    return 0;
                            }
                        }
                    }
                    i7 = i11;
                    i8 = i13;
                    iM10660m2 += iM10660m;
                    i11 = i7;
                    i13 = i8;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 51:
                    if (m7172s(o85Var, i14, i12)) {
                        iM10660m2 = vc4.m10659l(i14 << 3, 8, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 52:
                    if (m7172s(o85Var, i14, i12)) {
                        iM10660m2 = vc4.m10659l(i14 << 3, 4, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    if (m7172s(o85Var, i14, i12)) {
                        long jM7145n = m7145n(j, o85Var);
                        iM6370a14 = j95.m6370a(i14 << 3);
                        iM6371b4 = j95.m6371b(jM7145n);
                        iM10660m2 += iM6371b4 + iM6370a14;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 54:
                    if (m7172s(o85Var, i14, i12)) {
                        long jM7145n2 = m7145n(j, o85Var);
                        iM6370a14 = j95.m6370a(i14 << 3);
                        iM6371b4 = j95.m6371b(jM7145n2);
                        iM10660m2 += iM6371b4 + iM6370a14;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    if (m7172s(o85Var, i14, i12)) {
                        long jM7144m = m7144m(j, o85Var);
                        iM6370a14 = j95.m6370a(i14 << 3);
                        iM6371b4 = j95.m6371b(jM7144m);
                        iM10660m2 += iM6371b4 + iM6370a14;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 56:
                    if (m7172s(o85Var, i14, i12)) {
                        iM10660m2 = vc4.m10659l(i14 << 3, 8, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 57:
                    if (m7172s(o85Var, i14, i12)) {
                        iM10660m2 = vc4.m10659l(i14 << 3, 4, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 58:
                    if (m7172s(o85Var, i14, i12)) {
                        iM10660m2 = vc4.m10659l(i14 << 3, 1, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 59:
                    if (m7172s(o85Var, i14, i12)) {
                        int i40 = i14 << 3;
                        Object object3 = unsafe.getObject(o85Var, j);
                        if (object3 instanceof v85) {
                            iM6370a15 = j95.m6370a(i40);
                            iM9495b4 = ((v85) object3).mo9762b();
                        } else {
                            iM6370a15 = j95.m6370a(i40);
                            iM9495b4 = rc5.m9495b((String) object3);
                        }
                        iM10660m2 = vc4.m10660m(iM9495b4, iM9495b4, iM6370a15, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    if (m7172s(o85Var, i14, i12)) {
                        Object object4 = unsafe.getObject(o85Var, j);
                        yb5 yb5VarM7150B5 = m7150B(i12);
                        xp0 xp0Var22 = zb5.f20423a;
                        iM6370a3 = j95.m6370a(i14 << 3);
                        iMo276c = ((o85) object4).mo276c(yb5VarM7150B5);
                        iM10660m2 = vc4.m10660m(iMo276c, iMo276c, iM6370a3, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 61:
                    if (m7172s(o85Var, i14, i12)) {
                        v85 v85Var2 = (v85) unsafe.getObject(o85Var, j);
                        iM6370a15 = j95.m6370a(i14 << 3);
                        iM9495b4 = v85Var2.mo9762b();
                        iM10660m2 = vc4.m10660m(iM9495b4, iM9495b4, iM6370a15, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 62:
                    if (m7172s(o85Var, i14, i12)) {
                        iM7144m = m7144m(j, o85Var);
                        iM6370a16 = j95.m6370a(i14 << 3);
                        iM10660m2 = vc4.m10659l(iM7144m, iM6370a16, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 63:
                    if (m7172s(o85Var, i14, i12)) {
                        long jM7144m2 = m7144m(j, o85Var);
                        iM6370a14 = j95.m6370a(i14 << 3);
                        iM6371b4 = j95.m6371b(jM7144m2);
                        iM10660m2 += iM6371b4 + iM6370a14;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 64:
                    if (m7172s(o85Var, i14, i12)) {
                        iM10660m2 = vc4.m10659l(i14 << 3, 4, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 65:
                    if (m7172s(o85Var, i14, i12)) {
                        iM10660m2 = vc4.m10659l(i14 << 3, 8, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 66:
                    if (m7172s(o85Var, i14, i12)) {
                        int iM7144m2 = m7144m(j, o85Var);
                        iM6370a16 = j95.m6370a(i14 << 3);
                        iM7144m = (iM7144m2 >> 31) ^ (iM7144m2 + iM7144m2);
                        iM10660m2 = vc4.m10659l(iM7144m, iM6370a16, iM10660m2);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (m7172s(o85Var, i14, i12)) {
                        long jM7145n3 = m7145n(j, o85Var);
                        iM6370a14 = j95.m6370a(i14 << 3);
                        iM6371b4 = j95.m6371b((jM7145n3 >> 63) ^ (jM7145n3 + jM7145n3));
                        iM10660m2 += iM6371b4 + iM6370a14;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 68:
                    if (m7172s(o85Var, i14, i12)) {
                        o85 o85Var4 = (o85) unsafe.getObject(o85Var, j);
                        yb5 yb5VarM7150B6 = m7150B(i12);
                        xp0 xp0Var23 = zb5.f20423a;
                        int iM6370a21 = j95.m6370a(i14 << 3);
                        i6 = iM6370a21 + iM6370a21;
                        iMo276c2 = o85Var4.mo276c(yb5VarM7150B6);
                        i5 = iMo276c2 + i6;
                        iM10660m2 += i5;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                default:
                    i12 += 3;
                    i10 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x021d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x01d1 A[SYNTHETIC] */
    @Override // p000.yb5
    /* JADX INFO: renamed from: c */
    public final boolean mo7161c(aa5 aa5Var, aa5 aa5Var2) {
        boolean zM11913a;
        int i = 0;
        while (true) {
            int[] iArr = this.f9776a;
            if (i < iArr.length) {
                int iM7167i = m7167i(i);
                int iM7141j = m7141j(iM7167i);
                if (iM7141j <= 50 || iM7141j >= 69) {
                    long j = iM7167i & 1048575;
                    switch (iM7141j) {
                        case 0:
                            if (m7168o(aa5Var, aa5Var2, i)) {
                                xj0 xj0Var = mc5.f10494c;
                                if (Double.doubleToLongBits(xj0Var.mo6729M(j, aa5Var)) != Double.doubleToLongBits(xj0Var.mo6729M(j, aa5Var2))) {
                                }
                            }
                            break;
                        case 1:
                            if (m7168o(aa5Var, aa5Var2, i)) {
                                xj0 xj0Var2 = mc5.f10494c;
                                if (Float.floatToIntBits(xj0Var2.mo6727G(j, aa5Var)) != Float.floatToIntBits(xj0Var2.mo6727G(j, aa5Var2))) {
                                }
                            }
                            break;
                        case 2:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7457g(j, aa5Var) != mc5.m7457g(j, aa5Var2)) {
                            }
                            break;
                        case 3:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7457g(j, aa5Var) != mc5.m7457g(j, aa5Var2)) {
                            }
                            break;
                        case 4:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7455e(aa5Var, j) != mc5.m7455e(aa5Var2, j)) {
                            }
                            break;
                        case 5:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7457g(j, aa5Var) != mc5.m7457g(j, aa5Var2)) {
                            }
                            break;
                        case 6:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7455e(aa5Var, j) != mc5.m7455e(aa5Var2, j)) {
                            }
                            break;
                        case 7:
                            if (m7168o(aa5Var, aa5Var2, i)) {
                                xj0 xj0Var3 = mc5.f10494c;
                                if (xj0Var3.mo6725A(j, aa5Var) != xj0Var3.mo6725A(j, aa5Var2)) {
                                }
                            }
                            break;
                        case 8:
                            if (!m7168o(aa5Var, aa5Var2, i) || !zb5.m11913a(mc5.m7459i(j, aa5Var), mc5.m7459i(j, aa5Var2))) {
                            }
                            break;
                        case 9:
                            if (!m7168o(aa5Var, aa5Var2, i) || !zb5.m11913a(mc5.m7459i(j, aa5Var), mc5.m7459i(j, aa5Var2))) {
                            }
                            break;
                        case 10:
                            if (!m7168o(aa5Var, aa5Var2, i) || !zb5.m11913a(mc5.m7459i(j, aa5Var), mc5.m7459i(j, aa5Var2))) {
                            }
                            break;
                        case 11:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7455e(aa5Var, j) != mc5.m7455e(aa5Var2, j)) {
                            }
                            break;
                        case 12:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7455e(aa5Var, j) != mc5.m7455e(aa5Var2, j)) {
                            }
                            break;
                        case 13:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7455e(aa5Var, j) != mc5.m7455e(aa5Var2, j)) {
                            }
                            break;
                        case 14:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7457g(j, aa5Var) != mc5.m7457g(j, aa5Var2)) {
                            }
                            break;
                        case 15:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7455e(aa5Var, j) != mc5.m7455e(aa5Var2, j)) {
                            }
                            break;
                        case 16:
                            if (!m7168o(aa5Var, aa5Var2, i) || mc5.m7457g(j, aa5Var) != mc5.m7457g(j, aa5Var2)) {
                            }
                            break;
                        case 17:
                            if (!m7168o(aa5Var, aa5Var2, i) || !zb5.m11913a(mc5.m7459i(j, aa5Var), mc5.m7459i(j, aa5Var2))) {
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
                            zM11913a = zb5.m11913a(mc5.m7459i(j, aa5Var), mc5.m7459i(j, aa5Var2));
                            if (zM11913a) {
                            }
                            break;
                        case 50:
                            zM11913a = zb5.m11913a(mc5.m7459i(j, aa5Var), mc5.m7459i(j, aa5Var2));
                            if (zM11913a) {
                            }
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
                            if (mc5.m7455e(aa5Var, j2) == mc5.m7455e(aa5Var2, j2) && zb5.m11913a(mc5.m7459i(j, aa5Var), mc5.m7459i(j, aa5Var2))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i += 3;
            } else {
                int i2 = this.f9784i;
                while (true) {
                    int[] iArr2 = this.f9782g;
                    if (i2 < iArr2.length) {
                        int i3 = iArr2[i2];
                        long j3 = iArr[i3 + 2] & 1048575;
                        if (mc5.m7455e(aa5Var, j3) == mc5.m7455e(aa5Var2, j3)) {
                            if (!m7172s(aa5Var, 0, i3)) {
                                long jM7167i = m7167i(i3) & 1048575;
                                if (!zb5.m11913a(mc5.m7459i(jM7167i, aa5Var), mc5.m7459i(jM7167i, aa5Var2))) {
                                }
                            }
                            i2++;
                        }
                    } else if (aa5Var.zzc.equals(aa5Var2.zzc)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:207:0x07c2 A[LOOP:3: B:206:0x07c0->B:207:0x07c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:209:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:211:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:217:0x07ef A[LOOP:1: B:216:0x07ed->B:217:0x07ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:219:0x0800  */
    /* JADX WARN: Code duplicated, block: B:227:0x07ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x07bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:? A[RETURN, SYNTHETIC] */
    @Override // p000.yb5
    /* JADX INFO: renamed from: d */
    public final void mo7162d(Object obj, a10 a10Var, o95 o95Var) throws Throwable {
        Object obj2;
        Object objM7157I;
        Object objM7157I2;
        lb5 lb5Var;
        xp0 xp0Var;
        Object obj3;
        lb5 lb5Var2;
        Object objM11358k;
        Object obj4;
        lb5 lb5Var3 = this;
        y85 y85Var = (y85) a10Var.f24e;
        int[] iArr = lb5Var3.f9782g;
        int i = lb5Var3.f9784i;
        int i2 = lb5Var3.f9783h;
        o95Var.getClass();
        m7143l(obj);
        xp0 xp0Var2 = lb5Var3.f9785j;
        Object objM11358k2 = null;
        while (true) {
            try {
                int iM42b0 = a10Var.m42b0();
                int iM7174u = (iM42b0 < lb5Var3.f9778c || iM42b0 > lb5Var3.f9779d) ? -1 : lb5Var3.m7174u(iM42b0, 0);
                if (iM7174u >= 0) {
                    int iM7167i = lb5Var3.m7167i(iM7174u);
                    try {
                        try {
                            switch (m7141j(iM7167i)) {
                                case 0:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5 lb5Var4 = lb5Var3;
                                    int i3 = iM7167i & 1048575;
                                    try {
                                        a10Var.m31Q(1);
                                        lb5Var = lb5Var4;
                                        mc5.f10494c.mo6730O(obj, i3, y85Var.mo10886v());
                                        lb5Var.m7171r(iM7174u, obj);
                                        lb5Var3 = lb5Var;
                                        xp0Var2 = xp0Var;
                                        objM11358k2 = obj2;
                                    } catch (Throwable th) {
                                        th = th;
                                        xp0Var2 = xp0Var;
                                        objM11358k2 = obj2;
                                        objM7157I = objM11358k2;
                                        while (i2 < i) {
                                            objM7157I = m7157I(obj, iArr[i2], objM7157I, xp0Var2, obj);
                                            i2++;
                                        }
                                        if (objM7157I != null) {
                                            xp0Var2.getClass();
                                            ((aa5) obj).zzc = (hc5) objM7157I;
                                        }
                                        throw th;
                                    }
                                    break;
                                case 1:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(5);
                                    mc5.f10494c.mo6728L(obj, iM7167i & 1048575, y85Var.mo10887y());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 2:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(0);
                                    mc5.m7458h(obj, iM7167i & 1048575, y85Var.mo10856D());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 3:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(0);
                                    mc5.m7458h(obj, iM7167i & 1048575, y85Var.mo10855B());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 4:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(0);
                                    mc5.m7456f(obj, iM7167i & 1048575, y85Var.mo1468E());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 5:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(1);
                                    mc5.m7458h(obj, iM7167i & 1048575, y85Var.mo10857G());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 6:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(5);
                                    mc5.m7456f(obj, iM7167i & 1048575, y85Var.mo1470H());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 7:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(0);
                                    mc5.f10494c.mo6726F(obj, iM7167i & 1048575, y85Var.mo10858J());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 8:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    lb5Var2.m7158J(iM7167i, a10Var, obj);
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 9:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    o85 o85Var = (o85) lb5Var2.m7153E(iM7174u, obj);
                                    yb5 yb5VarM7150B = lb5Var2.m7150B(iM7174u);
                                    a10Var.m31Q(2);
                                    a10Var.m32R(o85Var, yb5VarM7150B, o95Var);
                                    lb5Var2.m7154F(iM7174u, obj, o85Var);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 10:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    mc5.m7460j(obj, iM7167i & 1048575, a10Var.m86x0());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 11:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(0);
                                    mc5.m7456f(obj, iM7167i & 1048575, y85Var.mo10863R());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 12:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(0);
                                    int iMo10864T = y85Var.mo10864T();
                                    j85 j85VarM7152D = lb5Var2.m7152D(iM7174u);
                                    if (j85VarM7152D != null && !j85VarM7152D.m6357a(iMo10864T)) {
                                        xp0 xp0Var3 = zb5.f20423a;
                                        if (obj2 == null) {
                                            xp0Var.getClass();
                                            objM11358k = xp0.m11358k(obj);
                                        } else {
                                            objM11358k = obj2;
                                        }
                                        xp0Var.getClass();
                                        ((hc5) objM11358k).m4480d(iM42b0 << 3, Long.valueOf(iMo10864T));
                                        lb5Var3 = lb5Var2;
                                        objM11358k2 = objM11358k;
                                        xp0Var2 = xp0Var;
                                    }
                                    mc5.m7456f(obj, iM7167i & 1048575, iMo10864T);
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 13:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(5);
                                    mc5.m7456f(obj, iM7167i & 1048575, y85Var.mo10865V());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 14:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(1);
                                    mc5.m7458h(obj, iM7167i & 1048575, y85Var.mo10866X());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 15:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(0);
                                    mc5.m7456f(obj, iM7167i & 1048575, y85Var.mo10867Z());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 16:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    a10Var.m31Q(0);
                                    mc5.m7458h(obj, iM7167i & 1048575, y85Var.mo10869a0());
                                    lb5Var2.m7171r(iM7174u, obj);
                                    lb5Var = lb5Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 17:
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var2 = lb5Var3;
                                    obj3 = obj;
                                    try {
                                        o85 o85Var2 = (o85) lb5Var2.m7153E(iM7174u, obj3);
                                        yb5 yb5VarM7150B2 = lb5Var2.m7150B(iM7174u);
                                        a10Var.m31Q(3);
                                        a10Var.m33S(o85Var2, yb5VarM7150B2, o95Var);
                                        lb5Var2.m7154F(iM7174u, obj3, o85Var2);
                                        lb5Var = lb5Var2;
                                        lb5Var3 = lb5Var;
                                        xp0Var2 = xp0Var;
                                        objM11358k2 = obj2;
                                    } catch (na5 unused) {
                                        lb5Var = lb5Var2;
                                        objM11358k2 = obj2;
                                        if (objM11358k2 == null) {
                                            try {
                                                xp0Var.getClass();
                                                objM11358k2 = xp0.m11358k(obj3);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                xp0Var2 = xp0Var;
                                                objM7157I = objM11358k2;
                                                while (i2 < i) {
                                                    objM7157I = m7157I(obj, iArr[i2], objM7157I, xp0Var2, obj);
                                                    i2++;
                                                }
                                                if (objM7157I != null) {
                                                    xp0Var2.getClass();
                                                    ((aa5) obj).zzc = (hc5) objM7157I;
                                                }
                                                throw th;
                                            }
                                        }
                                        xp0Var.getClass();
                                        if (!xp0.m11359l(0, a10Var, objM11358k2)) {
                                            objM7157I2 = objM11358k2;
                                            while (i2 < i) {
                                                objM7157I2 = lb5Var.m7157I(obj3, iArr[i2], objM7157I2, xp0Var, obj);
                                                i2++;
                                                lb5Var = this;
                                                obj3 = obj;
                                            }
                                            xp0Var2 = xp0Var;
                                            if (objM7157I2 != null) {
                                                xp0Var2.getClass();
                                                ((aa5) obj).zzc = (hc5) objM7157I2;
                                            }
                                        }
                                        lb5Var3 = this;
                                        xp0Var2 = xp0Var;
                                    }
                                    break;
                                case 18:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    a10Var.m90z0(jk4.m6539c(iM7167i & 1048575, obj));
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 19:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    a10Var.m14A0(jk4.m6539c(iM7167i & 1048575, obj));
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 20:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    a10Var.m13A(jk4.m6539c(iM7167i & 1048575, obj));
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 21:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    a10Var.m16B0(jk4.m6539c(iM7167i & 1048575, obj));
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 22:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    a10Var.m15B(jk4.m6539c(iM7167i & 1048575, obj));
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 23:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    a10Var.m17C(jk4.m6539c(iM7167i & 1048575, obj));
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 24:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    a10Var.m18D(jk4.m6539c(iM7167i & 1048575, obj));
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 25:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    a10Var.m19E(jk4.m6539c(iM7167i & 1048575, obj));
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 26:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    if ((536870912 & iM7167i) != 0) {
                                        a10Var.m20F(jk4.m6539c(iM7167i & 1048575, obj), true);
                                    } else {
                                        a10Var.m20F(jk4.m6539c(iM7167i & 1048575, obj), false);
                                    }
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 27:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    a10Var.m21G(jk4.m6539c(iM7167i & 1048575, obj), lb5Var.m7150B(iM7174u), o95Var);
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 28:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    a10Var.m23I(jk4.m6539c(iM7167i & 1048575, obj));
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 29:
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    obj3 = obj;
                                    try {
                                        try {
                                            a10Var.m24J(jk4.m6539c(iM7167i & 1048575, obj3));
                                            lb5Var3 = lb5Var;
                                            xp0Var2 = xp0Var;
                                            objM11358k2 = obj2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            xp0Var2 = xp0Var;
                                            objM11358k2 = obj2;
                                            objM7157I = objM11358k2;
                                            while (i2 < i) {
                                                objM7157I = m7157I(obj, iArr[i2], objM7157I, xp0Var2, obj);
                                                i2++;
                                            }
                                            if (objM7157I != null) {
                                                xp0Var2.getClass();
                                                ((aa5) obj).zzc = (hc5) objM7157I;
                                            }
                                            throw th;
                                        }
                                    } catch (na5 unused2) {
                                        objM11358k2 = obj2;
                                        if (objM11358k2 == null) {
                                            xp0Var.getClass();
                                            objM11358k2 = xp0.m11358k(obj3);
                                        }
                                        xp0Var.getClass();
                                        if (!xp0.m11359l(0, a10Var, objM11358k2)) {
                                            objM7157I2 = objM11358k2;
                                            while (i2 < i) {
                                                objM7157I2 = lb5Var.m7157I(obj3, iArr[i2], objM7157I2, xp0Var, obj);
                                                i2++;
                                                lb5Var = this;
                                                obj3 = obj;
                                            }
                                            xp0Var2 = xp0Var;
                                            if (objM7157I2 != null) {
                                                xp0Var2.getClass();
                                                ((aa5) obj).zzc = (hc5) objM7157I2;
                                            }
                                        }
                                        lb5Var3 = this;
                                        xp0Var2 = xp0Var;
                                        break;
                                    }
                                    break;
                                case 30:
                                    lb5Var = lb5Var3;
                                    xp0Var = xp0Var2;
                                    obj3 = obj;
                                    Object obj5 = objM11358k2;
                                    try {
                                        ma5 ma5VarM6539c = jk4.m6539c(iM7167i & 1048575, obj3);
                                        a10Var.m25K(ma5VarM6539c);
                                        try {
                                            objM11358k2 = zb5.m11915c(obj3, iM42b0, ma5VarM6539c, lb5Var.m7152D(iM7174u), obj5, xp0Var);
                                            xp0Var = xp0Var;
                                            lb5Var3 = lb5Var;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            obj2 = obj5;
                                            xp0Var = xp0Var;
                                            xp0Var2 = xp0Var;
                                            objM11358k2 = obj2;
                                            objM7157I = objM11358k2;
                                            while (i2 < i) {
                                                objM7157I = m7157I(obj, iArr[i2], objM7157I, xp0Var2, obj);
                                                i2++;
                                            }
                                            if (objM7157I != null) {
                                                xp0Var2.getClass();
                                                ((aa5) obj).zzc = (hc5) objM7157I;
                                            }
                                            throw th;
                                        }
                                    } catch (na5 unused3) {
                                        obj2 = obj5;
                                        objM11358k2 = obj2;
                                        if (objM11358k2 == null) {
                                            xp0Var.getClass();
                                            objM11358k2 = xp0.m11358k(obj3);
                                        }
                                        xp0Var.getClass();
                                        if (!xp0.m11359l(0, a10Var, objM11358k2)) {
                                            objM7157I2 = objM11358k2;
                                            while (i2 < i) {
                                                objM7157I2 = lb5Var.m7157I(obj3, iArr[i2], objM7157I2, xp0Var, obj);
                                                i2++;
                                                lb5Var = this;
                                                obj3 = obj;
                                            }
                                            xp0Var2 = xp0Var;
                                            if (objM7157I2 != null) {
                                                xp0Var2.getClass();
                                                ((aa5) obj).zzc = (hc5) objM7157I2;
                                            }
                                        }
                                        lb5Var3 = this;
                                        break;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        obj2 = obj5;
                                    }
                                    xp0Var2 = xp0Var;
                                    break;
                                case 31:
                                    lb5Var = lb5Var3;
                                    a10Var.m26L(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 32:
                                    lb5Var = lb5Var3;
                                    a10Var.m27M(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 33:
                                    lb5Var = lb5Var3;
                                    a10Var.m28N(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 34:
                                    lb5Var = lb5Var3;
                                    a10Var.m29O(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 35:
                                    lb5Var = lb5Var3;
                                    a10Var.m90z0(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 36:
                                    lb5Var = lb5Var3;
                                    a10Var.m14A0(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 37:
                                    lb5Var = lb5Var3;
                                    a10Var.m13A(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                                    lb5Var = lb5Var3;
                                    a10Var.m16B0(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 39:
                                    lb5Var = lb5Var3;
                                    a10Var.m15B(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 40:
                                    lb5Var = lb5Var3;
                                    a10Var.m17C(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                                    lb5Var = lb5Var3;
                                    a10Var.m18D(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 42:
                                    lb5Var = lb5Var3;
                                    a10Var.m19E(jk4.m6539c(iM7167i & 1048575, obj));
                                    obj2 = objM11358k2;
                                    xp0Var = xp0Var2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 43:
                                    lb5Var = lb5Var3;
                                    obj3 = obj;
                                    try {
                                        a10Var.m24J(jk4.m6539c(iM7167i & 1048575, obj3));
                                        obj2 = objM11358k2;
                                        xp0Var = xp0Var2;
                                        lb5Var3 = lb5Var;
                                        xp0Var2 = xp0Var;
                                        objM11358k2 = obj2;
                                    } catch (na5 unused4) {
                                        obj2 = objM11358k2;
                                        xp0Var = xp0Var2;
                                        objM11358k2 = obj2;
                                        if (objM11358k2 == null) {
                                            xp0Var.getClass();
                                            objM11358k2 = xp0.m11358k(obj3);
                                        }
                                        xp0Var.getClass();
                                        if (!xp0.m11359l(0, a10Var, objM11358k2)) {
                                            objM7157I2 = objM11358k2;
                                            while (i2 < i) {
                                                objM7157I2 = lb5Var.m7157I(obj3, iArr[i2], objM7157I2, xp0Var, obj);
                                                i2++;
                                                lb5Var = this;
                                                obj3 = obj;
                                            }
                                            xp0Var2 = xp0Var;
                                            if (objM7157I2 != null) {
                                                xp0Var2.getClass();
                                                ((aa5) obj).zzc = (hc5) objM7157I2;
                                            }
                                        }
                                        lb5Var3 = this;
                                        xp0Var2 = xp0Var;
                                    }
                                    break;
                                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                                    xp0Var = xp0Var2;
                                    try {
                                        ma5 ma5VarM6539c2 = jk4.m6539c(iM7167i & 1048575, obj);
                                        a10Var.m25K(ma5VarM6539c2);
                                        j85 j85VarM7152D2 = lb5Var3.m7152D(iM7174u);
                                        lb5Var = lb5Var3;
                                        obj3 = obj;
                                        Object obj6 = objM11358k2;
                                        try {
                                            try {
                                                objM11358k2 = zb5.m11915c(obj3, iM42b0, ma5VarM6539c2, j85VarM7152D2, obj6, xp0Var);
                                                xp0Var2 = xp0Var;
                                                lb5Var3 = lb5Var;
                                            } catch (na5 unused5) {
                                                obj2 = obj6;
                                                xp0Var = xp0Var;
                                                objM11358k2 = obj2;
                                                if (objM11358k2 == null) {
                                                    xp0Var.getClass();
                                                    objM11358k2 = xp0.m11358k(obj3);
                                                }
                                                xp0Var.getClass();
                                                if (!xp0.m11359l(0, a10Var, objM11358k2)) {
                                                    objM7157I2 = objM11358k2;
                                                    while (i2 < i) {
                                                        objM7157I2 = lb5Var.m7157I(obj3, iArr[i2], objM7157I2, xp0Var, obj);
                                                        i2++;
                                                        lb5Var = this;
                                                        obj3 = obj;
                                                    }
                                                    xp0Var2 = xp0Var;
                                                    if (objM7157I2 != null) {
                                                        xp0Var2.getClass();
                                                        ((aa5) obj).zzc = (hc5) objM7157I2;
                                                    }
                                                }
                                                lb5Var3 = this;
                                                xp0Var2 = xp0Var;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            objM11358k2 = obj6;
                                            xp0Var2 = xp0Var;
                                            obj2 = objM11358k2;
                                            objM11358k2 = obj2;
                                            objM7157I = objM11358k2;
                                            while (i2 < i) {
                                                objM7157I = m7157I(obj, iArr[i2], objM7157I, xp0Var2, obj);
                                                i2++;
                                            }
                                            if (objM7157I != null) {
                                                xp0Var2.getClass();
                                                ((aa5) obj).zzc = (hc5) objM7157I;
                                            }
                                            throw th;
                                        }
                                    } catch (na5 unused6) {
                                        lb5Var = lb5Var3;
                                        obj3 = obj;
                                        obj2 = objM11358k2;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        xp0Var2 = xp0Var;
                                    }
                                    break;
                                case 45:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m26L(jk4.m6539c(iM7167i & 1048575, obj4));
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 46:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m27M(jk4.m6539c(iM7167i & 1048575, obj4));
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 47:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m28N(jk4.m6539c(iM7167i & 1048575, obj4));
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m29O(jk4.m6539c(iM7167i & 1048575, obj4));
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 49:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m22H(jk4.m6539c(iM7167i & 1048575, obj4), lb5Var3.m7150B(iM7174u), o95Var);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 50:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    Object objM7151C = lb5Var3.m7151C(iM7174u);
                                    long jM7167i = lb5Var3.m7167i(iM7174u) & 1048575;
                                    Object objM7459i = mc5.m7459i(jM7167i, obj4);
                                    if (objM7459i == null) {
                                        objM7459i = ya5.f19560b.m11570a();
                                        mc5.m7460j(obj4, jM7167i, objM7459i);
                                    } else if (!((ya5) objM7459i).f19561a) {
                                        Object objM11570a = ya5.f19560b.m11570a();
                                        sl4.m9865g(objM11570a, objM7459i);
                                        mc5.m7460j(obj4, jM7167i, objM11570a);
                                        objM7459i = objM11570a;
                                    }
                                    a10Var.m30P((ya5) objM7459i, ((wa5) objM7151C).m10972a(), o95Var);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 51:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(1);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Double.valueOf(y85Var.mo10886v()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 52:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(5);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Float.valueOf(y85Var.mo10887y()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(0);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Long.valueOf(y85Var.mo10856D()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 54:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(0);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Long.valueOf(y85Var.mo10855B()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(0);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Integer.valueOf(y85Var.mo1468E()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 56:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(1);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Long.valueOf(y85Var.mo10857G()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 57:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(5);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Integer.valueOf(y85Var.mo1470H()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 58:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(0);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Boolean.valueOf(y85Var.mo10858J()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 59:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    lb5Var3.m7158J(iM7167i, a10Var, obj4);
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    o85 o85Var3 = (o85) lb5Var3.m7155G(obj4, iM42b0, iM7174u);
                                    yb5 yb5VarM7150B3 = lb5Var3.m7150B(iM7174u);
                                    a10Var.m31Q(2);
                                    a10Var.m32R(o85Var3, yb5VarM7150B3, o95Var);
                                    lb5Var3.m7156H(obj4, iM42b0, iM7174u, o85Var3);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 61:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    mc5.m7460j(obj4, iM7167i & 1048575, a10Var.m86x0());
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 62:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(0);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Integer.valueOf(y85Var.mo10863R()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 63:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(0);
                                    int iMo10864T2 = y85Var.mo10864T();
                                    j85 j85VarM7152D3 = lb5Var3.m7152D(iM7174u);
                                    if (j85VarM7152D3 != null && !j85VarM7152D3.m6357a(iMo10864T2)) {
                                        xp0 xp0Var4 = zb5.f20423a;
                                        if (objM11358k2 == null) {
                                            xp0Var.getClass();
                                            objM11358k = xp0.m11358k(obj4);
                                        } else {
                                            objM11358k = objM11358k2;
                                        }
                                        xp0Var.getClass();
                                        ((hc5) objM11358k).m4480d(iM42b0 << 3, Long.valueOf(iMo10864T2));
                                        objM11358k2 = objM11358k;
                                        xp0Var2 = xp0Var;
                                    }
                                    mc5.m7460j(obj4, iM7167i & 1048575, Integer.valueOf(iMo10864T2));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 64:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(5);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Integer.valueOf(y85Var.mo10865V()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 65:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(1);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Long.valueOf(y85Var.mo10866X()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 66:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(0);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Integer.valueOf(y85Var.mo10867Z()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    a10Var.m31Q(0);
                                    mc5.m7460j(obj4, iM7167i & 1048575, Long.valueOf(y85Var.mo10869a0()));
                                    lb5Var3.m7173t(obj4, iM42b0, iM7174u);
                                    lb5Var = lb5Var3;
                                    obj2 = objM11358k2;
                                    lb5Var3 = lb5Var;
                                    xp0Var2 = xp0Var;
                                    objM11358k2 = obj2;
                                    break;
                                case 68:
                                    xp0Var = xp0Var2;
                                    obj4 = obj;
                                    try {
                                        o85 o85Var4 = (o85) lb5Var3.m7155G(obj4, iM42b0, iM7174u);
                                        yb5 yb5VarM7150B4 = lb5Var3.m7150B(iM7174u);
                                        a10Var.m31Q(3);
                                        a10Var.m33S(o85Var4, yb5VarM7150B4, o95Var);
                                        lb5Var3.m7156H(obj4, iM42b0, iM7174u, o85Var4);
                                        lb5Var = lb5Var3;
                                        obj2 = objM11358k2;
                                        lb5Var3 = lb5Var;
                                        xp0Var2 = xp0Var;
                                        objM11358k2 = obj2;
                                    } catch (na5 unused7) {
                                        lb5Var = lb5Var3;
                                        obj2 = objM11358k2;
                                        obj3 = obj4;
                                        objM11358k2 = obj2;
                                        if (objM11358k2 == null) {
                                            xp0Var.getClass();
                                            objM11358k2 = xp0.m11358k(obj3);
                                        }
                                        xp0Var.getClass();
                                        if (!xp0.m11359l(0, a10Var, objM11358k2)) {
                                            objM7157I2 = objM11358k2;
                                            while (i2 < i) {
                                                objM7157I2 = lb5Var.m7157I(obj3, iArr[i2], objM7157I2, xp0Var, obj);
                                                i2++;
                                                lb5Var = this;
                                                obj3 = obj;
                                            }
                                            xp0Var2 = xp0Var;
                                            if (objM7157I2 != null) {
                                                xp0Var2.getClass();
                                                ((aa5) obj).zzc = (hc5) objM7157I2;
                                            }
                                        }
                                        lb5Var3 = this;
                                        xp0Var2 = xp0Var;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        obj2 = objM11358k2;
                                        xp0Var2 = xp0Var;
                                        objM11358k2 = obj2;
                                        objM7157I = objM11358k2;
                                        while (i2 < i) {
                                            objM7157I = m7157I(obj, iArr[i2], objM7157I, xp0Var2, obj);
                                            i2++;
                                        }
                                        if (objM7157I != null) {
                                            xp0Var2.getClass();
                                            ((aa5) obj).zzc = (hc5) objM7157I;
                                        }
                                        throw th;
                                    }
                                    break;
                                default:
                                    if (objM11358k2 == null) {
                                        xp0Var2.getClass();
                                        objM11358k2 = xp0.m11358k(obj);
                                    }
                                    try {
                                        xp0Var2.getClass();
                                        if (xp0.m11359l(0, a10Var, objM11358k2)) {
                                            xp0Var = xp0Var2;
                                            xp0Var2 = xp0Var;
                                        } else {
                                            objM7157I2 = objM11358k2;
                                            while (i2 < i) {
                                                objM7157I2 = lb5Var3.m7157I(obj, iArr[i2], objM7157I2, xp0Var2, obj);
                                                i2++;
                                                xp0Var2 = xp0Var2;
                                            }
                                            xp0Var = xp0Var2;
                                            xp0Var2 = xp0Var;
                                        }
                                    } catch (na5 unused8) {
                                        xp0Var = xp0Var2;
                                        lb5Var = lb5Var3;
                                        obj3 = obj;
                                        if (objM11358k2 == null) {
                                            xp0Var.getClass();
                                            objM11358k2 = xp0.m11358k(obj3);
                                        }
                                        xp0Var.getClass();
                                        if (!xp0.m11359l(0, a10Var, objM11358k2)) {
                                            objM7157I2 = objM11358k2;
                                            while (i2 < i) {
                                                objM7157I2 = lb5Var.m7157I(obj3, iArr[i2], objM7157I2, xp0Var, obj);
                                                i2++;
                                                lb5Var = this;
                                                obj3 = obj;
                                            }
                                            xp0Var2 = xp0Var;
                                            if (objM7157I2 != null) {
                                                xp0Var2.getClass();
                                                ((aa5) obj).zzc = (hc5) objM7157I2;
                                            }
                                        }
                                        lb5Var3 = this;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        xp0Var = xp0Var2;
                                        xp0Var2 = xp0Var;
                                        objM7157I = objM11358k2;
                                        while (i2 < i) {
                                            objM7157I = m7157I(obj, iArr[i2], objM7157I, xp0Var2, obj);
                                            i2++;
                                        }
                                        if (objM7157I != null) {
                                            xp0Var2.getClass();
                                            ((aa5) obj).zzc = (hc5) objM7157I;
                                        }
                                        throw th;
                                    }
                                    break;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            obj2 = objM11358k2;
                        }
                    } catch (na5 unused9) {
                        lb5Var = lb5Var3;
                        obj2 = objM11358k2;
                        xp0Var = xp0Var2;
                        obj3 = obj;
                    }
                } else if (iM42b0 == Integer.MAX_VALUE) {
                    objM7157I2 = objM11358k2;
                    while (i2 < i) {
                        objM7157I2 = lb5Var3.m7157I(obj, iArr[i2], objM7157I2, xp0Var2, obj);
                        i2++;
                        lb5Var3 = this;
                    }
                } else {
                    if (objM11358k2 == null) {
                        xp0Var2.getClass();
                        objM11358k2 = xp0.m11358k(obj);
                    }
                    try {
                        xp0Var2.getClass();
                        if (xp0.m11359l(0, a10Var, objM11358k2)) {
                            lb5Var3 = this;
                        } else {
                            objM7157I2 = objM11358k2;
                            while (i2 < i) {
                                objM7157I2 = m7157I(obj, iArr[i2], objM7157I2, xp0Var2, obj);
                                i2++;
                            }
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        objM7157I = objM11358k2;
                        while (i2 < i) {
                            objM7157I = m7157I(obj, iArr[i2], objM7157I, xp0Var2, obj);
                            i2++;
                        }
                        if (objM7157I != null) {
                            xp0Var2.getClass();
                            ((aa5) obj).zzc = (hc5) objM7157I;
                        }
                        throw th;
                    }
                }
            } catch (Throwable th12) {
                th = th12;
            }
        }
        if (objM7157I2 != null) {
            xp0Var2.getClass();
            ((aa5) obj).zzc = (hc5) objM7157I2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:120:0x032f  */
    /* JADX WARN: Code duplicated, block: B:125:0x033b  */
    /* JADX WARN: Code duplicated, block: B:126:0x034d  */
    /* JADX WARN: Code duplicated, block: B:127:0x035e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0367  */
    /* JADX WARN: Code duplicated, block: B:131:0x036f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0373  */
    /* JADX WARN: Code duplicated, block: B:134:0x0380  */
    /* JADX WARN: Code duplicated, block: B:135:0x038d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0399  */
    /* JADX WARN: Code duplicated, block: B:138:0x039d  */
    /* JADX WARN: Code duplicated, block: B:140:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:141:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:142:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:145:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:146:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:147:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:148:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:149:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:151:0x0403  */
    /* JADX WARN: Code duplicated, block: B:152:0x040e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0419  */
    /* JADX WARN: Code duplicated, block: B:154:0x0420  */
    /* JADX WARN: Code duplicated, block: B:281:0x0337 A[SYNTHETIC] */
    @Override // p000.yb5
    /* JADX INFO: renamed from: e */
    public final void mo7163e(Object obj, l95 l95Var) {
        int i;
        int i2;
        int i3;
        boolean z;
        int iM6371b;
        int iM9495b;
        int iM6370a;
        int iM6370a2;
        int i4;
        int iM6370a3;
        int iM6371b2;
        int iM9495b2;
        int iM6370a4;
        j95 j95Var = (j95) l95Var.f9750b;
        Unsafe unsafe = f9775l;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int[] iArr = this.f9776a;
            if (i7 >= iArr.length) {
                ((aa5) obj).zzc.m4478b(l95Var);
                return;
            }
            int iM7167i = m7167i(i7);
            int iM7141j = m7141j(iM7167i);
            int i9 = iArr[i7];
            if (iM7141j <= 17) {
                int i10 = iArr[i7 + 2];
                int i11 = i10 & i5;
                if (i11 != i6) {
                    i8 = i11 == i5 ? 0 : unsafe.getInt(obj, i11);
                    i6 = i11;
                }
                i = 1 << (i10 >>> 20);
            } else {
                i = 0;
            }
            long j = iM7167i & i5;
            switch (iM7141j) {
                case 0:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo252i(i9, Double.doubleToRawLongBits(mc5.f10494c.mo6729M(j, obj)));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 1:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo250g(i9, Float.floatToRawIntBits(mc5.f10494c.mo6727G(j, obj)));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 2:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo251h(i9, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 3:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo251h(i9, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 4:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo248e(i9, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 5:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo252i(i9, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 6:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo250g(i9, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 7:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo253j(i9, mc5.f10494c.mo6725A(j, obj));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 8:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            j95Var.mo254k(i9, (String) object);
                        } else {
                            j95Var.mo255l(i9, (v85) object);
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 9:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        l95Var.m7115e(i9, unsafe.getObject(obj, j), m7150B(i7));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 10:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo255l(i9, (v85) unsafe.getObject(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 11:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo249f(i9, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 12:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo248e(i9, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 13:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo250g(i9, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 14:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        j95Var.mo252i(i9, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 15:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        int i12 = unsafe.getInt(obj, j);
                        j95Var.mo249f(i9, (i12 >> 31) ^ (i12 + i12));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 16:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        j95Var.mo251h(i9, (j2 >> 63) ^ (j2 + j2));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 17:
                    if (m7169p(obj, i7, i6, i8, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        j95Var.mo247d(i9, 3);
                        m7150B(i7).mo7163e((o85) object2, l95Var);
                        j95Var.mo247d(i9, 4);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 18:
                    i6 = i6;
                    i8 = i8;
                    zb5.m11916d(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 19:
                    i6 = i6;
                    i8 = i8;
                    zb5.m11917e(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 20:
                    i6 = i6;
                    i8 = i8;
                    zb5.m11918f(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 21:
                    i6 = i6;
                    i8 = i8;
                    zb5.m11919g(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 22:
                    i6 = i6;
                    i8 = i8;
                    zb5.m11923k(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 23:
                    i6 = i6;
                    i8 = i8;
                    zb5.m11921i(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 24:
                    i6 = i6;
                    i8 = i8;
                    zb5.m11926n(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 25:
                    i6 = i6;
                    i8 = i8;
                    zb5.m11929q(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 26:
                    i2 = i6;
                    i3 = i8;
                    int i13 = iArr[i7];
                    List list = (List) unsafe.getObject(obj, j);
                    xp0 xp0Var = zb5.f20423a;
                    if (list != null && !list.isEmpty()) {
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            j95Var.mo254k(i13, (String) list.get(i14));
                        }
                    }
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 27:
                    i2 = i6;
                    i3 = i8;
                    int i15 = iArr[i7];
                    List list2 = (List) unsafe.getObject(obj, j);
                    yb5 yb5VarM7150B = m7150B(i7);
                    xp0 xp0Var2 = zb5.f20423a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i16 = 0; i16 < list2.size(); i16++) {
                            l95Var.m7115e(i15, list2.get(i16), yb5VarM7150B);
                        }
                    }
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 28:
                    i2 = i6;
                    i3 = i8;
                    int i17 = iArr[i7];
                    List list3 = (List) unsafe.getObject(obj, j);
                    xp0 xp0Var3 = zb5.f20423a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i18 = 0; i18 < list3.size(); i18++) {
                            j95Var.mo255l(i17, (v85) list3.get(i18));
                        }
                    }
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 29:
                    z = false;
                    zb5.m11924l(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 30:
                    z = false;
                    zb5.m11928p(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 31:
                    z = false;
                    zb5.m11927o(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 32:
                    z = false;
                    zb5.m11922j(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 33:
                    z = false;
                    zb5.m11925m(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 34:
                    z = false;
                    zb5.m11920h(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, false);
                    i6 = i6;
                    i8 = i8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 35:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11916d(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 36:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11917e(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 37:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11918f(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11919g(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 39:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11923k(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 40:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11921i(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11926n(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 42:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11929q(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 43:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11924l(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11928p(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 45:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11927o(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 46:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11922j(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 47:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11925m(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                    i2 = i6;
                    i3 = i8;
                    zb5.m11920h(iArr[i7], (List) unsafe.getObject(obj, j), l95Var, true);
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 49:
                    i2 = i6;
                    i3 = i8;
                    int i19 = iArr[i7];
                    List list4 = (List) unsafe.getObject(obj, j);
                    yb5 yb5VarM7150B2 = m7150B(i7);
                    xp0 xp0Var4 = zb5.f20423a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            o85 o85Var = (o85) list4.get(i20);
                            j95Var.mo247d(i19, 3);
                            yb5VarM7150B2.mo7163e(o85Var, l95Var);
                            j95Var.mo247d(i19, 4);
                        }
                    }
                    i6 = i2;
                    i8 = i3;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j);
                    if (object3 != null) {
                        jf4 jf4Var = ((wa5) m7151C(i7)).f18186a;
                        sc5 sc5Var = (sc5) jf4Var.f8404c;
                        sc5 sc5Var2 = (sc5) jf4Var.f8403b;
                        for (Map.Entry entry : ((ya5) object3).entrySet()) {
                            j95Var.mo247d(i9, 2);
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i21 = t95.f15980c;
                            int iM6370a5 = j95.m6370a(8);
                            sc5 sc5Var3 = sc5.f15360d;
                            if (sc5Var2 == sc5Var3) {
                                iM6370a5 += iM6370a5;
                            }
                            uc5 uc5Var = uc5.f16895a;
                            switch (sc5Var2.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    iM6371b = 8;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key2 = entry.getKey();
                                            Object value2 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key2);
                                            t95.m9992b(j95Var, sc5Var, 2, value2);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key3 = entry.getKey();
                                            Object value3 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key3);
                                            t95.m9992b(j95Var, sc5Var, 2, value3);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key4 = entry.getKey();
                                            Object value4 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key4);
                                            t95.m9992b(j95Var, sc5Var, 2, value4);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key5 = entry.getKey();
                                            Object value5 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key5);
                                            t95.m9992b(j95Var, sc5Var, 2, value5);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key6 = entry.getKey();
                                            Object value6 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key6);
                                            t95.m9992b(j95Var, sc5Var, 2, value6);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key7 = entry.getKey();
                                            Object value7 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key7);
                                            t95.m9992b(j95Var, sc5Var, 2, value7);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key8 = entry.getKey();
                                            Object value8 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key8);
                                            t95.m9992b(j95Var, sc5Var, 2, value8);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key9 = entry.getKey();
                                            Object value9 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key9);
                                            t95.m9992b(j95Var, sc5Var, 2, value9);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key10 = entry.getKey();
                                            Object value10 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key10);
                                            t95.m9992b(j95Var, sc5Var, 2, value10);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11 = entry.getKey();
                                            Object value11 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11);
                                            t95.m9992b(j95Var, sc5Var, 2, value11);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key12 = entry.getKey();
                                            Object value12 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key12);
                                            t95.m9992b(j95Var, sc5Var, 2, value12);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key13 = entry.getKey();
                                            Object value13 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key13);
                                            t95.m9992b(j95Var, sc5Var, 2, value13);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key14 = entry.getKey();
                                            Object value14 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key14);
                                            t95.m9992b(j95Var, sc5Var, 2, value14);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key15 = entry.getKey();
                                            Object value15 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key15);
                                            t95.m9992b(j95Var, sc5Var, 2, value15);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key16 = entry.getKey();
                                            Object value16 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key16);
                                            t95.m9992b(j95Var, sc5Var, 2, value16);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key17 = entry.getKey();
                                            Object value17 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key17);
                                            t95.m9992b(j95Var, sc5Var, 2, value17);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key18 = entry.getKey();
                                            Object value18 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key18);
                                            t95.m9992b(j95Var, sc5Var, 2, value18);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue + jLongValue) ^ (jLongValue >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key19 = entry.getKey();
                                            Object value19 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key19);
                                            t95.m9992b(j95Var, sc5Var, 2, value19);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 1:
                                    ((Float) key).getClass();
                                    iM6371b = 4;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key110 = entry.getKey();
                                            Object value110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key110);
                                            t95.m9992b(j95Var, sc5Var, 2, value110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111 = entry.getKey();
                                            Object value111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key112 = entry.getKey();
                                            Object value112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key112);
                                            t95.m9992b(j95Var, sc5Var, 2, value112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key113 = entry.getKey();
                                            Object value113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key113);
                                            t95.m9992b(j95Var, sc5Var, 2, value113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key114 = entry.getKey();
                                            Object value114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key114);
                                            t95.m9992b(j95Var, sc5Var, 2, value114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key115 = entry.getKey();
                                            Object value115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key115);
                                            t95.m9992b(j95Var, sc5Var, 2, value115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key116 = entry.getKey();
                                            Object value116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key116);
                                            t95.m9992b(j95Var, sc5Var, 2, value116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key117 = entry.getKey();
                                            Object value117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key117);
                                            t95.m9992b(j95Var, sc5Var, 2, value117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key118 = entry.getKey();
                                            Object value118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key118);
                                            t95.m9992b(j95Var, sc5Var, 2, value118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key119 = entry.getKey();
                                            Object value119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key119);
                                            t95.m9992b(j95Var, sc5Var, 2, value119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1110 = entry.getKey();
                                            Object value1110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1110);
                                            t95.m9992b(j95Var, sc5Var, 2, value1110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111 = entry.getKey();
                                            Object value1111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1112 = entry.getKey();
                                            Object value1112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1112);
                                            t95.m9992b(j95Var, sc5Var, 2, value1112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1113 = entry.getKey();
                                            Object value1113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1113);
                                            t95.m9992b(j95Var, sc5Var, 2, value1113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1114 = entry.getKey();
                                            Object value1114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1114);
                                            t95.m9992b(j95Var, sc5Var, 2, value1114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1115 = entry.getKey();
                                            Object value1115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1115);
                                            t95.m9992b(j95Var, sc5Var, 2, value1115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue2 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1116 = entry.getKey();
                                            Object value1116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1116);
                                            t95.m9992b(j95Var, sc5Var, 2, value1116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue2 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue2 + jLongValue2) ^ (jLongValue2 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1117 = entry.getKey();
                                            Object value1117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1117);
                                            t95.m9992b(j95Var, sc5Var, 2, value1117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 2:
                                    i6 = i6;
                                    i8 = i8;
                                    iM6371b = j95.m6371b(((Long) key).longValue());
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1118 = entry.getKey();
                                            Object value1118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1118);
                                            t95.m9992b(j95Var, sc5Var, 2, value1118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1119 = entry.getKey();
                                            Object value1119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1119);
                                            t95.m9992b(j95Var, sc5Var, 2, value1119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11110 = entry.getKey();
                                            Object value11110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11110);
                                            t95.m9992b(j95Var, sc5Var, 2, value11110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111 = entry.getKey();
                                            Object value11111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11112 = entry.getKey();
                                            Object value11112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11112);
                                            t95.m9992b(j95Var, sc5Var, 2, value11112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11113 = entry.getKey();
                                            Object value11113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11113);
                                            t95.m9992b(j95Var, sc5Var, 2, value11113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11114 = entry.getKey();
                                            Object value11114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11114);
                                            t95.m9992b(j95Var, sc5Var, 2, value11114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11115 = entry.getKey();
                                            Object value11115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11115);
                                            t95.m9992b(j95Var, sc5Var, 2, value11115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11116 = entry.getKey();
                                            Object value11116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11116);
                                            t95.m9992b(j95Var, sc5Var, 2, value11116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11117 = entry.getKey();
                                            Object value11117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11117);
                                            t95.m9992b(j95Var, sc5Var, 2, value11117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11118 = entry.getKey();
                                            Object value11118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11118);
                                            t95.m9992b(j95Var, sc5Var, 2, value11118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11119 = entry.getKey();
                                            Object value11119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11119);
                                            t95.m9992b(j95Var, sc5Var, 2, value11119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111110 = entry.getKey();
                                            Object value111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111 = entry.getKey();
                                            Object value111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111112 = entry.getKey();
                                            Object value111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111113 = entry.getKey();
                                            Object value111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue3 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111114 = entry.getKey();
                                            Object value111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue3 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue3 + jLongValue3) ^ (jLongValue3 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111115 = entry.getKey();
                                            Object value111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 3:
                                    i6 = i6;
                                    i8 = i8;
                                    iM6371b = j95.m6371b(((Long) key).longValue());
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111116 = entry.getKey();
                                            Object value111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111117 = entry.getKey();
                                            Object value111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111118 = entry.getKey();
                                            Object value111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111119 = entry.getKey();
                                            Object value111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111110 = entry.getKey();
                                            Object value1111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111 = entry.getKey();
                                            Object value1111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111112 = entry.getKey();
                                            Object value1111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111113 = entry.getKey();
                                            Object value1111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111114 = entry.getKey();
                                            Object value1111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111115 = entry.getKey();
                                            Object value1111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111116 = entry.getKey();
                                            Object value1111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111117 = entry.getKey();
                                            Object value1111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111118 = entry.getKey();
                                            Object value1111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111119 = entry.getKey();
                                            Object value1111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111110 = entry.getKey();
                                            Object value11111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111 = entry.getKey();
                                            Object value11111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue4 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue4 >> 31) ^ (iIntValue4 + iIntValue4));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111112 = entry.getKey();
                                            Object value11111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue4 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue4 + jLongValue4) ^ (jLongValue4 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111113 = entry.getKey();
                                            Object value11111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 4:
                                    i6 = i6;
                                    i8 = i8;
                                    iM6371b = j95.m6371b(((Integer) key).intValue());
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111114 = entry.getKey();
                                            Object value11111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111115 = entry.getKey();
                                            Object value11111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111116 = entry.getKey();
                                            Object value11111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111117 = entry.getKey();
                                            Object value11111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111118 = entry.getKey();
                                            Object value11111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111119 = entry.getKey();
                                            Object value11111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111110 = entry.getKey();
                                            Object value111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111 = entry.getKey();
                                            Object value111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111112 = entry.getKey();
                                            Object value111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111113 = entry.getKey();
                                            Object value111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111114 = entry.getKey();
                                            Object value111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111115 = entry.getKey();
                                            Object value111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111116 = entry.getKey();
                                            Object value111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111117 = entry.getKey();
                                            Object value111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111118 = entry.getKey();
                                            Object value111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111119 = entry.getKey();
                                            Object value111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue5 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue5 >> 31) ^ (iIntValue5 + iIntValue5));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111110 = entry.getKey();
                                            Object value1111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue5 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue5 + jLongValue5) ^ (jLongValue5 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111 = entry.getKey();
                                            Object value1111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 5:
                                    ((Long) key).getClass();
                                    iM6371b = 8;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111112 = entry.getKey();
                                            Object value1111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111113 = entry.getKey();
                                            Object value1111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111114 = entry.getKey();
                                            Object value1111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111115 = entry.getKey();
                                            Object value1111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111116 = entry.getKey();
                                            Object value1111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111117 = entry.getKey();
                                            Object value1111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111118 = entry.getKey();
                                            Object value1111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111119 = entry.getKey();
                                            Object value1111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111110 = entry.getKey();
                                            Object value11111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111 = entry.getKey();
                                            Object value11111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111112 = entry.getKey();
                                            Object value11111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111113 = entry.getKey();
                                            Object value11111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111114 = entry.getKey();
                                            Object value11111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111115 = entry.getKey();
                                            Object value11111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111116 = entry.getKey();
                                            Object value11111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111117 = entry.getKey();
                                            Object value11111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue6 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue6 >> 31) ^ (iIntValue6 + iIntValue6));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111118 = entry.getKey();
                                            Object value11111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue6 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue6 + jLongValue6) ^ (jLongValue6 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111119 = entry.getKey();
                                            Object value11111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 6:
                                    ((Integer) key).getClass();
                                    iM6371b = 4;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111110 = entry.getKey();
                                            Object value111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111 = entry.getKey();
                                            Object value111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111112 = entry.getKey();
                                            Object value111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111113 = entry.getKey();
                                            Object value111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111114 = entry.getKey();
                                            Object value111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111115 = entry.getKey();
                                            Object value111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111116 = entry.getKey();
                                            Object value111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111117 = entry.getKey();
                                            Object value111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111118 = entry.getKey();
                                            Object value111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111119 = entry.getKey();
                                            Object value111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111110 = entry.getKey();
                                            Object value1111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111 = entry.getKey();
                                            Object value1111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111112 = entry.getKey();
                                            Object value1111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111113 = entry.getKey();
                                            Object value1111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111114 = entry.getKey();
                                            Object value1111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111115 = entry.getKey();
                                            Object value1111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue7 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue7 >> 31) ^ (iIntValue7 + iIntValue7));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111116 = entry.getKey();
                                            Object value1111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue7 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue7 + jLongValue7) ^ (jLongValue7 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111117 = entry.getKey();
                                            Object value1111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 7:
                                    i6 = i6;
                                    i8 = i8;
                                    ((Boolean) key).getClass();
                                    iM6371b = 1;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111118 = entry.getKey();
                                            Object value1111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111119 = entry.getKey();
                                            Object value1111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111110 = entry.getKey();
                                            Object value11111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111 = entry.getKey();
                                            Object value11111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111112 = entry.getKey();
                                            Object value11111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111113 = entry.getKey();
                                            Object value11111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111114 = entry.getKey();
                                            Object value11111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111115 = entry.getKey();
                                            Object value11111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111116 = entry.getKey();
                                            Object value11111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111117 = entry.getKey();
                                            Object value11111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111118 = entry.getKey();
                                            Object value11111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111119 = entry.getKey();
                                            Object value11111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111110 = entry.getKey();
                                            Object value111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111 = entry.getKey();
                                            Object value111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111112 = entry.getKey();
                                            Object value111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111113 = entry.getKey();
                                            Object value111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue8 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue8 >> 31) ^ (iIntValue8 + iIntValue8));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111114 = entry.getKey();
                                            Object value111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue8 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue8 + jLongValue8) ^ (jLongValue8 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111115 = entry.getKey();
                                            Object value111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 8:
                                    i6 = i6;
                                    i8 = i8;
                                    if (key instanceof v85) {
                                        iM9495b = ((v85) key).mo9762b();
                                        iM6370a = j95.m6370a(iM9495b);
                                    } else {
                                        iM9495b = rc5.m9495b((String) key);
                                        iM6370a = j95.m6370a(iM9495b);
                                    }
                                    iM6371b = iM9495b + iM6370a;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111116 = entry.getKey();
                                            Object value111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111117 = entry.getKey();
                                            Object value111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111118 = entry.getKey();
                                            Object value111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111119 = entry.getKey();
                                            Object value111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111110 = entry.getKey();
                                            Object value1111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111 = entry.getKey();
                                            Object value1111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111112 = entry.getKey();
                                            Object value1111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111113 = entry.getKey();
                                            Object value1111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111114 = entry.getKey();
                                            Object value1111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111115 = entry.getKey();
                                            Object value1111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111116 = entry.getKey();
                                            Object value1111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111117 = entry.getKey();
                                            Object value1111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111118 = entry.getKey();
                                            Object value1111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111119 = entry.getKey();
                                            Object value1111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111110 = entry.getKey();
                                            Object value11111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111 = entry.getKey();
                                            Object value11111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue9 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue9 >> 31) ^ (iIntValue9 + iIntValue9));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111112 = entry.getKey();
                                            Object value11111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue9 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue9 + jLongValue9) ^ (jLongValue9 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111113 = entry.getKey();
                                            Object value11111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 9:
                                    i6 = i6;
                                    i8 = i8;
                                    iM6371b = ((aa5) ((o85) key)).m284m();
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111114 = entry.getKey();
                                            Object value11111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111115 = entry.getKey();
                                            Object value11111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111116 = entry.getKey();
                                            Object value11111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111117 = entry.getKey();
                                            Object value11111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111118 = entry.getKey();
                                            Object value11111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111119 = entry.getKey();
                                            Object value11111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111110 = entry.getKey();
                                            Object value111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111 = entry.getKey();
                                            Object value111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111112 = entry.getKey();
                                            Object value111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111113 = entry.getKey();
                                            Object value111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111114 = entry.getKey();
                                            Object value111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111115 = entry.getKey();
                                            Object value111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111116 = entry.getKey();
                                            Object value111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111117 = entry.getKey();
                                            Object value111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111118 = entry.getKey();
                                            Object value111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111119 = entry.getKey();
                                            Object value111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue10 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue10 >> 31) ^ (iIntValue10 + iIntValue10));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111110 = entry.getKey();
                                            Object value1111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue10 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue10 + jLongValue10) ^ (jLongValue10 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111 = entry.getKey();
                                            Object value1111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 10:
                                    i6 = i6;
                                    i8 = i8;
                                    iM9495b = ((aa5) ((o85) key)).m284m();
                                    iM6370a = j95.m6370a(iM9495b);
                                    iM6371b = iM9495b + iM6370a;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111112 = entry.getKey();
                                            Object value1111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111113 = entry.getKey();
                                            Object value1111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111114 = entry.getKey();
                                            Object value1111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111115 = entry.getKey();
                                            Object value1111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111116 = entry.getKey();
                                            Object value1111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111117 = entry.getKey();
                                            Object value1111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111118 = entry.getKey();
                                            Object value1111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111119 = entry.getKey();
                                            Object value1111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111110 = entry.getKey();
                                            Object value11111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111 = entry.getKey();
                                            Object value11111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111112 = entry.getKey();
                                            Object value11111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111113 = entry.getKey();
                                            Object value11111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111114 = entry.getKey();
                                            Object value11111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111115 = entry.getKey();
                                            Object value11111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111116 = entry.getKey();
                                            Object value11111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111117 = entry.getKey();
                                            Object value11111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue11 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue11 >> 31) ^ (iIntValue11 + iIntValue11));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111118 = entry.getKey();
                                            Object value11111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue11 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue11 + jLongValue11) ^ (jLongValue11 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111119 = entry.getKey();
                                            Object value11111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 11:
                                    i6 = i6;
                                    i8 = i8;
                                    if (key instanceof v85) {
                                        iM9495b = ((v85) key).mo9762b();
                                        iM6370a = j95.m6370a(iM9495b);
                                    } else {
                                        iM9495b = ((byte[]) key).length;
                                        iM6370a = j95.m6370a(iM9495b);
                                    }
                                    iM6371b = iM9495b + iM6370a;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111110 = entry.getKey();
                                            Object value111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111112 = entry.getKey();
                                            Object value111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111113 = entry.getKey();
                                            Object value111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111114 = entry.getKey();
                                            Object value111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111115 = entry.getKey();
                                            Object value111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111116 = entry.getKey();
                                            Object value111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111117 = entry.getKey();
                                            Object value111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111118 = entry.getKey();
                                            Object value111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111119 = entry.getKey();
                                            Object value111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue12 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue12 >> 31) ^ (iIntValue12 + iIntValue12));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue12 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue12 + jLongValue12) ^ (jLongValue12 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 12:
                                    i6 = i6;
                                    i8 = i8;
                                    iM6371b = j95.m6370a(((Integer) key).intValue());
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue13 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue13 >> 31) ^ (iIntValue13 + iIntValue13));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue13 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue13 + jLongValue13) ^ (jLongValue13 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 13:
                                    i6 = i6;
                                    if (key instanceof ea5) {
                                        i8 = i8;
                                        iM6371b = j95.m6371b(((ea5) key).zza());
                                    } else {
                                        i8 = i8;
                                        iM6371b = j95.m6371b(((Integer) key).intValue());
                                    }
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue14 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue14 >> 31) ^ (iIntValue14 + iIntValue14));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue14 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue14 + jLongValue14) ^ (jLongValue14 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    iM6371b = 4;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue15 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue15 >> 31) ^ (iIntValue15 + iIntValue15));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue15 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue15 + jLongValue15) ^ (jLongValue15 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    iM6371b = 8;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue16 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue16 >> 31) ^ (iIntValue16 + iIntValue16));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue16 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue16 + jLongValue16) ^ (jLongValue16 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 16:
                                    int iIntValue17 = ((Integer) key).intValue();
                                    iM6370a2 = j95.m6370a((iIntValue17 + iIntValue17) ^ (iIntValue17 >> 31));
                                    i6 = i6;
                                    i8 = i8;
                                    iM6371b = iM6370a2;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue18 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue18 >> 31) ^ (iIntValue18 + iIntValue18));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue17 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue17 + jLongValue17) ^ (jLongValue17 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 17:
                                    long jLongValue18 = ((Long) key).longValue();
                                    iM6370a2 = j95.m6371b((jLongValue18 + jLongValue18) ^ (jLongValue18 >> 63));
                                    i6 = i6;
                                    i8 = i8;
                                    iM6371b = iM6370a2;
                                    i4 = iM6371b + iM6370a5;
                                    iM6370a3 = j95.m6370a(16);
                                    if (sc5Var == sc5Var3) {
                                        iM6370a3 += iM6370a3;
                                    }
                                    switch (sc5Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key1111111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key1111111111111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value1111111111111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 2:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 3:
                                            iM6371b2 = j95.m6371b(((Long) value).longValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 4:
                                            iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iM6371b2 = 1;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 8:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = rc5.m9495b((String) value);
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111111116 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111116);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111116);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 9:
                                            iM6371b2 = ((aa5) ((o85) value)).m284m();
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111111117 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111117);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111117);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 10:
                                            iM9495b2 = ((aa5) ((o85) value)).m284m();
                                            iM6370a4 = j95.m6370a(iM9495b2);
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111111118 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111118);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111118);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 11:
                                            if (value instanceof v85) {
                                                iM9495b2 = ((v85) value).mo9762b();
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            } else {
                                                iM9495b2 = ((byte[]) value).length;
                                                iM6370a4 = j95.m6370a(iM9495b2);
                                            }
                                            iM6371b2 = iM9495b2 + iM6370a4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key11111111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111111119 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key11111111111111111111111111111119);
                                            t95.m9992b(j95Var, sc5Var, 2, value11111111111111111111111111111119);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 12:
                                            iM6371b2 = j95.m6370a(((Integer) value).intValue());
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111111110 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111111110);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111111110);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 13:
                                            if (value instanceof ea5) {
                                                iM6371b2 = j95.m6371b(((ea5) value).zza());
                                            } else {
                                                iM6371b2 = j95.m6371b(((Integer) value).intValue());
                                            }
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111111 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111111111);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111111111);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM6371b2 = 4;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111111112 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111111112);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111111112);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM6371b2 = 8;
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111111113 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111111113);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111111113);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 16:
                                            int iIntValue19 = ((Integer) value).intValue();
                                            iM6371b2 = j95.m6370a((iIntValue19 >> 31) ^ (iIntValue19 + iIntValue19));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111111114 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111111114);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111111114);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        case 17:
                                            long jLongValue19 = ((Long) value).longValue();
                                            iM6371b2 = j95.m6371b((jLongValue19 + jLongValue19) ^ (jLongValue19 >> 63));
                                            j95Var.mo261r(iM6371b2 + iM6370a3 + i4);
                                            Object key111111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111111115 = entry.getValue();
                                            t95.m9992b(j95Var, sc5Var2, 1, key111111111111111111111111111111115);
                                            t95.m9992b(j95Var, sc5Var, 2, value111111111111111111111111111111115);
                                            i6 = i6;
                                            i8 = i8;
                                            break;
                                        default:
                                            gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                default:
                                    gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                                    break;
                            }
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 51:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo252i(i9, Double.doubleToRawLongBits(((Double) mc5.m7459i(j, obj)).doubleValue()));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 52:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo250g(i9, Float.floatToRawIntBits(((Float) mc5.m7459i(j, obj)).floatValue()));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo251h(i9, m7145n(j, obj));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 54:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo251h(i9, m7145n(j, obj));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo248e(i9, m7144m(j, obj));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 56:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo252i(i9, m7145n(j, obj));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 57:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo250g(i9, m7144m(j, obj));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 58:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo253j(i9, ((Boolean) mc5.m7459i(j, obj)).booleanValue());
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 59:
                    if (m7172s(obj, i9, i7)) {
                        Object object4 = unsafe.getObject(obj, j);
                        if (object4 instanceof String) {
                            j95Var.mo254k(i9, (String) object4);
                        } else {
                            j95Var.mo255l(i9, (v85) object4);
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    if (m7172s(obj, i9, i7)) {
                        l95Var.m7115e(i9, unsafe.getObject(obj, j), m7150B(i7));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 61:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo255l(i9, (v85) unsafe.getObject(obj, j));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 62:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo249f(i9, m7144m(j, obj));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 63:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo248e(i9, m7144m(j, obj));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 64:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo250g(i9, m7144m(j, obj));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 65:
                    if (m7172s(obj, i9, i7)) {
                        j95Var.mo252i(i9, m7145n(j, obj));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 66:
                    if (m7172s(obj, i9, i7)) {
                        int iM7144m = m7144m(j, obj);
                        j95Var.mo249f(i9, (iM7144m >> 31) ^ (iM7144m + iM7144m));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (m7172s(obj, i9, i7)) {
                        long jM7145n = m7145n(j, obj);
                        j95Var.mo251h(i9, (jM7145n >> 63) ^ (jM7145n + jM7145n));
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 68:
                    if (m7172s(obj, i9, i7)) {
                        Object object5 = unsafe.getObject(obj, j);
                        j95Var.mo247d(i9, 3);
                        m7150B(i7).mo7163e((o85) object5, l95Var);
                        j95Var.mo247d(i9, 4);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                default:
                    i7 += 3;
                    i5 = 1048575;
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // p000.yb5
    /* JADX INFO: renamed from: f */
    public final void mo7164f(Object obj, Object obj2) {
        Object obj3;
        m7143l(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f9776a;
            if (i >= iArr.length) {
                zb5.m11914b(obj, obj2);
                return;
            }
            int iM7167i = m7167i(i);
            int i2 = 1048575 & iM7167i;
            int iM7141j = m7141j(iM7167i);
            int i3 = iArr[i];
            long j = i2;
            switch (iM7141j) {
                case 0:
                    if (!m7170q(i, obj2)) {
                        obj3 = obj;
                    } else {
                        xj0 xj0Var = mc5.f10494c;
                        obj3 = obj;
                        xj0Var.mo6730O(obj3, j, xj0Var.mo6729M(j, obj2));
                        m7171r(i, obj3);
                    }
                    break;
                case 1:
                    if (m7170q(i, obj2)) {
                        xj0 xj0Var2 = mc5.f10494c;
                        xj0Var2.mo6728L(obj, j, xj0Var2.mo6727G(j, obj2));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m7170q(i, obj2)) {
                        mc5.m7458h(obj, j, mc5.m7457g(j, obj2));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m7170q(i, obj2)) {
                        mc5.m7458h(obj, j, mc5.m7457g(j, obj2));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m7170q(i, obj2)) {
                        mc5.m7456f(obj, j, mc5.m7455e(obj2, j));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m7170q(i, obj2)) {
                        mc5.m7458h(obj, j, mc5.m7457g(j, obj2));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m7170q(i, obj2)) {
                        mc5.m7456f(obj, j, mc5.m7455e(obj2, j));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m7170q(i, obj2)) {
                        xj0 xj0Var3 = mc5.f10494c;
                        xj0Var3.mo6726F(obj, j, xj0Var3.mo6725A(j, obj2));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m7170q(i, obj2)) {
                        mc5.m7460j(obj, j, mc5.m7459i(j, obj2));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m7176z(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m7170q(i, obj2)) {
                        mc5.m7460j(obj, j, mc5.m7459i(j, obj2));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m7170q(i, obj2)) {
                        mc5.m7456f(obj, j, mc5.m7455e(obj2, j));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m7170q(i, obj2)) {
                        mc5.m7456f(obj, j, mc5.m7455e(obj2, j));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m7170q(i, obj2)) {
                        mc5.m7456f(obj, j, mc5.m7455e(obj2, j));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m7170q(i, obj2)) {
                        mc5.m7458h(obj, j, mc5.m7457g(j, obj2));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m7170q(i, obj2)) {
                        mc5.m7456f(obj, j, mc5.m7455e(obj2, j));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m7170q(i, obj2)) {
                        mc5.m7458h(obj, j, mc5.m7457g(j, obj2));
                        m7171r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m7176z(i, obj, obj2);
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
                    ma5 ma5VarZzg = (ma5) mc5.m7459i(j, obj);
                    ma5 ma5Var = (ma5) mc5.m7459i(j, obj2);
                    int size = ma5VarZzg.size();
                    int size2 = ma5Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((p85) ma5VarZzg).f13257a) {
                            ma5VarZzg = ma5VarZzg.zzg(size2 + size);
                        }
                        ma5VarZzg.addAll(ma5Var);
                    }
                    if (size > 0) {
                        ma5Var = ma5VarZzg;
                    }
                    mc5.m7460j(obj, j, ma5Var);
                    obj3 = obj;
                    break;
                case 50:
                    xp0 xp0Var = zb5.f20423a;
                    mc5.m7460j(obj, j, sl4.m9865g(mc5.m7459i(j, obj), mc5.m7459i(j, obj2)));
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
                    if (m7172s(obj2, i3, i)) {
                        mc5.m7460j(obj, j, mc5.m7459i(j, obj2));
                        m7173t(obj, i3, i);
                    }
                    obj3 = obj;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    m7149A(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (m7172s(obj2, i3, i)) {
                        mc5.m7460j(obj, j, mc5.m7459i(j, obj2));
                        m7173t(obj, i3, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m7149A(i, obj, obj2);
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

    @Override // p000.yb5
    /* JADX INFO: renamed from: g */
    public final void mo7165g(Object obj, byte[] bArr, int i, int i2, r85 r85Var) {
        m7175w(obj, bArr, i, i2, 0, r85Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[SYNTHETIC] */
    @Override // p000.yb5
    /* JADX INFO: renamed from: h */
    public final void mo7166h(Object obj) {
        if (!m7142k(obj)) {
            return;
        }
        if (obj instanceof aa5) {
            aa5 aa5Var = (aa5) obj;
            aa5Var.m283l();
            aa5Var.zza = 0;
            aa5Var.m279h();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.f9776a;
            if (i >= iArr.length) {
                this.f9785j.getClass();
                hc5 hc5Var = ((aa5) obj).zzc;
                if (hc5Var.f6507e) {
                    hc5Var.f6507e = false;
                    return;
                }
                return;
            }
            int iM7167i = m7167i(i);
            int i2 = 1048575 & iM7167i;
            int iM7141j = m7141j(iM7167i);
            long j = i2;
            if (iM7141j != 9) {
                if (iM7141j != 60 && iM7141j != 68) {
                    switch (iM7141j) {
                        case 17:
                            if (m7170q(i, obj)) {
                                m7150B(i).mo7166h(f9775l.getObject(obj, j));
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
                            p85 p85Var = (p85) ((ma5) mc5.m7459i(j, obj));
                            if (p85Var.f13257a) {
                                p85Var.f13257a = false;
                            }
                            break;
                        case 50:
                            Unsafe unsafe = f9775l;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((ya5) object).f19561a = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (m7172s(obj, iArr[i], i)) {
                    m7150B(i).mo7166h(f9775l.getObject(obj, j));
                }
            } else if (m7170q(i, obj)) {
                m7150B(i).mo7166h(f9775l.getObject(obj, j));
            }
            i += 3;
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m7167i(int i) {
        return this.f9776a[i + 1];
    }

    /* JADX INFO: renamed from: o */
    public final boolean m7168o(aa5 aa5Var, aa5 aa5Var2, int i) {
        return m7170q(i, aa5Var) == m7170q(i, aa5Var2);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m7169p(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return m7170q(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    /* JADX INFO: renamed from: q */
    public final boolean m7170q(int i, Object obj) {
        int i2 = this.f9776a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & mc5.m7455e(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iM7167i = m7167i(i);
        long j2 = iM7167i & 1048575;
        switch (m7141j(iM7167i)) {
            case 0:
                if (Double.doubleToRawLongBits(mc5.f10494c.mo6729M(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(mc5.f10494c.mo6727G(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (mc5.m7457g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (mc5.m7457g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (mc5.m7455e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (mc5.m7457g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (mc5.m7455e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return mc5.f10494c.mo6725A(j2, obj);
            case 8:
                Object objM7459i = mc5.m7459i(j2, obj);
                if (objM7459i instanceof String) {
                    if (((String) objM7459i).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objM7459i instanceof v85)) {
                    a73.m203n();
                    return false;
                }
                if (v85.f17534b.equals(objM7459i)) {
                    return false;
                }
                return true;
            case 9:
                if (mc5.m7459i(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (v85.f17534b.equals(mc5.m7459i(j2, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (mc5.m7455e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (mc5.m7455e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (mc5.m7455e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (mc5.m7457g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (mc5.m7455e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (mc5.m7457g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (mc5.m7459i(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                a73.m203n();
                return false;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m7171r(int i, Object obj) {
        int i2 = this.f9776a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        mc5.m7456f(obj, j, (1 << (i2 >>> 20)) | mc5.m7455e(obj, j));
    }

    /* JADX INFO: renamed from: s */
    public final boolean m7172s(Object obj, int i, int i2) {
        return mc5.m7455e(obj, (long) (this.f9776a[i2 + 2] & 1048575)) == i;
    }

    /* JADX INFO: renamed from: t */
    public final void m7173t(Object obj, int i, int i2) {
        mc5.m7456f(obj, this.f9776a[i2 + 2] & 1048575, i);
    }

    /* JADX INFO: renamed from: u */
    public final int m7174u(int i, int i2) {
        int[] iArr = this.f9776a;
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
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 36121. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: w */
    public final int m7175w(java.lang.Object r35, byte[] r36, int r37, int r38, int r39, p000.r85 r40) {
        /*
            Method dump skipped, instruction units count: 3612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lb5.m7175w(java.lang.Object, byte[], int, int, int, r85):int");
    }

    /* JADX INFO: renamed from: z */
    public final void m7176z(int i, Object obj, Object obj2) {
        if (m7170q(i, obj2)) {
            int iM7167i = m7167i(i) & 1048575;
            Unsafe unsafe = f9775l;
            long j = iM7167i;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i2 = this.f9776a[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            yb5 yb5VarM7150B = m7150B(i);
            if (!m7170q(i, obj)) {
                if (m7142k(object)) {
                    aa5 aa5VarZza = yb5VarM7150B.zza();
                    yb5VarM7150B.mo7164f(aa5VarZza, object);
                    unsafe.putObject(obj, j, aa5VarZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                m7171r(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!m7142k(object2)) {
                aa5 aa5VarZza2 = yb5VarM7150B.zza();
                yb5VarM7150B.mo7164f(aa5VarZza2, object2);
                unsafe.putObject(obj, j, aa5VarZza2);
                object2 = aa5VarZza2;
            }
            yb5VarM7150B.mo7164f(object2, object);
        }
    }

    @Override // p000.yb5
    public final aa5 zza() {
        return ((aa5) this.f9780e).m280i();
    }

    @Override // p000.yb5
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.f9783h) {
            int i6 = this.f9782g[i3];
            int iM7167i = this.m7167i(i6);
            int[] iArr = this.f9776a;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i5) {
                if (i8 != 1048575) {
                    i4 = f9775l.getInt(obj, i8);
                }
                i2 = i4;
                i = i8;
            } else {
                i = i5;
                i2 = i4;
            }
            lb5 lb5Var = this;
            Object obj2 = obj;
            if ((268435456 & iM7167i) == 0 || lb5Var.m7169p(obj2, i6, i, i2, i9)) {
                int iM7141j = m7141j(iM7167i);
                if (iM7141j != 9 && iM7141j != 17) {
                    if (iM7141j != 27) {
                        if (iM7141j == 60 || iM7141j == 68) {
                            if (!lb5Var.m7172s(obj2, iArr[i6], i6) || lb5Var.m7150B(i6).zzl(mc5.m7459i(iM7167i & 1048575, obj2))) {
                                i3++;
                                this = lb5Var;
                                obj = obj2;
                                i5 = i;
                                i4 = i2;
                            }
                        } else if (iM7141j != 49) {
                            if (iM7141j != 50) {
                                continue;
                            } else {
                                ya5 ya5Var = (ya5) mc5.m7459i(iM7167i & 1048575, obj2);
                                if (!ya5Var.isEmpty() && ((sc5) ((wa5) lb5Var.m7151C(i6)).f18186a.f8404c).f15363a == uc5.f16903x) {
                                    yb5 yb5VarM10008a = null;
                                    for (Object obj3 : ya5Var.values()) {
                                        if (yb5VarM10008a == null) {
                                            yb5VarM10008a = tb5.f16027c.m10008a(obj3.getClass());
                                        }
                                        if (!yb5VarM10008a.zzl(obj3)) {
                                        }
                                    }
                                }
                            }
                            i3++;
                            this = lb5Var;
                            obj = obj2;
                            i5 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) mc5.m7459i(iM7167i & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        yb5 yb5VarM7150B = lb5Var.m7150B(i6);
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            if (yb5VarM7150B.zzl(list.get(i10))) {
                            }
                        }
                    }
                    i3++;
                    this = lb5Var;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                } else if (!lb5Var.m7169p(obj2, i6, i, i2, i9) || lb5Var.m7150B(i6).zzl(mc5.m7459i(iM7167i & 1048575, obj2))) {
                    i3++;
                    this = lb5Var;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }
}
