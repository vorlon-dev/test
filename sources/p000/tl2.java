package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tl2 extends AbstractC1554i2 {
    public static final Parcelable.Creator<tl2> CREATOR = new d65(24);

    /* JADX INFO: renamed from: a */
    public final int f16249a;

    /* JADX INFO: renamed from: b */
    public final int f16250b;

    /* JADX INFO: renamed from: c */
    public final int f16251c;

    /* JADX INFO: renamed from: d */
    public final long f16252d;

    /* JADX INFO: renamed from: e */
    public final long f16253e;

    /* JADX INFO: renamed from: f */
    public final String f16254f;

    /* JADX INFO: renamed from: v */
    public final String f16255v;

    /* JADX INFO: renamed from: w */
    public final int f16256w;

    /* JADX INFO: renamed from: x */
    public final int f16257x;

    public tl2(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.f16249a = i;
        this.f16250b = i2;
        this.f16251c = i3;
        this.f16252d = j;
        this.f16253e = j2;
        this.f16254f = str;
        this.f16255v = str2;
        this.f16256w = i4;
        this.f16257x = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f16249a);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f16250b);
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(this.f16251c);
        u30.m10303u0(parcel, 4, 8);
        parcel.writeLong(this.f16252d);
        u30.m10303u0(parcel, 5, 8);
        parcel.writeLong(this.f16253e);
        u30.m10277f0(parcel, 6, this.f16254f);
        u30.m10277f0(parcel, 7, this.f16255v);
        u30.m10303u0(parcel, 8, 4);
        parcel.writeInt(this.f16256w);
        u30.m10303u0(parcel, 9, 4);
        parcel.writeInt(this.f16257x);
        u30.m10313z0(parcel, iM10305v0);
    }
}
