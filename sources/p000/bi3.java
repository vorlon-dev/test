package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bi3 extends AbstractC1554i2 {
    public static final Parcelable.Creator<bi3> CREATOR = new wg5(6);

    /* JADX INFO: renamed from: a */
    public final ei3 f1560a;

    /* JADX INFO: renamed from: b */
    public final C2628ou f1561b;

    public bi3(String str, int i) {
        lh0.m7228k(str);
        try {
            this.f1560a = ei3.m3413a(str);
            try {
                this.f1561b = C2628ou.m8678a(i);
            } catch (C2578nu e) {
                throw new IllegalArgumentException(e);
            }
        } catch (di3 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bi3)) {
            return false;
        }
        bi3 bi3Var = (bi3) obj;
        return this.f1560a.equals(bi3Var.f1560a) && this.f1561b.equals(bi3Var.f1561b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1560a, this.f1561b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        this.f1560a.getClass();
        u30.m10277f0(parcel, 2, "public-key");
        u30.m10271c0(parcel, 3, Integer.valueOf(this.f1561b.f12912a.mo3330a()));
        u30.m10313z0(parcel, iM10305v0);
    }
}
