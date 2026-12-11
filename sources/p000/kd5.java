package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kd5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<kd5> CREATOR = new p55(23);

    /* JADX INFO: renamed from: a */
    public String f9119a;

    /* JADX INFO: renamed from: b */
    public String f9120b;

    /* JADX INFO: renamed from: c */
    public f46 f9121c;

    /* JADX INFO: renamed from: d */
    public long f9122d;

    /* JADX INFO: renamed from: e */
    public boolean f9123e;

    /* JADX INFO: renamed from: f */
    public String f9124f;

    /* JADX INFO: renamed from: v */
    public final rk5 f9125v;

    /* JADX INFO: renamed from: w */
    public long f9126w;

    /* JADX INFO: renamed from: x */
    public rk5 f9127x;

    /* JADX INFO: renamed from: y */
    public final long f9128y;

    /* JADX INFO: renamed from: z */
    public final rk5 f9129z;

    public kd5(kd5 kd5Var) {
        lh0.m7228k(kd5Var);
        this.f9119a = kd5Var.f9119a;
        this.f9120b = kd5Var.f9120b;
        this.f9121c = kd5Var.f9121c;
        this.f9122d = kd5Var.f9122d;
        this.f9123e = kd5Var.f9123e;
        this.f9124f = kd5Var.f9124f;
        this.f9125v = kd5Var.f9125v;
        this.f9126w = kd5Var.f9126w;
        this.f9127x = kd5Var.f9127x;
        this.f9128y = kd5Var.f9128y;
        this.f9129z = kd5Var.f9129z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f9119a);
        u30.m10277f0(parcel, 3, this.f9120b);
        u30.m10275e0(parcel, 4, this.f9121c, i);
        long j = this.f9122d;
        u30.m10303u0(parcel, 5, 8);
        parcel.writeLong(j);
        boolean z = this.f9123e;
        u30.m10303u0(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        u30.m10277f0(parcel, 7, this.f9124f);
        u30.m10275e0(parcel, 8, this.f9125v, i);
        long j2 = this.f9126w;
        u30.m10303u0(parcel, 9, 8);
        parcel.writeLong(j2);
        u30.m10275e0(parcel, 10, this.f9127x, i);
        u30.m10303u0(parcel, 11, 8);
        parcel.writeLong(this.f9128y);
        u30.m10275e0(parcel, 12, this.f9129z, i);
        u30.m10313z0(parcel, iM10305v0);
    }

    public kd5(String str, String str2, f46 f46Var, long j, boolean z, String str3, rk5 rk5Var, long j2, rk5 rk5Var2, long j3, rk5 rk5Var3) {
        this.f9119a = str;
        this.f9120b = str2;
        this.f9121c = f46Var;
        this.f9122d = j;
        this.f9123e = z;
        this.f9124f = str3;
        this.f9125v = rk5Var;
        this.f9126w = j2;
        this.f9127x = rk5Var2;
        this.f9128y = j3;
        this.f9129z = rk5Var3;
    }
}
