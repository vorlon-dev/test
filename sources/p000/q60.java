package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q60 extends AbstractC1554i2 {
    public static final Parcelable.Creator<q60> CREATOR = new gn5(18);

    /* JADX INFO: renamed from: a */
    public final hr3 f13872a;

    /* JADX INFO: renamed from: b */
    public final boolean f13873b;

    /* JADX INFO: renamed from: c */
    public final boolean f13874c;

    /* JADX INFO: renamed from: d */
    public final int[] f13875d;

    /* JADX INFO: renamed from: e */
    public final int f13876e;

    /* JADX INFO: renamed from: f */
    public final int[] f13877f;

    public q60(hr3 hr3Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.f13872a = hr3Var;
        this.f13873b = z;
        this.f13874c = z2;
        this.f13875d = iArr;
        this.f13876e = i;
        this.f13877f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 1, this.f13872a, i);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f13873b ? 1 : 0);
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(this.f13874c ? 1 : 0);
        u30.m10269b0(parcel, 4, this.f13875d);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f13876e);
        u30.m10269b0(parcel, 6, this.f13877f);
        u30.m10313z0(parcel, iM10305v0);
    }
}
