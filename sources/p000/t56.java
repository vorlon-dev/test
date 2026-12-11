package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t56 extends AbstractC1554i2 {
    public static final Parcelable.Creator<t56> CREATOR = new gn5(29);

    /* JADX INFO: renamed from: A */
    public final long f15874A;

    /* JADX INFO: renamed from: B */
    public final int f15875B;

    /* JADX INFO: renamed from: C */
    public final boolean f15876C;

    /* JADX INFO: renamed from: D */
    public final boolean f15877D;

    /* JADX INFO: renamed from: E */
    public final Boolean f15878E;

    /* JADX INFO: renamed from: F */
    public final long f15879F;

    /* JADX INFO: renamed from: G */
    public final List f15880G;

    /* JADX INFO: renamed from: H */
    public final String f15881H;

    /* JADX INFO: renamed from: I */
    public final String f15882I;

    /* JADX INFO: renamed from: J */
    public final String f15883J;

    /* JADX INFO: renamed from: K */
    public final boolean f15884K;

    /* JADX INFO: renamed from: L */
    public final long f15885L;

    /* JADX INFO: renamed from: M */
    public final int f15886M;

    /* JADX INFO: renamed from: N */
    public final String f15887N;

    /* JADX INFO: renamed from: O */
    public final int f15888O;

    /* JADX INFO: renamed from: P */
    public final long f15889P;

    /* JADX INFO: renamed from: Q */
    public final String f15890Q;

    /* JADX INFO: renamed from: R */
    public final String f15891R;

    /* JADX INFO: renamed from: S */
    public final long f15892S;

    /* JADX INFO: renamed from: T */
    public final int f15893T;

    /* JADX INFO: renamed from: U */
    public final long f15894U;

    /* JADX INFO: renamed from: a */
    public final String f15895a;

    /* JADX INFO: renamed from: b */
    public final String f15896b;

    /* JADX INFO: renamed from: c */
    public final String f15897c;

    /* JADX INFO: renamed from: d */
    public final String f15898d;

    /* JADX INFO: renamed from: e */
    public final long f15899e;

    /* JADX INFO: renamed from: f */
    public final long f15900f;

    /* JADX INFO: renamed from: v */
    public final String f15901v;

    /* JADX INFO: renamed from: w */
    public final boolean f15902w;

    /* JADX INFO: renamed from: x */
    public final boolean f15903x;

    /* JADX INFO: renamed from: y */
    public final long f15904y;

    /* JADX INFO: renamed from: z */
    public final String f15905z;

    public t56(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, int i, boolean z3, boolean z4, Boolean bool, long j5, List list, String str7, String str8, String str9, boolean z5, long j6, int i2, String str10, int i3, long j7, String str11, String str12, long j8, int i4, long j9) {
        lh0.m7225h(str);
        this.f15895a = str;
        this.f15896b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f15897c = str3;
        this.f15904y = j;
        this.f15898d = str4;
        this.f15899e = j2;
        this.f15900f = j3;
        this.f15901v = str5;
        this.f15902w = z;
        this.f15903x = z2;
        this.f15905z = str6;
        this.f15874A = j4;
        this.f15875B = i;
        this.f15876C = z3;
        this.f15877D = z4;
        this.f15878E = bool;
        this.f15879F = j5;
        this.f15880G = list;
        this.f15881H = str7;
        this.f15882I = str8;
        this.f15883J = str9;
        this.f15884K = z5;
        this.f15885L = j6;
        this.f15886M = i2;
        this.f15887N = str10;
        this.f15888O = i3;
        this.f15889P = j7;
        this.f15890Q = str11;
        this.f15891R = str12;
        this.f15892S = j8;
        this.f15893T = i4;
        this.f15894U = j9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f15895a);
        u30.m10277f0(parcel, 3, this.f15896b);
        u30.m10277f0(parcel, 4, this.f15897c);
        u30.m10277f0(parcel, 5, this.f15898d);
        u30.m10303u0(parcel, 6, 8);
        parcel.writeLong(this.f15899e);
        u30.m10303u0(parcel, 7, 8);
        parcel.writeLong(this.f15900f);
        u30.m10277f0(parcel, 8, this.f15901v);
        u30.m10303u0(parcel, 9, 4);
        parcel.writeInt(this.f15902w ? 1 : 0);
        u30.m10303u0(parcel, 10, 4);
        parcel.writeInt(this.f15903x ? 1 : 0);
        u30.m10303u0(parcel, 11, 8);
        parcel.writeLong(this.f15904y);
        u30.m10277f0(parcel, 12, this.f15905z);
        u30.m10303u0(parcel, 14, 8);
        parcel.writeLong(this.f15874A);
        u30.m10303u0(parcel, 15, 4);
        parcel.writeInt(this.f15875B);
        u30.m10303u0(parcel, 16, 4);
        parcel.writeInt(this.f15876C ? 1 : 0);
        u30.m10303u0(parcel, 18, 4);
        parcel.writeInt(this.f15877D ? 1 : 0);
        u30.m10262W(parcel, 21, this.f15878E);
        u30.m10303u0(parcel, 22, 8);
        parcel.writeLong(this.f15879F);
        u30.m10279g0(parcel, this.f15880G, 23);
        u30.m10277f0(parcel, 25, this.f15881H);
        u30.m10277f0(parcel, 26, this.f15882I);
        u30.m10277f0(parcel, 27, this.f15883J);
        u30.m10303u0(parcel, 28, 4);
        parcel.writeInt(this.f15884K ? 1 : 0);
        u30.m10303u0(parcel, 29, 8);
        parcel.writeLong(this.f15885L);
        u30.m10303u0(parcel, 30, 4);
        parcel.writeInt(this.f15886M);
        u30.m10277f0(parcel, 31, this.f15887N);
        u30.m10303u0(parcel, 32, 4);
        parcel.writeInt(this.f15888O);
        u30.m10303u0(parcel, 34, 8);
        parcel.writeLong(this.f15889P);
        u30.m10277f0(parcel, 35, this.f15890Q);
        u30.m10277f0(parcel, 36, this.f15891R);
        u30.m10303u0(parcel, 37, 8);
        parcel.writeLong(this.f15892S);
        u30.m10303u0(parcel, 38, 4);
        parcel.writeInt(this.f15893T);
        u30.m10303u0(parcel, 39, 8);
        parcel.writeLong(this.f15894U);
        u30.m10313z0(parcel, iM10305v0);
    }

    public t56(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, int i, boolean z3, boolean z4, Boolean bool, long j5, ArrayList arrayList, String str7, String str8, String str9, boolean z5, long j6, int i2, String str10, int i3, long j7, String str11, String str12, long j8, int i4, long j9) {
        this.f15895a = str;
        this.f15896b = str2;
        this.f15897c = str3;
        this.f15904y = j3;
        this.f15898d = str4;
        this.f15899e = j;
        this.f15900f = j2;
        this.f15901v = str5;
        this.f15902w = z;
        this.f15903x = z2;
        this.f15905z = str6;
        this.f15874A = j4;
        this.f15875B = i;
        this.f15876C = z3;
        this.f15877D = z4;
        this.f15878E = bool;
        this.f15879F = j5;
        this.f15880G = arrayList;
        this.f15881H = str7;
        this.f15882I = str8;
        this.f15883J = str9;
        this.f15884K = z5;
        this.f15885L = j6;
        this.f15886M = i2;
        this.f15887N = str10;
        this.f15888O = i3;
        this.f15889P = j7;
        this.f15890Q = str11;
        this.f15891R = str12;
        this.f15892S = j8;
        this.f15893T = i4;
        this.f15894U = j9;
    }
}
