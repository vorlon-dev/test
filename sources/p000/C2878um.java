package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: um */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2878um implements Parcelable {
    public static final Parcelable.Creator<C2878um> CREATOR = new d65(4);

    /* JADX INFO: renamed from: a */
    public final ArrayList f17074a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f17075b;

    public C2878um(Parcel parcel) {
        this.f17074a = parcel.createStringArrayList();
        this.f17075b = parcel.createTypedArrayList(C2839tm.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f17074a);
        parcel.writeTypedList(this.f17075b);
    }
}
