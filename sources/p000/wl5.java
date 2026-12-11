package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wl5 extends AbstractC2744rg {
    public static final Parcelable.Creator<wl5> CREATOR = new gn5(5);

    /* JADX INFO: renamed from: a */
    public final String f18446a;

    /* JADX INFO: renamed from: b */
    public final String f18447b;

    /* JADX INFO: renamed from: c */
    public final String f18448c;

    /* JADX INFO: renamed from: d */
    public final lg5 f18449d;

    /* JADX INFO: renamed from: e */
    public final String f18450e;

    /* JADX INFO: renamed from: f */
    public final String f18451f;

    /* JADX INFO: renamed from: v */
    public final String f18452v;

    public wl5(String str, String str2, String str3, lg5 lg5Var, String str4, String str5, String str6) {
        this.f18446a = str == null ? "" : str;
        this.f18447b = str2;
        this.f18448c = str3;
        this.f18449d = lg5Var;
        this.f18450e = str4;
        this.f18451f = str5;
        this.f18452v = str6;
    }

    /* JADX INFO: renamed from: l */
    public static wl5 m11049l(lg5 lg5Var) {
        lh0.m7229l(lg5Var, "Must specify a non-null webSignInCredential");
        return new wl5(null, null, null, lg5Var, null, null, null);
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: i */
    public final String mo1401i() {
        return this.f18446a;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: j */
    public final String mo1402j() {
        return this.f18446a;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: k */
    public final AbstractC2744rg mo1403k() {
        return new wl5(this.f18446a, this.f18447b, this.f18448c, this.f18449d, this.f18450e, this.f18451f, this.f18452v);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f18446a);
        u30.m10277f0(parcel, 2, this.f18447b);
        u30.m10277f0(parcel, 3, this.f18448c);
        u30.m10275e0(parcel, 4, this.f18449d, i);
        u30.m10277f0(parcel, 5, this.f18450e);
        u30.m10277f0(parcel, 6, this.f18451f);
        u30.m10277f0(parcel, 7, this.f18452v);
        u30.m10313z0(parcel, iM10305v0);
    }
}
