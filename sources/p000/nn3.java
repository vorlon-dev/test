package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nn3 extends AbstractC1554i2 {
    public static final Parcelable.Creator<nn3> CREATOR = new d65(12);

    /* JADX INFO: renamed from: a */
    public final Bundle f11282a;

    public nn3(Bundle bundle) {
        this.f11282a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10263X(parcel, 2, this.f11282a);
        u30.m10313z0(parcel, iM10305v0);
    }
}
