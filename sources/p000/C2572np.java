package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: np */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2572np extends AbstractC1554i2 {
    public static final Parcelable.Creator<C2572np> CREATOR = new p55(4);

    /* JADX INFO: renamed from: a */
    public final boolean f11291a;

    public C2572np(boolean z) {
        this.f11291a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2572np) && this.f11291a == ((C2572np) obj).f11291a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f11291a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f11291a ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
