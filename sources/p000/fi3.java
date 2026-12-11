package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fi3 extends AbstractC1554i2 {
    public static final Parcelable.Creator<fi3> CREATOR = new wg5(12);

    /* JADX INFO: renamed from: a */
    public final byte[] f5072a;

    /* JADX INFO: renamed from: b */
    public final String f5073b;

    /* JADX INFO: renamed from: c */
    public final String f5074c;

    /* JADX INFO: renamed from: d */
    public final String f5075d;

    public fi3(String str, String str2, String str3, byte[] bArr) {
        lh0.m7228k(bArr);
        this.f5072a = bArr;
        lh0.m7228k(str);
        this.f5073b = str;
        this.f5074c = str2;
        lh0.m7228k(str3);
        this.f5075d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fi3)) {
            return false;
        }
        fi3 fi3Var = (fi3) obj;
        return Arrays.equals(this.f5072a, fi3Var.f5072a) && im4.m4992k(this.f5073b, fi3Var.f5073b) && im4.m4992k(this.f5074c, fi3Var.f5074c) && im4.m4992k(this.f5075d, fi3Var.f5075d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5072a, this.f5073b, this.f5074c, this.f5075d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10264Y(parcel, 2, this.f5072a);
        u30.m10277f0(parcel, 3, this.f5073b);
        u30.m10277f0(parcel, 4, this.f5074c);
        u30.m10277f0(parcel, 5, this.f5075d);
        u30.m10313z0(parcel, iM10305v0);
    }
}
