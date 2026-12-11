package p000;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vp4 extends AbstractC1554i2 {
    public static final Parcelable.Creator<vp4> CREATOR = new wg5(20);

    /* JADX INFO: renamed from: a */
    public final String f17812a;

    /* JADX INFO: renamed from: b */
    public final String f17813b;

    /* JADX INFO: renamed from: c */
    public final boolean f17814c;

    /* JADX INFO: renamed from: d */
    public final boolean f17815d;

    /* JADX INFO: renamed from: e */
    public final Uri f17816e;

    public vp4(String str, String str2, boolean z, boolean z2) {
        this.f17812a = str;
        this.f17813b = str2;
        this.f17814c = z;
        this.f17815d = z2;
        this.f17816e = TextUtils.isEmpty(str2) ? null : Uri.parse(str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f17812a);
        u30.m10277f0(parcel, 3, this.f17813b);
        u30.m10303u0(parcel, 4, 4);
        parcel.writeInt(this.f17814c ? 1 : 0);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f17815d ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
