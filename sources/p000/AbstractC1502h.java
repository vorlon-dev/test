package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: h */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1502h implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final Parcelable f6263a;

    /* JADX INFO: renamed from: b */
    public static final C1409f f6262b = new C1409f();
    public static final Parcelable.Creator<AbstractC1502h> CREATOR = new C1460g(0);

    public AbstractC1502h(Parcelable parcelable) {
        if (parcelable != null) {
            this.f6263a = parcelable == f6262b ? null : parcelable;
        } else {
            C0522cg.m1952l("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f6263a, i);
    }

    public AbstractC1502h() {
        this.f6263a = null;
    }

    public AbstractC1502h(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f6263a = parcelable == null ? f6262b : parcelable;
    }
}
