package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bw5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<bw5> CREATOR = new gn5(15);

    /* JADX INFO: renamed from: a */
    public final List f1811a;

    public bw5(ArrayList arrayList) {
        this.f1811a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bw5) {
            return this.f1811a.equals(((bw5) obj).f1811a);
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlagOverrides(");
        boolean z = true;
        for (aw5 aw5Var : this.f1811a) {
            if (!z) {
                sb.append(", ");
            }
            aw5Var.m1285i(sb);
            z = false;
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10283i0(parcel, this.f1811a, 2);
        u30.m10313z0(parcel, iM10305v0);
    }
}
