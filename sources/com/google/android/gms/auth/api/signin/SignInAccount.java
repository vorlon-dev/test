package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p000.AbstractC1554i2;
import p000.d65;
import p000.lh0;
import p000.u30;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class SignInAccount extends AbstractC1554i2 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new d65(27);

    /* JADX INFO: renamed from: a */
    public final String f2403a;

    /* JADX INFO: renamed from: b */
    public final GoogleSignInAccount f2404b;

    /* JADX INFO: renamed from: c */
    public final String f2405c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f2404b = googleSignInAccount;
        lh0.m7226i(str, "8.3 and 8.4 SDKs require non-null email");
        this.f2403a = str;
        lh0.m7226i(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.f2405c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 4, this.f2403a);
        u30.m10275e0(parcel, 7, this.f2404b, i);
        u30.m10277f0(parcel, 8, this.f2405c);
        u30.m10313z0(parcel, iM10305v0);
    }
}
