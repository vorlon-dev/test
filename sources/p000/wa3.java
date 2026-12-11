package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.flutter.plugins.firebase.auth.Constants;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wa3 extends AbstractC2744rg implements Cloneable {
    public static final Parcelable.Creator<wa3> CREATOR = new wg5(8);

    /* JADX INFO: renamed from: a */
    public final String f18181a;

    /* JADX INFO: renamed from: b */
    public final String f18182b;

    /* JADX INFO: renamed from: c */
    public final String f18183c;

    /* JADX INFO: renamed from: d */
    public boolean f18184d;

    /* JADX INFO: renamed from: e */
    public final String f18185e;

    public wa3(String str, String str2, String str3, String str4, boolean z) {
        lh0.m7222e("Cannot create PhoneAuthCredential without either sessionInfo + smsCode or temporary proof + phoneNumber.", ((TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) && (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4))) ? false : true);
        this.f18181a = str;
        this.f18182b = str2;
        this.f18183c = str3;
        this.f18184d = z;
        this.f18185e = str4;
    }

    /* JADX INFO: renamed from: l */
    public static wa3 m10965l(String str, String str2) {
        return new wa3(str, str2, null, null, true);
    }

    public final Object clone() {
        boolean z = this.f18184d;
        return new wa3(this.f18181a, this.f18182b, this.f18183c, this.f18185e, z);
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: i */
    public final String mo1401i() {
        return Constants.SIGN_IN_METHOD_PHONE;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: j */
    public final String mo1402j() {
        return Constants.SIGN_IN_METHOD_PHONE;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: k */
    public final AbstractC2744rg mo1403k() {
        return (wa3) clone();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f18181a);
        u30.m10277f0(parcel, 2, this.f18182b);
        u30.m10277f0(parcel, 4, this.f18183c);
        boolean z = this.f18184d;
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        u30.m10277f0(parcel, 6, this.f18185e);
        u30.m10313z0(parcel, iM10305v0);
    }
}
