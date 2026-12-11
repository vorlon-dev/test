package okhttp3.internal.tls;

import androidx.webkit.ProxyConfig;
import io.ktor.util.date.GMTDateParser;
import java.io.EOFException;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import okhttp3.internal._HostnamesCommonKt;
import p000.C0522cg;
import p000.mr0;
import p000.n32;
import p000.nz1;
import p000.o74;
import p000.v74;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class OkHostnameVerifier implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public static final OkHostnameVerifier f12677a = new OkHostnameVerifier();

    /* JADX INFO: renamed from: a */
    public static List m8521a(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && nz1.m7903b(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
        } catch (CertificateParsingException unused) {
        }
        return mr0.f10746a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8522b(String str) {
        long j;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            C0522cg.m1951k(vc4.m10662o(length2, "endIndex < beginIndex: ", " < 0"));
            return false;
        }
        if (length2 > str.length()) {
            C0522cg.m1947g(str.length(), n32.m7639o(length2, "endIndex > string.length: ", " > "));
            return false;
        }
        long j2 = 0;
        int i = 0;
        while (i < length2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                j2++;
            } else {
                if (cCharAt < 2048) {
                    j = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    j = 3;
                } else {
                    int i2 = i + 1;
                    char cCharAt2 = i2 < length2 ? str.charAt(i2) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j2++;
                        i = i2;
                    } else {
                        j2 += 4;
                        i += 2;
                    }
                }
                j2 += j;
            }
            i++;
        }
        return length == ((int) j2);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    /* JADX INFO: renamed from: c */
    public static boolean m8523c(String str, X509Certificate x509Certificate) throws EOFException {
        boolean zEquals;
        int length;
        str.getClass();
        if (_HostnamesCommonKt.f12191a.m9609b(str)) {
            String strM8255b = _HostnamesCommonKt.m8255b(str);
            List listM8521a = m8521a(x509Certificate, 7);
            if (!listM8521a.isEmpty()) {
                Iterator it = listM8521a.iterator();
                while (it.hasNext()) {
                    if (nz1.m7903b(strM8255b, _HostnamesCommonKt.m8255b((String) it.next()))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (m8522b(str)) {
            Locale locale = Locale.US;
            locale.getClass();
            str = str.toLowerCase(locale);
            str.getClass();
        }
        List<String> listM8521a2 = m8521a(x509Certificate, 2);
        if (!listM8521a2.isEmpty()) {
            for (String lowerCase : listM8521a2) {
                if (str.length() == 0 || v74.m10604R0(str, ".", false) || v74.m10598L0(str, "..", false) || lowerCase == null || lowerCase.length() == 0 || v74.m10604R0(lowerCase, ".", false) || v74.m10598L0(lowerCase, "..", false)) {
                    zEquals = false;
                } else {
                    String strConcat = !v74.m10598L0(str, ".", false) ? str.concat(".") : str;
                    if (!v74.m10598L0(lowerCase, ".", false)) {
                        lowerCase = lowerCase.concat(".");
                    }
                    if (m8522b(lowerCase)) {
                        Locale locale2 = Locale.US;
                        locale2.getClass();
                        lowerCase = lowerCase.toLowerCase(locale2);
                        lowerCase.getClass();
                    }
                    if (!o74.m7975V0(lowerCase, ProxyConfig.MATCH_ALL_SCHEMES, false)) {
                        zEquals = strConcat.equals(lowerCase);
                    } else if (!v74.m10604R0(lowerCase, "*.", false) || o74.m7983d1(lowerCase, GMTDateParser.ANY, 1, 4) != -1 || strConcat.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                        zEquals = false;
                    } else {
                        String strSubstring = lowerCase.substring(1);
                        if (v74.m10598L0(strConcat, strSubstring, false) && ((length = strConcat.length() - strSubstring.length()) <= 0 || o74.m7988i1(strConcat, length - 1, 4, '.') == -1)) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    }
                }
                if (zEquals) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        str.getClass();
        sSLSession.getClass();
        if (m8522b(str)) {
            try {
                Certificate certificate = sSLSession.getPeerCertificates()[0];
                certificate.getClass();
                return m8523c(str, (X509Certificate) certificate);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
