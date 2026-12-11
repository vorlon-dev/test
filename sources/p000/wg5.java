package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wg5 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18309a;

    public /* synthetic */ wg5(int i) {
        this.f18309a = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m11015a(rk5 rk5Var, Parcel parcel, int i) {
        String str = rk5Var.f14853a;
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, str);
        u30.m10275e0(parcel, 3, rk5Var.f14854b, i);
        u30.m10277f0(parcel, 4, rk5Var.f14855c);
        long j = rk5Var.f14856d;
        u30.m10303u0(parcel, 5, 8);
        parcel.writeLong(j);
        long j2 = rk5Var.f14857e;
        u30.m10303u0(parcel, 6, 8);
        parcel.writeLong(j2);
        u30.m10313z0(parcel, iM10305v0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean zM8837F = false;
        int iM8840I = 0;
        boolean zM8837F2 = false;
        String strM8875n = null;
        ArrayList arrayListM8878q = null;
        Bundle bundleM8870i = null;
        String strM8875n2 = null;
        String strM8875n3 = null;
        String strM8875n4 = null;
        String strM8875n5 = null;
        byte[] bArrM8871j = null;
        String strM8875n6 = null;
        Bundle bundleM8870i2 = null;
        String strM8875n7 = null;
        String strM8875n8 = null;
        String strM8875n9 = null;
        String strM8875n10 = null;
        switch (this.f18309a) {
            case 0:
                int iM8846S = pd6.m8846S(parcel);
                ci3 ci3Var = null;
                fi3 fi3Var = null;
                byte[] bArrM8871j2 = null;
                ArrayList arrayListM8878q2 = null;
                Double dValueOf = null;
                ArrayList arrayListM8878q3 = null;
                C2957wg c2957wg = null;
                Integer numM8841J = null;
                dg4 dg4Var = null;
                String strM8875n11 = null;
                C2917vg c2917vg = null;
                while (parcel.dataPosition() < iM8846S) {
                    int i = parcel.readInt();
                    switch ((char) i) {
                        case 2:
                            ci3Var = (ci3) pd6.m8874m(parcel, i, ci3.CREATOR);
                            break;
                        case 3:
                            fi3Var = (fi3) pd6.m8874m(parcel, i, fi3.CREATOR);
                            break;
                        case 4:
                            bArrM8871j2 = pd6.m8871j(parcel, i);
                            break;
                        case 5:
                            arrayListM8878q2 = pd6.m8878q(parcel, i, bi3.CREATOR);
                            break;
                        case 6:
                            int iM8844M = pd6.m8844M(parcel, i);
                            if (iM8844M != 0) {
                                pd6.m8867g0(parcel, iM8844M, 8);
                                dValueOf = Double.valueOf(parcel.readDouble());
                            } else {
                                dValueOf = null;
                            }
                            break;
                        case 7:
                            arrayListM8878q3 = pd6.m8878q(parcel, i, ai3.CREATOR);
                            break;
                        case '\b':
                            c2957wg = (C2957wg) pd6.m8874m(parcel, i, C2957wg.CREATOR);
                            break;
                        case '\t':
                            numM8841J = pd6.m8841J(parcel, i);
                            break;
                        case '\n':
                            dg4Var = (dg4) pd6.m8874m(parcel, i, dg4.CREATOR);
                            break;
                        case 11:
                            strM8875n11 = pd6.m8875n(parcel, i);
                            break;
                        case '\f':
                            c2917vg = (C2917vg) pd6.m8874m(parcel, i, C2917vg.CREATOR);
                            break;
                        default:
                            pd6.m8845R(parcel, i);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S);
                return new zh3(ci3Var, fi3Var, bArrM8871j2, arrayListM8878q2, dValueOf, arrayListM8878q3, c2957wg, numM8841J, dg4Var, strM8875n11, c2917vg);
            case 1:
                int iM8846S2 = pd6.m8846S(parcel);
                String strM8875n12 = null;
                while (parcel.dataPosition() < iM8846S2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        strM8875n = pd6.m8875n(parcel, i2);
                    } else if (c != 2) {
                        pd6.m8845R(parcel, i2);
                    } else {
                        strM8875n12 = pd6.m8875n(parcel, i2);
                    }
                }
                pd6.m8879r(parcel, iM8846S2);
                return new ie1(strM8875n, strM8875n12);
            case 2:
                int iM8846S3 = pd6.m8846S(parcel);
                ArrayList arrayListM8878q4 = null;
                pi5 pi5Var = null;
                String strM8875n13 = null;
                wl5 wl5Var = null;
                i95 i95Var = null;
                ArrayList arrayListM8878q5 = null;
                while (parcel.dataPosition() < iM8846S3) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 1:
                            arrayListM8878q4 = pd6.m8878q(parcel, i3, bb3.CREATOR);
                            break;
                        case 2:
                            pi5Var = (pi5) pd6.m8874m(parcel, i3, pi5.CREATOR);
                            break;
                        case 3:
                            strM8875n13 = pd6.m8875n(parcel, i3);
                            break;
                        case 4:
                            wl5Var = (wl5) pd6.m8874m(parcel, i3, wl5.CREATOR);
                            break;
                        case 5:
                            i95Var = (i95) pd6.m8874m(parcel, i3, i95.CREATOR);
                            break;
                        case 6:
                            arrayListM8878q5 = pd6.m8878q(parcel, i3, sj4.CREATOR);
                            break;
                        default:
                            pd6.m8845R(parcel, i3);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S3);
                return new bg5(arrayListM8878q4, pi5Var, strM8875n13, wl5Var, i95Var, arrayListM8878q5);
            case 3:
                int iM8846S4 = pd6.m8846S(parcel);
                byte[] bArrM8871j3 = null;
                ArrayList arrayListM8878q6 = null;
                while (parcel.dataPosition() < iM8846S4) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 == 2) {
                        strM8875n10 = pd6.m8875n(parcel, i4);
                    } else if (c2 == 3) {
                        bArrM8871j3 = pd6.m8871j(parcel, i4);
                    } else if (c2 != 4) {
                        pd6.m8845R(parcel, i4);
                    } else {
                        arrayListM8878q6 = pd6.m8878q(parcel, i4, Transport.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S4);
                return new ai3(strM8875n10, bArrM8871j3, arrayListM8878q6);
            case 4:
                int iM8846S5 = pd6.m8846S(parcel);
                String strM8875n14 = null;
                String strM8875n15 = null;
                while (parcel.dataPosition() < iM8846S5) {
                    int i5 = parcel.readInt();
                    char c3 = (char) i5;
                    if (c3 == 1) {
                        strM8875n9 = pd6.m8875n(parcel, i5);
                    } else if (c3 == 2) {
                        strM8875n14 = pd6.m8875n(parcel, i5);
                    } else if (c3 != 3) {
                        pd6.m8845R(parcel, i5);
                    } else {
                        strM8875n15 = pd6.m8875n(parcel, i5);
                    }
                }
                pd6.m8879r(parcel, iM8846S5);
                return new oi5(strM8875n9, strM8875n14, strM8875n15);
            case 5:
                int iM8846S6 = pd6.m8846S(parcel);
                String strM8875n16 = null;
                ArrayList arrayListM8878q7 = null;
                ArrayList arrayListM8878q8 = null;
                i95 i95Var2 = null;
                while (parcel.dataPosition() < iM8846S6) {
                    int i6 = parcel.readInt();
                    char c4 = (char) i6;
                    if (c4 == 1) {
                        strM8875n8 = pd6.m8875n(parcel, i6);
                    } else if (c4 == 2) {
                        strM8875n16 = pd6.m8875n(parcel, i6);
                    } else if (c4 == 3) {
                        arrayListM8878q7 = pd6.m8878q(parcel, i6, bb3.CREATOR);
                    } else if (c4 == 4) {
                        arrayListM8878q8 = pd6.m8878q(parcel, i6, sj4.CREATOR);
                    } else if (c4 != 5) {
                        pd6.m8845R(parcel, i6);
                    } else {
                        i95Var2 = (i95) pd6.m8874m(parcel, i6, i95.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S6);
                pi5 pi5Var2 = new pi5();
                pi5Var2.f13473a = strM8875n8;
                pi5Var2.f13474b = strM8875n16;
                pi5Var2.f13475c = arrayListM8878q7;
                pi5Var2.f13476d = arrayListM8878q8;
                pi5Var2.f13477e = i95Var2;
                return pi5Var2;
            case 6:
                int iM8846S7 = pd6.m8846S(parcel);
                Integer numM8841J2 = null;
                while (parcel.dataPosition() < iM8846S7) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 2) {
                        strM8875n7 = pd6.m8875n(parcel, i7);
                    } else if (c5 != 3) {
                        pd6.m8845R(parcel, i7);
                    } else {
                        numM8841J2 = pd6.m8841J(parcel, i7);
                    }
                }
                pd6.m8879r(parcel, iM8846S7);
                return new bi3(strM8875n7, numM8841J2.intValue());
            case 7:
                int iM8846S8 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S8) {
                    int i8 = parcel.readInt();
                    if (((char) i8) != 1) {
                        pd6.m8845R(parcel, i8);
                    } else {
                        bundleM8870i2 = pd6.m8870i(parcel, i8);
                    }
                }
                pd6.m8879r(parcel, iM8846S8);
                return new ni5(bundleM8870i2);
            case 8:
                int iM8846S9 = pd6.m8846S(parcel);
                boolean zM8837F3 = false;
                String strM8875n17 = null;
                String strM8875n18 = null;
                String strM8875n19 = null;
                String strM8875n20 = null;
                while (parcel.dataPosition() < iM8846S9) {
                    int i9 = parcel.readInt();
                    char c6 = (char) i9;
                    if (c6 == 1) {
                        strM8875n17 = pd6.m8875n(parcel, i9);
                    } else if (c6 == 2) {
                        strM8875n18 = pd6.m8875n(parcel, i9);
                    } else if (c6 == 4) {
                        strM8875n19 = pd6.m8875n(parcel, i9);
                    } else if (c6 == 5) {
                        zM8837F3 = pd6.m8837F(parcel, i9);
                    } else if (c6 != 6) {
                        pd6.m8845R(parcel, i9);
                    } else {
                        strM8875n20 = pd6.m8875n(parcel, i9);
                    }
                }
                pd6.m8879r(parcel, iM8846S9);
                return new wa3(strM8875n17, strM8875n18, strM8875n19, strM8875n20, zM8837F3);
            case 9:
                int iM8846S10 = pd6.m8846S(parcel);
                String strM8875n21 = null;
                String strM8875n22 = null;
                while (parcel.dataPosition() < iM8846S10) {
                    int i10 = parcel.readInt();
                    char c7 = (char) i10;
                    if (c7 == 2) {
                        strM8875n6 = pd6.m8875n(parcel, i10);
                    } else if (c7 == 3) {
                        strM8875n21 = pd6.m8875n(parcel, i10);
                    } else if (c7 != 4) {
                        pd6.m8845R(parcel, i10);
                    } else {
                        strM8875n22 = pd6.m8875n(parcel, i10);
                    }
                }
                pd6.m8879r(parcel, iM8846S10);
                return new ci3(strM8875n6, strM8875n21, strM8875n22);
            case 10:
                try {
                    return ei3.m3413a(parcel.readString());
                } catch (di3 e) {
                    qg1.m9205m(e);
                    return null;
                }
            case 11:
                int iM8846S11 = pd6.m8846S(parcel);
                long jM8842K = 0;
                String strM8875n23 = null;
                String strM8875n24 = null;
                String strM8875n25 = null;
                while (parcel.dataPosition() < iM8846S11) {
                    int i11 = parcel.readInt();
                    char c8 = (char) i11;
                    if (c8 == 1) {
                        strM8875n23 = pd6.m8875n(parcel, i11);
                    } else if (c8 == 2) {
                        strM8875n24 = pd6.m8875n(parcel, i11);
                    } else if (c8 == 3) {
                        jM8842K = pd6.m8842K(parcel, i11);
                    } else if (c8 != 4) {
                        pd6.m8845R(parcel, i11);
                    } else {
                        strM8875n25 = pd6.m8875n(parcel, i11);
                    }
                }
                pd6.m8879r(parcel, iM8846S11);
                return new bb3(strM8875n23, strM8875n24, jM8842K, strM8875n25);
            case 12:
                int iM8846S12 = pd6.m8846S(parcel);
                String strM8875n26 = null;
                String strM8875n27 = null;
                String strM8875n28 = null;
                while (parcel.dataPosition() < iM8846S12) {
                    int i12 = parcel.readInt();
                    char c9 = (char) i12;
                    if (c9 == 2) {
                        bArrM8871j = pd6.m8871j(parcel, i12);
                    } else if (c9 == 3) {
                        strM8875n26 = pd6.m8875n(parcel, i12);
                    } else if (c9 == 4) {
                        strM8875n27 = pd6.m8875n(parcel, i12);
                    } else if (c9 != 5) {
                        pd6.m8845R(parcel, i12);
                    } else {
                        strM8875n28 = pd6.m8875n(parcel, i12);
                    }
                }
                pd6.m8879r(parcel, iM8846S12);
                return new fi3(strM8875n26, strM8875n27, strM8875n28, bArrM8871j);
            case 13:
                int iM8846S13 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S13) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 1) {
                        pd6.m8845R(parcel, i13);
                    } else {
                        strM8875n5 = pd6.m8875n(parcel, i13);
                    }
                }
                pd6.m8879r(parcel, iM8846S13);
                return new bc3(strM8875n5);
            case 14:
                String string = parcel.readString();
                if (string == null) {
                    string = "";
                }
                try {
                    return ro3.m9617a(string);
                } catch (qo3 e2) {
                    qg1.m9205m(e2);
                    return null;
                }
            case 15:
                try {
                    return bg4.m1459a(parcel.readString());
                } catch (cg4 e3) {
                    qg1.m9205m(e3);
                    return null;
                }
            case 16:
                int iM8846S14 = pd6.m8846S(parcel);
                long jM8842K2 = 0;
                String strM8875n29 = null;
                String strM8875n30 = null;
                jg5 jg5Var = null;
                while (parcel.dataPosition() < iM8846S14) {
                    int i14 = parcel.readInt();
                    char c10 = (char) i14;
                    if (c10 == 1) {
                        strM8875n29 = pd6.m8875n(parcel, i14);
                    } else if (c10 == 2) {
                        strM8875n30 = pd6.m8875n(parcel, i14);
                    } else if (c10 == 3) {
                        jM8842K2 = pd6.m8842K(parcel, i14);
                    } else if (c10 != 4) {
                        pd6.m8845R(parcel, i14);
                    } else {
                        jg5Var = (jg5) pd6.m8874m(parcel, i14, jg5.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S14);
                return new sj4(strM8875n29, strM8875n30, jM8842K2, jg5Var);
            case 17:
                int iM8846S15 = pd6.m8846S(parcel);
                String strM8875n31 = null;
                while (parcel.dataPosition() < iM8846S15) {
                    int i15 = parcel.readInt();
                    char c11 = (char) i15;
                    if (c11 == 2) {
                        strM8875n4 = pd6.m8875n(parcel, i15);
                    } else if (c11 != 3) {
                        pd6.m8845R(parcel, i15);
                    } else {
                        strM8875n31 = pd6.m8875n(parcel, i15);
                    }
                }
                pd6.m8879r(parcel, iM8846S15);
                return new dg4(strM8875n4, strM8875n31);
            case 18:
                int iM8846S16 = pd6.m8846S(parcel);
                String strM8875n32 = null;
                while (parcel.dataPosition() < iM8846S16) {
                    int i16 = parcel.readInt();
                    char c12 = (char) i16;
                    if (c12 == 1) {
                        strM8875n3 = pd6.m8875n(parcel, i16);
                    } else if (c12 != 2) {
                        pd6.m8845R(parcel, i16);
                    } else {
                        strM8875n32 = pd6.m8875n(parcel, i16);
                    }
                }
                pd6.m8879r(parcel, iM8846S16);
                return new zl4(strM8875n3, strM8875n32);
            case 19:
                int iM8846S17 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S17) {
                    int i17 = parcel.readInt();
                    if (((char) i17) != 1) {
                        pd6.m8845R(parcel, i17);
                    } else {
                        zM8837F = pd6.m8837F(parcel, i17);
                    }
                }
                pd6.m8879r(parcel, iM8846S17);
                return new zp4(zM8837F);
            case 20:
                int iM8846S18 = pd6.m8846S(parcel);
                boolean zM8837F4 = false;
                String strM8875n33 = null;
                while (parcel.dataPosition() < iM8846S18) {
                    int i18 = parcel.readInt();
                    char c13 = (char) i18;
                    if (c13 == 2) {
                        strM8875n2 = pd6.m8875n(parcel, i18);
                    } else if (c13 == 3) {
                        strM8875n33 = pd6.m8875n(parcel, i18);
                    } else if (c13 == 4) {
                        zM8837F2 = pd6.m8837F(parcel, i18);
                    } else if (c13 != 5) {
                        pd6.m8845R(parcel, i18);
                    } else {
                        zM8837F4 = pd6.m8837F(parcel, i18);
                    }
                }
                pd6.m8879r(parcel, iM8846S18);
                return new vp4(strM8875n2, strM8875n33, zM8837F2, zM8837F4);
            case 21:
                try {
                    return vj5.m10693a(parcel.readString());
                } catch (tj5 e4) {
                    qg1.m9205m(e4);
                    return null;
                }
            case 22:
                return new on5(parcel.readStrongBinder());
            case 23:
                int iM8846S19 = pd6.m8846S(parcel);
                boolean zM8837F5 = false;
                boolean zM8837F6 = false;
                int iM8840I2 = 0;
                String strM8875n34 = null;
                String strM8875n35 = null;
                String strM8875n36 = null;
                String strM8875n37 = null;
                String strM8875n38 = null;
                String strM8875n39 = null;
                String strM8875n40 = null;
                String strM8875n41 = null;
                while (parcel.dataPosition() < iM8846S19) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 1:
                            strM8875n34 = pd6.m8875n(parcel, i19);
                            break;
                        case 2:
                            strM8875n35 = pd6.m8875n(parcel, i19);
                            break;
                        case 3:
                            strM8875n36 = pd6.m8875n(parcel, i19);
                            break;
                        case 4:
                            strM8875n37 = pd6.m8875n(parcel, i19);
                            break;
                        case 5:
                            zM8837F5 = pd6.m8837F(parcel, i19);
                            break;
                        case 6:
                            strM8875n38 = pd6.m8875n(parcel, i19);
                            break;
                        case 7:
                            zM8837F6 = pd6.m8837F(parcel, i19);
                            break;
                        case '\b':
                            strM8875n39 = pd6.m8875n(parcel, i19);
                            break;
                        case '\t':
                            iM8840I2 = pd6.m8840I(parcel, i19);
                            break;
                        case '\n':
                            strM8875n40 = pd6.m8875n(parcel, i19);
                            break;
                        case 11:
                            strM8875n41 = pd6.m8875n(parcel, i19);
                            break;
                        default:
                            pd6.m8845R(parcel, i19);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S19);
                return new C1508h5(strM8875n34, strM8875n35, strM8875n36, strM8875n37, zM8837F5, strM8875n38, zM8837F6, strM8875n39, iM8840I2, strM8875n40, strM8875n41);
            case 24:
                int iM8846S20 = pd6.m8846S(parcel);
                long jM8842K3 = -1;
                int iM8840I3 = 0;
                boolean zM8837F7 = false;
                String strM8875n42 = null;
                while (parcel.dataPosition() < iM8846S20) {
                    int i20 = parcel.readInt();
                    char c14 = (char) i20;
                    if (c14 == 1) {
                        strM8875n42 = pd6.m8875n(parcel, i20);
                    } else if (c14 == 2) {
                        iM8840I3 = pd6.m8840I(parcel, i20);
                    } else if (c14 == 3) {
                        jM8842K3 = pd6.m8842K(parcel, i20);
                    } else if (c14 != 4) {
                        pd6.m8845R(parcel, i20);
                    } else {
                        zM8837F7 = pd6.m8837F(parcel, i20);
                    }
                }
                pd6.m8879r(parcel, iM8846S20);
                return new sw0(strM8875n42, iM8840I3, jM8842K3, zM8837F7);
            case 25:
                try {
                    return EnumC2832tf.m10011a(parcel.readString());
                } catch (C2791sf e5) {
                    qg1.m9205m(e5);
                    return null;
                }
            case 26:
                int iM8846S21 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S21) {
                    int i21 = parcel.readInt();
                    if (((char) i21) != 2) {
                        pd6.m8845R(parcel, i21);
                    } else {
                        bundleM8870i = pd6.m8870i(parcel, i21);
                    }
                }
                pd6.m8879r(parcel, iM8846S21);
                return new pk5(bundleM8870i);
            case 27:
                int iM8846S22 = pd6.m8846S(parcel);
                long jM8842K4 = 0;
                long jM8842K5 = 0;
                String strM8875n43 = null;
                pk5 pk5Var = null;
                String strM8875n44 = null;
                while (parcel.dataPosition() < iM8846S22) {
                    int i22 = parcel.readInt();
                    char c15 = (char) i22;
                    if (c15 == 2) {
                        strM8875n43 = pd6.m8875n(parcel, i22);
                    } else if (c15 == 3) {
                        pk5Var = (pk5) pd6.m8874m(parcel, i22, pk5.CREATOR);
                    } else if (c15 == 4) {
                        strM8875n44 = pd6.m8875n(parcel, i22);
                    } else if (c15 == 5) {
                        jM8842K4 = pd6.m8842K(parcel, i22);
                    } else if (c15 != 6) {
                        pd6.m8845R(parcel, i22);
                    } else {
                        jM8842K5 = pd6.m8842K(parcel, i22);
                    }
                }
                pd6.m8879r(parcel, iM8846S22);
                return new rk5(strM8875n43, pk5Var, strM8875n44, jM8842K4, jM8842K5);
            case 28:
                int iM8846S23 = pd6.m8846S(parcel);
                ArrayList arrayListM8878q9 = null;
                while (parcel.dataPosition() < iM8846S23) {
                    int i23 = parcel.readInt();
                    char c16 = (char) i23;
                    if (c16 == 1) {
                        arrayListM8878q = pd6.m8878q(parcel, i23, bb3.CREATOR);
                    } else if (c16 != 2) {
                        pd6.m8845R(parcel, i23);
                    } else {
                        arrayListM8878q9 = pd6.m8878q(parcel, i23, sj4.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S23);
                return new uk5(arrayListM8878q, arrayListM8878q9);
            default:
                int iM8846S24 = pd6.m8846S(parcel);
                int iM8840I4 = 0;
                int iM8840I5 = 0;
                boolean zM8837F8 = true;
                while (parcel.dataPosition() < iM8846S24) {
                    int i24 = parcel.readInt();
                    char c17 = (char) i24;
                    if (c17 == 1) {
                        iM8840I = pd6.m8840I(parcel, i24);
                    } else if (c17 == 2) {
                        iM8840I4 = pd6.m8840I(parcel, i24);
                    } else if (c17 == 3) {
                        iM8840I5 = pd6.m8840I(parcel, i24);
                    } else if (c17 != 4) {
                        pd6.m8845R(parcel, i24);
                    } else {
                        zM8837F8 = pd6.m8837F(parcel, i24);
                    }
                }
                pd6.m8879r(parcel, iM8846S24);
                return new m40(zM8837F8, iM8840I, iM8840I4, iM8840I5);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f18309a) {
            case 0:
                return new zh3[i];
            case 1:
                return new ie1[i];
            case 2:
                return new bg5[i];
            case 3:
                return new ai3[i];
            case 4:
                return new oi5[i];
            case 5:
                return new pi5[i];
            case 6:
                return new bi3[i];
            case 7:
                return new ni5[i];
            case 8:
                return new wa3[i];
            case 9:
                return new ci3[i];
            case 10:
                return new ei3[i];
            case 11:
                return new bb3[i];
            case 12:
                return new fi3[i];
            case 13:
                return new bc3[i];
            case 14:
                return new ro3[i];
            case 15:
                return new bg4[i];
            case 16:
                return new sj4[i];
            case 17:
                return new dg4[i];
            case 18:
                return new zl4[i];
            case 19:
                return new zp4[i];
            case 20:
                return new vp4[i];
            case 21:
                return new vj5[i];
            case 22:
                return new on5[i];
            case 23:
                return new C1508h5[i];
            case 24:
                return new sw0[i];
            case 25:
                return new EnumC2832tf[i];
            case 26:
                return new pk5[i];
            case 27:
                return new rk5[i];
            case 28:
                return new uk5[i];
            default:
                return new m40[i];
        }
    }
}
