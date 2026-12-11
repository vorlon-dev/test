package okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import okhttp3.internal._UtilJvmKt;
import p000.C0522cg;
import p000.C2465le;
import p000.bb4;
import p000.gu0;
import p000.j10;
import p000.l91;
import p000.mr0;
import p000.nz1;
import p000.sf1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Handshake {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final TlsVersion f12017a;

    /* JADX INFO: renamed from: b */
    public final CipherSuite f12018b;

    /* JADX INFO: renamed from: c */
    public final List f12019c;

    /* JADX INFO: renamed from: d */
    public final bb4 f12020d;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static Handshake m8202a(SSLSession sSLSession) throws IOException {
            List listM8283k;
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                C0522cg.m1953m("cipherSuite == null");
                return null;
            }
            if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") || cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                gu0.m4318i("cipherSuite == ".concat(cipherSuite));
                return null;
            }
            CipherSuite cipherSuiteM8182b = CipherSuite.Companion.m8182b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                C0522cg.m1953m("tlsVersion == null");
                return null;
            }
            if ("NONE".equals(protocol)) {
                gu0.m4318i("tlsVersion == NONE");
                return null;
            }
            TlsVersion.Companion.getClass();
            TlsVersion tlsVersionM8246a = TlsVersion.Companion.m8246a(protocol);
            try {
                listM8283k = _UtilJvmKt.m8283k(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listM8283k = mr0.f10746a;
            }
            return new Handshake(tlsVersionM8246a, cipherSuiteM8182b, _UtilJvmKt.m8283k(sSLSession.getLocalCertificates()), new sf1(0, listM8283k));
        }
    }

    public Handshake(TlsVersion tlsVersion, CipherSuite cipherSuite, List list, l91 l91Var) {
        this.f12017a = tlsVersion;
        this.f12018b = cipherSuite;
        this.f12019c = list;
        this.f12020d = new bb4(new C2465le(l91Var, 5));
    }

    /* JADX INFO: renamed from: a */
    public final List m8201a() {
        return (List) this.f12020d.getValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Handshake)) {
            return false;
        }
        Handshake handshake = (Handshake) obj;
        return handshake.f12017a == this.f12017a && handshake.f12018b == this.f12018b && nz1.m7903b(handshake.m8201a(), m8201a()) && handshake.f12019c.equals(this.f12019c);
    }

    public final int hashCode() {
        return this.f12019c.hashCode() + ((m8201a().hashCode() + ((this.f12018b.hashCode() + ((this.f12017a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> listM8201a = m8201a();
        ArrayList arrayList = new ArrayList(j10.m6215t0(listM8201a, 10));
        for (Certificate certificate : listM8201a) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                type2.getClass();
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.f12017a);
        sb.append(" cipherSuite=");
        sb.append(this.f12018b);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f12019c;
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                type.getClass();
            }
            arrayList2.add(type);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
