package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: kp */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2430kp extends AbstractC1554i2 {
    public static final Parcelable.Creator<C2430kp> CREATOR = new p55(1);

    /* JADX INFO: renamed from: a */
    public final boolean f9379a;

    /* JADX INFO: renamed from: b */
    public final String f9380b;

    /* JADX INFO: renamed from: c */
    public final String f9381c;

    /* JADX INFO: renamed from: d */
    public final boolean f9382d;

    /* JADX INFO: renamed from: e */
    public final String f9383e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f9384f;

    /* JADX INFO: renamed from: v */
    public final boolean f9385v;

    public C2430kp(boolean z, String str, String str2, boolean z2, String str3, ArrayList arrayList, boolean z3) {
        boolean z4 = true;
        if (z2 && z3) {
            z4 = false;
        }
        lh0.m7222e("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z4);
        this.f9379a = z;
        if (z) {
            lh0.m7229l(str, "serverClientId must be provided if Google ID tokens are requested");
        }
        this.f9380b = str;
        this.f9381c = str2;
        this.f9382d = z2;
        ArrayList arrayList2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2);
        }
        this.f9384f = arrayList2;
        this.f9383e = str3;
        this.f9385v = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2430kp)) {
            return false;
        }
        C2430kp c2430kp = (C2430kp) obj;
        return this.f9379a == c2430kp.f9379a && im4.m4992k(this.f9380b, c2430kp.f9380b) && im4.m4992k(this.f9381c, c2430kp.f9381c) && this.f9382d == c2430kp.f9382d && im4.m4992k(this.f9383e, c2430kp.f9383e) && im4.m4992k(this.f9384f, c2430kp.f9384f) && this.f9385v == c2430kp.f9385v;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f9379a), this.f9380b, this.f9381c, Boolean.valueOf(this.f9382d), this.f9383e, this.f9384f, Boolean.valueOf(this.f9385v)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f9379a ? 1 : 0);
        u30.m10277f0(parcel, 2, this.f9380b);
        u30.m10277f0(parcel, 3, this.f9381c);
        u30.m10303u0(parcel, 4, 4);
        parcel.writeInt(this.f9382d ? 1 : 0);
        u30.m10277f0(parcel, 5, this.f9383e);
        u30.m10279g0(parcel, this.f9384f, 6);
        u30.m10303u0(parcel, 7, 4);
        parcel.writeInt(this.f9385v ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
