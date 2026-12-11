package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ej4 extends AbstractC1502h {
    public static final Parcelable.Creator<ej4> CREATOR = new C1460g(3);

    /* JADX INFO: renamed from: c */
    public int f4439c;

    /* JADX INFO: renamed from: d */
    public boolean f4440d;

    public ej4(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4439c = parcel.readInt();
        this.f4440d = parcel.readInt() != 0;
    }

    @Override // p000.AbstractC1502h, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f4439c);
        parcel.writeInt(this.f4440d ? 1 : 0);
    }
}
