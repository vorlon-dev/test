package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s46 extends AbstractC1554i2 {
    public static final Parcelable.Creator<s46> CREATOR = new gn5(27);

    /* JADX INFO: renamed from: a */
    public final long f15194a;

    /* JADX INFO: renamed from: b */
    public final byte[] f15195b;

    /* JADX INFO: renamed from: c */
    public final byte[] f15196c;

    /* JADX INFO: renamed from: d */
    public final byte[] f15197d;

    public s46(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f15194a = j;
        lh0.m7228k(bArr);
        this.f15195b = bArr;
        lh0.m7228k(bArr2);
        this.f15196c = bArr2;
        lh0.m7228k(bArr3);
        this.f15197d = bArr3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s46)) {
            return false;
        }
        s46 s46Var = (s46) obj;
        return this.f15194a == s46Var.f15194a && Arrays.equals(this.f15195b, s46Var.f15195b) && Arrays.equals(this.f15196c, s46Var.f15196c) && Arrays.equals(this.f15197d, s46Var.f15197d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f15194a), this.f15195b, this.f15196c, this.f15197d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 8);
        parcel.writeLong(this.f15194a);
        u30.m10264Y(parcel, 2, this.f15195b);
        u30.m10264Y(parcel, 3, this.f15196c);
        u30.m10264Y(parcel, 4, this.f15197d);
        u30.m10313z0(parcel, iM10305v0);
    }
}
