package p000;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y45 extends AbstractC1554i2 {
    public static final Parcelable.Creator<y45> CREATOR = new d65(25);

    /* JADX INFO: renamed from: a */
    public final int f19386a;

    /* JADX INFO: renamed from: b */
    public final Account f19387b;

    /* JADX INFO: renamed from: c */
    public final int f19388c;

    /* JADX INFO: renamed from: d */
    public final GoogleSignInAccount f19389d;

    public y45(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.f19386a = i;
        this.f19387b = account;
        this.f19388c = i2;
        this.f19389d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f19386a);
        u30.m10275e0(parcel, 2, this.f19387b, i);
        u30.m10303u0(parcel, 3, 4);
        parcel.writeInt(this.f19388c);
        u30.m10275e0(parcel, 4, this.f19389d, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
