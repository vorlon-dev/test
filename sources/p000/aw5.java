package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class aw5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<aw5> CREATOR = new gn5(14);

    /* JADX INFO: renamed from: a */
    public final String f1169a;

    /* JADX INFO: renamed from: b */
    public final String f1170b;

    /* JADX INFO: renamed from: c */
    public final xv5 f1171c;

    /* JADX INFO: renamed from: d */
    public final boolean f1172d;

    public aw5(String str, String str2, xv5 xv5Var, boolean z) {
        this.f1169a = str;
        this.f1170b = str2;
        this.f1171c = xv5Var;
        this.f1172d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aw5)) {
            return false;
        }
        aw5 aw5Var = (aw5) obj;
        return gk5.m4203R(this.f1169a, aw5Var.f1169a) && gk5.m4203R(this.f1170b, aw5Var.f1170b) && gk5.m4203R(this.f1171c, aw5Var.f1171c) && this.f1172d == aw5Var.f1172d;
    }

    /* JADX INFO: renamed from: i */
    public final void m1285i(StringBuilder sb) {
        sb.append("FlagOverride(");
        sb.append(this.f1169a);
        sb.append(", ");
        sb.append(this.f1170b);
        sb.append(", ");
        this.f1171c.m11425i(sb);
        sb.append(", ");
        sb.append(this.f1172d);
        sb.append(")");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        m1285i(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f1169a);
        u30.m10277f0(parcel, 3, this.f1170b);
        u30.m10275e0(parcel, 4, this.f1171c, i);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f1172d ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
