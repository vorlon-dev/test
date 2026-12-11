package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: pp */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2668pp extends AbstractC1554i2 {
    public static final Parcelable.Creator<C2668pp> CREATOR = new d65(29);

    /* JADX INFO: renamed from: a */
    public final PendingIntent f13581a;

    public C2668pp(PendingIntent pendingIntent) {
        lh0.m7228k(pendingIntent);
        this.f13581a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 1, this.f13581a, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
