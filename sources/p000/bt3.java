package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bt3 extends AbstractC1554i2 {
    public static final Parcelable.Creator<bt3> CREATOR = new p55(6);

    /* JADX INFO: renamed from: a */
    public final PendingIntent f1726a;

    public bt3(PendingIntent pendingIntent) {
        lh0.m7228k(pendingIntent);
        this.f1726a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bt3) {
            return im4.m4992k(this.f1726a, ((bt3) obj).f1726a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1726a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 1, this.f1726a, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
