package p000;

import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.plugins.firebase.auth.Constants;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bc3 extends AbstractC2744rg {
    public static final Parcelable.Creator<bc3> CREATOR = new wg5(13);

    /* JADX INFO: renamed from: a */
    public final String f1441a;

    public bc3(String str) {
        lh0.m7225h(str);
        this.f1441a = str;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: i */
    public final String mo1401i() {
        return Constants.SIGN_IN_METHOD_PLAY_GAMES;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: j */
    public final String mo1402j() {
        return Constants.SIGN_IN_METHOD_PLAY_GAMES;
    }

    @Override // p000.AbstractC2744rg
    /* JADX INFO: renamed from: k */
    public final AbstractC2744rg mo1403k() {
        return new bc3(this.f1441a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f1441a);
        u30.m10313z0(parcel, iM10305v0);
    }
}
