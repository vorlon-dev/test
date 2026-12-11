package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k76 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9002a;

    public /* synthetic */ k76(int i) {
        this.f9002a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean zM8837F = false;
        ArrayList arrayListM8878q = null;
        String strM8875n = null;
        String strM8875n2 = null;
        switch (this.f9002a) {
            case 0:
                int iM8846S = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S) {
                    int i = parcel.readInt();
                    if (((char) i) != 1) {
                        pd6.m8845R(parcel, i);
                    } else {
                        arrayListM8878q = pd6.m8878q(parcel, i, s46.CREATOR);
                    }
                }
                pd6.m8879r(parcel, iM8846S);
                return new o66(arrayListM8878q);
            case 1:
                int iM8846S2 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S2) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 1) {
                        pd6.m8845R(parcel, i2);
                    } else {
                        zM8837F = pd6.m8837F(parcel, i2);
                    }
                }
                pd6.m8879r(parcel, iM8846S2);
                return new p86(zM8837F);
            case 2:
                int iM8846S3 = pd6.m8846S(parcel);
                while (parcel.dataPosition() < iM8846S3) {
                    int i3 = parcel.readInt();
                    if (((char) i3) != 2) {
                        pd6.m8845R(parcel, i3);
                    } else {
                        strM8875n2 = pd6.m8875n(parcel, i3);
                    }
                }
                pd6.m8879r(parcel, iM8846S3);
                return new cy0(strM8875n2);
            case 3:
                int iM8846S4 = pd6.m8846S(parcel);
                int iM8840I = 0;
                String strM8875n3 = null;
                String strM8875n4 = null;
                String strM8875n5 = null;
                String strM8875n6 = null;
                String strM8875n7 = null;
                String strM8875n8 = null;
                while (parcel.dataPosition() < iM8846S4) {
                    int i4 = parcel.readInt();
                    switch ((char) i4) {
                        case 1:
                            strM8875n3 = pd6.m8875n(parcel, i4);
                            break;
                        case 2:
                            strM8875n4 = pd6.m8875n(parcel, i4);
                            break;
                        case 3:
                            strM8875n5 = pd6.m8875n(parcel, i4);
                            break;
                        case 4:
                            strM8875n6 = pd6.m8875n(parcel, i4);
                            break;
                        case 5:
                            strM8875n7 = pd6.m8875n(parcel, i4);
                            break;
                        case 6:
                            iM8840I = pd6.m8840I(parcel, i4);
                            break;
                        case 7:
                            strM8875n8 = pd6.m8875n(parcel, i4);
                            break;
                        default:
                            pd6.m8845R(parcel, i4);
                            break;
                    }
                }
                pd6.m8879r(parcel, iM8846S4);
                return new tm3(strM8875n3, strM8875n4, strM8875n5, strM8875n6, strM8875n7, iM8840I, strM8875n8);
            default:
                int iM8846S5 = pd6.m8846S(parcel);
                String strM8875n9 = null;
                while (parcel.dataPosition() < iM8846S5) {
                    int i5 = parcel.readInt();
                    char c = (char) i5;
                    if (c == 1) {
                        strM8875n = pd6.m8875n(parcel, i5);
                    } else if (c == 2) {
                        strM8875n9 = pd6.m8875n(parcel, i5);
                    } else if (c != 3) {
                        pd6.m8845R(parcel, i5);
                    } else {
                        zM8837F = pd6.m8837F(parcel, i5);
                    }
                }
                pd6.m8879r(parcel, iM8846S5);
                return new t96(strM8875n, strM8875n9, zM8837F);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f9002a) {
            case 0:
                return new o66[i];
            case 1:
                return new p86[i];
            case 2:
                return new cy0[i];
            case 3:
                return new tm3[i];
            default:
                return new t96[i];
        }
    }
}
