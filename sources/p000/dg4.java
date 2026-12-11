package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dg4 extends AbstractC1554i2 {
    public static final Parcelable.Creator<dg4> CREATOR = new wg5(17);

    /* JADX INFO: renamed from: a */
    public final bg4 f3672a;

    /* JADX INFO: renamed from: b */
    public final String f3673b;

    static {
        new dg4("supported", null);
        new dg4("not-supported", null);
    }

    public dg4(String str, String str2) {
        lh0.m7228k(str);
        try {
            this.f3672a = bg4.m1459a(str);
            this.f3673b = str2;
        } catch (cg4 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dg4)) {
            return false;
        }
        dg4 dg4Var = (dg4) obj;
        return q65.m9067G(this.f3672a, dg4Var.f3672a) && q65.m9067G(this.f3673b, dg4Var.f3673b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3672a, this.f3673b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f3672a.f1527a);
        u30.m10277f0(parcel, 3, this.f3673b);
        u30.m10313z0(parcel, iM10305v0);
    }
}
