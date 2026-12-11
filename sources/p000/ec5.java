package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ec5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<ec5> CREATOR = new p55(22);

    /* JADX INFO: renamed from: a */
    public final String f4255a;

    public ec5(String str) {
        lh0.m7228k(str);
        this.f4255a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ec5) {
            return this.f4255a.equals(((ec5) obj).f4255a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4255a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f4255a);
        u30.m10313z0(parcel, iM10305v0);
    }
}
