package p000;

/* JADX INFO: renamed from: tl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2838tl {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f16240h = 0;

    /* JADX INFO: renamed from: a */
    public final String f16241a;

    /* JADX INFO: renamed from: b */
    public final int f16242b;

    /* JADX INFO: renamed from: c */
    public final String f16243c;

    /* JADX INFO: renamed from: d */
    public final String f16244d;

    /* JADX INFO: renamed from: e */
    public final long f16245e;

    /* JADX INFO: renamed from: f */
    public final long f16246f;

    /* JADX INFO: renamed from: g */
    public final String f16247g;

    static {
        byte b = (byte) (((byte) (0 | 2)) | 1);
        if (b == 3) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
    }

    public C2838tl(String str, int i, String str2, String str3, long j, long j2, String str4) {
        this.f16241a = str;
        this.f16242b = i;
        this.f16243c = str2;
        this.f16244d = str3;
        this.f16245e = j;
        this.f16246f = j2;
        this.f16247g = str4;
    }

    /* JADX INFO: renamed from: a */
    public final C2797sl m10070a() {
        C2797sl c2797sl = new C2797sl();
        c2797sl.f15513a = this.f16241a;
        c2797sl.f15514b = this.f16242b;
        c2797sl.f15515c = this.f16243c;
        c2797sl.f15516d = this.f16244d;
        c2797sl.f15517e = this.f16245e;
        c2797sl.f15518f = this.f16246f;
        c2797sl.f15519g = this.f16247g;
        c2797sl.f15520h = (byte) 3;
        return c2797sl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2838tl)) {
            return false;
        }
        C2838tl c2838tl = (C2838tl) obj;
        String str = c2838tl.f16241a;
        String str2 = this.f16241a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!ba0.m1364c(this.f16242b, c2838tl.f16242b)) {
            return false;
        }
        String str3 = c2838tl.f16243c;
        String str4 = this.f16243c;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = c2838tl.f16244d;
        String str6 = this.f16244d;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (this.f16245e != c2838tl.f16245e || this.f16246f != c2838tl.f16246f) {
            return false;
        }
        String str7 = c2838tl.f16247g;
        String str8 = this.f16247g;
        if (str8 == null) {
            return str7 == null;
        }
        return str8.equals(str7);
    }

    public final int hashCode() {
        String str = this.f16241a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ ba0.m1357C(this.f16242b)) * 1000003;
        String str2 = this.f16243c;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f16244d;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f16245e;
        int i = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f16246f;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.f16247g;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.f16241a);
        sb.append(", registrationStatus=");
        int i = this.f16242b;
        if (i == 1) {
            str = "ATTEMPT_MIGRATION";
        } else if (i == 2) {
            str = "NOT_GENERATED";
        } else if (i == 3) {
            str = "UNREGISTERED";
        } else if (i != 4) {
            str = i != 5 ? "null" : "REGISTER_ERROR";
        } else {
            str = "REGISTERED";
        }
        sb.append(str);
        sb.append(", authToken=");
        sb.append(this.f16243c);
        sb.append(", refreshToken=");
        sb.append(this.f16244d);
        sb.append(", expiresInSecs=");
        sb.append(this.f16245e);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.f16246f);
        sb.append(", fisError=");
        return vc4.m10665r(sb, this.f16247g, "}");
    }
}
