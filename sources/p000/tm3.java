package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tm3 extends AbstractC1554i2 {
    public static final Parcelable.Creator<tm3> CREATOR = new k76(3);

    /* JADX INFO: renamed from: a */
    public final String f16278a;

    /* JADX INFO: renamed from: b */
    public final String f16279b;

    /* JADX INFO: renamed from: c */
    public final String f16280c;

    /* JADX INFO: renamed from: d */
    public final String f16281d;

    /* JADX INFO: renamed from: e */
    public final String f16282e;

    /* JADX INFO: renamed from: f */
    public int f16283f;

    /* JADX INFO: renamed from: v */
    public final String f16284v;

    public tm3(String str, String str2, String str3, String str4, String str5) {
        this.f16278a = str;
        this.f16279b = str2;
        this.f16280c = str3;
        this.f16281d = str4;
        this.f16282e = str5;
        this.f16284v = "fcm-25.1.3";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f16278a);
        u30.m10277f0(parcel, 2, this.f16279b);
        u30.m10277f0(parcel, 3, this.f16280c);
        u30.m10277f0(parcel, 4, this.f16281d);
        u30.m10277f0(parcel, 5, this.f16282e);
        int i2 = this.f16283f;
        u30.m10303u0(parcel, 6, 4);
        parcel.writeInt(i2);
        u30.m10277f0(parcel, 7, this.f16284v);
        u30.m10313z0(parcel, iM10305v0);
    }

    public tm3(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        this.f16278a = str;
        this.f16279b = str2;
        this.f16280c = str3;
        this.f16281d = str4;
        this.f16282e = str5;
        this.f16283f = i;
        this.f16284v = str6;
    }
}
