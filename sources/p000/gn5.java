package p000;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.extractor.flac.FlacConstants;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gn5 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6040a;

    public /* synthetic */ gn5(int i) {
        this.f6040a = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m4237a(ec1 ec1Var, Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        int i2 = ec1Var.f4236a;
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = ec1Var.f4237b;
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = ec1Var.f4238c;
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(i4);
        u30.m10277f0(parcel, 4, ec1Var.f4239d);
        u30.m10267a0(parcel, 5, ec1Var.f4240e);
        u30.m10281h0(parcel, 6, ec1Var.f4241f, i);
        u30.m10263X(parcel, 7, ec1Var.f4242v);
        u30.m10275e0(parcel, 8, ec1Var.f4243w, i);
        u30.m10281h0(parcel, 10, ec1Var.f4244x, i);
        u30.m10281h0(parcel, 11, ec1Var.f4245y, i);
        boolean z = ec1Var.f4246z;
        u30.m10303u0(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = ec1Var.f4233A;
        u30.m10303u0(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = ec1Var.f4234B;
        u30.m10303u0(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u30.m10277f0(parcel, 15, ec1Var.f4235C);
        u30.m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: b */
    public static void m4238b(f46 f46Var, Parcel parcel) {
        int i = f46Var.f4815a;
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(i);
        u30.m10277f0(parcel, 2, f46Var.f4816b);
        long j = f46Var.f4817c;
        u30.m10303u0(parcel, 3, 8);
        parcel.writeLong(j);
        u30.m10273d0(parcel, 4, f46Var.f4818d);
        u30.m10277f0(parcel, 6, f46Var.f4819e);
        u30.m10277f0(parcel, 7, f46Var.f4820f);
        Double d = f46Var.f4821v;
        if (d != null) {
            u30.m10303u0(parcel, 8, 8);
            parcel.writeDouble(d.doubleValue());
        }
        u30.m10313z0(parcel, iM10305v0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long jM8842K = 0;
        int iM8840I = 0;
        int iM8840I2 = 0;
        int iM8840I3 = 0;
        int iM8840I4 = 0;
        boolean zM8837F = false;
        int iM8840I5 = 0;
        int iM8840I6 = 0;
        int iM8840I7 = 0;
        String strM8875n = null;
        ArrayList arrayListM8878q = null;
        String strM8875n2 = null;
        String strM8875n3 = null;
        Bundle bundleM8870i = null;
        ArrayList arrayListM8878q2 = null;
        String strM8875n4 = null;
        byte[] bArrM8871j = null;
        String strM8875n5 = null;
        String strM8875n6 = null;
        String strM8875n7 = null;
        switch (this.f6040a) {
            case 0:
                int iM8846S = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S) {
                    pd6.m8845R(parcel, parcel.readInt());
                }
                pd6.m8879r(parcel, iM8846S);
                return new ya3();
            case 1:
                int iM8846S2 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S2) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        iM8840I = pd6.m8840I(parcel, i);
                    } else if (c != 2) {
                        pd6.m8845R(parcel, i);
                    } else {
                        strM8875n = pd6.m8875n(parcel, i);
                    }
                }
                pd6.m8879r(parcel, iM8846S2);
                return new Scope(iM8840I, strM8875n);
            case 2:
                int iM8846S3 = pd6.m8846S(parcel);
                cy0 cy0Var = null;
                o66 o66Var = null;
                zp4 zp4Var = null;
                gg6 gg6Var = null;
                j75 j75Var = null;
                f95 f95Var = null;
                p86 p86Var = null;
                ec5 ec5Var = null;
                se1 se1Var = null;
                te5 te5Var = null;
                while (parcel.dataPosition() < iM8846S3) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 2:
                            cy0Var = (cy0) pd6.m8874m(parcel, i2, cy0.CREATOR);
                            break;
                        case 3:
                            o66Var = (o66) pd6.m8874m(parcel, i2, o66.CREATOR);
                            break;
                        case 4:
                            zp4Var = (zp4) pd6.m8874m(parcel, i2, zp4.CREATOR);
                            break;
                        case 5:
                            gg6Var = (gg6) pd6.m8874m(parcel, i2, gg6.CREATOR);
                            break;
                        case 6:
                            j75Var = (j75) pd6.m8874m(parcel, i2, j75.CREATOR);
                            break;
                        case 7:
                            f95Var = (f95) pd6.m8874m(parcel, i2, f95.CREATOR);
                            break;
                        case '\b':
                            p86Var = (p86) pd6.m8874m(parcel, i2, p86.CREATOR);
                            break;
                        case '\t':
                            ec5Var = (ec5) pd6.m8874m(parcel, i2, ec5.CREATOR);
                            break;
                        case '\n':
                            se1Var = (se1) pd6.m8874m(parcel, i2, se1.CREATOR);
                            break;
                        case 11:
                            te5Var = (te5) pd6.m8874m(parcel, i2, te5.CREATOR);
                            break;
                        default:
                            pd6.m8845R(parcel, i2);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S3);
                return new C2917vg(cy0Var, o66Var, zp4Var, gg6Var, j75Var, f95Var, p86Var, ec5Var, se1Var, te5Var);
            case 3:
                int iM8846S4 = pd6.m8846S(parcel);
                long jM8842K2 = 0;
                long jM8842K3 = 0;
                boolean zM8837F2 = false;
                Bundle bundleM8870i2 = null;
                String strM8875n8 = null;
                while (parcel.dataPosition() < iM8846S4) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        jM8842K2 = pd6.m8842K(parcel, i3);
                    } else if (c2 == 2) {
                        jM8842K3 = pd6.m8842K(parcel, i3);
                    } else if (c2 == 3) {
                        zM8837F2 = pd6.m8837F(parcel, i3);
                    } else if (c2 == 7) {
                        bundleM8870i2 = pd6.m8870i(parcel, i3);
                    } else if (c2 != '\b') {
                        pd6.m8845R(parcel, i3);
                    } else {
                        strM8875n8 = pd6.m8875n(parcel, i3);
                    }
                }
                pd6.m8879r(parcel, iM8846S4);
                return new qn5(jM8842K2, jM8842K3, zM8837F2, bundleM8870i2, strM8875n8);
            case 4:
                int iM8846S5 = pd6.m8846S(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < iM8846S5) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 1) {
                        iM8840I7 = pd6.m8840I(parcel, i4);
                    } else if (c3 == 2) {
                        strM8875n7 = pd6.m8875n(parcel, i4);
                    } else if (c3 != 3) {
                        pd6.m8845R(parcel, i4);
                    } else {
                        intent = (Intent) pd6.m8874m(parcel, i4, Intent.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S5);
                return new tn5(iM8840I7, strM8875n7, intent);
            case 5:
                int iM8846S6 = pd6.m8846S(parcel);
                String strM8875n9 = null;
                String strM8875n10 = null;
                String strM8875n11 = null;
                lg5 lg5Var = null;
                String strM8875n12 = null;
                String strM8875n13 = null;
                String strM8875n14 = null;
                while (parcel.dataPosition() < iM8846S6) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 1:
                            strM8875n9 = pd6.m8875n(parcel, i5);
                            break;
                        case 2:
                            strM8875n10 = pd6.m8875n(parcel, i5);
                            break;
                        case 3:
                            strM8875n11 = pd6.m8875n(parcel, i5);
                            break;
                        case 4:
                            lg5Var = (lg5) pd6.m8874m(parcel, i5, lg5.CREATOR);
                            break;
                        case 5:
                            strM8875n12 = pd6.m8875n(parcel, i5);
                            break;
                        case 6:
                            strM8875n13 = pd6.m8875n(parcel, i5);
                            break;
                        case 7:
                            strM8875n14 = pd6.m8875n(parcel, i5);
                            break;
                        default:
                            pd6.m8845R(parcel, i5);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S6);
                return new wl5(strM8875n9, strM8875n10, strM8875n11, lg5Var, strM8875n12, strM8875n13, strM8875n14);
            case 6:
                int iM8846S7 = pd6.m8846S(parcel);
                PendingIntent pendingIntent = null;
                n60 n60Var = null;
                while (parcel.dataPosition() < iM8846S7) {
                    int i6 = parcel.readInt();
                    char c4 = (char) i6;
                    if (c4 == 1) {
                        iM8840I6 = pd6.m8840I(parcel, i6);
                    } else if (c4 == 2) {
                        strM8875n6 = pd6.m8875n(parcel, i6);
                    } else if (c4 == 3) {
                        pendingIntent = (PendingIntent) pd6.m8874m(parcel, i6, PendingIntent.CREATOR);
                    } else if (c4 != 4) {
                        pd6.m8845R(parcel, i6);
                    } else {
                        n60Var = (n60) pd6.m8874m(parcel, i6, n60.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S7);
                return new Status(iM8840I6, strM8875n6, pendingIntent, n60Var);
            case 7:
                int iM8846S8 = pd6.m8846S(parcel);
                boolean zM8837F3 = false;
                String strM8875n15 = null;
                String strM8875n16 = null;
                String strM8875n17 = null;
                String strM8875n18 = null;
                while (parcel.dataPosition() < iM8846S8) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 1) {
                        strM8875n15 = pd6.m8875n(parcel, i7);
                    } else if (c5 == 2) {
                        strM8875n16 = pd6.m8875n(parcel, i7);
                    } else if (c5 == 3) {
                        strM8875n17 = pd6.m8875n(parcel, i7);
                    } else if (c5 == 4) {
                        strM8875n18 = pd6.m8875n(parcel, i7);
                    } else if (c5 != 5) {
                        pd6.m8845R(parcel, i7);
                    } else {
                        zM8837F3 = pd6.m8837F(parcel, i7);
                    }
                }
                pd6.m8879r(parcel, iM8846S8);
                return new lq0(strM8875n15, strM8875n16, strM8875n17, strM8875n18, zM8837F3);
            case 8:
                int iM8846S9 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S9) {
                    int i8 = parcel.readInt();
                    if (((char) i8) != 1) {
                        pd6.m8845R(parcel, i8);
                    } else {
                        strM8875n5 = pd6.m8875n(parcel, i8);
                    }
                }
                pd6.m8879r(parcel, iM8846S9);
                return new dw0(strM8875n5);
            case 9:
                int iM8846S10 = pd6.m8846S(parcel);
                xv5[] xv5VarArr = null;
                String[] strArr = null;
                while (parcel.dataPosition() < iM8846S10) {
                    int i9 = parcel.readInt();
                    char c6 = (char) i9;
                    if (c6 == 2) {
                        iM8840I5 = pd6.m8840I(parcel, i9);
                    } else if (c6 == 3) {
                        xv5VarArr = (xv5[]) pd6.m8877p(parcel, i9, xv5.CREATOR);
                    } else if (c6 != 4) {
                        pd6.m8845R(parcel, i9);
                    } else {
                        int iM8844M = pd6.m8844M(parcel, i9);
                        int iDataPosition = parcel.dataPosition();
                        if (iM8844M == 0) {
                            strArr = null;
                        } else {
                            String[] strArrCreateStringArray = parcel.createStringArray();
                            parcel.setDataPosition(iDataPosition + iM8844M);
                            strArr = strArrCreateStringArray;
                        }
                    }
                }
                pd6.m8879r(parcel, iM8846S10);
                return new mv5(iM8840I5, xv5VarArr, strArr);
            case 10:
                int iM8846S11 = pd6.m8846S(parcel);
                long jM8842K4 = 0;
                boolean zM8837F4 = false;
                String strM8875n19 = null;
                String strM8875n20 = null;
                mv5[] mv5VarArr = null;
                byte[] bArrM8871j2 = null;
                while (parcel.dataPosition() < iM8846S11) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 2:
                            strM8875n19 = pd6.m8875n(parcel, i10);
                            break;
                        case 3:
                            strM8875n20 = pd6.m8875n(parcel, i10);
                            break;
                        case 4:
                            mv5VarArr = (mv5[]) pd6.m8877p(parcel, i10, mv5.CREATOR);
                            break;
                        case 5:
                            zM8837F4 = pd6.m8837F(parcel, i10);
                            break;
                        case 6:
                            bArrM8871j2 = pd6.m8871j(parcel, i10);
                            break;
                        case 7:
                            jM8842K4 = pd6.m8842K(parcel, i10);
                            break;
                        default:
                            pd6.m8845R(parcel, i10);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S11);
                return new ov5(strM8875n19, strM8875n20, mv5VarArr, zM8837F4, bArrM8871j2, jM8842K4);
            case 11:
                int iM8846S12 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S12) {
                    int i11 = parcel.readInt();
                    if (((char) i11) != 2) {
                        pd6.m8845R(parcel, i11);
                    } else {
                        bArrM8871j = pd6.m8871j(parcel, i11);
                    }
                }
                pd6.m8879r(parcel, iM8846S12);
                return new sv5(bArrM8871j);
            case 12:
                int iM8846S13 = pd6.m8846S(parcel);
                String strM8875n21 = null;
                byte[] bArrM8871j3 = null;
                byte[][] bArrM8872k = null;
                byte[][] bArrM8872k2 = null;
                byte[][] bArrM8872k3 = null;
                byte[][] bArrM8872k4 = null;
                int[] iArrM8873l = null;
                byte[][] bArrM8872k5 = null;
                int[] iArrM8873l2 = null;
                byte[][] bArrM8872k6 = null;
                while (parcel.dataPosition() < iM8846S13) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 2:
                            strM8875n21 = pd6.m8875n(parcel, i12);
                            break;
                        case 3:
                            bArrM8871j3 = pd6.m8871j(parcel, i12);
                            break;
                        case 4:
                            bArrM8872k = pd6.m8872k(parcel, i12);
                            break;
                        case 5:
                            bArrM8872k2 = pd6.m8872k(parcel, i12);
                            break;
                        case 6:
                            bArrM8872k3 = pd6.m8872k(parcel, i12);
                            break;
                        case 7:
                            bArrM8872k4 = pd6.m8872k(parcel, i12);
                            break;
                        case '\b':
                            iArrM8873l = pd6.m8873l(parcel, i12);
                            break;
                        case '\t':
                            bArrM8872k5 = pd6.m8872k(parcel, i12);
                            break;
                        case '\n':
                            iArrM8873l2 = pd6.m8873l(parcel, i12);
                            break;
                        case 11:
                            bArrM8872k6 = pd6.m8872k(parcel, i12);
                            break;
                        default:
                            pd6.m8845R(parcel, i12);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S13);
                return new uv5(strM8875n21, bArrM8871j3, bArrM8872k, bArrM8872k2, bArrM8872k3, bArrM8872k4, iArrM8873l, bArrM8872k5, iArrM8873l2, bArrM8872k6);
            case 13:
                int iM8846S14 = pd6.m8846S(parcel);
                long jM8842K5 = 0;
                double d = 0.0d;
                boolean zM8837F5 = false;
                int iM8840I8 = 0;
                int iM8840I9 = 0;
                int iM8840I10 = 0;
                String strM8875n22 = null;
                String strM8875n23 = null;
                byte[] bArrM8871j4 = null;
                while (parcel.dataPosition() < iM8846S14) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 2:
                            strM8875n22 = pd6.m8875n(parcel, i13);
                            break;
                        case 3:
                            jM8842K5 = pd6.m8842K(parcel, i13);
                            break;
                        case 4:
                            zM8837F5 = pd6.m8837F(parcel, i13);
                            break;
                        case 5:
                            pd6.m8861d0(parcel, i13, 8);
                            d = parcel.readDouble();
                            break;
                        case 6:
                            strM8875n23 = pd6.m8875n(parcel, i13);
                            break;
                        case 7:
                            bArrM8871j4 = pd6.m8871j(parcel, i13);
                            break;
                        case '\b':
                            iM8840I8 = pd6.m8840I(parcel, i13);
                            break;
                        case '\t':
                            iM8840I9 = pd6.m8840I(parcel, i13);
                            break;
                        case '\n':
                            iM8840I10 = pd6.m8840I(parcel, i13);
                            break;
                        default:
                            pd6.m8845R(parcel, i13);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S14);
                return new xv5(strM8875n22, jM8842K5, zM8837F5, d, strM8875n23, bArrM8871j4, iM8840I8, iM8840I9, iM8840I10);
            case 14:
                int iM8846S15 = pd6.m8846S(parcel);
                String strM8875n24 = null;
                xv5 xv5Var = null;
                while (parcel.dataPosition() < iM8846S15) {
                    int i14 = parcel.readInt();
                    char c7 = (char) i14;
                    if (c7 == 2) {
                        strM8875n4 = pd6.m8875n(parcel, i14);
                    } else if (c7 == 3) {
                        strM8875n24 = pd6.m8875n(parcel, i14);
                    } else if (c7 == 4) {
                        xv5Var = (xv5) pd6.m8874m(parcel, i14, xv5.CREATOR);
                    } else if (c7 != 5) {
                        pd6.m8845R(parcel, i14);
                    } else {
                        zM8837F = pd6.m8837F(parcel, i14);
                    }
                }
                pd6.m8879r(parcel, iM8846S15);
                return new aw5(strM8875n4, strM8875n24, xv5Var, zM8837F);
            case 15:
                int iM8846S16 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S16) {
                    int i15 = parcel.readInt();
                    if (((char) i15) != 2) {
                        pd6.m8845R(parcel, i15);
                    } else {
                        arrayListM8878q2 = pd6.m8878q(parcel, i15, aw5.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S16);
                return new bw5(arrayListM8878q2);
            case 16:
                int iM8846S17 = pd6.m8846S(parcel);
                int iM8840I11 = 0;
                while (parcel.dataPosition() < iM8846S17) {
                    int i16 = parcel.readInt();
                    char c8 = (char) i16;
                    if (c8 == 1) {
                        iM8840I4 = pd6.m8840I(parcel, i16);
                    } else if (c8 != 2) {
                        pd6.m8845R(parcel, i16);
                    } else {
                        iM8840I11 = pd6.m8840I(parcel, i16);
                    }
                }
                pd6.m8879r(parcel, iM8846S17);
                return new gw5(iM8840I4, iM8840I11);
            case 17:
                int iM8846S18 = pd6.m8846S(parcel);
                sw0[] sw0VarArr = null;
                q60 q60Var = null;
                while (parcel.dataPosition() < iM8846S18) {
                    int i17 = parcel.readInt();
                    char c9 = (char) i17;
                    if (c9 == 1) {
                        bundleM8870i = pd6.m8870i(parcel, i17);
                    } else if (c9 == 2) {
                        sw0VarArr = (sw0[]) pd6.m8877p(parcel, i17, sw0.CREATOR);
                    } else if (c9 == 3) {
                        iM8840I3 = pd6.m8840I(parcel, i17);
                    } else if (c9 != 4) {
                        pd6.m8845R(parcel, i17);
                    } else {
                        q60Var = (q60) pd6.m8874m(parcel, i17, q60.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S18);
                ev5 ev5Var = new ev5();
                ev5Var.f4616a = bundleM8870i;
                ev5Var.f4617b = sw0VarArr;
                ev5Var.f4618c = iM8840I3;
                ev5Var.f4619d = q60Var;
                return ev5Var;
            case 18:
                int iM8846S19 = pd6.m8846S(parcel);
                boolean zM8837F6 = false;
                boolean zM8837F7 = false;
                int iM8840I12 = 0;
                hr3 hr3Var = null;
                int[] iArrM8873l3 = null;
                int[] iArrM8873l4 = null;
                while (parcel.dataPosition() < iM8846S19) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 1:
                            hr3Var = (hr3) pd6.m8874m(parcel, i18, hr3.CREATOR);
                            break;
                        case 2:
                            zM8837F6 = pd6.m8837F(parcel, i18);
                            break;
                        case 3:
                            zM8837F7 = pd6.m8837F(parcel, i18);
                            break;
                        case 4:
                            iArrM8873l3 = pd6.m8873l(parcel, i18);
                            break;
                        case 5:
                            iM8840I12 = pd6.m8840I(parcel, i18);
                            break;
                        case 6:
                            iArrM8873l4 = pd6.m8873l(parcel, i18);
                            break;
                        default:
                            pd6.m8845R(parcel, i18);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S19);
                return new q60(hr3Var, zM8837F6, zM8837F7, iArrM8873l3, iM8840I12, iArrM8873l4);
            case 19:
                int iM8846S20 = pd6.m8846S(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = ec1.f4231D;
                sw0[] sw0VarArr2 = ec1.f4232E;
                sw0[] sw0VarArr3 = sw0VarArr2;
                int iM8840I13 = 0;
                int iM8840I14 = 0;
                int iM8840I15 = 0;
                boolean zM8837F8 = false;
                int iM8840I16 = 0;
                boolean zM8837F9 = false;
                String strM8875n25 = null;
                IBinder iBinderM8839H = null;
                Account account = null;
                String strM8875n26 = null;
                while (parcel.dataPosition() < iM8846S20) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 1:
                            iM8840I13 = pd6.m8840I(parcel, i19);
                            break;
                        case 2:
                            iM8840I14 = pd6.m8840I(parcel, i19);
                            break;
                        case 3:
                            iM8840I15 = pd6.m8840I(parcel, i19);
                            break;
                        case 4:
                            strM8875n25 = pd6.m8875n(parcel, i19);
                            break;
                        case 5:
                            iBinderM8839H = pd6.m8839H(parcel, i19);
                            break;
                        case 6:
                            scopeArr = (Scope[]) pd6.m8877p(parcel, i19, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = pd6.m8870i(parcel, i19);
                            break;
                        case '\b':
                            account = (Account) pd6.m8874m(parcel, i19, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            pd6.m8845R(parcel, i19);
                            break;
                        case '\n':
                            sw0VarArr2 = (sw0[]) pd6.m8877p(parcel, i19, sw0.CREATOR);
                            break;
                        case 11:
                            sw0VarArr3 = (sw0[]) pd6.m8877p(parcel, i19, sw0.CREATOR);
                            break;
                        case '\f':
                            zM8837F8 = pd6.m8837F(parcel, i19);
                            break;
                        case '\r':
                            iM8840I16 = pd6.m8840I(parcel, i19);
                            break;
                        case 14:
                            zM8837F9 = pd6.m8837F(parcel, i19);
                            break;
                        case 15:
                            strM8875n26 = pd6.m8875n(parcel, i19);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S20);
                return new ec1(iM8840I13, iM8840I14, iM8840I15, strM8875n25, iBinderM8839H, scopeArr, bundle, account, sw0VarArr2, sw0VarArr3, zM8837F8, iM8840I16, zM8837F9, strM8875n26);
            case 20:
                int iM8846S21 = pd6.m8846S(parcel);
                Boolean boolM8838G = null;
                String strM8875n27 = null;
                String strM8875n28 = null;
                while (parcel.dataPosition() < iM8846S21) {
                    int i20 = parcel.readInt();
                    char c10 = (char) i20;
                    if (c10 == 2) {
                        strM8875n3 = pd6.m8875n(parcel, i20);
                    } else if (c10 == 3) {
                        boolM8838G = pd6.m8838G(parcel, i20);
                    } else if (c10 == 4) {
                        strM8875n27 = pd6.m8875n(parcel, i20);
                    } else if (c10 != 5) {
                        pd6.m8845R(parcel, i20);
                    } else {
                        strM8875n28 = pd6.m8875n(parcel, i20);
                    }
                }
                pd6.m8879r(parcel, iM8846S21);
                return new C2957wg(strM8875n3, boolM8838G, strM8875n27, strM8875n28);
            case 21:
                int iM8846S22 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S22) {
                    int i21 = parcel.readInt();
                    char c11 = (char) i21;
                    if (c11 == 1) {
                        strM8875n2 = pd6.m8875n(parcel, i21);
                    } else if (c11 == 2) {
                        jM8842K = pd6.m8842K(parcel, i21);
                    } else if (c11 != 3) {
                        pd6.m8845R(parcel, i21);
                    } else {
                        iM8840I2 = pd6.m8840I(parcel, i21);
                    }
                }
                pd6.m8879r(parcel, iM8846S22);
                return new o26(strM8875n2, jM8842K, iM8840I2);
            case 22:
                int iM8846S23 = pd6.m8846S(parcel);
                long jM8842K6 = 0;
                long jM8842K7 = 0;
                int iM8840I17 = 0;
                byte[] bArrM8871j5 = null;
                String strM8875n29 = null;
                Bundle bundleM8870i3 = null;
                String strM8875n30 = null;
                while (parcel.dataPosition() < iM8846S23) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 1:
                            jM8842K6 = pd6.m8842K(parcel, i22);
                            break;
                        case 2:
                            bArrM8871j5 = pd6.m8871j(parcel, i22);
                            break;
                        case 3:
                            strM8875n29 = pd6.m8875n(parcel, i22);
                            break;
                        case 4:
                            bundleM8870i3 = pd6.m8870i(parcel, i22);
                            break;
                        case 5:
                            iM8840I17 = pd6.m8840I(parcel, i22);
                            break;
                        case 6:
                            jM8842K7 = pd6.m8842K(parcel, i22);
                            break;
                        case 7:
                            strM8875n30 = pd6.m8875n(parcel, i22);
                            break;
                        default:
                            pd6.m8845R(parcel, i22);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S23);
                return new x26(jM8842K6, bArrM8871j5, strM8875n29, bundleM8870i3, iM8840I17, jM8842K7, strM8875n30);
            case 23:
                int iM8846S24 = pd6.m8846S(parcel);
                while (true) {
                    ArrayList arrayList = null;
                    while (true) {
                        if (parcel.dataPosition() >= iM8846S24) {
                            pd6.m8879r(parcel, iM8846S24);
                            return new c36(arrayList);
                        }
                        int i23 = parcel.readInt();
                        if (((char) i23) != 1) {
                            pd6.m8845R(parcel, i23);
                        } else {
                            int iM8844M2 = pd6.m8844M(parcel, i23);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iM8844M2 == 0) {
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int i24 = parcel.readInt();
                            for (int i25 = 0; i25 < i24; i25++) {
                                arrayList2.add(Integer.valueOf(parcel.readInt()));
                            }
                            parcel.setDataPosition(iDataPosition2 + iM8844M2);
                            arrayList = arrayList2;
                        }
                        break;
                    }
                }
                break;
            case 24:
                int iM8846S25 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S25) {
                    int i26 = parcel.readInt();
                    if (((char) i26) != 1) {
                        pd6.m8845R(parcel, i26);
                    } else {
                        arrayListM8878q = pd6.m8878q(parcel, i26, x26.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S25);
                return new f36(arrayListM8878q);
            case 25:
                try {
                    return C2628ou.m8678a(parcel.readInt());
                } catch (C2578nu e) {
                    qg1.m9205m(e);
                    return null;
                }
            case 26:
                int iM8846S26 = pd6.m8846S(parcel);
                long jM8842K8 = 0;
                int iM8840I18 = 0;
                String strM8875n31 = null;
                Long lM8843L = null;
                Float fValueOf = null;
                String strM8875n32 = null;
                String strM8875n33 = null;
                Double dValueOf = null;
                while (parcel.dataPosition() < iM8846S26) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 1:
                            iM8840I18 = pd6.m8840I(parcel, i27);
                            break;
                        case 2:
                            strM8875n31 = pd6.m8875n(parcel, i27);
                            break;
                        case 3:
                            jM8842K8 = pd6.m8842K(parcel, i27);
                            break;
                        case 4:
                            lM8843L = pd6.m8843L(parcel, i27);
                            break;
                        case 5:
                            int iM8844M3 = pd6.m8844M(parcel, i27);
                            if (iM8844M3 == 0) {
                                fValueOf = null;
                            } else {
                                pd6.m8867g0(parcel, iM8844M3, 4);
                                fValueOf = Float.valueOf(parcel.readFloat());
                            }
                            break;
                        case 6:
                            strM8875n32 = pd6.m8875n(parcel, i27);
                            break;
                        case 7:
                            strM8875n33 = pd6.m8875n(parcel, i27);
                            break;
                        case '\b':
                            int iM8844M4 = pd6.m8844M(parcel, i27);
                            if (iM8844M4 == 0) {
                                dValueOf = null;
                            } else {
                                pd6.m8867g0(parcel, iM8844M4, 8);
                                dValueOf = Double.valueOf(parcel.readDouble());
                            }
                            break;
                        default:
                            pd6.m8845R(parcel, i27);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S26);
                return new f46(iM8840I18, strM8875n31, jM8842K8, lM8843L, fValueOf, strM8875n32, strM8875n33, dValueOf);
            case 27:
                int iM8846S27 = pd6.m8846S(parcel);
                long jM8842K9 = 0;
                byte[] bArrM8871j6 = null;
                byte[] bArrM8871j7 = null;
                byte[] bArrM8871j8 = null;
                while (parcel.dataPosition() < iM8846S27) {
                    int i28 = parcel.readInt();
                    char c12 = (char) i28;
                    if (c12 == 1) {
                        jM8842K9 = pd6.m8842K(parcel, i28);
                    } else if (c12 == 2) {
                        bArrM8871j6 = pd6.m8871j(parcel, i28);
                    } else if (c12 == 3) {
                        bArrM8871j7 = pd6.m8871j(parcel, i28);
                    } else if (c12 != 4) {
                        pd6.m8845R(parcel, i28);
                    } else {
                        bArrM8871j8 = pd6.m8871j(parcel, i28);
                    }
                }
                pd6.m8879r(parcel, iM8846S27);
                return new s46(jM8842K9, bArrM8871j6, bArrM8871j7, bArrM8871j8);
            case 28:
                int iM8846S28 = pd6.m8846S(parcel);
                long jM8842K10 = -1;
                int iM8840I19 = 0;
                int iM8840I20 = 0;
                boolean zM8837F10 = false;
                String strM8875n34 = null;
                while (parcel.dataPosition() < iM8846S28) {
                    int i29 = parcel.readInt();
                    char c13 = (char) i29;
                    if (c13 == 1) {
                        zM8837F10 = pd6.m8837F(parcel, i29);
                    } else if (c13 == 2) {
                        strM8875n34 = pd6.m8875n(parcel, i29);
                    } else if (c13 == 3) {
                        iM8840I19 = pd6.m8840I(parcel, i29);
                    } else if (c13 == 4) {
                        iM8840I20 = pd6.m8840I(parcel, i29);
                    } else if (c13 != 5) {
                        pd6.m8845R(parcel, i29);
                    } else {
                        jM8842K10 = pd6.m8842K(parcel, i29);
                    }
                }
                pd6.m8879r(parcel, iM8846S28);
                return new r56(iM8840I19, iM8840I20, jM8842K10, strM8875n34, zM8837F10);
            default:
                int iM8846S29 = pd6.m8846S(parcel);
                String strM8875n35 = "";
                String strM8875n36 = strM8875n35;
                String strM8875n37 = strM8875n36;
                String strM8875n38 = strM8875n37;
                int iM8840I21 = 100;
                long jM8842K11 = 0;
                long jM8842K12 = 0;
                long jM8842K13 = 0;
                long jM8842K14 = 0;
                long jM8842K15 = 0;
                long jM8842K16 = 0;
                long jM8842K17 = 0;
                long jM8842K18 = 0;
                long jM8842K19 = -2147483648L;
                boolean zM8837F11 = true;
                boolean zM8837F12 = true;
                boolean zM8837F13 = false;
                int iM8840I22 = 0;
                boolean zM8837F14 = false;
                boolean zM8837F15 = false;
                int iM8840I23 = 0;
                int iM8840I24 = 0;
                String strM8875n39 = null;
                String strM8875n40 = null;
                String strM8875n41 = null;
                String strM8875n42 = null;
                String strM8875n43 = null;
                String strM8875n44 = null;
                Boolean boolM8838G2 = null;
                ArrayList arrayListM8876o = null;
                String strM8875n45 = null;
                String strM8875n46 = null;
                while (parcel.dataPosition() < iM8846S29) {
                    int i30 = parcel.readInt();
                    switch ((char) i30) {
                        case 2:
                            strM8875n39 = pd6.m8875n(parcel, i30);
                            break;
                        case 3:
                            strM8875n40 = pd6.m8875n(parcel, i30);
                            break;
                        case 4:
                            strM8875n41 = pd6.m8875n(parcel, i30);
                            break;
                        case 5:
                            strM8875n42 = pd6.m8875n(parcel, i30);
                            break;
                        case 6:
                            jM8842K11 = pd6.m8842K(parcel, i30);
                            break;
                        case 7:
                            jM8842K12 = pd6.m8842K(parcel, i30);
                            break;
                        case '\b':
                            strM8875n43 = pd6.m8875n(parcel, i30);
                            break;
                        case '\t':
                            zM8837F11 = pd6.m8837F(parcel, i30);
                            break;
                        case '\n':
                            zM8837F13 = pd6.m8837F(parcel, i30);
                            break;
                        case 11:
                            jM8842K19 = pd6.m8842K(parcel, i30);
                            break;
                        case '\f':
                            strM8875n44 = pd6.m8875n(parcel, i30);
                            break;
                        case '\r':
                        case 17:
                        case 19:
                        case 20:
                        case 24:
                        case '!':
                        default:
                            pd6.m8845R(parcel, i30);
                            break;
                        case 14:
                            jM8842K13 = pd6.m8842K(parcel, i30);
                            break;
                        case 15:
                            iM8840I22 = pd6.m8840I(parcel, i30);
                            break;
                        case 16:
                            zM8837F12 = pd6.m8837F(parcel, i30);
                            break;
                        case 18:
                            zM8837F14 = pd6.m8837F(parcel, i30);
                            break;
                        case 21:
                            boolM8838G2 = pd6.m8838G(parcel, i30);
                            break;
                        case 22:
                            jM8842K14 = pd6.m8842K(parcel, i30);
                            break;
                        case 23:
                            arrayListM8876o = pd6.m8876o(parcel, i30);
                            break;
                        case 25:
                            strM8875n35 = pd6.m8875n(parcel, i30);
                            break;
                        case 26:
                            strM8875n36 = pd6.m8875n(parcel, i30);
                            break;
                        case 27:
                            strM8875n45 = pd6.m8875n(parcel, i30);
                            break;
                        case 28:
                            zM8837F15 = pd6.m8837F(parcel, i30);
                            break;
                        case 29:
                            jM8842K15 = pd6.m8842K(parcel, i30);
                            break;
                        case 30:
                            iM8840I21 = pd6.m8840I(parcel, i30);
                            break;
                        case 31:
                            strM8875n37 = pd6.m8875n(parcel, i30);
                            break;
                        case ' ':
                            iM8840I23 = pd6.m8840I(parcel, i30);
                            break;
                        case '\"':
                            jM8842K16 = pd6.m8842K(parcel, i30);
                            break;
                        case '#':
                            strM8875n46 = pd6.m8875n(parcel, i30);
                            break;
                        case '$':
                            strM8875n38 = pd6.m8875n(parcel, i30);
                            break;
                        case '%':
                            jM8842K17 = pd6.m8842K(parcel, i30);
                            break;
                        case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                            iM8840I24 = pd6.m8840I(parcel, i30);
                            break;
                        case '\'':
                            jM8842K18 = pd6.m8842K(parcel, i30);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S29);
                return new t56(strM8875n39, strM8875n40, strM8875n41, strM8875n42, jM8842K11, jM8842K12, strM8875n43, zM8837F11, zM8837F13, jM8842K19, strM8875n44, jM8842K13, iM8840I22, zM8837F12, zM8837F14, boolM8838G2, jM8842K14, arrayListM8876o, strM8875n35, strM8875n36, strM8875n45, zM8837F15, jM8842K15, iM8840I21, strM8875n37, iM8840I23, jM8842K16, strM8875n46, strM8875n38, jM8842K17, iM8840I24, jM8842K18);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f6040a) {
            case 0:
                return new ya3[i];
            case 1:
                return new Scope[i];
            case 2:
                return new C2917vg[i];
            case 3:
                return new qn5[i];
            case 4:
                return new tn5[i];
            case 5:
                return new wl5[i];
            case 6:
                return new Status[i];
            case 7:
                return new lq0[i];
            case 8:
                return new dw0[i];
            case 9:
                return new mv5[i];
            case 10:
                return new ov5[i];
            case 11:
                return new sv5[i];
            case 12:
                return new uv5[i];
            case 13:
                return new xv5[i];
            case 14:
                return new aw5[i];
            case 15:
                return new bw5[i];
            case 16:
                return new gw5[i];
            case 17:
                return new ev5[i];
            case 18:
                return new q60[i];
            case 19:
                return new ec1[i];
            case 20:
                return new C2957wg[i];
            case 21:
                return new o26[i];
            case 22:
                return new x26[i];
            case 23:
                return new c36[i];
            case 24:
                return new f36[i];
            case 25:
                return new C2628ou[i];
            case 26:
                return new f46[i];
            case 27:
                return new s46[i];
            case 28:
                return new r56[i];
            default:
                return new t56[i];
        }
    }
}
