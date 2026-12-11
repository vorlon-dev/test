package p000;

import com.music.innertube.models.Context$Client$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class c80 {
    public static final Context$Client$Companion Companion = new Context$Client$Companion();

    /* JADX INFO: renamed from: a */
    public final String f2093a;

    /* JADX INFO: renamed from: b */
    public final String f2094b;

    /* JADX INFO: renamed from: c */
    public final String f2095c;

    /* JADX INFO: renamed from: d */
    public final String f2096d;

    /* JADX INFO: renamed from: e */
    public final String f2097e;

    /* JADX INFO: renamed from: f */
    public final String f2098f;

    /* JADX INFO: renamed from: g */
    public final String f2099g;

    /* JADX INFO: renamed from: h */
    public final String f2100h;

    /* JADX INFO: renamed from: i */
    public final String f2101i;

    /* JADX INFO: renamed from: j */
    public final String f2102j;

    public /* synthetic */ c80(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        if (899 != (i & 899)) {
            u30.m10260U(i, 899, b80.INSTANCE.getDescriptor());
            throw null;
        }
        this.f2093a = str;
        this.f2094b = str2;
        if ((i & 4) == 0) {
            this.f2095c = null;
        } else {
            this.f2095c = str3;
        }
        if ((i & 8) == 0) {
            this.f2096d = null;
        } else {
            this.f2096d = str4;
        }
        if ((i & 16) == 0) {
            this.f2097e = null;
        } else {
            this.f2097e = str5;
        }
        if ((i & 32) == 0) {
            this.f2098f = null;
        } else {
            this.f2098f = str6;
        }
        if ((i & 64) == 0) {
            this.f2099g = null;
        } else {
            this.f2099g = str7;
        }
        this.f2100h = str8;
        this.f2101i = str9;
        this.f2102j = str10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c80)) {
            return false;
        }
        c80 c80Var = (c80) obj;
        return nz1.m7903b(this.f2093a, c80Var.f2093a) && nz1.m7903b(this.f2094b, c80Var.f2094b) && nz1.m7903b(this.f2095c, c80Var.f2095c) && nz1.m7903b(this.f2096d, c80Var.f2096d) && nz1.m7903b(this.f2097e, c80Var.f2097e) && nz1.m7903b(this.f2098f, c80Var.f2098f) && nz1.m7903b(this.f2099g, c80Var.f2099g) && nz1.m7903b(this.f2100h, c80Var.f2100h) && nz1.m7903b(this.f2101i, c80Var.f2101i) && nz1.m7903b(this.f2102j, c80Var.f2102j);
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(this.f2093a.hashCode() * 31, 31, this.f2094b);
        String str = this.f2095c;
        int iHashCode = (iM1367f + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f2096d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f2097e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f2098f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f2099g;
        int iM1367f2 = ba0.m1367f(ba0.m1367f((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f2100h), 31, this.f2101i);
        String str6 = this.f2102j;
        return iM1367f2 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("Client(clientName=", this.f2093a, ", clientVersion=", this.f2094b, ", osName=");
        ba0.m1356B(sbM10666s, this.f2095c, ", osVersion=", this.f2096d, ", deviceMake=");
        ba0.m1356B(sbM10666s, this.f2097e, ", deviceModel=", this.f2098f, ", androidSdkVersion=");
        ba0.m1356B(sbM10666s, this.f2099g, ", gl=", this.f2100h, ", hl=");
        return ba0.m1380s(sbM10666s, this.f2101i, ", visitorData=", this.f2102j, ")");
    }

    public c80(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        str.getClass();
        str2.getClass();
        str8.getClass();
        str9.getClass();
        this.f2093a = str;
        this.f2094b = str2;
        this.f2095c = str3;
        this.f2096d = str4;
        this.f2097e = str5;
        this.f2098f = str6;
        this.f2099g = str7;
        this.f2100h = str8;
        this.f2101i = str9;
        this.f2102j = str10;
    }
}
