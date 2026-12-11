package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class iy1 implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final IntentSender f7612a;

    /* JADX INFO: renamed from: b */
    public final Intent f7613b;

    /* JADX INFO: renamed from: c */
    public final int f7614c;

    /* JADX INFO: renamed from: d */
    public final int f7615d;
    public static final hy1 Companion = new hy1();
    public static final Parcelable.Creator<iy1> CREATOR = new d65(8);

    public iy1(IntentSender intentSender, Intent intent, int i, int i2) {
        this.f7612a = intentSender;
        this.f7613b = intent;
        this.f7614c = i;
        this.f7615d = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.f7612a, i);
        parcel.writeParcelable(this.f7613b, i);
        parcel.writeInt(this.f7614c);
        parcel.writeInt(this.f7615d);
    }
}
