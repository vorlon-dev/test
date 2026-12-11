package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: lp */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2482lp extends AbstractC1554i2 {
    public static final Parcelable.Creator<C2482lp> CREATOR = new p55(2);

    /* JADX INFO: renamed from: a */
    public final boolean f10120a;

    /* JADX INFO: renamed from: b */
    public final String f10121b;

    public C2482lp(boolean z, String str) {
        if (z) {
            lh0.m7228k(str);
        }
        this.f10120a = z;
        this.f10121b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2482lp)) {
            return false;
        }
        C2482lp c2482lp = (C2482lp) obj;
        return this.f10120a == c2482lp.f10120a && im4.m4992k(this.f10121b, c2482lp.f10121b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f10120a), this.f10121b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f10120a ? 1 : 0);
        u30.m10277f0(parcel, 2, this.f10121b);
        u30.m10313z0(parcel, iM10305v0);
    }
}
