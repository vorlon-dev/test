package p000;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tn5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<tn5> CREATOR = new gn5(4);

    /* JADX INFO: renamed from: a */
    public final int f16302a;

    /* JADX INFO: renamed from: b */
    public final String f16303b;

    /* JADX INFO: renamed from: c */
    public final Intent f16304c;

    public tn5(int i, String str, Intent intent) {
        this.f16302a = i;
        this.f16303b = str;
        this.f16304c = intent;
    }

    /* JADX INFO: renamed from: i */
    public static tn5 m10077i(Activity activity) {
        return new tn5(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tn5)) {
            return false;
        }
        tn5 tn5Var = (tn5) obj;
        return this.f16302a == tn5Var.f16302a && Objects.equals(this.f16303b, tn5Var.f16303b) && Objects.equals(this.f16304c, tn5Var.f16304c);
    }

    public final int hashCode() {
        return this.f16302a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f16302a);
        u30.m10277f0(parcel, 2, this.f16303b);
        u30.m10275e0(parcel, 3, this.f16304c, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
