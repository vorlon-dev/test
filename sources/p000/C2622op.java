package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: op */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2622op extends AbstractC1554i2 {
    public static final Parcelable.Creator<C2622op> CREATOR = new d65(28);

    /* JADX INFO: renamed from: a */
    public final C2572np f12819a;

    /* JADX INFO: renamed from: b */
    public final C2430kp f12820b;

    /* JADX INFO: renamed from: c */
    public final String f12821c;

    /* JADX INFO: renamed from: d */
    public final boolean f12822d;

    /* JADX INFO: renamed from: e */
    public final int f12823e;

    /* JADX INFO: renamed from: f */
    public final C2532mp f12824f;

    /* JADX INFO: renamed from: v */
    public final C2482lp f12825v;

    public C2622op(C2572np c2572np, C2430kp c2430kp, String str, boolean z, int i, C2532mp c2532mp, C2482lp c2482lp) {
        lh0.m7228k(c2572np);
        this.f12819a = c2572np;
        lh0.m7228k(c2430kp);
        this.f12820b = c2430kp;
        this.f12821c = str;
        this.f12822d = z;
        this.f12823e = i;
        this.f12824f = c2532mp == null ? new C2532mp(false, null, null) : c2532mp;
        this.f12825v = c2482lp == null ? new C2482lp(false, null) : c2482lp;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2622op)) {
            return false;
        }
        C2622op c2622op = (C2622op) obj;
        return im4.m4992k(this.f12819a, c2622op.f12819a) && im4.m4992k(this.f12820b, c2622op.f12820b) && im4.m4992k(this.f12824f, c2622op.f12824f) && im4.m4992k(this.f12825v, c2622op.f12825v) && im4.m4992k(this.f12821c, c2622op.f12821c) && this.f12822d == c2622op.f12822d && this.f12823e == c2622op.f12823e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12819a, this.f12820b, this.f12824f, this.f12825v, this.f12821c, Boolean.valueOf(this.f12822d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 1, this.f12819a, i);
        u30.m10275e0(parcel, 2, this.f12820b, i);
        u30.m10277f0(parcel, 3, this.f12821c);
        u30.m10303u0(parcel, 4, 4);
        parcel.writeInt(this.f12822d ? 1 : 0);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f12823e);
        u30.m10275e0(parcel, 6, this.f12824f, i);
        u30.m10275e0(parcel, 7, this.f12825v, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
