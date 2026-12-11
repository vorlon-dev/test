package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class at3 extends AbstractC1554i2 {
    public static final Parcelable.Creator<at3> CREATOR = new p55(5);

    /* JADX INFO: renamed from: a */
    public final v24 f1092a;

    /* JADX INFO: renamed from: b */
    public final String f1093b;

    /* JADX INFO: renamed from: c */
    public final int f1094c;

    public at3(v24 v24Var, String str, int i) {
        lh0.m7228k(v24Var);
        this.f1092a = v24Var;
        this.f1093b = str;
        this.f1094c = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof at3)) {
            return false;
        }
        at3 at3Var = (at3) obj;
        return im4.m4992k(this.f1092a, at3Var.f1092a) && im4.m4992k(this.f1093b, at3Var.f1093b) && this.f1094c == at3Var.f1094c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1092a, this.f1093b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 1, this.f1092a, i);
        u30.m10277f0(parcel, 2, this.f1093b);
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(this.f1094c);
        u30.m10313z0(parcel, iM10305v0);
    }
}
