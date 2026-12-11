package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: h5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1508h5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<C1508h5> CREATOR = new wg5(23);

    /* JADX INFO: renamed from: a */
    public final String f6354a;

    /* JADX INFO: renamed from: b */
    public final String f6355b;

    /* JADX INFO: renamed from: c */
    public final String f6356c;

    /* JADX INFO: renamed from: d */
    public final String f6357d;

    /* JADX INFO: renamed from: e */
    public final boolean f6358e;

    /* JADX INFO: renamed from: f */
    public final String f6359f;

    /* JADX INFO: renamed from: v */
    public final boolean f6360v;

    /* JADX INFO: renamed from: w */
    public String f6361w;

    /* JADX INFO: renamed from: x */
    public int f6362x;

    /* JADX INFO: renamed from: y */
    public final String f6363y;

    /* JADX INFO: renamed from: z */
    public final String f6364z;

    public C1508h5(C1466g5 c1466g5) {
        this.f6354a = (String) c1466g5.f5614d;
        this.f6355b = (String) c1466g5.f5615e;
        this.f6356c = null;
        this.f6357d = (String) c1466g5.f5616f;
        this.f6358e = c1466g5.f5612b;
        this.f6359f = (String) c1466g5.f5617g;
        this.f6360v = c1466g5.f5613c;
        this.f6363y = (String) c1466g5.f5618h;
        this.f6364z = (String) c1466g5.f5619i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f6354a);
        u30.m10277f0(parcel, 2, this.f6355b);
        u30.m10277f0(parcel, 3, this.f6356c);
        u30.m10277f0(parcel, 4, this.f6357d);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f6358e ? 1 : 0);
        u30.m10277f0(parcel, 6, this.f6359f);
        u30.m10303u0(parcel, 7, 4);
        parcel.writeInt(this.f6360v ? 1 : 0);
        u30.m10277f0(parcel, 8, this.f6361w);
        int i2 = this.f6362x;
        u30.m10303u0(parcel, 9, 4);
        parcel.writeInt(i2);
        u30.m10277f0(parcel, 10, this.f6363y);
        u30.m10277f0(parcel, 11, this.f6364z);
        u30.m10313z0(parcel, iM10305v0);
    }

    public C1508h5(String str, String str2, String str3, String str4, boolean z, String str5, boolean z2, String str6, int i, String str7, String str8) {
        this.f6354a = str;
        this.f6355b = str2;
        this.f6356c = str3;
        this.f6357d = str4;
        this.f6358e = z;
        this.f6359f = str5;
        this.f6360v = z2;
        this.f6361w = str6;
        this.f6362x = i;
        this.f6363y = str7;
        this.f6364z = str8;
    }
}
