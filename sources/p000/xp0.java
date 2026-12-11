package p000;

import androidx.media3.common.C0104C;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xp0 implements h50, ea0, dk2, InterfaceC3027y4, InterfaceC1286cu, s50, ew0, la4, bl2, q14, eu3 {

    /* JADX INFO: renamed from: b */
    public static final xp0 f19103b = new xp0(1);

    /* JADX INFO: renamed from: c */
    public static final xp0 f19104c = new xp0(2);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ xp0 f19105d = new xp0(3);

    /* JADX INFO: renamed from: e */
    public static final xp0 f19106e = new xp0(4);

    /* JADX INFO: renamed from: f */
    public static final xp0 f19107f = new xp0(5);

    /* JADX INFO: renamed from: v */
    public static final xp0 f19108v = new xp0(7);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19109a;

    public xp0(SSLSession sSLSession) {
        this.f19109a = 19;
        sSLSession.getCipherSuite();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            Certificate certificate = localCertificates[0];
        }
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            if (peerCertificates != null) {
                Certificate certificate2 = peerCertificates[0];
            }
        } catch (SSLPeerUnverifiedException e) {
            py1.f13755d.log(Level.FINE, "Peer cert not available for peerHost=" + sSLSession.getPeerHost(), (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m11357j(xp0 xp0Var) throws GeneralSecurityException {
        if (xp0Var != null) {
            return;
        }
        nl5.m7797e("SecretKeyAccess is required");
    }

    /* JADX INFO: renamed from: k */
    public static /* bridge */ hc5 m11358k(Object obj) {
        aa5 aa5Var = (aa5) obj;
        hc5 hc5Var = aa5Var.zzc;
        if (hc5Var != hc5.f6502f) {
            return hc5Var;
        }
        hc5 hc5VarM4477a = hc5.m4477a();
        aa5Var.zzc = hc5VarM4477a;
        return hc5VarM4477a;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m11359l(int i, a10 a10Var, Object obj) throws pa5 {
        y85 y85Var = (y85) a10Var.f24e;
        int i2 = a10Var.f21b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            a10Var.m31Q(0);
            ((hc5) obj).m4480d(i3 << 3, Long.valueOf(y85Var.mo10856D()));
            return true;
        }
        if (i4 == 1) {
            a10Var.m31Q(1);
            ((hc5) obj).m4480d((i3 << 3) | 1, Long.valueOf(y85Var.mo10857G()));
            return true;
        }
        if (i4 == 2) {
            ((hc5) obj).m4480d((i3 << 3) | 2, a10Var.m86x0());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                nl5.m7799g("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i4 != 5) {
                a34.m130c();
                return false;
            }
            a10Var.m31Q(5);
            ((hc5) obj).m4480d(5 | (i3 << 3), Integer.valueOf(y85Var.mo1470H()));
            return true;
        }
        hc5 hc5VarM4477a = hc5.m4477a();
        int i5 = i3 << 3;
        int i6 = i + 1;
        if (i6 >= 100) {
            nl5.m7799g("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (a10Var.m42b0() != Integer.MAX_VALUE && m11359l(i6, a10Var, hc5VarM4477a)) {
        }
        if ((i5 | 4) != a10Var.f21b) {
            nl5.m7799g("Protocol message end-group tag did not match expected tag.");
            return false;
        }
        if (hc5VarM4477a.f6507e) {
            hc5VarM4477a.f6507e = false;
        }
        ((hc5) obj).m4480d(i5 | 3, hc5VarM4477a);
        return true;
    }

    @Override // p000.bl2
    /* JADX INFO: renamed from: a */
    public String mo1519a(Object obj) {
        Long l = (Long) obj;
        if (l.longValue() < 0) {
            C0522cg.m1952l("Timeout too small");
            return null;
        }
        if (l.longValue() < 100000000) {
            return l + "n";
        }
        if (l.longValue() < 100000000000L) {
            return (l.longValue() / 1000) + "u";
        }
        if (l.longValue() < 100000000000000L) {
            return (l.longValue() / 1000000) + CmcdData.OBJECT_TYPE_MANIFEST;
        }
        if (l.longValue() < 100000000000000000L) {
            return (l.longValue() / C0104C.NANOS_PER_SECOND) + "S";
        }
        if (l.longValue() < 6000000000000000000L) {
            return (l.longValue() / 60000000000L) + "M";
        }
        return (l.longValue() / 3600000000000L) + "H";
    }

    @Override // p000.InterfaceC1286cu
    public byte[] copyFrom(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // p000.q14
    public Object create() {
        return Executors.newCachedThreadPool(kf1.m6757e("grpc-okhttp-%d"));
    }

    @Override // p000.la4
    /* JADX INFO: renamed from: d */
    public ma4 mo7118d(ka4 ka4Var) {
        return new h91(ka4Var.f9051a, ka4Var.f9052b, ka4Var.f9053c, ka4Var.f9054d, ka4Var.f9055e);
    }

    @Override // p000.t50
    /* JADX INFO: renamed from: e */
    public int mo6384e(AbstractC0004a2 abstractC0004a2, int i, Object obj, int i2) {
        abstractC0004a2.mo115V(i);
        return 0;
    }

    @Override // p000.bl2
    /* JADX INFO: renamed from: f */
    public Object mo1520f(String str) {
        jd1.m6443o(str.length() > 0, "empty timeout");
        jd1.m6443o(str.length() <= 9, "bad timeout format");
        long j = Long.parseLong(str.substring(0, str.length() - 1));
        char cCharAt = str.charAt(str.length() - 1);
        if (cCharAt == 'H') {
            return Long.valueOf(TimeUnit.HOURS.toNanos(j));
        }
        if (cCharAt == 'M') {
            return Long.valueOf(TimeUnit.MINUTES.toNanos(j));
        }
        if (cCharAt == 'S') {
            return Long.valueOf(TimeUnit.SECONDS.toNanos(j));
        }
        if (cCharAt == 'u') {
            return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j));
        }
        if (cCharAt == 'm') {
            return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j));
        }
        if (cCharAt == 'n') {
            return Long.valueOf(j);
        }
        throw new IllegalArgumentException("Invalid timeout unit: " + cCharAt);
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: g */
    public boolean mo3128g(kj2 kj2Var) {
        return false;
    }

    @Override // p000.th3
    public Object get() {
        e21.Companion.getClass();
        return ue4.f16938a;
    }

    /* JADX INFO: renamed from: h */
    public long m11360h() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: i */
    public int m11361i(Object obj) {
        switch (this.f19109a) {
            case 20:
                ((p92) obj).getClass();
                break;
            default:
                ((lr2) obj).getClass();
                break;
        }
        return 5;
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public Object mo146p(mj4 mj4Var) {
        Object objMo3310c = mj4Var.mo3310c(new mj3(InterfaceC2966wm.class, Executor.class));
        objMo3310c.getClass();
        return lh0.m7238u((Executor) objMo3310c);
    }

    @Override // p000.q14
    /* JADX INFO: renamed from: u */
    public void mo6397u(Object obj) {
        ((ExecutorService) ((Executor) obj)).shutdown();
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: c */
    public void mo3127c(kj2 kj2Var, boolean z) {
    }

    public /* synthetic */ xp0(int i) {
        this.f19109a = i;
    }

    @Override // p000.eu3
    /* JADX INFO: renamed from: b */
    public void mo3196b(boolean z, int i, int i2, int i3) {
    }

    @Override // p000.eu3
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
