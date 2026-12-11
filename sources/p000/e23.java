package p000;

import android.R;
import java.util.EnumSet;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e23 extends w51 {

    /* JADX INFO: renamed from: m */
    public static final p60 f4033m;

    /* JADX INFO: renamed from: n */
    public static final long f4034n;

    /* JADX INFO: renamed from: o */
    public static final kd1 f4035o;

    /* JADX INFO: renamed from: a */
    public final fg2 f4036a;

    /* JADX INFO: renamed from: e */
    public SSLSocketFactory f4040e;

    /* JADX INFO: renamed from: b */
    public final dl4 f4037b = wx4.f18593d;

    /* JADX INFO: renamed from: c */
    public final kd1 f4038c = f4035o;

    /* JADX INFO: renamed from: d */
    public final kd1 f4039d = new kd1(kf1.f9174q, 20);

    /* JADX INFO: renamed from: f */
    public final p60 f4041f = f4033m;

    /* JADX INFO: renamed from: g */
    public int f4042g = 1;

    /* JADX INFO: renamed from: h */
    public long f4043h = Long.MAX_VALUE;

    /* JADX INFO: renamed from: i */
    public final long f4044i = kf1.f9169l;

    /* JADX INFO: renamed from: j */
    public int f4045j = 65535;

    /* JADX INFO: renamed from: k */
    public int f4046k = 4194304;

    /* JADX INFO: renamed from: l */
    public final int f4047l = Integer.MAX_VALUE;

    static {
        Logger.getLogger(e23.class.getName());
        o60 o60Var = new o60(p60.f13175e);
        o60Var.m7964a(EnumC2852ty.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, EnumC2852ty.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, EnumC2852ty.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, EnumC2852ty.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, EnumC2852ty.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, EnumC2852ty.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256);
        o60Var.m7965b(mf4.TLS_1_2);
        if (!o60Var.f11632a) {
            C0522cg.m1953m("no TLS extensions for cleartext connections");
            return;
        }
        o60Var.f11633b = true;
        f4033m = new p60(o60Var);
        f4034n = 86400000000000000L;
        f4035o = new kd1(new xp0(23), 20);
        EnumSet.of(lf4.f9879a, lf4.f9880b);
    }

    public e23(String str) {
        this.f4036a = new fg2(str, new kl5(this, 20), new r55(this, 20));
    }

    @Override // p000.pf2
    /* JADX INFO: renamed from: b */
    public final void mo3283b() {
        this.f4043h = 30000000000L;
        long jMax = Math.max(30000000000L, 10000000000L);
        this.f4043h = jMax;
        if (jMax >= f4034n) {
            this.f4043h = Long.MAX_VALUE;
        }
    }

    @Override // p000.pf2
    /* JADX INFO: renamed from: c */
    public final void mo3284c() {
        this.f4046k = R.raw.loaderror;
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: d */
    public final pf2 mo3285d() {
        return this.f4036a;
    }
}
