package p000;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u00 extends AbstractC1554i2 {
    public static final Parcelable.Creator<u00> CREATOR = new p55(11);

    /* JADX INFO: renamed from: a */
    public final Intent f16650a;

    public u00(Intent intent) {
        this.f16650a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 1, this.f16650a, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
