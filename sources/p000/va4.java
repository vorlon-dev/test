package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class va4 extends View.BaseSavedState {
    public static final Parcelable.Creator<va4> CREATOR = new d65(14);

    /* JADX INFO: renamed from: a */
    public final boolean f17565a;

    public va4(Parcel parcel) {
        super(parcel);
        this.f17565a = parcel.readByte() != 0;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.f17565a ? (byte) 1 : (byte) 0);
    }

    public va4(Parcelable parcelable, boolean z) {
        super(parcelable);
        this.f17565a = z;
    }
}
