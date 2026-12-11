package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pi5 extends bn2 {
    public static final Parcelable.Creator<pi5> CREATOR = new wg5(5);

    /* JADX INFO: renamed from: a */
    public String f13473a;

    /* JADX INFO: renamed from: b */
    public String f13474b;

    /* JADX INFO: renamed from: c */
    public ArrayList f13475c;

    /* JADX INFO: renamed from: d */
    public ArrayList f13476d;

    /* JADX INFO: renamed from: e */
    public i95 f13477e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f13473a);
        u30.m10277f0(parcel, 2, this.f13474b);
        u30.m10283i0(parcel, this.f13475c, 3);
        u30.m10283i0(parcel, this.f13476d, 4);
        u30.m10275e0(parcel, 5, this.f13477e, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
