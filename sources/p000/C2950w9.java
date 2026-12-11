package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: w9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2950w9 extends AbstractC1554i2 {
    public static final Parcelable.Creator<C2950w9> CREATOR = d65.f3481b;

    /* JADX INFO: renamed from: d */
    public static final C2950w9 f18157d;

    /* JADX INFO: renamed from: a */
    public final m40 f18158a;

    /* JADX INFO: renamed from: b */
    public final boolean f18159b;

    /* JADX INFO: renamed from: c */
    public boolean f18160c;

    static {
        C2950w9 c2950w9 = new C2950w9(null, false);
        c2950w9.f18160c = false;
        f18157d = c2950w9;
    }

    public C2950w9(m40 m40Var, boolean z) {
        this.f18158a = m40Var;
        this.f18159b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2950w9)) {
            return false;
        }
        C2950w9 c2950w9 = (C2950w9) obj;
        return im4.m4992k(this.f18158a, c2950w9.f18158a) && this.f18160c == c2950w9.f18160c && this.f18159b == c2950w9.f18159b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18158a, Boolean.valueOf(this.f18160c), Boolean.valueOf(this.f18159b)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f18158a);
        return n32.m7636l(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.f18160c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 1, this.f18158a, i);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f18159b ? 1 : 0);
        u30.m10313z0(parcel, iM10305v0);
    }
}
