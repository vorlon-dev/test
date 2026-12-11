package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j75 extends AbstractC1554i2 {
    public static final Parcelable.Creator<j75> CREATOR = new p55(15);

    /* JADX INFO: renamed from: a */
    public final long f8252a;

    public j75(long j) {
        this.f8252a = Long.valueOf(j).longValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof j75) && this.f8252a == ((j75) obj).f8252a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f8252a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 8);
        parcel.writeLong(this.f8252a);
        u30.m10313z0(parcel, iM10305v0);
    }
}
