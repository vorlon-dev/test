package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x26 extends AbstractC1554i2 {
    public static final Parcelable.Creator<x26> CREATOR = new gn5(22);

    /* JADX INFO: renamed from: a */
    public final long f18681a;

    /* JADX INFO: renamed from: b */
    public byte[] f18682b;

    /* JADX INFO: renamed from: c */
    public final String f18683c;

    /* JADX INFO: renamed from: d */
    public final Bundle f18684d;

    /* JADX INFO: renamed from: e */
    public final int f18685e;

    /* JADX INFO: renamed from: f */
    public final long f18686f;

    /* JADX INFO: renamed from: v */
    public String f18687v;

    public x26(long j, byte[] bArr, String str, Bundle bundle, int i, long j2, String str2) {
        this.f18681a = j;
        this.f18682b = bArr;
        this.f18683c = str;
        this.f18684d = bundle;
        this.f18685e = i;
        this.f18686f = j2;
        this.f18687v = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 8);
        parcel.writeLong(this.f18681a);
        u30.m10264Y(parcel, 2, this.f18682b);
        u30.m10277f0(parcel, 3, this.f18683c);
        u30.m10263X(parcel, 4, this.f18684d);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f18685e);
        u30.m10303u0(parcel, 6, 8);
        parcel.writeLong(this.f18686f);
        u30.m10277f0(parcel, 7, this.f18687v);
        u30.m10313z0(parcel, iM10305v0);
    }
}
