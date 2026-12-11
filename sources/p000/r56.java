package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r56 extends AbstractC1554i2 {
    public static final Parcelable.Creator<r56> CREATOR = new gn5(28);

    /* JADX INFO: renamed from: a */
    public final boolean f14601a;

    /* JADX INFO: renamed from: b */
    public final String f14602b;

    /* JADX INFO: renamed from: c */
    public final int f14603c;

    /* JADX INFO: renamed from: d */
    public final int f14604d;

    /* JADX INFO: renamed from: e */
    public final long f14605e;

    public r56(int i, int i2, long j, String str, boolean z) {
        this.f14601a = z;
        this.f14602b = str;
        this.f14603c = gk5.m4195J(i) - 1;
        this.f14604d = lh0.m7216Q(i2) - 1;
        this.f14605e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f14601a ? 1 : 0);
        u30.m10277f0(parcel, 2, this.f14602b);
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(this.f14603c);
        u30.m10303u0(parcel, 4, 4);
        parcel.writeInt(this.f14604d);
        u30.m10303u0(parcel, 5, 8);
        parcel.writeLong(this.f14605e);
        u30.m10313z0(parcel, iM10305v0);
    }
}
