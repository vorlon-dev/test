package p000;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d65 implements Parcelable.Creator {

    /* JADX INFO: renamed from: b */
    public static final d65 f3481b = new d65(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3482a;

    public /* synthetic */ d65(int i) {
        this.f3482a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean zM8837F = false;
        int iM8840I = 0;
        int iM8840I2 = 0;
        int iM8840I3 = 0;
        int iM8840I4 = 0;
        int iM8840I5 = 0;
        m40 m40Var = null;
        PendingIntent pendingIntent = null;
        GoogleSignInAccount googleSignInAccount = null;
        Account account = null;
        n60 n60Var = null;
        ArrayList arrayListM8876o = null;
        ArrayList arrayListM8878q = null;
        Intent intent = null;
        ArrayList arrayListM8878q2 = null;
        Bundle bundleM8870i = null;
        Bundle bundleM8870i2 = null;
        switch (this.f3482a) {
            case 0:
                int iDataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(iDataPosition - 4);
                    return C2950w9.f18157d;
                }
                int iM8846S = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        m40Var = (m40) pd6.m8874m(parcel, i, m40.CREATOR);
                    } else if (c != 2) {
                        pd6.m8845R(parcel, i);
                    } else {
                        zM8837F = pd6.m8837F(parcel, i);
                    }
                }
                pd6.m8879r(parcel, iM8846S);
                return new C2950w9(m40Var, zM8837F);
            case 1:
                parcel.getClass();
                return new C0010a6(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 2:
                C2994xb c2994xb = new C2994xb(parcel);
                c2994xb.f18858a = parcel.readByte() != 0;
                return c2994xb;
            case 3:
                return new C2839tm(parcel);
            case 4:
                return new C2878um(parcel);
            case 5:
                m71 m71Var = new m71();
                m71Var.f10388a = parcel.readString();
                m71Var.f10389b = parcel.readInt();
                return m71Var;
            case 6:
                s71 s71Var = new s71();
                s71Var.f15225e = null;
                s71Var.f15226f = new ArrayList();
                s71Var.f15227v = new ArrayList();
                s71Var.f15221a = parcel.createStringArrayList();
                s71Var.f15222b = parcel.createStringArrayList();
                s71Var.f15223c = (C2839tm[]) parcel.createTypedArray(C2839tm.CREATOR);
                s71Var.f15224d = parcel.readInt();
                s71Var.f15225e = parcel.readString();
                s71Var.f15226f = parcel.createStringArrayList();
                s71Var.f15227v = parcel.createTypedArrayList(C2878um.CREATOR);
                s71Var.f15228w = parcel.createTypedArrayList(m71.CREATOR);
                return s71Var;
            case 7:
                return new x71(parcel);
            case 8:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new iy1((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 9:
                zh2 zh2Var = new zh2(parcel);
                zh2Var.f20526a = ((Integer) parcel.readValue(zh2.class.getClassLoader())).intValue();
                return zh2Var;
            case 10:
                as2 as2Var = new as2(parcel);
                as2Var.f1075a = parcel.readInt();
                return as2Var;
            case 11:
                return new ParcelImpl(parcel);
            case 12:
                int iM8846S2 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S2) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 2) {
                        pd6.m8845R(parcel, i2);
                    } else {
                        bundleM8870i2 = pd6.m8870i(parcel, i2);
                    }
                }
                pd6.m8879r(parcel, iM8846S2);
                return new nn3(bundleM8870i2);
            case 13:
                return new sp3(parcel);
            case 14:
                return new va4(parcel);
            case 15:
                parcel.getClass();
                return new gf4(parcel.readLong(), parcel.readInt());
            case 16:
                int iM8846S3 = pd6.m8846S(parcel);
                int iM8840I6 = 0;
                while (parcel.dataPosition() < iM8846S3) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        iM8840I5 = pd6.m8840I(parcel, i3);
                    } else if (c2 == 2) {
                        iM8840I6 = pd6.m8840I(parcel, i3);
                    } else if (c2 != 3) {
                        pd6.m8845R(parcel, i3);
                    } else {
                        bundleM8870i = pd6.m8870i(parcel, i3);
                    }
                }
                pd6.m8879r(parcel, iM8846S3);
                return new qe1(iM8840I5, iM8840I6, bundleM8870i);
            case 17:
                int iM8846S4 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S4) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 1) {
                        iM8840I4 = pd6.m8840I(parcel, i4);
                    } else if (c3 != 2) {
                        pd6.m8845R(parcel, i4);
                    } else {
                        arrayListM8878q2 = pd6.m8878q(parcel, i4, tl2.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S4);
                return new tc4(iM8840I4, arrayListM8878q2);
            case 18:
                int iM8846S5 = pd6.m8846S(parcel);
                int iM8840I7 = 0;
                while (parcel.dataPosition() < iM8846S5) {
                    int i5 = parcel.readInt();
                    char c4 = (char) i5;
                    if (c4 == 1) {
                        iM8840I3 = pd6.m8840I(parcel, i5);
                    } else if (c4 == 2) {
                        iM8840I7 = pd6.m8840I(parcel, i5);
                    } else if (c4 != 3) {
                        pd6.m8845R(parcel, i5);
                    } else {
                        intent = (Intent) pd6.m8874m(parcel, i5, Intent.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S5);
                return new q25(iM8840I3, iM8840I7, intent);
            case 19:
                int iM8846S6 = pd6.m8846S(parcel);
                long jM8842K = 0;
                String strM8875n = null;
                String strM8875n2 = null;
                String strM8875n3 = null;
                String strM8875n4 = null;
                Uri uri = null;
                String strM8875n5 = null;
                String strM8875n6 = null;
                ArrayList arrayListM8878q3 = null;
                String strM8875n7 = null;
                String strM8875n8 = null;
                while (parcel.dataPosition() < iM8846S6) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 2:
                            strM8875n = pd6.m8875n(parcel, i6);
                            break;
                        case 3:
                            strM8875n2 = pd6.m8875n(parcel, i6);
                            break;
                        case 4:
                            strM8875n3 = pd6.m8875n(parcel, i6);
                            break;
                        case 5:
                            strM8875n4 = pd6.m8875n(parcel, i6);
                            break;
                        case 6:
                            uri = (Uri) pd6.m8874m(parcel, i6, Uri.CREATOR);
                            break;
                        case 7:
                            strM8875n5 = pd6.m8875n(parcel, i6);
                            break;
                        case '\b':
                            jM8842K = pd6.m8842K(parcel, i6);
                            break;
                        case '\t':
                            strM8875n6 = pd6.m8875n(parcel, i6);
                            break;
                        case '\n':
                            arrayListM8878q3 = pd6.m8878q(parcel, i6, Scope.CREATOR);
                            break;
                        case 11:
                            strM8875n7 = pd6.m8875n(parcel, i6);
                            break;
                        case '\f':
                            strM8875n8 = pd6.m8875n(parcel, i6);
                            break;
                        default:
                            pd6.m8845R(parcel, i6);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S6);
                return new GoogleSignInAccount(strM8875n, strM8875n2, strM8875n3, strM8875n4, uri, strM8875n5, jM8842K, strM8875n6, arrayListM8878q3, strM8875n7, strM8875n8);
            case 20:
                int iM8846S7 = pd6.m8846S(parcel);
                long jM8842K2 = 0;
                int iM8840I8 = 0;
                int iM8840I9 = 0;
                boolean zM8837F2 = false;
                String strM8875n9 = null;
                while (parcel.dataPosition() < iM8846S7) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 1) {
                        iM8840I8 = pd6.m8840I(parcel, i7);
                    } else if (c5 == 2) {
                        strM8875n9 = pd6.m8875n(parcel, i7);
                    } else if (c5 == 3) {
                        jM8842K2 = pd6.m8842K(parcel, i7);
                    } else if (c5 == 4) {
                        iM8840I9 = pd6.m8840I(parcel, i7);
                    } else if (c5 != 5) {
                        pd6.m8845R(parcel, i7);
                    } else {
                        zM8837F2 = pd6.m8837F(parcel, i7);
                    }
                }
                pd6.m8879r(parcel, iM8846S7);
                return new d35(iM8840I8, iM8840I9, jM8842K2, strM8875n9, zM8837F2);
            case 21:
                int iM8846S8 = pd6.m8846S(parcel);
                int iM8840I10 = 0;
                boolean zM8837F3 = false;
                boolean zM8837F4 = false;
                boolean zM8837F5 = false;
                ArrayList arrayListM8878q4 = null;
                Account account2 = null;
                String strM8875n10 = null;
                String strM8875n11 = null;
                String strM8875n12 = null;
                while (parcel.dataPosition() < iM8846S8) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            iM8840I10 = pd6.m8840I(parcel, i8);
                            break;
                        case 2:
                            arrayListM8878q4 = pd6.m8878q(parcel, i8, Scope.CREATOR);
                            break;
                        case 3:
                            account2 = (Account) pd6.m8874m(parcel, i8, Account.CREATOR);
                            break;
                        case 4:
                            zM8837F3 = pd6.m8837F(parcel, i8);
                            break;
                        case 5:
                            zM8837F4 = pd6.m8837F(parcel, i8);
                            break;
                        case 6:
                            zM8837F5 = pd6.m8837F(parcel, i8);
                            break;
                        case 7:
                            strM8875n10 = pd6.m8875n(parcel, i8);
                            break;
                        case '\b':
                            strM8875n11 = pd6.m8875n(parcel, i8);
                            break;
                        case '\t':
                            arrayListM8878q = pd6.m8878q(parcel, i8, qe1.CREATOR);
                            break;
                        case '\n':
                            strM8875n12 = pd6.m8875n(parcel, i8);
                            break;
                        default:
                            pd6.m8845R(parcel, i8);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S8);
                return new GoogleSignInOptions(iM8840I10, arrayListM8878q4, account2, zM8837F3, zM8837F4, zM8837F5, strM8875n10, strM8875n11, GoogleSignInOptions.m2031j(arrayListM8878q), strM8875n12);
            case 22:
                int iM8846S9 = pd6.m8846S(parcel);
                String strM8875n13 = null;
                while (parcel.dataPosition() < iM8846S9) {
                    int i9 = parcel.readInt();
                    char c6 = (char) i9;
                    if (c6 == 1) {
                        arrayListM8876o = pd6.m8876o(parcel, i9);
                    } else if (c6 != 2) {
                        pd6.m8845R(parcel, i9);
                    } else {
                        strM8875n13 = pd6.m8875n(parcel, i9);
                    }
                }
                pd6.m8879r(parcel, iM8846S9);
                return new j45(strM8875n13, arrayListM8876o);
            case 23:
                int iM8846S10 = pd6.m8846S(parcel);
                a55 a55Var = null;
                while (parcel.dataPosition() < iM8846S10) {
                    int i10 = parcel.readInt();
                    char c7 = (char) i10;
                    if (c7 == 1) {
                        iM8840I2 = pd6.m8840I(parcel, i10);
                    } else if (c7 == 2) {
                        n60Var = (n60) pd6.m8874m(parcel, i10, n60.CREATOR);
                    } else if (c7 != 3) {
                        pd6.m8845R(parcel, i10);
                    } else {
                        a55Var = (a55) pd6.m8874m(parcel, i10, a55.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S10);
                return new p45(iM8840I2, n60Var, a55Var);
            case 24:
                int iM8846S11 = pd6.m8846S(parcel);
                int iM8840I11 = -1;
                long jM8842K3 = 0;
                long jM8842K4 = 0;
                int iM8840I12 = 0;
                int iM8840I13 = 0;
                int iM8840I14 = 0;
                int iM8840I15 = 0;
                String strM8875n14 = null;
                String strM8875n15 = null;
                while (parcel.dataPosition() < iM8846S11) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            iM8840I12 = pd6.m8840I(parcel, i11);
                            break;
                        case 2:
                            iM8840I13 = pd6.m8840I(parcel, i11);
                            break;
                        case 3:
                            iM8840I14 = pd6.m8840I(parcel, i11);
                            break;
                        case 4:
                            jM8842K3 = pd6.m8842K(parcel, i11);
                            break;
                        case 5:
                            jM8842K4 = pd6.m8842K(parcel, i11);
                            break;
                        case 6:
                            strM8875n14 = pd6.m8875n(parcel, i11);
                            break;
                        case 7:
                            strM8875n15 = pd6.m8875n(parcel, i11);
                            break;
                        case '\b':
                            iM8840I15 = pd6.m8840I(parcel, i11);
                            break;
                        case '\t':
                            iM8840I11 = pd6.m8840I(parcel, i11);
                            break;
                        default:
                            pd6.m8845R(parcel, i11);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S11);
                return new tl2(iM8840I12, iM8840I13, iM8840I14, jM8842K3, jM8842K4, strM8875n14, strM8875n15, iM8840I15, iM8840I11);
            case 25:
                int iM8846S12 = pd6.m8846S(parcel);
                int iM8840I16 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (parcel.dataPosition() < iM8846S12) {
                    int i12 = parcel.readInt();
                    char c8 = (char) i12;
                    if (c8 == 1) {
                        iM8840I = pd6.m8840I(parcel, i12);
                    } else if (c8 == 2) {
                        account = (Account) pd6.m8874m(parcel, i12, Account.CREATOR);
                    } else if (c8 == 3) {
                        iM8840I16 = pd6.m8840I(parcel, i12);
                    } else if (c8 != 4) {
                        pd6.m8845R(parcel, i12);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) pd6.m8874m(parcel, i12, GoogleSignInAccount.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S12);
                return new y45(iM8840I, account, iM8840I16, googleSignInAccount2);
            case 26:
                int iM8846S13 = pd6.m8846S(parcel);
                int iM8840I17 = 0;
                boolean zM8837F6 = false;
                boolean zM8837F7 = false;
                IBinder iBinderM8839H = null;
                n60 n60Var2 = null;
                while (parcel.dataPosition() < iM8846S13) {
                    int i13 = parcel.readInt();
                    char c9 = (char) i13;
                    if (c9 == 1) {
                        iM8840I17 = pd6.m8840I(parcel, i13);
                    } else if (c9 == 2) {
                        iBinderM8839H = pd6.m8839H(parcel, i13);
                    } else if (c9 == 3) {
                        n60Var2 = (n60) pd6.m8874m(parcel, i13, n60.CREATOR);
                    } else if (c9 == 4) {
                        zM8837F6 = pd6.m8837F(parcel, i13);
                    } else if (c9 != 5) {
                        pd6.m8845R(parcel, i13);
                    } else {
                        zM8837F7 = pd6.m8837F(parcel, i13);
                    }
                }
                pd6.m8879r(parcel, iM8846S13);
                return new a55(iM8840I17, iBinderM8839H, n60Var2, zM8837F6, zM8837F7);
            case 27:
                int iM8846S14 = pd6.m8846S(parcel);
                String strM8875n16 = "";
                String strM8875n17 = "";
                while (parcel.dataPosition() < iM8846S14) {
                    int i14 = parcel.readInt();
                    char c10 = (char) i14;
                    if (c10 == 4) {
                        strM8875n16 = pd6.m8875n(parcel, i14);
                    } else if (c10 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) pd6.m8874m(parcel, i14, GoogleSignInAccount.CREATOR);
                    } else if (c10 != '\b') {
                        pd6.m8845R(parcel, i14);
                    } else {
                        strM8875n17 = pd6.m8875n(parcel, i14);
                    }
                }
                pd6.m8879r(parcel, iM8846S14);
                return new SignInAccount(strM8875n16, googleSignInAccount, strM8875n17);
            case 28:
                int iM8846S15 = pd6.m8846S(parcel);
                boolean zM8837F8 = false;
                int iM8840I18 = 0;
                C2572np c2572np = null;
                C2430kp c2430kp = null;
                String strM8875n18 = null;
                C2532mp c2532mp = null;
                C2482lp c2482lp = null;
                while (parcel.dataPosition() < iM8846S15) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 1:
                            c2572np = (C2572np) pd6.m8874m(parcel, i15, C2572np.CREATOR);
                            break;
                        case 2:
                            c2430kp = (C2430kp) pd6.m8874m(parcel, i15, C2430kp.CREATOR);
                            break;
                        case 3:
                            strM8875n18 = pd6.m8875n(parcel, i15);
                            break;
                        case 4:
                            zM8837F8 = pd6.m8837F(parcel, i15);
                            break;
                        case 5:
                            iM8840I18 = pd6.m8840I(parcel, i15);
                            break;
                        case 6:
                            c2532mp = (C2532mp) pd6.m8874m(parcel, i15, C2532mp.CREATOR);
                            break;
                        case 7:
                            c2482lp = (C2482lp) pd6.m8874m(parcel, i15, C2482lp.CREATOR);
                            break;
                        default:
                            pd6.m8845R(parcel, i15);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S15);
                return new C2622op(c2572np, c2430kp, strM8875n18, zM8837F8, iM8840I18, c2532mp, c2482lp);
            default:
                int iM8846S16 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S16) {
                    int i16 = parcel.readInt();
                    if (((char) i16) != 1) {
                        pd6.m8845R(parcel, i16);
                    } else {
                        pendingIntent = (PendingIntent) pd6.m8874m(parcel, i16, PendingIntent.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S16);
                return new C2668pp(pendingIntent);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f3482a) {
            case 0:
                return new C2950w9[i];
            case 1:
                return new C0010a6[i];
            case 2:
                return new C2994xb[i];
            case 3:
                return new C2839tm[i];
            case 4:
                return new C2878um[i];
            case 5:
                return new m71[i];
            case 6:
                return new s71[i];
            case 7:
                return new x71[i];
            case 8:
                return new iy1[i];
            case 9:
                return new zh2[i];
            case 10:
                return new as2[i];
            case 11:
                return new ParcelImpl[i];
            case 12:
                return new nn3[i];
            case 13:
                return new sp3[i];
            case 14:
                return new va4[i];
            case 15:
                return new gf4[i];
            case 16:
                return new qe1[i];
            case 17:
                return new tc4[i];
            case 18:
                return new q25[i];
            case 19:
                return new GoogleSignInAccount[i];
            case 20:
                return new d35[i];
            case 21:
                return new GoogleSignInOptions[i];
            case 22:
                return new j45[i];
            case 23:
                return new p45[i];
            case 24:
                return new tl2[i];
            case 25:
                return new y45[i];
            case 26:
                return new a55[i];
            case 27:
                return new SignInAccount[i];
            case 28:
                return new C2622op[i];
            default:
                return new C2668pp[i];
        }
    }
}
