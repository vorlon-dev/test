package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p000.d65;
import p000.ir4;
import p000.jr4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new d65(11);

    /* JADX INFO: renamed from: a */
    public final jr4 f979a;

    public ParcelImpl(Parcel parcel) {
        this.f979a = new ir4(parcel).m4544h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new ir4(parcel).m4548l(this.f979a);
    }

    public ParcelImpl(jr4 jr4Var) {
        this.f979a = jr4Var;
    }
}
