package okhttp3;

import java.util.LinkedHashMap;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CipherSuite {
    public static final Companion Companion;

    /* JADX INFO: renamed from: b */
    public static final CipherSuite$Companion$ORDER_BY_NAME$1 f11961b;

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f11962c;

    /* JADX INFO: renamed from: d */
    public static final CipherSuite f11963d;

    /* JADX INFO: renamed from: e */
    public static final CipherSuite f11964e;

    /* JADX INFO: renamed from: f */
    public static final CipherSuite f11965f;

    /* JADX INFO: renamed from: g */
    public static final CipherSuite f11966g;

    /* JADX INFO: renamed from: h */
    public static final CipherSuite f11967h;

    /* JADX INFO: renamed from: i */
    public static final CipherSuite f11968i;

    /* JADX INFO: renamed from: j */
    public static final CipherSuite f11969j;

    /* JADX INFO: renamed from: k */
    public static final CipherSuite f11970k;

    /* JADX INFO: renamed from: l */
    public static final CipherSuite f11971l;

    /* JADX INFO: renamed from: m */
    public static final CipherSuite f11972m;

    /* JADX INFO: renamed from: n */
    public static final CipherSuite f11973n;

    /* JADX INFO: renamed from: o */
    public static final CipherSuite f11974o;

    /* JADX INFO: renamed from: p */
    public static final CipherSuite f11975p;

    /* JADX INFO: renamed from: q */
    public static final CipherSuite f11976q;

    /* JADX INFO: renamed from: r */
    public static final CipherSuite f11977r;

    /* JADX INFO: renamed from: s */
    public static final CipherSuite f11978s;

    /* JADX INFO: renamed from: a */
    public final String f11979a;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static final CipherSuite m8181a(Companion companion, String str) {
            CipherSuite cipherSuite = new CipherSuite(str);
            CipherSuite.f11962c.put(str, cipherSuite);
            return cipherSuite;
        }

        /* JADX INFO: renamed from: b */
        public final synchronized CipherSuite m8182b(String str) {
            CipherSuite cipherSuite;
            String strConcat;
            try {
                str.getClass();
                LinkedHashMap linkedHashMap = CipherSuite.f11962c;
                cipherSuite = (CipherSuite) linkedHashMap.get(str);
                if (cipherSuite == null) {
                    if (v74.m10604R0(str, "TLS_", false)) {
                        strConcat = "SSL_".concat(str.substring(4));
                    } else {
                        strConcat = v74.m10604R0(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
                    }
                    cipherSuite = (CipherSuite) linkedHashMap.get(strConcat);
                    if (cipherSuite == null) {
                        cipherSuite = new CipherSuite(str);
                    }
                    linkedHashMap.put(str, cipherSuite);
                }
            } catch (Throwable th) {
                throw th;
            }
            return cipherSuite;
        }
    }

    static {
        Companion companion = new Companion();
        Companion = companion;
        f11961b = new CipherSuite$Companion$ORDER_BY_NAME$1();
        f11962c = new LinkedHashMap();
        Companion.m8181a(companion, "SSL_RSA_WITH_NULL_MD5");
        Companion.m8181a(companion, "SSL_RSA_WITH_NULL_SHA");
        Companion.m8181a(companion, "SSL_RSA_EXPORT_WITH_RC4_40_MD5");
        Companion.m8181a(companion, "SSL_RSA_WITH_RC4_128_MD5");
        Companion.m8181a(companion, "SSL_RSA_WITH_RC4_128_SHA");
        Companion.m8181a(companion, "SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");
        Companion.m8181a(companion, "SSL_RSA_WITH_DES_CBC_SHA");
        f11963d = Companion.m8181a(companion, "SSL_RSA_WITH_3DES_EDE_CBC_SHA");
        Companion.m8181a(companion, "SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");
        Companion.m8181a(companion, "SSL_DHE_DSS_WITH_DES_CBC_SHA");
        Companion.m8181a(companion, "SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");
        Companion.m8181a(companion, "SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");
        Companion.m8181a(companion, "SSL_DHE_RSA_WITH_DES_CBC_SHA");
        Companion.m8181a(companion, "SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");
        Companion.m8181a(companion, "SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");
        Companion.m8181a(companion, "SSL_DH_anon_WITH_RC4_128_MD5");
        Companion.m8181a(companion, "SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");
        Companion.m8181a(companion, "SSL_DH_anon_WITH_DES_CBC_SHA");
        Companion.m8181a(companion, "SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");
        Companion.m8181a(companion, "TLS_KRB5_WITH_DES_CBC_SHA");
        Companion.m8181a(companion, "TLS_KRB5_WITH_3DES_EDE_CBC_SHA");
        Companion.m8181a(companion, "TLS_KRB5_WITH_RC4_128_SHA");
        Companion.m8181a(companion, "TLS_KRB5_WITH_DES_CBC_MD5");
        Companion.m8181a(companion, "TLS_KRB5_WITH_3DES_EDE_CBC_MD5");
        Companion.m8181a(companion, "TLS_KRB5_WITH_RC4_128_MD5");
        Companion.m8181a(companion, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");
        Companion.m8181a(companion, "TLS_KRB5_EXPORT_WITH_RC4_40_SHA");
        Companion.m8181a(companion, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");
        Companion.m8181a(companion, "TLS_KRB5_EXPORT_WITH_RC4_40_MD5");
        f11964e = Companion.m8181a(companion, "TLS_RSA_WITH_AES_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_DH_anon_WITH_AES_128_CBC_SHA");
        f11965f = Companion.m8181a(companion, "TLS_RSA_WITH_AES_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_DH_anon_WITH_AES_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_RSA_WITH_NULL_SHA256");
        Companion.m8181a(companion, "TLS_RSA_WITH_AES_128_CBC_SHA256");
        Companion.m8181a(companion, "TLS_RSA_WITH_AES_256_CBC_SHA256");
        Companion.m8181a(companion, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256");
        Companion.m8181a(companion, "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256");
        Companion.m8181a(companion, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256");
        Companion.m8181a(companion, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256");
        Companion.m8181a(companion, "TLS_DH_anon_WITH_AES_128_CBC_SHA256");
        Companion.m8181a(companion, "TLS_DH_anon_WITH_AES_256_CBC_SHA256");
        Companion.m8181a(companion, "TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_PSK_WITH_RC4_128_SHA");
        Companion.m8181a(companion, "TLS_PSK_WITH_3DES_EDE_CBC_SHA");
        Companion.m8181a(companion, "TLS_PSK_WITH_AES_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_PSK_WITH_AES_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_RSA_WITH_SEED_CBC_SHA");
        f11966g = Companion.m8181a(companion, "TLS_RSA_WITH_AES_128_GCM_SHA256");
        f11967h = Companion.m8181a(companion, "TLS_RSA_WITH_AES_256_GCM_SHA384");
        Companion.m8181a(companion, "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256");
        Companion.m8181a(companion, "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384");
        Companion.m8181a(companion, "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256");
        Companion.m8181a(companion, "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384");
        Companion.m8181a(companion, "TLS_DH_anon_WITH_AES_128_GCM_SHA256");
        Companion.m8181a(companion, "TLS_DH_anon_WITH_AES_256_GCM_SHA384");
        Companion.m8181a(companion, "TLS_EMPTY_RENEGOTIATION_INFO_SCSV");
        Companion.m8181a(companion, "TLS_FALLBACK_SCSV");
        Companion.m8181a(companion, "TLS_ECDH_ECDSA_WITH_NULL_SHA");
        Companion.m8181a(companion, "TLS_ECDH_ECDSA_WITH_RC4_128_SHA");
        Companion.m8181a(companion, "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDHE_ECDSA_WITH_NULL_SHA");
        Companion.m8181a(companion, "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");
        Companion.m8181a(companion, "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDH_RSA_WITH_NULL_SHA");
        Companion.m8181a(companion, "TLS_ECDH_RSA_WITH_RC4_128_SHA");
        Companion.m8181a(companion, "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDHE_RSA_WITH_NULL_SHA");
        Companion.m8181a(companion, "TLS_ECDHE_RSA_WITH_RC4_128_SHA");
        Companion.m8181a(companion, "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");
        f11968i = Companion.m8181a(companion, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");
        f11969j = Companion.m8181a(companion, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDH_anon_WITH_NULL_SHA");
        Companion.m8181a(companion, "TLS_ECDH_anon_WITH_RC4_128_SHA");
        Companion.m8181a(companion, "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDH_anon_WITH_AES_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDH_anon_WITH_AES_256_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256");
        Companion.m8181a(companion, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384");
        Companion.m8181a(companion, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");
        Companion.m8181a(companion, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");
        Companion.m8181a(companion, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256");
        Companion.m8181a(companion, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384");
        Companion.m8181a(companion, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");
        Companion.m8181a(companion, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");
        f11970k = Companion.m8181a(companion, "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");
        f11971l = Companion.m8181a(companion, "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");
        Companion.m8181a(companion, "TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");
        Companion.m8181a(companion, "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");
        f11972m = Companion.m8181a(companion, "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");
        f11973n = Companion.m8181a(companion, "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384");
        Companion.m8181a(companion, "TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");
        Companion.m8181a(companion, "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");
        Companion.m8181a(companion, "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA");
        Companion.m8181a(companion, "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA");
        f11974o = Companion.m8181a(companion, "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        f11975p = Companion.m8181a(companion, "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256");
        Companion.m8181a(companion, "TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        Companion.m8181a(companion, "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256");
        f11976q = Companion.m8181a(companion, "TLS_AES_128_GCM_SHA256");
        f11977r = Companion.m8181a(companion, "TLS_AES_256_GCM_SHA384");
        f11978s = Companion.m8181a(companion, "TLS_CHACHA20_POLY1305_SHA256");
        Companion.m8181a(companion, "TLS_AES_128_CCM_SHA256");
        Companion.m8181a(companion, "TLS_AES_128_CCM_8_SHA256");
    }

    public CipherSuite(String str) {
        this.f11979a = str;
    }

    public final String toString() {
        return this.f11979a;
    }
}
