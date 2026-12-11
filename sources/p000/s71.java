package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s71 implements Parcelable {
    public static final Parcelable.Creator<s71> CREATOR = new d65(6);

    /* JADX INFO: renamed from: a */
    public ArrayList f15221a;

    /* JADX INFO: renamed from: b */
    public ArrayList f15222b;

    /* JADX INFO: renamed from: c */
    public C2839tm[] f15223c;

    /* JADX INFO: renamed from: d */
    public int f15224d;

    /* JADX INFO: renamed from: e */
    public String f15225e;

    /* JADX INFO: renamed from: f */
    public ArrayList f15226f;

    /* JADX INFO: renamed from: v */
    public ArrayList f15227v;

    /* JADX INFO: renamed from: w */
    public ArrayList f15228w;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f15221a);
        parcel.writeStringList(this.f15222b);
        parcel.writeTypedArray(this.f15223c, i);
        parcel.writeInt(this.f15224d);
        parcel.writeString(this.f15225e);
        parcel.writeStringList(this.f15226f);
        parcel.writeTypedList(this.f15227v);
        parcel.writeTypedList(this.f15228w);
    }
}
