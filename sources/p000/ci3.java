package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ci3 extends AbstractC1554i2 {
    public static final Parcelable.Creator<ci3> CREATOR = new wg5(9);

    /* JADX INFO: renamed from: a */
    public final String f2288a;

    /* JADX INFO: renamed from: b */
    public final String f2289b;

    /* JADX INFO: renamed from: c */
    public final String f2290c;

    public ci3(String str, String str2, String str3) {
        lh0.m7228k(str);
        this.f2288a = str;
        lh0.m7228k(str2);
        this.f2289b = str2;
        this.f2290c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ci3)) {
            return false;
        }
        ci3 ci3Var = (ci3) obj;
        return im4.m4992k(this.f2288a, ci3Var.f2288a) && im4.m4992k(this.f2289b, ci3Var.f2289b) && im4.m4992k(this.f2290c, ci3Var.f2290c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2288a, this.f2289b, this.f2290c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f2288a);
        u30.m10277f0(parcel, 3, this.f2289b);
        u30.m10277f0(parcel, 4, this.f2290c);
        u30.m10313z0(parcel, iM10305v0);
    }
}
