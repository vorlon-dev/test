package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wx1 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final wx1 f18586a = new wx1();

    /* JADX INFO: renamed from: b */
    public static final tf3 f18587b = new tf3("kotlin.time.Instant", sf3.f15420w);

    /* JADX WARN: Code duplicated, block: B:195:0x046e  */
    /* JADX WARN: Code duplicated, block: B:196:0x0491  */
    /* JADX WARN: Instruction removed from duplicated block: B:195:0x046e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:196:0x0491, please report this as an issue */
    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        int i;
        vx1 vx1VarM8063R;
        int i2;
        int i3;
        int i4;
        char cCharAt;
        char cCharAt2;
        px1 px1Var = qx1.Companion;
        String strMo3036y = nh0Var.mo3036y();
        px1Var.getClass();
        strMo3036y.getClass();
        if (strMo3036y.length() == 0) {
            vx1VarM8063R = new tx1("An empty string is not a valid Instant", strMo3036y);
        } else {
            char cCharAt3 = strMo3036y.charAt(0);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                i = 1;
            } else {
                i = 0;
                cCharAt3 = ' ';
            }
            int iCharAt = 0;
            int i5 = i;
            while (i5 < strMo3036y.length() && '0' <= (cCharAt2 = strMo3036y.charAt(i5)) && cCharAt2 < ':') {
                iCharAt = (iCharAt * 10) + (strMo3036y.charAt(i5) - '0');
                i5++;
            }
            int i6 = i5 - i;
            if (i6 > 10) {
                vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected at most 10 digits for the year number, got " + i6 + " digits");
            } else if (i6 == 10 && strMo3036y.charAt(i) >= '2') {
                vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected at most 9 digits for the year number or year 1000000000, got " + i6 + " digits");
            } else if (i6 < 4) {
                vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "The year number must be padded to 4 digits, got " + i6 + " digits");
            } else if (cCharAt3 == '+' && i6 == 4) {
                vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (cCharAt3 != ' ' || i6 == 4) {
                if (cCharAt3 == '-') {
                    iCharAt = -iCharAt;
                }
                int i7 = i5 + 16;
                if (strMo3036y.length() < i7) {
                    vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "The input string is too short");
                } else {
                    tx1 tx1VarM8063R = AbstractC2606oe.m8063R(strMo3036y, "'-'", i5, new ui1(21));
                    if (tx1VarM8063R != null) {
                        vx1VarM8063R = tx1VarM8063R;
                    } else {
                        vx1VarM8063R = AbstractC2606oe.m8063R(strMo3036y, "'-'", i5 + 3, new ui1(22));
                        if (vx1VarM8063R == null && (vx1VarM8063R = AbstractC2606oe.m8063R(strMo3036y, "'T' or 't'", i5 + 6, new ui1(23))) == null && (vx1VarM8063R = AbstractC2606oe.m8063R(strMo3036y, "':'", i5 + 9, new ui1(24))) == null && (vx1VarM8063R = AbstractC2606oe.m8063R(strMo3036y, "':'", i5 + 12, new ui1(25))) == null) {
                            int[] iArr = AbstractC2606oe.f11760c;
                            for (int i8 = 0; i8 < 10; i8++) {
                                tx1 tx1VarM8063R2 = AbstractC2606oe.m8063R(strMo3036y, "an ASCII digit", iArr[i8] + i5, new ui1(26));
                                if (tx1VarM8063R2 != null) {
                                    vx1VarM8063R = tx1VarM8063R2;
                                }
                            }
                            int iM8065T = AbstractC2606oe.m8065T(i5 + 1, strMo3036y);
                            int iM8065T2 = AbstractC2606oe.m8065T(i5 + 4, strMo3036y);
                            int iM8065T3 = AbstractC2606oe.m8065T(i5 + 7, strMo3036y);
                            int iM8065T4 = AbstractC2606oe.m8065T(i5 + 10, strMo3036y);
                            int iM8065T5 = AbstractC2606oe.m8065T(i5 + 13, strMo3036y);
                            int i9 = i5 + 15;
                            if (strMo3036y.charAt(i9) == '.') {
                                i9 = i7;
                                int iCharAt2 = 0;
                                while (i9 < strMo3036y.length() && '0' <= (cCharAt = strMo3036y.charAt(i9)) && cCharAt < ':') {
                                    iCharAt2 = (iCharAt2 * 10) + (strMo3036y.charAt(i9) - '0');
                                    i9++;
                                }
                                int i10 = i9 - i7;
                                if (1 > i10 || i10 >= 10) {
                                    vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "1..9 digits are supported for the fraction of the second, got " + i10 + " digits");
                                } else {
                                    i2 = iCharAt2 * AbstractC2606oe.f11759b[9 - i10];
                                }
                            } else {
                                i2 = 0;
                            }
                            if (i9 >= strMo3036y.length()) {
                                vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "The UTC offset at the end of the string is missing");
                            } else {
                                char cCharAt4 = strMo3036y.charAt(i9);
                                if (cCharAt4 == '+' || cCharAt4 == '-') {
                                    int length = strMo3036y.length() - i9;
                                    if (length > 9) {
                                        vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "The UTC offset string \"" + AbstractC2606oe.m8081e0(16, strMo3036y.subSequence(i9, strMo3036y.length()).toString()) + "\" is too long");
                                    } else if (length % 3 != 0) {
                                        vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Invalid UTC offset string \"" + strMo3036y.subSequence(i9, strMo3036y.length()).toString() + '\"');
                                    } else {
                                        int[] iArr2 = AbstractC2606oe.f11761d;
                                        int i11 = 0;
                                        for (int i12 = 2; i11 < i12; i12 = 2) {
                                            int i13 = i9 + iArr2[i11];
                                            if (i13 >= strMo3036y.length()) {
                                                break;
                                            }
                                            if (strMo3036y.charAt(i13) != ':') {
                                                StringBuilder sbM7639o = n32.m7639o(i13, "Expected ':' at index ", ", got '");
                                                sbM7639o.append(strMo3036y.charAt(i13));
                                                sbM7639o.append('\'');
                                                vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, sbM7639o.toString());
                                            } else {
                                                i11++;
                                            }
                                        }
                                        int[] iArr3 = AbstractC2606oe.f11762e;
                                        int i14 = 0;
                                        while (i14 < 6 && (i4 = iArr3[i14] + i9) < strMo3036y.length()) {
                                            char cCharAt5 = strMo3036y.charAt(i4);
                                            int[] iArr4 = iArr3;
                                            if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                                StringBuilder sbM7639o2 = n32.m7639o(i4, "Expected an ASCII digit at index ", ", got '");
                                                sbM7639o2.append(strMo3036y.charAt(i4));
                                                sbM7639o2.append('\'');
                                                vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, sbM7639o2.toString());
                                            } else {
                                                i14++;
                                                iArr3 = iArr4;
                                            }
                                        }
                                        int iM8065T6 = AbstractC2606oe.m8065T(i9 + 1, strMo3036y);
                                        int iM8065T7 = length > 3 ? AbstractC2606oe.m8065T(i9 + 4, strMo3036y) : 0;
                                        int iM8065T8 = length > 6 ? AbstractC2606oe.m8065T(i9 + 7, strMo3036y) : 0;
                                        if (iM8065T7 > 59) {
                                            vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected offset-minute-of-hour in 0..59, got " + iM8065T7);
                                        } else if (iM8065T8 > 59) {
                                            vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected offset-second-of-minute in 0..59, got " + iM8065T8);
                                        } else if (iM8065T6 <= 17 || (iM8065T6 == 18 && iM8065T7 == 0 && iM8065T8 == 0)) {
                                            i3 = ((iM8065T7 * 60) + (iM8065T6 * 3600) + iM8065T8) * (cCharAt4 == '-' ? -1 : 1);
                                            if (1 <= iM8065T || iM8065T >= 13) {
                                                vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected a month number in 1..12, got " + iM8065T);
                                            } else if (1 > iM8065T2) {
                                                vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected a valid day-of-month for month " + iM8065T + " of year " + iCharAt + ", got " + iM8065T2);
                                            } else {
                                                int i15 = iCharAt & 3;
                                                if (iM8065T2 > (iM8065T != 2 ? (iM8065T == 4 || iM8065T == 6 || iM8065T == 9 || iM8065T == 11) ? 30 : 31 : i15 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0) ? 29 : 28)) {
                                                    vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected a valid day-of-month for month " + iM8065T + " of year " + iCharAt + ", got " + iM8065T2);
                                                } else if (iM8065T3 > 23) {
                                                    vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected hour in 0..23, got " + iM8065T3);
                                                } else if (iM8065T4 > 59) {
                                                    vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected minute-of-hour in 0..59, got " + iM8065T4);
                                                } else if (iM8065T5 > 59) {
                                                    vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected second-of-minute in 0..59, got " + iM8065T5);
                                                } else {
                                                    long j = iCharAt;
                                                    long j2 = 365 * j;
                                                    long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (((iM8065T * 367) - 362) / 12)) + ((long) (iM8065T2 - 1));
                                                    if (iM8065T > 2) {
                                                        j3 = (i15 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                    }
                                                    vx1VarM8063R = new ux1((((j3 - 719528) * 86400) + ((long) (((iM8065T4 * 60) + (iM8065T3 * 3600)) + iM8065T5))) - ((long) i3), i2);
                                                }
                                            }
                                        } else {
                                            vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected an offset in -18:00..+18:00, got " + strMo3036y.subSequence(i9, strMo3036y.length()).toString());
                                        }
                                    }
                                } else if (cCharAt4 == 'Z' || cCharAt4 == 'z') {
                                    int i16 = i9 + 1;
                                    if (strMo3036y.length() == i16) {
                                        i3 = 0;
                                        if (1 <= iM8065T) {
                                            vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected a month number in 1..12, got " + iM8065T);
                                        } else {
                                            vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected a month number in 1..12, got " + iM8065T);
                                        }
                                    } else {
                                        vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Extra text after the instant at position " + i16);
                                    }
                                } else {
                                    vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "Expected the UTC offset at position " + i9 + ", got '" + cCharAt4 + '\'');
                                }
                            }
                        }
                    }
                }
            } else {
                vx1VarM8063R = AbstractC2606oe.m8064S(strMo3036y, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            }
        }
        return vx1VarM8063R.toInstant();
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f18587b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        qx1 qx1Var = (qx1) obj;
        qx1Var.getClass();
        tr0Var.mo10120r(qx1Var.toString());
    }
}
