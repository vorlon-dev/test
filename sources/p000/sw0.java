package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sw0 extends AbstractC1554i2 {
    public static final Parcelable.Creator<sw0> CREATOR = new wg5(24);

    /* JADX INFO: renamed from: a */
    public final String f15716a;

    /* JADX INFO: renamed from: b */
    public final int f15717b;

    /* JADX INFO: renamed from: c */
    public final long f15718c;

    /* JADX INFO: renamed from: d */
    public final boolean f15719d;

    public sw0(String str, int i, long j, boolean z) {
        this.f15716a = str;
        this.f15717b = i;
        this.f15718c = j;
        this.f15719d = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sw0) {
            sw0 sw0Var = (sw0) obj;
            if (im4.m4992k(this.f15716a, sw0Var.f15716a) && m9918i() == sw0Var.m9918i() && this.f15719d == sw0Var.f15719d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15716a, Long.valueOf(m9918i()), Boolean.valueOf(this.f15719d)});
    }

    /* JADX INFO: renamed from: i */
    public final long m9918i() {
        long j = this.f15718c;
        return j == -1 ? this.f15717b : j;
    }

    public final String toString() {
        se3 se3Var = new se3(this);
        se3Var.m9815d(this.f15716a, "name");
        se3Var.m9815d(Long.valueOf(m9918i()), "version");
        se3Var.m9815d(Boolean.valueOf(this.f15719d), "is_fully_rolled_out");
        return se3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f15716a);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f15717b);
        long jM9918i = m9918i();
        u30.m10303u0(parcel, 3, 8);
        parcel.writeLong(jM9918i);
        u30.m10303u0(parcel, 4, 4);
        parcel.writeInt(this.f15719d ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }

    public sw0(String str, long j) {
        this(str, -1, j, false);
    }
}
