package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import okhttp3.internal._UtilCommonKt;
import p000.C0522cg;
import p000.i10;
import p000.n32;
import p000.qr2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ConnectionSpec {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: e */
    public static final List f11981e;

    /* JADX INFO: renamed from: f */
    public static final List f11982f;

    /* JADX INFO: renamed from: g */
    public static final ConnectionSpec f11983g;

    /* JADX INFO: renamed from: h */
    public static final ConnectionSpec f11984h;

    /* JADX INFO: renamed from: a */
    public final boolean f11985a;

    /* JADX INFO: renamed from: b */
    public final boolean f11986b;

    /* JADX INFO: renamed from: c */
    public final String[] f11987c;

    /* JADX INFO: renamed from: d */
    public final String[] f11988d;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public boolean f11989a;

        /* JADX INFO: renamed from: b */
        public String[] f11990b;

        /* JADX INFO: renamed from: c */
        public String[] f11991c;

        /* JADX INFO: renamed from: d */
        public boolean f11992d;

        public Builder(boolean z) {
            this.f11989a = z;
        }

        /* JADX INFO: renamed from: a */
        public final ConnectionSpec m8187a() {
            return new ConnectionSpec(this.f11989a, this.f11992d, this.f11990b, this.f11991c);
        }

        /* JADX INFO: renamed from: b */
        public final void m8188b(String... strArr) {
            if (!this.f11989a) {
                C0522cg.m1952l("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f11990b = (String[]) Arrays.copyOf(strArr, strArr.length);
            } else {
                C0522cg.m1952l("At least one cipher suite is required");
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m8189c(CipherSuite... cipherSuiteArr) {
            if (!this.f11989a) {
                C0522cg.m1952l("no cipher suites for cleartext connections");
                return;
            }
            ArrayList arrayList = new ArrayList(cipherSuiteArr.length);
            for (CipherSuite cipherSuite : cipherSuiteArr) {
                arrayList.add(cipherSuite.f11979a);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            m8188b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        /* JADX INFO: renamed from: d */
        public final void m8190d(String... strArr) {
            if (!this.f11989a) {
                C0522cg.m1952l("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f11991c = (String[]) Arrays.copyOf(strArr, strArr.length);
            } else {
                C0522cg.m1952l("At least one TLS version is required");
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m8191e(TlsVersion... tlsVersionArr) {
            if (!this.f11989a) {
                C0522cg.m1952l("no TLS versions for cleartext connections");
                return;
            }
            ArrayList arrayList = new ArrayList(tlsVersionArr.length);
            for (TlsVersion tlsVersion : tlsVersionArr) {
                arrayList.add(tlsVersion.f12186a);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            m8190d((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    static {
        CipherSuite cipherSuite = CipherSuite.f11976q;
        CipherSuite cipherSuite2 = CipherSuite.f11977r;
        CipherSuite cipherSuite3 = CipherSuite.f11978s;
        CipherSuite cipherSuite4 = CipherSuite.f11970k;
        CipherSuite cipherSuite5 = CipherSuite.f11972m;
        CipherSuite cipherSuite6 = CipherSuite.f11971l;
        CipherSuite cipherSuite7 = CipherSuite.f11973n;
        CipherSuite cipherSuite8 = CipherSuite.f11975p;
        CipherSuite cipherSuite9 = CipherSuite.f11974o;
        List listM4763p0 = i10.m4763p0(cipherSuite, cipherSuite2, cipherSuite3, cipherSuite4, cipherSuite5, cipherSuite6, cipherSuite7, cipherSuite8, cipherSuite9);
        f11981e = listM4763p0;
        List listM4763p1 = i10.m4763p0(cipherSuite, cipherSuite2, cipherSuite3, cipherSuite4, cipherSuite5, cipherSuite6, cipherSuite7, cipherSuite8, cipherSuite9, CipherSuite.f11968i, CipherSuite.f11969j, CipherSuite.f11966g, CipherSuite.f11967h, CipherSuite.f11964e, CipherSuite.f11965f, CipherSuite.f11963d);
        f11982f = listM4763p1;
        Builder builder = new Builder(true);
        CipherSuite[] cipherSuiteArr = (CipherSuite[]) listM4763p0.toArray(new CipherSuite[0]);
        builder.m8189c((CipherSuite[]) Arrays.copyOf(cipherSuiteArr, cipherSuiteArr.length));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        builder.m8191e(tlsVersion, tlsVersion2);
        builder.f11992d = true;
        builder.m8187a();
        Builder builder2 = new Builder(true);
        CipherSuite[] cipherSuiteArr2 = (CipherSuite[]) listM4763p1.toArray(new CipherSuite[0]);
        builder2.m8189c((CipherSuite[]) Arrays.copyOf(cipherSuiteArr2, cipherSuiteArr2.length));
        builder2.m8191e(tlsVersion, tlsVersion2);
        builder2.f11992d = true;
        f11983g = builder2.m8187a();
        Builder builder3 = new Builder(true);
        CipherSuite[] cipherSuiteArr3 = (CipherSuite[]) listM4763p1.toArray(new CipherSuite[0]);
        builder3.m8189c((CipherSuite[]) Arrays.copyOf(cipherSuiteArr3, cipherSuiteArr3.length));
        builder3.m8191e(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        builder3.f11992d = true;
        builder3.m8187a();
        f11984h = new Builder(false).m8187a();
    }

    public ConnectionSpec(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.f11985a = z;
        this.f11986b = z2;
        this.f11987c = strArr;
        this.f11988d = strArr2;
    }

    /* JADX INFO: renamed from: a */
    public final void m8184a(SSLSocket sSLSocket, boolean z) {
        String[] enabledProtocols;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        enabledCipherSuites.getClass();
        String[] strArr = this.f11987c;
        if (strArr != null) {
            CipherSuite.Companion.getClass();
            enabledCipherSuites = _UtilCommonKt.m8267l(strArr, enabledCipherSuites, CipherSuite.f11961b);
        }
        String[] strArr2 = this.f11988d;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            enabledProtocols = _UtilCommonKt.m8267l(enabledProtocols2, strArr2, qr2.f14347b);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        CipherSuite.Companion.getClass();
        CipherSuite$Companion$ORDER_BY_NAME$1 cipherSuite$Companion$ORDER_BY_NAME$1 = CipherSuite.f11961b;
        byte[] bArr = _UtilCommonKt.f12192a;
        int length = supportedCipherSuites.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (cipherSuite$Companion$ORDER_BY_NAME$1.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i++;
            }
        }
        if (z && i != -1) {
            String str = supportedCipherSuites[i];
            str.getClass();
            enabledCipherSuites.getClass();
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        Builder builder = new Builder();
        builder.f11989a = this.f11985a;
        builder.f11990b = strArr;
        builder.f11991c = strArr2;
        builder.f11992d = this.f11986b;
        builder.m8188b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        builder.m8190d((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        ConnectionSpec connectionSpecM8187a = builder.m8187a();
        if (connectionSpecM8187a.m8186c() != null) {
            sSLSocket.setEnabledProtocols(connectionSpecM8187a.f11988d);
        }
        if (connectionSpecM8187a.m8185b() != null) {
            sSLSocket.setEnabledCipherSuites(connectionSpecM8187a.f11987c);
        }
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m8185b() {
        String[] strArr = this.f11987c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(CipherSuite.Companion.m8182b(str));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m8186c() {
        String[] strArr = this.f11988d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            TlsVersion.Companion.getClass();
            arrayList.add(TlsVersion.Companion.m8246a(str));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ConnectionSpec)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ConnectionSpec connectionSpec = (ConnectionSpec) obj;
        boolean z = connectionSpec.f11985a;
        boolean z2 = this.f11985a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.f11987c, connectionSpec.f11987c) && Arrays.equals(this.f11988d, connectionSpec.f11988d) && this.f11986b == connectionSpec.f11986b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.f11985a) {
            return 17;
        }
        String[] strArr = this.f11987c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f11988d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f11986b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f11985a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(Objects.toString(m8185b(), "[all enabled]"));
        sb.append(", tlsVersions=");
        sb.append(Objects.toString(m8186c(), "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        return n32.m7637m(sb, this.f11986b, ')');
    }
}
