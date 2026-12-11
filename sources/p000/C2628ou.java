package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: ou */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2628ou implements Parcelable {
    public static final Parcelable.Creator<C2628ou> CREATOR = new gn5(25);

    /* JADX INFO: renamed from: a */
    public final InterfaceC1379e8 f12912a;

    public C2628ou(InterfaceC1379e8 interfaceC1379e8) {
        this.f12912a = interfaceC1379e8;
    }

    /* JADX INFO: renamed from: a */
    public static C2628ou m8678a(int i) throws C2578nu {
        InterfaceC1379e8 interfaceC1379e8;
        if (i != -262) {
            for (lk3 lk3Var : lk3.values()) {
                if (lk3Var.f10025a == i) {
                    interfaceC1379e8 = lk3Var;
                }
            }
            for (up0 up0Var : up0.values()) {
                if (up0Var.f17111a == i) {
                    interfaceC1379e8 = up0Var;
                }
            }
            throw new C2578nu(vc4.m10662o(i, "Algorithm with COSE value ", " not supported"));
        }
        interfaceC1379e8 = lk3.RS1;
        return new C2628ou(interfaceC1379e8);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2628ou) && this.f12912a.mo3330a() == ((C2628ou) obj).f12912a.mo3330a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12912a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12912a.mo3330a());
    }
}
