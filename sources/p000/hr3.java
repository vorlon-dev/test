package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hr3 extends AbstractC1554i2 {
    public static final Parcelable.Creator<hr3> CREATOR = new p55(21);

    /* JADX INFO: renamed from: a */
    public final int f6759a;

    /* JADX INFO: renamed from: b */
    public final boolean f6760b;

    /* JADX INFO: renamed from: c */
    public final boolean f6761c;

    /* JADX INFO: renamed from: d */
    public final int f6762d;

    /* JADX INFO: renamed from: e */
    public final int f6763e;

    public hr3(int i, boolean z, boolean z2, int i2, int i3) {
        this.f6759a = i;
        this.f6760b = z;
        this.f6761c = z2;
        this.f6762d = i2;
        this.f6763e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f6759a);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f6760b ? 1 : 0);
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(this.f6761c ? 1 : 0);
        u30.m10303u0(parcel, 4, 4);
        parcel.writeInt(this.f6762d);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f6763e);
        u30.m10313z0(parcel, iM10305v0);
    }
}
