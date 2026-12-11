package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t96 implements InterfaceC1378e7 {
    public static final Parcelable.Creator<t96> CREATOR = new k76(4);

    /* JADX INFO: renamed from: a */
    public final String f15983a;

    /* JADX INFO: renamed from: b */
    public final String f15984b;

    /* JADX INFO: renamed from: c */
    public final C1478ge f15985c;

    /* JADX INFO: renamed from: d */
    public final boolean f15986d;

    public t96(String str, String str2, boolean z) {
        lh0.m7225h(str);
        lh0.m7225h(str2);
        this.f15983a = str;
        this.f15984b = str2;
        this.f15985c = sk5.m9857d(str2);
        this.f15986d = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f15983a);
        u30.m10277f0(parcel, 2, this.f15984b);
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(this.f15986d ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }

    public t96(boolean z) {
        this.f15986d = z;
        this.f15984b = null;
        this.f15983a = null;
        this.f15985c = null;
    }
}
