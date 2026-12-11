package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cy0 extends AbstractC1554i2 {
    public static final Parcelable.Creator<cy0> CREATOR = new k76(2);

    /* JADX INFO: renamed from: a */
    public final String f3314a;

    public cy0(String str) {
        lh0.m7228k(str);
        this.f3314a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cy0) {
            return this.f3314a.equals(((cy0) obj).f3314a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3314a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f3314a);
        u30.m10313z0(parcel, iM10305v0);
    }
}
