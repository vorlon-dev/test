package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tc4 extends AbstractC1554i2 {
    public static final Parcelable.Creator<tc4> CREATOR = new d65(17);

    /* JADX INFO: renamed from: a */
    public final int f16035a;

    /* JADX INFO: renamed from: b */
    public List f16036b;

    public tc4(int i, List list) {
        this.f16035a = i;
        this.f16036b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f16035a);
        u30.m10283i0(parcel, this.f16036b, 2);
        u30.m10313z0(parcel, iM10305v0);
    }
}
