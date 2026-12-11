package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lq0 extends AbstractC2744rg {
    public static final Parcelable.Creator<lq0> CREATOR = new gn5(7);

    /* JADX INFO: renamed from: a */
    public final String f10131a;

    /* JADX INFO: renamed from: b */
    public final String f10132b;

    /* JADX INFO: renamed from: c */
    public final String f10133c;

    /* JADX INFO: renamed from: d */
    public String f10134d;

    /* JADX INFO: renamed from: e */
    public boolean f10135e;

    public lq0(String str, String str2, String str3, String str4, boolean z) {
        lh0.m7225h(str);
        this.f10131a = str;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            C0522cg.m1952l("Cannot create an EmailAuthCredential without a password or emailLink.");
            throw null;
        }
        this.f10132b = str2;
        this.f10133c = str3;
        this.f10134d = str4;
        this.f10135e = z;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: i */
    public final String mo1401i() {
        return "password";
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: j */
    public final String mo1402j() {
        return !TextUtils.isEmpty(this.f10132b) ? "password" : "emailLink";
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: k */
    public final AbstractC2744rg mo1403k() {
        return new lq0(this.f10131a, this.f10132b, this.f10133c, this.f10134d, this.f10135e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f10131a);
        u30.m10277f0(parcel, 2, this.f10132b);
        u30.m10277f0(parcel, 3, this.f10133c);
        u30.m10277f0(parcel, 4, this.f10134d);
        boolean z = this.f10135e;
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
