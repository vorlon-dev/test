package okhttp3;

import io.ktor.http.auth.HttpAuthHeader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.ba0;
import p000.kh2;
import p000.nh2;
import p000.nz1;
import p000.o74;
import p000.oh2;
import p000.ph2;
import p000.rm3;
import p000.v74;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MediaType {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: e */
    public static final rm3 f12041e = new rm3("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: f */
    public static final rm3 f12042f = new rm3(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a */
    public final String f12043a;

    /* JADX INFO: renamed from: b */
    public final String f12044b;

    /* JADX INFO: renamed from: c */
    public final String f12045c;

    /* JADX INFO: renamed from: d */
    public final String[] f12046d;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static MediaType m8228a(String str) {
            str.getClass();
            ph2 ph2VarM9608a = MediaType.f12041e.m9608a(0, str);
            if (ph2VarM9608a == null) {
                C0522cg.m1952l(ba0.m1371j('\"', "No subtype found for: \"", str));
                return null;
            }
            String str2 = (String) ((nh2) ph2VarM9608a.m8897a()).get(1);
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = ((String) ((nh2) ph2VarM9608a.m8897a()).get(2)).toLowerCase(locale);
            lowerCase2.getClass();
            ArrayList arrayList = new ArrayList();
            int i = ph2VarM9608a.m8898b().f3316b;
            while (true) {
                int i2 = i + 1;
                if (i2 >= str.length()) {
                    return new MediaType(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
                }
                ph2 ph2VarM9608a2 = MediaType.f12042f.m9608a(i2, str);
                if (ph2VarM9608a2 == null) {
                    throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(i2) + "\" for: \"" + str + '\"').toString());
                }
                oh2 oh2Var = ph2VarM9608a2.f13443c;
                kh2 kh2VarM8135b = oh2Var.m8135b(1);
                String str3 = kh2VarM8135b != null ? kh2VarM8135b.f9238a : null;
                if (str3 == null) {
                    i = ph2VarM9608a2.m8898b().f3316b;
                } else {
                    kh2 kh2VarM8135b2 = oh2Var.m8135b(2);
                    String strSubstring = kh2VarM8135b2 != null ? kh2VarM8135b2.f9238a : null;
                    if (strSubstring == null) {
                        kh2 kh2VarM8135b3 = oh2Var.m8135b(3);
                        kh2VarM8135b3.getClass();
                        strSubstring = kh2VarM8135b3.f9238a;
                    } else if (strSubstring.length() > 0 && AbstractC2606oe.m8105u(strSubstring.charAt(0), '\'', false) && o74.m7978Y0(strSubstring, '\'') && strSubstring.length() > 2) {
                        strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                    }
                    arrayList.add(str3);
                    arrayList.add(strSubstring);
                    i = ph2VarM9608a2.m8898b().f3316b;
                }
            }
        }
    }

    public MediaType(String str, String str2, String str3, String[] strArr) {
        str.getClass();
        strArr.getClass();
        this.f12043a = str;
        this.f12044b = str2;
        this.f12045c = str3;
        this.f12046d = strArr;
    }

    /* JADX INFO: renamed from: a */
    public static Charset m8227a(MediaType mediaType) {
        String str;
        String[] strArr = mediaType.f12046d;
        int i = 0;
        int iM11701p = ym4.m11701p(0, strArr.length - 1, 2);
        if (iM11701p < 0) {
            str = null;
            break;
        }
        while (true) {
            if (!v74.m10599M0(strArr[i], HttpAuthHeader.Parameters.Charset, true)) {
                if (i == iM11701p) {
                    str = null;
                    break;
                }
                i += 2;
            } else {
                str = strArr[i + 1];
                break;
            }
        }
        if (str == null) {
            return null;
        }
        try {
            return Charset.forName(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof MediaType) && nz1.m7903b(((MediaType) obj).f12043a, this.f12043a);
    }

    public final int hashCode() {
        return this.f12043a.hashCode();
    }

    public final String toString() {
        return this.f12043a;
    }
}
