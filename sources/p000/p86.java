package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p86 extends AbstractC1554i2 {
    public static final Parcelable.Creator<p86> CREATOR = new k76(1);

    /* JADX INFO: renamed from: a */
    public final boolean f13258a;

    public p86(boolean z) {
        this.f13258a = Boolean.valueOf(z).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof p86) && this.f13258a == ((p86) obj).f13258a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f13258a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f13258a ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
