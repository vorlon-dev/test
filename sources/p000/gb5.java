package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gb5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<gb5> CREATOR = new p55(19);

    /* JADX INFO: renamed from: a */
    public final long f5758a;

    /* JADX INFO: renamed from: b */
    public final int f5759b;

    /* JADX INFO: renamed from: c */
    public final long f5760c;

    public gb5(long j, int i, long j2) {
        this.f5758a = j;
        this.f5759b = i;
        this.f5760c = j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 8);
        parcel.writeLong(this.f5758a);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f5759b);
        u30.m10303u0(parcel, 3, 8);
        parcel.writeLong(this.f5760c);
        u30.m10313z0(parcel, iM10305v0);
    }
}
