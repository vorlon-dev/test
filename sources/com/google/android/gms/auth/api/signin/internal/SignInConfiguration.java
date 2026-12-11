package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p000.AbstractC1554i2;
import p000.lh0;
import p000.p55;
import p000.u30;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class SignInConfiguration extends AbstractC1554i2 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new p55(7);

    /* JADX INFO: renamed from: a */
    public final String f2406a;

    /* JADX INFO: renamed from: b */
    public final GoogleSignInOptions f2407b;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        lh0.m7225h(str);
        this.f2406a = str;
        this.f2407b = googleSignInOptions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f2406a.equals(signInConfiguration.f2406a)) {
            GoogleSignInOptions googleSignInOptions = signInConfiguration.f2407b;
            GoogleSignInOptions googleSignInOptions2 = this.f2407b;
            if (googleSignInOptions2 == null) {
                if (googleSignInOptions == null) {
                    return true;
                }
            } else if (googleSignInOptions2.equals(googleSignInOptions)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 1 * 31;
        String str = this.f2406a;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        GoogleSignInOptions googleSignInOptions = this.f2407b;
        return iHashCode + (googleSignInOptions != null ? googleSignInOptions.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f2406a);
        u30.m10275e0(parcel, 5, this.f2407b, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
