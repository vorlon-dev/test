package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: nl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2568nl extends vb2 {

    /* JADX INFO: renamed from: a */
    public final long f11245a;

    /* JADX INFO: renamed from: b */
    public final Integer f11246b;

    /* JADX INFO: renamed from: c */
    public final l40 f11247c;

    /* JADX INFO: renamed from: d */
    public final long f11248d;

    /* JADX INFO: renamed from: e */
    public final byte[] f11249e;

    /* JADX INFO: renamed from: f */
    public final String f11250f;

    /* JADX INFO: renamed from: g */
    public final long f11251g;

    /* JADX INFO: renamed from: h */
    public final ks2 f11252h;

    /* JADX INFO: renamed from: i */
    public final su0 f11253i;

    public C2568nl(long j, Integer num, l40 l40Var, long j2, byte[] bArr, String str, long j3, ks2 ks2Var, su0 su0Var) {
        this.f11245a = j;
        this.f11246b = num;
        this.f11247c = l40Var;
        this.f11248d = j2;
        this.f11249e = bArr;
        this.f11250f = str;
        this.f11251g = j3;
        this.f11252h = ks2Var;
        this.f11253i = su0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vb2) {
            vb2 vb2Var = (vb2) obj;
            C2568nl c2568nl = (C2568nl) vb2Var;
            if (this.f11245a == c2568nl.f11245a) {
                Integer num = c2568nl.f11246b;
                Integer num2 = this.f11246b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    l40 l40Var = c2568nl.f11247c;
                    l40 l40Var2 = this.f11247c;
                    if (l40Var2 != null ? l40Var2.equals(l40Var) : l40Var == null) {
                        if (this.f11248d == c2568nl.f11248d) {
                            if (Arrays.equals(this.f11249e, vb2Var instanceof C2568nl ? ((C2568nl) vb2Var).f11249e : c2568nl.f11249e)) {
                                String str = c2568nl.f11250f;
                                String str2 = this.f11250f;
                                if (str2 != null ? str2.equals(str) : str == null) {
                                    if (this.f11251g == c2568nl.f11251g) {
                                        ks2 ks2Var = c2568nl.f11252h;
                                        ks2 ks2Var2 = this.f11252h;
                                        if (ks2Var2 != null ? ks2Var2.equals(ks2Var) : ks2Var == null) {
                                            su0 su0Var = c2568nl.f11253i;
                                            su0 su0Var2 = this.f11253i;
                                            if (su0Var2 != null ? su0Var2.equals(su0Var) : su0Var == null) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f11245a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f11246b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        l40 l40Var = this.f11247c;
        int iHashCode2 = (iHashCode ^ (l40Var == null ? 0 : l40Var.hashCode())) * 1000003;
        long j2 = this.f11248d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f11249e)) * 1000003;
        String str = this.f11250f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.f11251g;
        int i2 = (iHashCode4 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        ks2 ks2Var = this.f11252h;
        int iHashCode5 = (i2 ^ (ks2Var == null ? 0 : ks2Var.hashCode())) * 1000003;
        su0 su0Var = this.f11253i;
        return iHashCode5 ^ (su0Var != null ? su0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f11245a + ", eventCode=" + this.f11246b + ", complianceData=" + this.f11247c + ", eventUptimeMs=" + this.f11248d + ", sourceExtension=" + Arrays.toString(this.f11249e) + ", sourceExtensionJsonProto3=" + this.f11250f + ", timezoneOffsetSeconds=" + this.f11251g + ", networkConnectionInfo=" + this.f11252h + ", experimentIds=" + this.f11253i + "}";
    }
}
