package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m71 implements Parcelable {
    public static final Parcelable.Creator<m71> CREATOR = new d65(5);

    /* JADX INFO: renamed from: a */
    public String f10388a;

    /* JADX INFO: renamed from: b */
    public int f10389b;

    public m71(String str, int i) {
        this.f10388a = str;
        this.f10389b = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10388a);
        parcel.writeInt(this.f10389b);
    }
}
