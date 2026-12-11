package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ai3 extends AbstractC1554i2 {
    public static final Parcelable.Creator<ai3> CREATOR;

    /* JADX INFO: renamed from: a */
    public final ei3 f367a;

    /* JADX INFO: renamed from: b */
    public final byte[] f368b;

    /* JADX INFO: renamed from: c */
    public final List f369c;

    static {
        mk5.m7519e(2, AbstractC3062yw.f20065o, AbstractC3062yw.f20066p);
        CREATOR = new wg5(3);
    }

    public ai3(String str, byte[] bArr, ArrayList arrayList) {
        lh0.m7228k(str);
        try {
            this.f367a = ei3.m3413a(str);
            lh0.m7228k(bArr);
            this.f368b = bArr;
            this.f369c = arrayList;
        } catch (di3 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ai3)) {
            return false;
        }
        ai3 ai3Var = (ai3) obj;
        List list = ai3Var.f369c;
        if (!this.f367a.equals(ai3Var.f367a) || !Arrays.equals(this.f368b, ai3Var.f368b)) {
            return false;
        }
        List list2 = this.f369c;
        if (list2 == null && list == null) {
            return true;
        }
        return list2 != null && list != null && list2.containsAll(list) && list.containsAll(list2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f367a, Integer.valueOf(Arrays.hashCode(this.f368b)), this.f369c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        this.f367a.getClass();
        u30.m10277f0(parcel, 2, "public-key");
        u30.m10264Y(parcel, 3, this.f368b);
        u30.m10283i0(parcel, this.f369c, 4);
        u30.m10313z0(parcel, iM10305v0);
    }
}
