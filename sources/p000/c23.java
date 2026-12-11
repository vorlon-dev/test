package p000;

import androidx.webkit.ProxyConfig;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class c23 implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public static final c23 f1979a = new c23();

    /* JADX INFO: renamed from: b */
    public static final Pattern f1980b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* JADX INFO: renamed from: a */
    public static List m1802a(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.EMPTY_LIST;
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX INFO: renamed from: b */
    public static boolean m1803b(String str, X509Certificate x509Certificate) {
        boolean z;
        boolean z2;
        String str2;
        char[] cArr;
        char c;
        int i;
        char c2;
        boolean z3 = false;
        boolean z4 = true;
        if (f1980b.matcher(str).matches()) {
            List listM1802a = m1802a(x509Certificate, 7);
            int size = listM1802a.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (str.equalsIgnoreCase((String) listM1802a.get(i2))) {
                    return true;
                }
            }
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        char c3 = 2;
        List listM1802a2 = m1802a(x509Certificate, 2);
        int size2 = listM1802a2.size();
        int i3 = 0;
        boolean z5 = false;
        while (i3 < size2) {
            if (m1804c(lowerCase, (String) listM1802a2.get(i3))) {
                return true;
            }
            i3++;
            z5 = true;
        }
        if (!z5) {
            qn0 qn0Var = new qn0(x509Certificate.getSubjectX500Principal());
            qn0Var.f14254c = 0;
            qn0Var.f14255d = 0;
            qn0Var.f14256e = 0;
            qn0Var.f14257f = 0;
            String str3 = qn0Var.f14252a;
            qn0Var.f14258g = str3.toCharArray();
            String strM9304c = qn0Var.m9304c();
            String str4 = null;
            if (strM9304c == null) {
                z = z3;
            } else {
                while (true) {
                    int i4 = qn0Var.f14254c;
                    int i5 = qn0Var.f14253b;
                    if (i4 == i5) {
                        break;
                    }
                    char c4 = qn0Var.f14258g[i4];
                    char c5 = c3;
                    z = z3;
                    if (c4 == '\"') {
                        z2 = z4;
                        int i6 = i4 + 1;
                        qn0Var.f14254c = i6;
                        qn0Var.f14255d = i6;
                        qn0Var.f14256e = i6;
                        while (true) {
                            int i7 = qn0Var.f14254c;
                            if (i7 == i5) {
                                C0522cg.m1953m("Unexpected end of DN: ".concat(str3));
                                return z;
                            }
                            char[] cArr2 = qn0Var.f14258g;
                            char c6 = cArr2[i7];
                            if (c6 == '\"') {
                                qn0Var.f14254c = i7 + 1;
                                while (true) {
                                    int i8 = qn0Var.f14254c;
                                    if (i8 >= i5 || qn0Var.f14258g[i8] != ' ') {
                                        break;
                                    }
                                    qn0Var.f14254c = i8 + 1;
                                }
                                char[] cArr3 = qn0Var.f14258g;
                                int i9 = qn0Var.f14255d;
                                str2 = new String(cArr3, i9, qn0Var.f14256e - i9);
                                break;
                            }
                            int i10 = qn0Var.f14256e;
                            if (c6 == '\\') {
                                cArr2[i10] = qn0Var.m9303b();
                            } else {
                                cArr2[i10] = c6;
                            }
                            qn0Var.f14254c++;
                            qn0Var.f14256e++;
                        }
                    } else if (c4 == '#') {
                        z2 = z4;
                        if (i4 + 4 >= i5) {
                            C0522cg.m1953m("Unexpected end of DN: ".concat(str3));
                            return z;
                        }
                        qn0Var.f14255d = i4;
                        qn0Var.f14254c = i4 + 1;
                        while (true) {
                            int i11 = qn0Var.f14254c;
                            if (i11 == i5 || (c = (cArr = qn0Var.f14258g)[i11]) == '+' || c == ',' || c == ';') {
                                qn0Var.f14256e = i11;
                                break;
                            }
                            if (c == ' ') {
                                qn0Var.f14256e = i11;
                                qn0Var.f14254c = i11 + 1;
                                while (true) {
                                    int i12 = qn0Var.f14254c;
                                    if (i12 >= i5 || qn0Var.f14258g[i12] != ' ') {
                                        break;
                                    }
                                    qn0Var.f14254c = i12 + 1;
                                }
                            } else {
                                if (c >= 'A' && c <= 'F') {
                                    cArr[i11] = (char) (c + ' ');
                                }
                                qn0Var.f14254c = i11 + 1;
                            }
                        }
                        int i13 = qn0Var.f14256e;
                        int i14 = qn0Var.f14255d;
                        int i15 = i13 - i14;
                        if (i15 < 5 || (i15 & 1) == 0) {
                            C0522cg.m1953m("Unexpected end of DN: ".concat(str3));
                            return z;
                        }
                        int i16 = i15 / 2;
                        byte[] bArr = new byte[i16];
                        int i17 = i14 + 1;
                        for (?? r12 = z; r12 < i16; r12++) {
                            bArr[r12] = (byte) qn0Var.m9302a(i17);
                            i17 += 2;
                        }
                        str2 = new String(qn0Var.f14258g, qn0Var.f14255d, i15);
                    } else if (c4 == '+' || c4 == ',' || c4 == ';') {
                        z2 = z4;
                        str2 = "";
                    } else {
                        qn0Var.f14255d = i4;
                        qn0Var.f14256e = i4;
                        while (true) {
                            int i18 = qn0Var.f14254c;
                            char[] cArr4 = qn0Var.f14258g;
                            if (i18 >= i5) {
                                int i19 = qn0Var.f14255d;
                                str2 = new String(cArr4, i19, qn0Var.f14256e - i19);
                                z2 = z4;
                            } else {
                                char c7 = cArr4[i18];
                                if (c7 != ' ') {
                                    if (c7 != ';') {
                                        if (c7 == '\\') {
                                            z2 = z4;
                                            int i20 = qn0Var.f14256e;
                                            qn0Var.f14256e = i20 + 1;
                                            cArr4[i20] = qn0Var.m9303b();
                                            qn0Var.f14254c++;
                                        } else if (c7 != '+' && c7 != ',') {
                                            int i21 = qn0Var.f14256e;
                                            z2 = z4;
                                            qn0Var.f14256e = i21 + 1;
                                            cArr4[i21] = c7;
                                            qn0Var.f14254c = i18 + 1;
                                        }
                                        z4 = z2;
                                    }
                                    z2 = z4;
                                    int i22 = qn0Var.f14255d;
                                    str2 = new String(cArr4, i22, qn0Var.f14256e - i22);
                                } else {
                                    z2 = z4;
                                    int i23 = qn0Var.f14256e;
                                    qn0Var.f14257f = i23;
                                    qn0Var.f14254c = i18 + 1;
                                    qn0Var.f14256e = i23 + 1;
                                    cArr4[i23] = ' ';
                                    while (true) {
                                        i = qn0Var.f14254c;
                                        if (i >= i5) {
                                            break;
                                        }
                                        char[] cArr5 = qn0Var.f14258g;
                                        if (cArr5[i] != ' ') {
                                            break;
                                        }
                                        int i24 = qn0Var.f14256e;
                                        qn0Var.f14256e = i24 + 1;
                                        cArr5[i24] = ' ';
                                        qn0Var.f14254c = i + 1;
                                    }
                                    if (i == i5 || (c2 = qn0Var.f14258g[i]) == ',' || c2 == '+' || c2 == ';') {
                                        char[] cArr6 = qn0Var.f14258g;
                                        int i25 = qn0Var.f14255d;
                                        str2 = new String(cArr6, i25, qn0Var.f14257f - i25);
                                    } else {
                                        z4 = z2;
                                    }
                                }
                            }
                        }
                    }
                    if ("cn".equalsIgnoreCase(strM9304c)) {
                        str4 = str2;
                    } else {
                        int i26 = qn0Var.f14254c;
                        if (i26 < i5) {
                            char c8 = qn0Var.f14258g[i26];
                            if (c8 != ',' && c8 != ';' && c8 != '+') {
                                C0522cg.m1953m("Malformed DN: ".concat(str3));
                                return z;
                            }
                            qn0Var.f14254c = i26 + 1;
                            strM9304c = qn0Var.m9304c();
                            if (strM9304c == null) {
                                C0522cg.m1953m("Malformed DN: ".concat(str3));
                                return z;
                            }
                            c3 = c5;
                            z3 = z;
                            z4 = z2;
                        }
                    }
                }
                z = z3;
            }
            return str4 != null ? m1804c(lowerCase, str4) : z;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1804c(String str, String str2) {
        if (str == null || str.length() == 0 || str.startsWith(".") || str.endsWith("..") || str2 == null || str2.length() == 0 || str2.startsWith(".") || str2.endsWith("..")) {
            return false;
        }
        if (!str.endsWith(".")) {
            str = str.concat(".");
        }
        if (!str2.endsWith(".")) {
            str2 = str2.concat(".");
        }
        String lowerCase = str2.toLowerCase(Locale.US);
        if (!lowerCase.contains(ProxyConfig.MATCH_ALL_SCHEMES)) {
            return str.equals(lowerCase);
        }
        if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
            return false;
        }
        String strSubstring = lowerCase.substring(1);
        if (!str.endsWith(strSubstring)) {
            return false;
        }
        int length = str.length() - strSubstring.length();
        return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return m1803b(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
