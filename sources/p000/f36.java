package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f36 extends AbstractC1554i2 {
    public static final Parcelable.Creator<f36> CREATOR = new gn5(24);

    /* JADX INFO: renamed from: a */
    public final List f4760a;

    public f36(ArrayList arrayList) {
        this.f4760a = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10283i0(parcel, this.f4760a, 1);
        u30.m10313z0(parcel, iM10305v0);
    }
}
