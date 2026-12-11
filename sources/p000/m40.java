package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m40 extends AbstractC1554i2 {
    public static final Parcelable.Creator<m40> CREATOR = new wg5(29);

    /* JADX INFO: renamed from: a */
    public final int f10335a;

    /* JADX INFO: renamed from: b */
    public final int f10336b;

    /* JADX INFO: renamed from: c */
    public final int f10337c;

    /* JADX INFO: renamed from: d */
    public final boolean f10338d;

    public m40(boolean z, int i, int i2, int i3) {
        this.f10335a = i;
        this.f10336b = i2;
        this.f10337c = i3;
        this.f10338d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m40)) {
            return false;
        }
        m40 m40Var = (m40) obj;
        return this.f10335a == m40Var.f10335a && this.f10336b == m40Var.f10336b && this.f10337c == m40Var.f10337c && this.f10338d == m40Var.f10338d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10335a), Integer.valueOf(this.f10336b), Integer.valueOf(this.f10337c), Boolean.valueOf(this.f10338d)});
    }

    public final String toString() {
        int i = this.f10335a;
        int length = String.valueOf(i).length();
        int i2 = this.f10336b;
        int length2 = String.valueOf(i2).length();
        int i3 = this.f10337c;
        int length3 = String.valueOf(i3).length();
        boolean z = this.f10338d;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z).length() + 1);
        sb.append("ComplianceOptions{callerProductId=");
        sb.append(i);
        sb.append(", dataOwnerProductId=");
        sb.append(i2);
        sb.append(", processingReason=");
        sb.append(i3);
        sb.append(", isUserData=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f10335a);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f10336b);
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(this.f10337c);
        u30.m10303u0(parcel, 4, 4);
        parcel.writeInt(this.f10338d ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
