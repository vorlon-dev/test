package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qe1 extends AbstractC1554i2 {
    public static final Parcelable.Creator<qe1> CREATOR = new d65(16);

    /* JADX INFO: renamed from: a */
    public final int f14113a;

    /* JADX INFO: renamed from: b */
    public final int f14114b;

    /* JADX INFO: renamed from: c */
    public final Bundle f14115c;

    public qe1(int i, int i2, Bundle bundle) {
        this.f14113a = i;
        this.f14114b = i2;
        this.f14115c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f14113a);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f14114b);
        u30.m10263X(parcel, 3, this.f14115c);
        u30.m10313z0(parcel, iM10305v0);
    }
}
