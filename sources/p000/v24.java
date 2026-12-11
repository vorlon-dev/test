package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v24 extends AbstractC1554i2 {
    public static final Parcelable.Creator<v24> CREATOR = new p55(8);

    /* JADX INFO: renamed from: a */
    public final String f17433a;

    /* JADX INFO: renamed from: b */
    public final String f17434b;

    public v24(String str, String str2) {
        lh0.m7229l(str, "Account identifier cannot be null");
        String strTrim = str.trim();
        lh0.m7226i(strTrim, "Account identifier cannot be empty");
        this.f17433a = strTrim;
        lh0.m7225h(str2);
        this.f17434b = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v24)) {
            return false;
        }
        v24 v24Var = (v24) obj;
        return im4.m4992k(this.f17433a, v24Var.f17433a) && im4.m4992k(this.f17434b, v24Var.f17434b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f17433a, this.f17434b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f17433a);
        u30.m10277f0(parcel, 2, this.f17434b);
        u30.m10313z0(parcel, iM10305v0);
    }
}
