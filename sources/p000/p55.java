package p000;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p55 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13171a;

    public /* synthetic */ p55(int i) {
        this.f13171a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long jM8842K = 0;
        boolean zM8837F = false;
        boolean zM8837F2 = false;
        boolean zM8837F3 = false;
        boolean zM8837F4 = false;
        boolean zM8837F5 = false;
        boolean zM8837F6 = false;
        int iM8840I = 0;
        boolean zM8837F7 = false;
        boolean zM8837F8 = false;
        String strM8875n = null;
        String strM8875n2 = null;
        String strM8875n3 = null;
        byte[][] bArrM8872k = null;
        String strM8875n4 = null;
        ue5 ue5Var = null;
        i95 i95Var = null;
        Intent intent = null;
        String strM8875n5 = null;
        String strM8875n6 = null;
        PendingIntent pendingIntent = null;
        v24 v24Var = null;
        byte[] bArrM8871j = null;
        switch (this.f13171a) {
            case 0:
                int iM8846S = pd6.m8846S(parcel);
                boolean zM8837F9 = false;
                int iM8840I2 = 0;
                String strM8875n7 = null;
                String strM8875n8 = null;
                String strM8875n9 = null;
                String strM8875n10 = null;
                while (parcel.dataPosition() < iM8846S) {
                    int i = parcel.readInt();
                    switch ((char) i) {
                        case 1:
                            strM8875n7 = pd6.m8875n(parcel, i);
                            break;
                        case 2:
                            strM8875n8 = pd6.m8875n(parcel, i);
                            break;
                        case 3:
                            strM8875n9 = pd6.m8875n(parcel, i);
                            break;
                        case 4:
                            strM8875n10 = pd6.m8875n(parcel, i);
                            break;
                        case 5:
                            zM8837F9 = pd6.m8837F(parcel, i);
                            break;
                        case 6:
                            iM8840I2 = pd6.m8840I(parcel, i);
                            break;
                        default:
                            pd6.m8845R(parcel, i);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S);
                return new fc1(strM8875n7, strM8875n8, strM8875n9, strM8875n10, zM8837F9, iM8840I2);
            case 1:
                int iM8846S2 = pd6.m8846S(parcel);
                boolean zM8837F10 = false;
                boolean zM8837F11 = false;
                boolean zM8837F12 = false;
                String strM8875n11 = null;
                String strM8875n12 = null;
                String strM8875n13 = null;
                ArrayList arrayListM8876o = null;
                while (parcel.dataPosition() < iM8846S2) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 1:
                            zM8837F10 = pd6.m8837F(parcel, i2);
                            break;
                        case 2:
                            strM8875n11 = pd6.m8875n(parcel, i2);
                            break;
                        case 3:
                            strM8875n12 = pd6.m8875n(parcel, i2);
                            break;
                        case 4:
                            zM8837F11 = pd6.m8837F(parcel, i2);
                            break;
                        case 5:
                            strM8875n13 = pd6.m8875n(parcel, i2);
                            break;
                        case 6:
                            arrayListM8876o = pd6.m8876o(parcel, i2);
                            break;
                        case 7:
                            zM8837F12 = pd6.m8837F(parcel, i2);
                            break;
                        default:
                            pd6.m8845R(parcel, i2);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S2);
                return new C2430kp(zM8837F10, strM8875n11, strM8875n12, zM8837F11, strM8875n13, arrayListM8876o, zM8837F12);
            case 2:
                int iM8846S3 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S3) {
                    int i3 = parcel.readInt();
                    char c = (char) i3;
                    if (c == 1) {
                        zM8837F = pd6.m8837F(parcel, i3);
                    } else if (c != 2) {
                        pd6.m8845R(parcel, i3);
                    } else {
                        strM8875n = pd6.m8875n(parcel, i3);
                    }
                }
                pd6.m8879r(parcel, iM8846S3);
                return new C2482lp(zM8837F, strM8875n);
            case 3:
                int iM8846S4 = pd6.m8846S(parcel);
                String strM8875n14 = null;
                while (parcel.dataPosition() < iM8846S4) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 == 1) {
                        zM8837F8 = pd6.m8837F(parcel, i4);
                    } else if (c2 == 2) {
                        bArrM8871j = pd6.m8871j(parcel, i4);
                    } else if (c2 != 3) {
                        pd6.m8845R(parcel, i4);
                    } else {
                        strM8875n14 = pd6.m8875n(parcel, i4);
                    }
                }
                pd6.m8879r(parcel, iM8846S4);
                return new C2532mp(zM8837F8, bArrM8871j, strM8875n14);
            case 4:
                int iM8846S5 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S5) {
                    int i5 = parcel.readInt();
                    if (((char) i5) != 1) {
                        pd6.m8845R(parcel, i5);
                    } else {
                        zM8837F7 = pd6.m8837F(parcel, i5);
                    }
                }
                pd6.m8879r(parcel, iM8846S5);
                return new C2572np(zM8837F7);
            case 5:
                int iM8846S6 = pd6.m8846S(parcel);
                String strM8875n15 = null;
                while (parcel.dataPosition() < iM8846S6) {
                    int i6 = parcel.readInt();
                    char c3 = (char) i6;
                    if (c3 == 1) {
                        v24Var = (v24) pd6.m8874m(parcel, i6, v24.CREATOR);
                    } else if (c3 == 2) {
                        strM8875n15 = pd6.m8875n(parcel, i6);
                    } else if (c3 != 3) {
                        pd6.m8845R(parcel, i6);
                    } else {
                        iM8840I = pd6.m8840I(parcel, i6);
                    }
                }
                pd6.m8879r(parcel, iM8846S6);
                return new at3(v24Var, strM8875n15, iM8840I);
            case 6:
                int iM8846S7 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S7) {
                    int i7 = parcel.readInt();
                    if (((char) i7) != 1) {
                        pd6.m8845R(parcel, i7);
                    } else {
                        pendingIntent = (PendingIntent) pd6.m8874m(parcel, i7, PendingIntent.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S7);
                return new bt3(pendingIntent);
            case 7:
                int iM8846S8 = pd6.m8846S(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iM8846S8) {
                    int i8 = parcel.readInt();
                    char c4 = (char) i8;
                    if (c4 == 2) {
                        strM8875n6 = pd6.m8875n(parcel, i8);
                    } else if (c4 != 5) {
                        pd6.m8845R(parcel, i8);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) pd6.m8874m(parcel, i8, GoogleSignInOptions.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S8);
                return new SignInConfiguration(strM8875n6, googleSignInOptions);
            case 8:
                int iM8846S9 = pd6.m8846S(parcel);
                String strM8875n16 = null;
                while (parcel.dataPosition() < iM8846S9) {
                    int i9 = parcel.readInt();
                    char c5 = (char) i9;
                    if (c5 == 1) {
                        strM8875n5 = pd6.m8875n(parcel, i9);
                    } else if (c5 != 2) {
                        pd6.m8845R(parcel, i9);
                    } else {
                        strM8875n16 = pd6.m8875n(parcel, i9);
                    }
                }
                pd6.m8879r(parcel, iM8846S9);
                return new v24(strM8875n5, strM8875n16);
            case 9:
                String string = parcel.readString();
                try {
                    for (Transport transport : Transport.values()) {
                        if (string.equals(transport.f2442a)) {
                            return transport;
                        }
                    }
                    if (string.equals("hybrid")) {
                        return Transport.HYBRID;
                    }
                    throw new vk4(n32.m7633i("Transport ", string, " not supported"));
                } catch (vk4 e) {
                    qg1.m9205m(e);
                    return null;
                }
            case 10:
                try {
                    return EnumC2743rf.m9508a(parcel.readString());
                } catch (C2701qf e2) {
                    qg1.m9205m(e2);
                    return null;
                }
            case 11:
                int iM8846S10 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S10) {
                    int i10 = parcel.readInt();
                    if (((char) i10) != 1) {
                        pd6.m8845R(parcel, i10);
                    } else {
                        intent = (Intent) pd6.m8874m(parcel, i10, Intent.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S10);
                return new u00(intent);
            case 12:
                int iM8846S11 = pd6.m8846S(parcel);
                int iM8840I3 = 0;
                int iM8840I4 = 0;
                PendingIntent pendingIntent2 = null;
                String strM8875n17 = null;
                Integer numM8841J = null;
                while (parcel.dataPosition() < iM8846S11) {
                    int i11 = parcel.readInt();
                    char c6 = (char) i11;
                    if (c6 == 1) {
                        iM8840I3 = pd6.m8840I(parcel, i11);
                    } else if (c6 == 2) {
                        iM8840I4 = pd6.m8840I(parcel, i11);
                    } else if (c6 == 3) {
                        pendingIntent2 = (PendingIntent) pd6.m8874m(parcel, i11, PendingIntent.CREATOR);
                    } else if (c6 == 4) {
                        strM8875n17 = pd6.m8875n(parcel, i11);
                    } else if (c6 != 5) {
                        pd6.m8845R(parcel, i11);
                    } else {
                        numM8841J = pd6.m8841J(parcel, i11);
                    }
                }
                pd6.m8879r(parcel, iM8846S11);
                return new n60(iM8840I3, iM8840I4, pendingIntent2, strM8875n17, numM8841J);
            case 13:
                int iM8846S12 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S12) {
                    int i12 = parcel.readInt();
                    if (((char) i12) != 1) {
                        pd6.m8845R(parcel, i12);
                    } else {
                        zM8837F6 = pd6.m8837F(parcel, i12);
                    }
                }
                pd6.m8879r(parcel, iM8846S12);
                return new gg6(zM8837F6);
            case 14:
                int iM8846S13 = pd6.m8846S(parcel);
                t96 t96Var = null;
                wl5 wl5Var = null;
                while (parcel.dataPosition() < iM8846S13) {
                    int i13 = parcel.readInt();
                    char c7 = (char) i13;
                    if (c7 == 1) {
                        i95Var = (i95) pd6.m8874m(parcel, i13, i95.CREATOR);
                    } else if (c7 == 2) {
                        t96Var = (t96) pd6.m8874m(parcel, i13, t96.CREATOR);
                    } else if (c7 != 3) {
                        pd6.m8845R(parcel, i13);
                    } else {
                        wl5Var = (wl5) pd6.m8874m(parcel, i13, wl5.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S13);
                return new wc6(i95Var, t96Var, wl5Var);
            case 15:
                int iM8846S14 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S14) {
                    int i14 = parcel.readInt();
                    if (((char) i14) != 1) {
                        pd6.m8845R(parcel, i14);
                    } else {
                        jM8842K = pd6.m8842K(parcel, i14);
                    }
                }
                pd6.m8879r(parcel, iM8846S14);
                return new j75(jM8842K);
            case 16:
                int iM8846S15 = pd6.m8846S(parcel);
                boolean zM8837F13 = false;
                String strM8875n18 = null;
                String strM8875n19 = null;
                String strM8875n20 = null;
                String strM8875n21 = null;
                String strM8875n22 = null;
                String strM8875n23 = null;
                String strM8875n24 = null;
                while (parcel.dataPosition() < iM8846S15) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 1:
                            strM8875n18 = pd6.m8875n(parcel, i15);
                            break;
                        case 2:
                            strM8875n19 = pd6.m8875n(parcel, i15);
                            break;
                        case 3:
                            strM8875n22 = pd6.m8875n(parcel, i15);
                            break;
                        case 4:
                            strM8875n21 = pd6.m8875n(parcel, i15);
                            break;
                        case 5:
                            strM8875n20 = pd6.m8875n(parcel, i15);
                            break;
                        case 6:
                            strM8875n23 = pd6.m8875n(parcel, i15);
                            break;
                        case 7:
                            zM8837F13 = pd6.m8837F(parcel, i15);
                            break;
                        case '\b':
                            strM8875n24 = pd6.m8875n(parcel, i15);
                            break;
                        default:
                            pd6.m8845R(parcel, i15);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S15);
                return new jg6(strM8875n18, strM8875n19, strM8875n20, strM8875n21, strM8875n22, strM8875n23, zM8837F13, strM8875n24);
            case 17:
                int iM8846S16 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S16) {
                    int i16 = parcel.readInt();
                    if (((char) i16) != 1) {
                        pd6.m8845R(parcel, i16);
                    } else {
                        zM8837F5 = pd6.m8837F(parcel, i16);
                    }
                }
                pd6.m8879r(parcel, iM8846S16);
                return new f95(zM8837F5);
            case 18:
                int iM8846S17 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S17) {
                    int i17 = parcel.readInt();
                    if (((char) i17) != 1) {
                        pd6.m8845R(parcel, i17);
                    } else {
                        zM8837F4 = pd6.m8837F(parcel, i17);
                    }
                }
                pd6.m8879r(parcel, iM8846S17);
                return new se1(zM8837F4);
            case 19:
                int iM8846S18 = pd6.m8846S(parcel);
                long jM8842K2 = 0;
                long jM8842K3 = 0;
                int iM8840I5 = 0;
                while (parcel.dataPosition() < iM8846S18) {
                    int i18 = parcel.readInt();
                    char c8 = (char) i18;
                    if (c8 == 1) {
                        jM8842K2 = pd6.m8842K(parcel, i18);
                    } else if (c8 == 2) {
                        iM8840I5 = pd6.m8840I(parcel, i18);
                    } else if (c8 != 3) {
                        pd6.m8845R(parcel, i18);
                    } else {
                        jM8842K3 = pd6.m8842K(parcel, i18);
                    }
                }
                pd6.m8879r(parcel, iM8846S18);
                return new gb5(jM8842K2, iM8840I5, jM8842K3);
            case 20:
                int iM8846S19 = pd6.m8846S(parcel);
                jg6 jg6Var = null;
                String strM8875n25 = null;
                String strM8875n26 = null;
                ArrayList arrayListM8878q = null;
                ArrayList arrayListM8876o2 = null;
                String strM8875n27 = null;
                Boolean boolM8838G = null;
                hb5 hb5Var = null;
                wl5 wl5Var2 = null;
                uk5 uk5Var = null;
                ArrayList arrayListM8878q2 = null;
                while (parcel.dataPosition() < iM8846S19) {
                    int i19 = parcel.readInt();
                    ArrayList arrayList = arrayListM8878q2;
                    switch ((char) i19) {
                        case 1:
                            ue5Var = (ue5) pd6.m8874m(parcel, i19, ue5.CREATOR);
                            break;
                        case 2:
                            jg6Var = (jg6) pd6.m8874m(parcel, i19, jg6.CREATOR);
                            break;
                        case 3:
                            strM8875n25 = pd6.m8875n(parcel, i19);
                            break;
                        case 4:
                            strM8875n26 = pd6.m8875n(parcel, i19);
                            break;
                        case 5:
                            arrayListM8878q = pd6.m8878q(parcel, i19, jg6.CREATOR);
                            break;
                        case 6:
                            arrayListM8876o2 = pd6.m8876o(parcel, i19);
                            break;
                        case 7:
                            strM8875n27 = pd6.m8875n(parcel, i19);
                            break;
                        case '\b':
                            boolM8838G = pd6.m8838G(parcel, i19);
                            break;
                        case '\t':
                            hb5Var = (hb5) pd6.m8874m(parcel, i19, hb5.CREATOR);
                            break;
                        case '\n':
                            zM8837F3 = pd6.m8837F(parcel, i19);
                            break;
                        case 11:
                            wl5Var2 = (wl5) pd6.m8874m(parcel, i19, wl5.CREATOR);
                            break;
                        case '\f':
                            uk5Var = (uk5) pd6.m8874m(parcel, i19, uk5.CREATOR);
                            break;
                        case '\r':
                            arrayListM8878q2 = pd6.m8878q(parcel, i19, oi5.CREATOR);
                            continue;
                        default:
                            pd6.m8845R(parcel, i19);
                            break;
                    }
                    arrayListM8878q2 = arrayList;
                }
                pd6.m8879r(parcel, iM8846S19);
                i95 i95Var2 = new i95();
                i95Var2.f7078a = ue5Var;
                i95Var2.f7079b = jg6Var;
                i95Var2.f7080c = strM8875n25;
                i95Var2.f7081d = strM8875n26;
                i95Var2.f7082e = arrayListM8878q;
                i95Var2.f7083f = arrayListM8876o2;
                i95Var2.f7084v = strM8875n27;
                i95Var2.f7085w = boolM8838G;
                i95Var2.f7086x = hb5Var;
                i95Var2.f7087y = zM8837F3;
                i95Var2.f7088z = wl5Var2;
                i95Var2.f7076A = uk5Var;
                i95Var2.f7077B = arrayListM8878q2;
                return i95Var2;
            case 21:
                int iM8846S20 = pd6.m8846S(parcel);
                int iM8840I6 = 0;
                boolean zM8837F14 = false;
                boolean zM8837F15 = false;
                int iM8840I7 = 0;
                int iM8840I8 = 0;
                while (parcel.dataPosition() < iM8846S20) {
                    int i20 = parcel.readInt();
                    char c9 = (char) i20;
                    if (c9 == 1) {
                        iM8840I6 = pd6.m8840I(parcel, i20);
                    } else if (c9 == 2) {
                        zM8837F14 = pd6.m8837F(parcel, i20);
                    } else if (c9 == 3) {
                        zM8837F15 = pd6.m8837F(parcel, i20);
                    } else if (c9 == 4) {
                        iM8840I7 = pd6.m8840I(parcel, i20);
                    } else if (c9 != 5) {
                        pd6.m8845R(parcel, i20);
                    } else {
                        iM8840I8 = pd6.m8840I(parcel, i20);
                    }
                }
                pd6.m8879r(parcel, iM8846S20);
                return new hr3(iM8840I6, zM8837F14, zM8837F15, iM8840I7, iM8840I8);
            case 22:
                int iM8846S21 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S21) {
                    int i21 = parcel.readInt();
                    if (((char) i21) != 1) {
                        pd6.m8845R(parcel, i21);
                    } else {
                        strM8875n4 = pd6.m8875n(parcel, i21);
                    }
                }
                pd6.m8879r(parcel, iM8846S21);
                return new ec5(strM8875n4);
            case 23:
                int iM8846S22 = pd6.m8846S(parcel);
                long jM8842K4 = 0;
                long jM8842K5 = 0;
                long jM8842K6 = 0;
                boolean zM8837F16 = false;
                String strM8875n28 = null;
                String strM8875n29 = null;
                f46 f46Var = null;
                String strM8875n30 = null;
                rk5 rk5Var = null;
                rk5 rk5Var2 = null;
                rk5 rk5Var3 = null;
                while (parcel.dataPosition() < iM8846S22) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 2:
                            strM8875n28 = pd6.m8875n(parcel, i22);
                            break;
                        case 3:
                            strM8875n29 = pd6.m8875n(parcel, i22);
                            break;
                        case 4:
                            f46Var = (f46) pd6.m8874m(parcel, i22, f46.CREATOR);
                            break;
                        case 5:
                            jM8842K4 = pd6.m8842K(parcel, i22);
                            break;
                        case 6:
                            zM8837F16 = pd6.m8837F(parcel, i22);
                            break;
                        case 7:
                            strM8875n30 = pd6.m8875n(parcel, i22);
                            break;
                        case '\b':
                            rk5Var = (rk5) pd6.m8874m(parcel, i22, rk5.CREATOR);
                            break;
                        case '\t':
                            jM8842K5 = pd6.m8842K(parcel, i22);
                            break;
                        case '\n':
                            rk5Var2 = (rk5) pd6.m8874m(parcel, i22, rk5.CREATOR);
                            break;
                        case 11:
                            jM8842K6 = pd6.m8842K(parcel, i22);
                            break;
                        case '\f':
                            rk5Var3 = (rk5) pd6.m8874m(parcel, i22, rk5.CREATOR);
                            break;
                        default:
                            pd6.m8845R(parcel, i22);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S22);
                return new kd5(strM8875n28, strM8875n29, f46Var, jM8842K4, zM8837F16, strM8875n30, rk5Var, jM8842K5, rk5Var2, jM8842K6, rk5Var3);
            case 24:
                int iM8846S23 = pd6.m8846S(parcel);
                long jM8842K7 = 0;
                while (parcel.dataPosition() < iM8846S23) {
                    int i23 = parcel.readInt();
                    char c10 = (char) i23;
                    if (c10 == 1) {
                        jM8842K = pd6.m8842K(parcel, i23);
                    } else if (c10 != 2) {
                        pd6.m8845R(parcel, i23);
                    } else {
                        jM8842K7 = pd6.m8842K(parcel, i23);
                    }
                }
                pd6.m8879r(parcel, iM8846S23);
                return new hb5(jM8842K, jM8842K7);
            case 25:
                int iM8846S24 = pd6.m8846S(parcel);
                String strM8875n31 = null;
                String strM8875n32 = null;
                Long lM8843L = null;
                String strM8875n33 = null;
                Long lM8843L2 = null;
                while (parcel.dataPosition() < iM8846S24) {
                    int i24 = parcel.readInt();
                    char c11 = (char) i24;
                    if (c11 == 2) {
                        strM8875n31 = pd6.m8875n(parcel, i24);
                    } else if (c11 == 3) {
                        strM8875n32 = pd6.m8875n(parcel, i24);
                    } else if (c11 == 4) {
                        lM8843L = pd6.m8843L(parcel, i24);
                    } else if (c11 == 5) {
                        strM8875n33 = pd6.m8875n(parcel, i24);
                    } else if (c11 != 6) {
                        pd6.m8845R(parcel, i24);
                    } else {
                        lM8843L2 = pd6.m8843L(parcel, i24);
                    }
                }
                pd6.m8879r(parcel, iM8846S24);
                return new ue5(strM8875n31, strM8875n32, lM8843L, strM8875n33, lM8843L2);
            case 26:
                int iM8846S25 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S25) {
                    int i25 = parcel.readInt();
                    if (((char) i25) != 1) {
                        pd6.m8845R(parcel, i25);
                    } else {
                        bArrM8872k = pd6.m8872k(parcel, i25);
                    }
                }
                pd6.m8879r(parcel, iM8846S25);
                return new te5(bArrM8872k);
            case 27:
                int iM8846S26 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S26) {
                    pd6.m8845R(parcel, parcel.readInt());
                }
                pd6.m8879r(parcel, iM8846S26);
                return new jg5();
            case 28:
                int iM8846S27 = pd6.m8846S(parcel);
                boolean zM8837F17 = false;
                boolean zM8837F18 = false;
                String strM8875n34 = null;
                String strM8875n35 = null;
                String strM8875n36 = null;
                String strM8875n37 = null;
                String strM8875n38 = null;
                String strM8875n39 = null;
                String strM8875n40 = null;
                String strM8875n41 = null;
                String strM8875n42 = null;
                String strM8875n43 = null;
                String strM8875n44 = null;
                String strM8875n45 = null;
                while (parcel.dataPosition() < iM8846S27) {
                    int i26 = parcel.readInt();
                    String str = strM8875n43;
                    switch ((char) i26) {
                        case 2:
                            strM8875n3 = pd6.m8875n(parcel, i26);
                            break;
                        case 3:
                            strM8875n34 = pd6.m8875n(parcel, i26);
                            break;
                        case 4:
                            strM8875n35 = pd6.m8875n(parcel, i26);
                            break;
                        case 5:
                            strM8875n36 = pd6.m8875n(parcel, i26);
                            break;
                        case 6:
                            strM8875n37 = pd6.m8875n(parcel, i26);
                            break;
                        case 7:
                            strM8875n38 = pd6.m8875n(parcel, i26);
                            break;
                        case '\b':
                            strM8875n39 = pd6.m8875n(parcel, i26);
                            break;
                        case '\t':
                            strM8875n40 = pd6.m8875n(parcel, i26);
                            break;
                        case '\n':
                            zM8837F2 = pd6.m8837F(parcel, i26);
                            break;
                        case 11:
                            zM8837F18 = pd6.m8837F(parcel, i26);
                            break;
                        case '\f':
                            strM8875n41 = pd6.m8875n(parcel, i26);
                            break;
                        case '\r':
                            strM8875n42 = pd6.m8875n(parcel, i26);
                            break;
                        case 14:
                            strM8875n43 = pd6.m8875n(parcel, i26);
                            continue;
                        case 15:
                            strM8875n45 = pd6.m8875n(parcel, i26);
                            break;
                        case 16:
                            zM8837F17 = pd6.m8837F(parcel, i26);
                            break;
                        case 17:
                            strM8875n44 = pd6.m8875n(parcel, i26);
                            break;
                        default:
                            pd6.m8845R(parcel, i26);
                            break;
                    }
                    strM8875n43 = str;
                }
                pd6.m8879r(parcel, iM8846S27);
                lg5 lg5Var = new lg5();
                lg5Var.f9914a = strM8875n3;
                lg5Var.f9915b = strM8875n34;
                lg5Var.f9916c = strM8875n35;
                lg5Var.f9917d = strM8875n36;
                lg5Var.f9918e = strM8875n37;
                lg5Var.f9919f = strM8875n38;
                lg5Var.f9920v = strM8875n39;
                lg5Var.f9921w = strM8875n40;
                lg5Var.f9922x = zM8837F2;
                lg5Var.f9923y = zM8837F18;
                lg5Var.f9924z = strM8875n41;
                lg5Var.f9909A = strM8875n42;
                lg5Var.f9910B = strM8875n43;
                lg5Var.f9911C = strM8875n45;
                lg5Var.f9912D = zM8837F17;
                lg5Var.f9913E = strM8875n44;
                return lg5Var;
            default:
                int iM8846S28 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S28) {
                    int i27 = parcel.readInt();
                    if (((char) i27) != 1) {
                        pd6.m8845R(parcel, i27);
                    } else {
                        strM8875n2 = pd6.m8875n(parcel, i27);
                    }
                }
                pd6.m8879r(parcel, iM8846S28);
                return new id1(strM8875n2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f13171a) {
            case 0:
                return new fc1[i];
            case 1:
                return new C2430kp[i];
            case 2:
                return new C2482lp[i];
            case 3:
                return new C2532mp[i];
            case 4:
                return new C2572np[i];
            case 5:
                return new at3[i];
            case 6:
                return new bt3[i];
            case 7:
                return new SignInConfiguration[i];
            case 8:
                return new v24[i];
            case 9:
                return new Transport[i];
            case 10:
                return new EnumC2743rf[i];
            case 11:
                return new u00[i];
            case 12:
                return new n60[i];
            case 13:
                return new gg6[i];
            case 14:
                return new wc6[i];
            case 15:
                return new j75[i];
            case 16:
                return new jg6[i];
            case 17:
                return new f95[i];
            case 18:
                return new se1[i];
            case 19:
                return new gb5[i];
            case 20:
                return new i95[i];
            case 21:
                return new hr3[i];
            case 22:
                return new ec5[i];
            case 23:
                return new kd5[i];
            case 24:
                return new hb5[i];
            case 25:
                return new ue5[i];
            case 26:
                return new te5[i];
            case 27:
                return new jg5[i];
            case 28:
                return new lg5[i];
            default:
                return new id1[i];
        }
    }
}
