package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qn5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<qn5> CREATOR = new gn5(3);

    /* JADX INFO: renamed from: a */
    public final long f14273a;

    /* JADX INFO: renamed from: b */
    public final long f14274b;

    /* JADX INFO: renamed from: c */
    public final boolean f14275c;

    /* JADX INFO: renamed from: d */
    public final Bundle f14276d;

    /* JADX INFO: renamed from: e */
    public final String f14277e;

    public qn5(long j, long j2, boolean z, Bundle bundle, String str) {
        this.f14273a = j;
        this.f14274b = j2;
        this.f14275c = z;
        this.f14276d = bundle;
        this.f14277e = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 8);
        parcel.writeLong(this.f14273a);
        u30.m10303u0(parcel, 2, 8);
        parcel.writeLong(this.f14274b);
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(this.f14275c ? 1 : 0);
        u30.m10263X(parcel, 7, this.f14276d);
        u30.m10277f0(parcel, 8, this.f14277e);
        u30.m10313z0(parcel, iM10305v0);
    }
}
