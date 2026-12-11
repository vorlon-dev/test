package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class te5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<te5> CREATOR = new p55(26);

    /* JADX INFO: renamed from: a */
    public final byte[][] f16065a;

    public te5(byte[][] bArr) {
        lh0.m7223f(bArr != null);
        lh0.m7223f(1 == ((bArr.length & 1) ^ 1));
        int i = 0;
        while (i < bArr.length) {
            lh0.m7223f(i == 0 || bArr[i] != null);
            int i2 = i + 1;
            lh0.m7223f(bArr[i2] != null);
            int length = bArr[i2].length;
            lh0.m7223f(length == 32 || length == 64);
            i += 2;
        }
        this.f16065a = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof te5) {
            return Arrays.deepEquals(this.f16065a, ((te5) obj).f16065a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (byte[] bArr : this.f16065a) {
            iHashCode ^= Arrays.hashCode(new Object[]{bArr});
        }
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10265Z(parcel, 1, this.f16065a);
        u30.m10313z0(parcel, iM10305v0);
    }
}
