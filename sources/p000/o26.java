package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o26 extends AbstractC1554i2 {
    public static final Parcelable.Creator<o26> CREATOR = new gn5(21);

    /* JADX INFO: renamed from: a */
    public final String f11559a;

    /* JADX INFO: renamed from: b */
    public final long f11560b;

    /* JADX INFO: renamed from: c */
    public final int f11561c;

    public o26(String str, long j, int i) {
        this.f11559a = str;
        this.f11560b = j;
        this.f11561c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f11559a);
        u30.m10303u0(parcel, 2, 8);
        parcel.writeLong(this.f11560b);
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(this.f11561c);
        u30.m10313z0(parcel, iM10305v0);
    }
}
