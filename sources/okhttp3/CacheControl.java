package okhttp3;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import okhttp3.internal._UtilCommonKt;
import p000.C0522cg;
import p000.ap0;
import p000.ba0;
import p000.dp0;
import p000.o74;
import p000.q65;
import p000.zo0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CacheControl {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final boolean f11942a;

    /* JADX INFO: renamed from: b */
    public final boolean f11943b;

    /* JADX INFO: renamed from: c */
    public final int f11944c;

    /* JADX INFO: renamed from: d */
    public final int f11945d;

    /* JADX INFO: renamed from: e */
    public final boolean f11946e;

    /* JADX INFO: renamed from: f */
    public final boolean f11947f;

    /* JADX INFO: renamed from: g */
    public final boolean f11948g;

    /* JADX INFO: renamed from: h */
    public final int f11949h;

    /* JADX INFO: renamed from: i */
    public final int f11950i;

    /* JADX INFO: renamed from: j */
    public final boolean f11951j;

    /* JADX INFO: renamed from: k */
    public final boolean f11952k;

    /* JADX INFO: renamed from: l */
    public final boolean f11953l;

    /* JADX INFO: renamed from: m */
    public String f11954m;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX WARN: Code duplicated, block: B:108:0x0064 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:109:0x006a A[EDGE_INSN: B:109:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x004c->B:20:0x005d], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:15:0x0047  */
        /* JADX WARN: Code duplicated, block: B:17:0x004e  */
        /* JADX WARN: Code duplicated, block: B:20:0x005d A[LOOP:2: B:16:0x004c->B:20:0x005d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:54:0x0105  */
        /* JADX WARN: Code duplicated, block: B:56:0x010e  */
        /* JADX WARN: Code duplicated, block: B:58:0x0116  */
        /* JADX WARN: Code duplicated, block: B:59:0x011c  */
        /* JADX WARN: Code duplicated, block: B:61:0x0124  */
        /* JADX WARN: Code duplicated, block: B:63:0x012d  */
        /* JADX WARN: Code duplicated, block: B:65:0x0136  */
        /* JADX WARN: Code duplicated, block: B:66:0x013b  */
        /* JADX WARN: Code duplicated, block: B:68:0x0143  */
        /* JADX WARN: Code duplicated, block: B:69:0x0149  */
        /* JADX WARN: Code duplicated, block: B:71:0x0151  */
        /* JADX WARN: Code duplicated, block: B:72:0x0157  */
        /* JADX WARN: Code duplicated, block: B:74:0x015f  */
        /* JADX WARN: Code duplicated, block: B:75:0x0165  */
        /* JADX WARN: Code duplicated, block: B:77:0x016d  */
        /* JADX WARN: Code duplicated, block: B:78:0x0175  */
        /* JADX WARN: Code duplicated, block: B:80:0x017d  */
        /* JADX WARN: Code duplicated, block: B:81:0x0183  */
        /* JADX WARN: Code duplicated, block: B:83:0x018c  */
        /* JADX WARN: Code duplicated, block: B:84:0x0193  */
        /* JADX WARN: Code duplicated, block: B:86:0x019b  */
        /* JADX WARN: Code duplicated, block: B:87:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:89:0x01aa  */
        /* JADX INFO: renamed from: a */
        public static CacheControl m8179a(Headers headers) {
            int i;
            int length;
            int length2;
            int i2;
            String string;
            String string2;
            Headers headers2 = headers;
            headers2.getClass();
            int size = headers2.size();
            int i3 = 0;
            boolean z = true;
            String str = null;
            boolean z2 = false;
            boolean z3 = false;
            int iM8272q = -1;
            int iM8272q2 = -1;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            int iM8272q3 = -1;
            int iM8272q4 = -1;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            while (i3 < size) {
                String strM8204b = headers2.m8204b(i3);
                String strM8207e = headers2.m8207e(i3);
                if (strM8204b.equalsIgnoreCase(RtspHeaders.CACHE_CONTROL)) {
                    if (str == null) {
                        str = strM8207e;
                    }
                    i = 0;
                    while (i < strM8207e.length()) {
                        length = strM8207e.length();
                        length2 = i;
                        while (true) {
                            if (length2 < length) {
                                i2 = size;
                                length2 = strM8207e.length();
                                break;
                            }
                            i2 = size;
                            if (o74.m7976W0("=,;", strM8207e.charAt(length2))) {
                                break;
                            }
                            length2++;
                            size = i2;
                        }
                        string = o74.m7974G1(strM8207e.substring(i, length2)).toString();
                        if (length2 != strM8207e.length() || strM8207e.charAt(length2) == ',' || strM8207e.charAt(length2) == ';') {
                            i = length2 + 1;
                            string2 = null;
                        } else {
                            int length3 = length2 + 1;
                            byte[] bArr = _UtilCommonKt.f12192a;
                            int length4 = strM8207e.length();
                            while (true) {
                                if (length3 < length4) {
                                    char cCharAt = strM8207e.charAt(length3);
                                    if (cCharAt != ' ' && cCharAt != '\t') {
                                        break;
                                    }
                                    length3++;
                                } else {
                                    length3 = strM8207e.length();
                                    break;
                                }
                            }
                            if (length3 >= strM8207e.length() || strM8207e.charAt(length3) != '\"') {
                                int length5 = strM8207e.length();
                                int length6 = length3;
                                while (true) {
                                    if (length6 >= length5) {
                                        length6 = strM8207e.length();
                                        break;
                                    }
                                    int i4 = length5;
                                    if (o74.m7976W0(",;", strM8207e.charAt(length6))) {
                                        break;
                                    }
                                    length6++;
                                    length5 = i4;
                                }
                                int i5 = length6;
                                string2 = o74.m7974G1(strM8207e.substring(length3, length6)).toString();
                                i = i5;
                            } else {
                                int i6 = length3 + 1;
                                int iM7983d1 = o74.m7983d1(strM8207e, '\"', i6, 4);
                                string2 = strM8207e.substring(i6, iM7983d1);
                                i = iM7983d1 + 1;
                            }
                        }
                        if (io.ktor.client.utils.CacheControl.NO_CACHE.equalsIgnoreCase(string)) {
                            z2 = true;
                        } else if (io.ktor.client.utils.CacheControl.NO_STORE.equalsIgnoreCase(string)) {
                            z3 = true;
                        } else if (io.ktor.client.utils.CacheControl.MAX_AGE.equalsIgnoreCase(string)) {
                            iM8272q = _UtilCommonKt.m8272q(-1, string2);
                        } else if (io.ktor.client.utils.CacheControl.S_MAX_AGE.equalsIgnoreCase(string)) {
                            iM8272q2 = _UtilCommonKt.m8272q(-1, string2);
                        } else if (io.ktor.client.utils.CacheControl.PRIVATE.equalsIgnoreCase(string)) {
                            z4 = true;
                        } else if (io.ktor.client.utils.CacheControl.PUBLIC.equalsIgnoreCase(string)) {
                            z5 = true;
                        } else if (io.ktor.client.utils.CacheControl.MUST_REVALIDATE.equalsIgnoreCase(string)) {
                            z6 = true;
                        } else if (io.ktor.client.utils.CacheControl.MAX_STALE.equalsIgnoreCase(string)) {
                            iM8272q3 = _UtilCommonKt.m8272q(Integer.MAX_VALUE, string2);
                        } else if (io.ktor.client.utils.CacheControl.MIN_FRESH.equalsIgnoreCase(string)) {
                            iM8272q4 = _UtilCommonKt.m8272q(-1, string2);
                        } else if (io.ktor.client.utils.CacheControl.ONLY_IF_CACHED.equalsIgnoreCase(string)) {
                            z7 = true;
                        } else if (io.ktor.client.utils.CacheControl.NO_TRANSFORM.equalsIgnoreCase(string)) {
                            z8 = true;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z9 = true;
                        }
                        size = i2;
                    }
                    i3++;
                    headers2 = headers;
                    size = size;
                } else {
                    if (strM8204b.equalsIgnoreCase("Pragma")) {
                    }
                    i3++;
                    headers2 = headers;
                    size = size;
                }
                z = false;
                i = 0;
                while (i < strM8207e.length()) {
                    length = strM8207e.length();
                    length2 = i;
                    while (true) {
                        if (length2 < length) {
                            i2 = size;
                            length2 = strM8207e.length();
                            break;
                        }
                        i2 = size;
                        if (o74.m7976W0("=,;", strM8207e.charAt(length2))) {
                            break;
                            break;
                        }
                        length2++;
                        size = i2;
                    }
                    string = o74.m7974G1(strM8207e.substring(i, length2)).toString();
                    if (length2 != strM8207e.length()) {
                        i = length2 + 1;
                        string2 = null;
                    } else {
                        i = length2 + 1;
                        string2 = null;
                    }
                    if (io.ktor.client.utils.CacheControl.NO_CACHE.equalsIgnoreCase(string)) {
                        z2 = true;
                    } else if (io.ktor.client.utils.CacheControl.NO_STORE.equalsIgnoreCase(string)) {
                        z3 = true;
                    } else if (io.ktor.client.utils.CacheControl.MAX_AGE.equalsIgnoreCase(string)) {
                        iM8272q = _UtilCommonKt.m8272q(-1, string2);
                    } else if (io.ktor.client.utils.CacheControl.S_MAX_AGE.equalsIgnoreCase(string)) {
                        iM8272q2 = _UtilCommonKt.m8272q(-1, string2);
                    } else if (io.ktor.client.utils.CacheControl.PRIVATE.equalsIgnoreCase(string)) {
                        z4 = true;
                    } else if (io.ktor.client.utils.CacheControl.PUBLIC.equalsIgnoreCase(string)) {
                        z5 = true;
                    } else if (io.ktor.client.utils.CacheControl.MUST_REVALIDATE.equalsIgnoreCase(string)) {
                        z6 = true;
                    } else if (io.ktor.client.utils.CacheControl.MAX_STALE.equalsIgnoreCase(string)) {
                        iM8272q3 = _UtilCommonKt.m8272q(Integer.MAX_VALUE, string2);
                    } else if (io.ktor.client.utils.CacheControl.MIN_FRESH.equalsIgnoreCase(string)) {
                        iM8272q4 = _UtilCommonKt.m8272q(-1, string2);
                    } else if (io.ktor.client.utils.CacheControl.ONLY_IF_CACHED.equalsIgnoreCase(string)) {
                        z7 = true;
                    } else if (io.ktor.client.utils.CacheControl.NO_TRANSFORM.equalsIgnoreCase(string)) {
                        z8 = true;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z9 = true;
                    }
                    size = i2;
                }
                i3++;
                headers2 = headers;
                size = size;
            }
            return new CacheControl(z2, z3, iM8272q, iM8272q2, z4, z5, z6, iM8272q3, iM8272q4, z7, z8, z9, !z ? null : str);
        }
    }

    static {
        zo0 zo0Var = ap0.Companion;
        dp0 dp0Var = dp0.SECONDS;
        long jM1205h = ap0.m1205h(q65.m9061A(Integer.MAX_VALUE, dp0Var), dp0Var);
        if (jM1205h >= 0) {
            return;
        }
        C0522cg.m1951k(ba0.m1372k(jM1205h, "maxStale < 0: "));
    }

    public CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.f11942a = z;
        this.f11943b = z2;
        this.f11944c = i;
        this.f11945d = i2;
        this.f11946e = z3;
        this.f11947f = z4;
        this.f11948g = z5;
        this.f11949h = i3;
        this.f11950i = i4;
        this.f11951j = z6;
        this.f11952k = z7;
        this.f11953l = z8;
        this.f11954m = str;
    }

    public final String toString() {
        String str = this.f11954m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f11942a) {
            sb.append("no-cache, ");
        }
        if (this.f11943b) {
            sb.append("no-store, ");
        }
        int i = this.f11944c;
        if (i != -1) {
            sb.append("max-age=");
            sb.append(i);
            sb.append(", ");
        }
        int i2 = this.f11945d;
        if (i2 != -1) {
            sb.append("s-maxage=");
            sb.append(i2);
            sb.append(", ");
        }
        if (this.f11946e) {
            sb.append("private, ");
        }
        if (this.f11947f) {
            sb.append("public, ");
        }
        if (this.f11948g) {
            sb.append("must-revalidate, ");
        }
        int i3 = this.f11949h;
        if (i3 != -1) {
            sb.append("max-stale=");
            sb.append(i3);
            sb.append(", ");
        }
        int i4 = this.f11950i;
        if (i4 != -1) {
            sb.append("min-fresh=");
            sb.append(i4);
            sb.append(", ");
        }
        if (this.f11951j) {
            sb.append("only-if-cached, ");
        }
        if (this.f11952k) {
            sb.append("no-transform, ");
        }
        if (this.f11953l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length()).getClass();
        String string = sb.toString();
        this.f11954m = string;
        return string;
    }
}
