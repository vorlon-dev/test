package p000;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j45 extends AbstractC1554i2 implements op3 {
    public static final Parcelable.Creator<j45> CREATOR = new d65(22);

    /* JADX INFO: renamed from: a */
    public final List f8156a;

    /* JADX INFO: renamed from: b */
    public final String f8157b;

    public j45(String str, ArrayList arrayList) {
        this.f8156a = arrayList;
        this.f8157b = str;
    }

    @Override // p000.op3
    /* JADX INFO: renamed from: d */
    public final Status mo2034d() {
        return this.f8157b != null ? Status.f2419e : Status.f2423x;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10279g0(parcel, this.f8156a, 1);
        u30.m10277f0(parcel, 2, this.f8157b);
        u30.m10313z0(parcel, iM10305v0);
    }
}
