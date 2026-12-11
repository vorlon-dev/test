package p000;

import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.plugins.firebase.auth.Constants;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ie1 extends AbstractC2744rg {
    public static final Parcelable.Creator<ie1> CREATOR = new wg5(1);

    /* JADX INFO: renamed from: a */
    public final String f7156a;

    /* JADX INFO: renamed from: b */
    public final String f7157b;

    public ie1(String str, String str2) {
        if (str == null && str2 == null) {
            C0522cg.m1952l("Must specify an idToken or an accessToken.");
            throw null;
        }
        if (str != null && str.length() == 0) {
            C0522cg.m1952l("idToken cannot be empty");
            throw null;
        }
        if (str2 != null && str2.length() == 0) {
            C0522cg.m1952l("accessToken cannot be empty");
            throw null;
        }
        this.f7156a = str;
        this.f7157b = str2;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: i */
    public final String mo1401i() {
        return Constants.SIGN_IN_METHOD_GOOGLE;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: j */
    public final String mo1402j() {
        return Constants.SIGN_IN_METHOD_GOOGLE;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: k */
    public final AbstractC2744rg mo1403k() {
        return new ie1(this.f7156a, this.f7157b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f7156a);
        u30.m10277f0(parcel, 2, this.f7157b);
        u30.m10313z0(parcel, iM10305v0);
    }
}
