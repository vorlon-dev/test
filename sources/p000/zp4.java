package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zp4 extends AbstractC1554i2 {
    public static final Parcelable.Creator<zp4> CREATOR = new wg5(19);

    /* JADX INFO: renamed from: a */
    public final boolean f20675a;

    public zp4(boolean z) {
        this.f20675a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zp4) && this.f20675a == ((zp4) obj).f20675a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f20675a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f20675a ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
