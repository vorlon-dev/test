package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p45 extends AbstractC1554i2 {
    public static final Parcelable.Creator<p45> CREATOR = new d65(23);

    /* JADX INFO: renamed from: a */
    public final int f13137a;

    /* JADX INFO: renamed from: b */
    public final n60 f13138b;

    /* JADX INFO: renamed from: c */
    public final a55 f13139c;

    public p45(int i, n60 n60Var, a55 a55Var) {
        this.f13137a = i;
        this.f13138b = n60Var;
        this.f13139c = a55Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f13137a);
        u30.m10275e0(parcel, 2, this.f13138b, i);
        u30.m10275e0(parcel, 3, this.f13139c, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
