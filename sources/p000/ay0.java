package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ay0 {

    /* JADX INFO: renamed from: a */
    public final boolean f1190a;

    /* JADX INFO: renamed from: b */
    public final String f1191b;

    /* JADX INFO: renamed from: c */
    public final boolean f1192c;

    /* JADX INFO: renamed from: d */
    public final boolean f1193d;

    /* JADX INFO: renamed from: e */
    public final boolean f1194e;

    /* JADX INFO: renamed from: f */
    public final boolean f1195f;

    /* JADX INFO: renamed from: g */
    public final Integer f1196g;

    /* JADX INFO: renamed from: h */
    public final Integer f1197h;

    /* JADX INFO: renamed from: i */
    public final Boolean f1198i;

    public ay0(boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5, Integer num, Integer num2, Boolean bool) {
        this.f1190a = z;
        this.f1191b = str;
        this.f1192c = z2;
        this.f1193d = z3;
        this.f1194e = z4;
        this.f1195f = z5;
        this.f1196g = num;
        this.f1197h = num2;
        this.f1198i = bool;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047  */
    /* JADX INFO: renamed from: a */
    public final String m1290a() {
        String strM7972E1;
        String string;
        String string2;
        String strConcat = "gs=".concat(t93.m9959C(this.f1190a));
        StringBuilder sb = new StringBuilder("agp=");
        String str = this.f1191b;
        if (str != null) {
            StringBuilder sb2 = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (o74.m7976W0("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789._+-", cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            strM7972E1 = o74.m7972E1(32, sb2.toString());
            if (strM7972E1.length() == 0) {
                strM7972E1 = "-";
            }
        } else {
            strM7972E1 = "-";
        }
        sb.append(strM7972E1);
        String string3 = sb.toString();
        String strConcat2 = "flag=".concat(t93.m9959C(this.f1192c));
        String strConcat3 = "reg=".concat(t93.m9959C(this.f1193d));
        String strConcat4 = "def=".concat(t93.m9959C(this.f1194e));
        String strConcat5 = "prov=".concat(t93.m9959C(this.f1195f));
        StringBuilder sb3 = new StringBuilder("min=");
        Integer num = this.f1196g;
        if (num == null || (string = num.toString()) == null) {
            string = "-";
        }
        sb3.append(string);
        String string4 = sb3.toString();
        StringBuilder sb4 = new StringBuilder("tgt=");
        Integer num2 = this.f1197h;
        if (num2 == null || (string2 = num2.toString()) == null) {
            string2 = "-";
        }
        sb4.append(string2);
        String string5 = sb4.toString();
        Boolean bool = this.f1198i;
        return h10.m4367I0(i10.m4763p0(strConcat, string3, strConcat2, strConcat3, strConcat4, strConcat5, string4, string5, "snd=".concat(bool != null ? t93.m9959C(bool.booleanValue()) : "-")), ";", null, null, null, 62);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay0)) {
            return false;
        }
        ay0 ay0Var = (ay0) obj;
        return this.f1190a == ay0Var.f1190a && nz1.m7903b(this.f1191b, ay0Var.f1191b) && this.f1192c == ay0Var.f1192c && this.f1193d == ay0Var.f1193d && this.f1194e == ay0Var.f1194e && this.f1195f == ay0Var.f1195f && nz1.m7903b(this.f1196g, ay0Var.f1196g) && nz1.m7903b(this.f1197h, ay0Var.f1197h) && nz1.m7903b(this.f1198i, ay0Var.f1198i);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f1190a) * 31;
        String str = this.f1191b;
        int iM7626b = n32.m7626b(n32.m7626b(n32.m7626b(n32.m7626b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f1192c), 31, this.f1193d), 31, this.f1194e), 31, this.f1195f);
        Integer num = this.f1196g;
        int iHashCode2 = (iM7626b + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f1197h;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.f1198i;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "FidEnvSnapshot(googleServices=" + this.f1190a + ", agpVersion=" + this.f1191b + ", fidFlag=" + this.f1192c + ", fidRegisterApi=" + this.f1193d + ", defaultFirebaseApp=" + this.f1194e + ", firebaseInitProvider=" + this.f1195f + ", minSdk=" + this.f1196g + ", targetSdk=" + this.f1197h + ", senderMatch=" + this.f1198i + ')';
    }
}
