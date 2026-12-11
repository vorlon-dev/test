package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d35 extends AbstractC1554i2 {
    public static final Parcelable.Creator<d35> CREATOR = new d65(20);

    /* JADX INFO: renamed from: a */
    public final int f3425a;

    /* JADX INFO: renamed from: b */
    public final String f3426b;

    /* JADX INFO: renamed from: c */
    public final long f3427c;

    /* JADX INFO: renamed from: d */
    public final int f3428d;

    /* JADX INFO: renamed from: e */
    public final boolean f3429e;

    public d35(int i, int i2, long j, String str, boolean z) {
        this.f3425a = i;
        this.f3426b = str;
        this.f3427c = j;
        this.f3428d = i2;
        this.f3429e = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f3425a);
        u30.m10277f0(parcel, 2, this.f3426b);
        u30.m10303u0(parcel, 3, 8);
        parcel.writeLong(this.f3427c);
        u30.m10303u0(parcel, 4, 4);
        parcel.writeInt(this.f3428d);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f3429e ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
