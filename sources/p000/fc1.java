package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fc1 extends AbstractC1554i2 {
    public static final Parcelable.Creator<fc1> CREATOR = new p55(0);

    /* JADX INFO: renamed from: a */
    public final String f4937a;

    /* JADX INFO: renamed from: b */
    public final String f4938b;

    /* JADX INFO: renamed from: c */
    public final String f4939c;

    /* JADX INFO: renamed from: d */
    public final String f4940d;

    /* JADX INFO: renamed from: e */
    public final boolean f4941e;

    /* JADX INFO: renamed from: f */
    public final int f4942f;

    public fc1(String str, String str2, String str3, String str4, boolean z, int i) {
        lh0.m7228k(str);
        this.f4937a = str;
        this.f4938b = str2;
        this.f4939c = str3;
        this.f4940d = str4;
        this.f4941e = z;
        this.f4942f = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fc1)) {
            return false;
        }
        fc1 fc1Var = (fc1) obj;
        return im4.m4992k(this.f4937a, fc1Var.f4937a) && im4.m4992k(this.f4940d, fc1Var.f4940d) && im4.m4992k(this.f4938b, fc1Var.f4938b) && im4.m4992k(Boolean.valueOf(this.f4941e), Boolean.valueOf(fc1Var.f4941e)) && this.f4942f == fc1Var.f4942f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4937a, this.f4938b, this.f4940d, Boolean.valueOf(this.f4941e), Integer.valueOf(this.f4942f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f4937a);
        u30.m10277f0(parcel, 2, this.f4938b);
        u30.m10277f0(parcel, 3, this.f4939c);
        u30.m10277f0(parcel, 4, this.f4940d);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f4941e ? 1 : 0);
        u30.m10303u0(parcel, 6, 4);
        parcel.writeInt(this.f4942f);
        u30.m10313z0(parcel, iM10305v0);
    }
}
