package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o66 extends AbstractC1554i2 {
    public static final Parcelable.Creator<o66> CREATOR = new k76(0);

    /* JADX INFO: renamed from: a */
    public final List f11641a;

    public o66(ArrayList arrayList) {
        lh0.m7228k(arrayList);
        this.f11641a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o66)) {
            return false;
        }
        List list = ((o66) obj).f11641a;
        List list2 = this.f11641a;
        return list2.containsAll(list) && list.containsAll(list2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.f11641a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10283i0(parcel, this.f11641a, 1);
        u30.m10313z0(parcel, iM10305v0);
    }
}
