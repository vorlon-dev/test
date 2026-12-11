package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a55 extends AbstractC1554i2 {
    public static final Parcelable.Creator<a55> CREATOR = new d65(26);

    /* JADX INFO: renamed from: a */
    public final int f99a;

    /* JADX INFO: renamed from: b */
    public final IBinder f100b;

    /* JADX INFO: renamed from: c */
    public final n60 f101c;

    /* JADX INFO: renamed from: d */
    public final boolean f102d;

    /* JADX INFO: renamed from: e */
    public final boolean f103e;

    public a55(int i, IBinder iBinder, n60 n60Var, boolean z, boolean z2) {
        this.f99a = i;
        this.f100b = iBinder;
        this.f101c = n60Var;
        this.f102d = z;
        this.f103e = z2;
    }

    public final boolean equals(Object obj) {
        Object j76Var;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a55)) {
            return false;
        }
        a55 a55Var = (a55) obj;
        if (!this.f101c.equals(a55Var.f101c)) {
            return false;
        }
        Object j76Var2 = null;
        IBinder iBinder = this.f100b;
        if (iBinder == null) {
            j76Var = null;
        } else {
            int i = AbstractBinderC2351j3.f8135b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            j76Var = iInterfaceQueryLocalInterface instanceof xj1 ? (xj1) iInterfaceQueryLocalInterface : new j76(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 3);
        }
        IBinder iBinder2 = a55Var.f100b;
        if (iBinder2 != null) {
            int i2 = AbstractBinderC2351j3.f8135b;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            j76Var2 = iInterfaceQueryLocalInterface2 instanceof xj1 ? (xj1) iInterfaceQueryLocalInterface2 : new j76(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 3);
        }
        return im4.m4992k(j76Var, j76Var2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f99a);
        u30.m10267a0(parcel, 2, this.f100b);
        u30.m10275e0(parcel, 3, this.f101c, i);
        u30.m10303u0(parcel, 4, 4);
        parcel.writeInt(this.f102d ? 1 : 0);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f103e ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
