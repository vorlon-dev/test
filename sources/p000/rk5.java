package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rk5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<rk5> CREATOR = new wg5(27);

    /* JADX INFO: renamed from: a */
    public final String f14853a;

    /* JADX INFO: renamed from: b */
    public final pk5 f14854b;

    /* JADX INFO: renamed from: c */
    public final String f14855c;

    /* JADX INFO: renamed from: d */
    public final long f14856d;

    /* JADX INFO: renamed from: e */
    public final long f14857e;

    public rk5(rk5 rk5Var, long j, long j2) {
        lh0.m7228k(rk5Var);
        this.f14853a = rk5Var.f14853a;
        this.f14854b = rk5Var.f14854b;
        this.f14855c = rk5Var.f14855c;
        this.f14856d = j;
        this.f14857e = j2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f14854b);
        String str = this.f14855c;
        int length = String.valueOf(str).length();
        String str2 = this.f14853a;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        ba0.m1356B(sb, "origin=", str, ",name=", str2);
        return vc4.m10665r(sb, ",params=", strValueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        wg5.m11015a(this, parcel, i);
    }

    public rk5(String str, pk5 pk5Var, String str2, long j, long j2) {
        this.f14853a = str;
        this.f14854b = pk5Var;
        this.f14855c = str2;
        this.f14856d = j;
        this.f14857e = j2;
    }
}
