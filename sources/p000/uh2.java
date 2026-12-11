package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uh2 extends AbstractC1502h {
    public static final Parcelable.Creator<uh2> CREATOR = new C1460g(2);

    /* JADX INFO: renamed from: c */
    public boolean f17020c;

    public uh2(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            uh2.class.getClassLoader();
        }
        this.f17020c = parcel.readInt() == 1;
    }

    @Override // p000.AbstractC1502h, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f17020c ? 1 : 0);
    }
}
