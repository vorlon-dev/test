package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ev5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<ev5> CREATOR = new gn5(17);

    /* JADX INFO: renamed from: a */
    public Bundle f4616a;

    /* JADX INFO: renamed from: b */
    public sw0[] f4617b;

    /* JADX INFO: renamed from: c */
    public int f4618c;

    /* JADX INFO: renamed from: d */
    public q60 f4619d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10263X(parcel, 1, this.f4616a);
        u30.m10281h0(parcel, 2, this.f4617b, i);
        int i2 = this.f4618c;
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(i2);
        u30.m10275e0(parcel, 4, this.f4619d, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
