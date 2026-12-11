package p000;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q25 extends AbstractC1554i2 implements op3 {
    public static final Parcelable.Creator<q25> CREATOR = new d65(18);

    /* JADX INFO: renamed from: a */
    public final int f13820a;

    /* JADX INFO: renamed from: b */
    public final int f13821b;

    /* JADX INFO: renamed from: c */
    public final Intent f13822c;

    public q25(int i, int i2, Intent intent) {
        this.f13820a = i;
        this.f13821b = i2;
        this.f13822c = intent;
    }

    @Override // p000.op3
    /* JADX INFO: renamed from: d */
    public final Status mo2034d() {
        return this.f13821b == 0 ? Status.f2419e : Status.f2423x;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f13820a);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f13821b);
        u30.m10275e0(parcel, 3, this.f13822c, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
