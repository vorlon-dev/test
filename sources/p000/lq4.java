package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lq4 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final lq4 f10143a = new lq4();

    /* JADX INFO: renamed from: b */
    public static final tf3 f10144b = new tf3("kotlin.uuid.Uuid", sf3.f15420w);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        iq4 iq4Var = jq4.Companion;
        String strMo3036y = nh0Var.mo3036y();
        iq4Var.getClass();
        strMo3036y.getClass();
        int length = strMo3036y.length();
        jq4 jq4Var = jq4.f8626c;
        int i = 0;
        if (length == 32) {
            long j = 0;
            while (i < 16) {
                long j2 = j << 4;
                char cCharAt = strMo3036y.charAt(i);
                if ((cCharAt >>> '\b') == 0) {
                    long j3 = rg1.f14741b[cCharAt];
                    if (j3 >= 0) {
                        j = j2 | j3;
                        i++;
                    }
                }
                ym4.m11677J(i, strMo3036y, "a hexadecimal digit");
                throw null;
            }
            long j4 = 0;
            for (int i2 = 16; i2 < 32; i2++) {
                long j5 = j4 << 4;
                char cCharAt2 = strMo3036y.charAt(i2);
                if ((cCharAt2 >>> '\b') == 0) {
                    long j6 = rg1.f14741b[cCharAt2];
                    if (j6 >= 0) {
                        j4 = j5 | j6;
                    }
                }
                ym4.m11677J(i2, strMo3036y, "a hexadecimal digit");
                throw null;
            }
            jq4.Companion.getClass();
            return (j == 0 && j4 == 0) ? jq4Var : new jq4(j, j4);
        }
        if (length != 36) {
            StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
            sb.append(strMo3036y.length() <= 64 ? strMo3036y : strMo3036y.substring(0, 64).concat("..."));
            sb.append("\" of length ");
            sb.append(strMo3036y.length());
            throw new IllegalArgumentException(sb.toString());
        }
        long j7 = 0;
        while (i < 8) {
            long j8 = j7 << 4;
            char cCharAt3 = strMo3036y.charAt(i);
            if ((cCharAt3 >>> '\b') == 0) {
                long j9 = rg1.f14741b[cCharAt3];
                if (j9 >= 0) {
                    j7 = j8 | j9;
                    i++;
                }
            }
            ym4.m11677J(i, strMo3036y, "a hexadecimal digit");
            throw null;
        }
        if (strMo3036y.charAt(8) != '-') {
            ym4.m11677J(8, strMo3036y, "'-' (hyphen)");
            throw null;
        }
        long j10 = 0;
        for (int i3 = 9; i3 < 13; i3++) {
            long j11 = j10 << 4;
            char cCharAt4 = strMo3036y.charAt(i3);
            if ((cCharAt4 >>> '\b') == 0) {
                long j12 = rg1.f14741b[cCharAt4];
                if (j12 >= 0) {
                    j10 = j11 | j12;
                }
            }
            ym4.m11677J(i3, strMo3036y, "a hexadecimal digit");
            throw null;
        }
        if (strMo3036y.charAt(13) != '-') {
            ym4.m11677J(13, strMo3036y, "'-' (hyphen)");
            throw null;
        }
        long j13 = 0;
        for (int i4 = 14; i4 < 18; i4++) {
            long j14 = j13 << 4;
            char cCharAt5 = strMo3036y.charAt(i4);
            if ((cCharAt5 >>> '\b') == 0) {
                long j15 = rg1.f14741b[cCharAt5];
                if (j15 >= 0) {
                    j13 = j14 | j15;
                }
            }
            ym4.m11677J(i4, strMo3036y, "a hexadecimal digit");
            throw null;
        }
        if (strMo3036y.charAt(18) != '-') {
            ym4.m11677J(18, strMo3036y, "'-' (hyphen)");
            throw null;
        }
        long j16 = 0;
        for (int i5 = 19; i5 < 23; i5++) {
            long j17 = j16 << 4;
            char cCharAt6 = strMo3036y.charAt(i5);
            if ((cCharAt6 >>> '\b') == 0) {
                long j18 = rg1.f14741b[cCharAt6];
                if (j18 >= 0) {
                    j16 = j17 | j18;
                }
            }
            ym4.m11677J(i5, strMo3036y, "a hexadecimal digit");
            throw null;
        }
        if (strMo3036y.charAt(23) != '-') {
            ym4.m11677J(23, strMo3036y, "'-' (hyphen)");
            throw null;
        }
        long j19 = 0;
        for (int i6 = 24; i6 < 36; i6++) {
            long j20 = j19 << 4;
            char cCharAt7 = strMo3036y.charAt(i6);
            if ((cCharAt7 >>> '\b') == 0) {
                long j21 = rg1.f14741b[cCharAt7];
                if (j21 >= 0) {
                    j19 = j20 | j21;
                }
            }
            ym4.m11677J(i6, strMo3036y, "a hexadecimal digit");
            throw null;
        }
        long j22 = (j7 << 32) | (j10 << 16) | j13;
        long j23 = (j16 << 48) | j19;
        jq4.Companion.getClass();
        return (j22 == 0 && j23 == 0) ? jq4Var : new jq4(j22, j23);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f10144b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        jq4 jq4Var = (jq4) obj;
        jq4Var.getClass();
        tr0Var.mo10120r(jq4Var.toString());
    }
}
