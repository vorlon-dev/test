package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1460g implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5477a;

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f5477a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC1502h.f6262b;
                }
                C0522cg.m1953m("superState must be null");
                return null;
            case 1:
                return new s61(parcel, classLoader);
            case 2:
                return new uh2(parcel, classLoader);
            default:
                return new ej4(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f5477a) {
            case 0:
                return new AbstractC1502h[i];
            case 1:
                return new s61[i];
            case 2:
                return new uh2[i];
            default:
                return new ej4[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f5477a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC1502h.f6262b;
                }
                C0522cg.m1953m("superState must be null");
                return null;
            case 1:
                return new s61(parcel, null);
            case 2:
                return new uh2(parcel, null);
            default:
                return new ej4(parcel, null);
        }
    }
}
