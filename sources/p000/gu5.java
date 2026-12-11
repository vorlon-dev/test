package p000;

import android.app.Application;
import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gu5 implements nv5 {

    /* JADX INFO: renamed from: U */
    public static volatile gu5 f6144U;

    /* JADX INFO: renamed from: A */
    public final zy5 f6145A;

    /* JADX INFO: renamed from: B */
    public final zx5 f6146B;

    /* JADX INFO: renamed from: C */
    public final dn5 f6147C;

    /* JADX INFO: renamed from: D */
    public final iy5 f6148D;

    /* JADX INFO: renamed from: E */
    public final String f6149E;

    /* JADX INFO: renamed from: F */
    public pr5 f6150F;

    /* JADX INFO: renamed from: G */
    public a16 f6151G;

    /* JADX INFO: renamed from: H */
    public jk5 f6152H;

    /* JADX INFO: renamed from: I */
    public jr5 f6153I;

    /* JADX INFO: renamed from: J */
    public ly5 f6154J;

    /* JADX INFO: renamed from: L */
    public Boolean f6156L;

    /* JADX INFO: renamed from: M */
    public long f6157M;

    /* JADX INFO: renamed from: N */
    public volatile Boolean f6158N;

    /* JADX INFO: renamed from: O */
    public volatile boolean f6159O;

    /* JADX INFO: renamed from: P */
    public int f6160P;

    /* JADX INFO: renamed from: Q */
    public int f6161Q;

    /* JADX INFO: renamed from: S */
    public final long f6163S;

    /* JADX INFO: renamed from: T */
    public final long f6164T;

    /* JADX INFO: renamed from: a */
    public final Context f6165a;

    /* JADX INFO: renamed from: b */
    public final boolean f6166b;

    /* JADX INFO: renamed from: c */
    public final sl4 f6167c;

    /* JADX INFO: renamed from: d */
    public final fh5 f6168d;

    /* JADX INFO: renamed from: e */
    public final bt5 f6169e;

    /* JADX INFO: renamed from: f */
    public final cs5 f6170f;

    /* JADX INFO: renamed from: v */
    public final au5 f6171v;

    /* JADX INFO: renamed from: w */
    public final f26 f6172w;

    /* JADX INFO: renamed from: x */
    public final j46 f6173x;

    /* JADX INFO: renamed from: y */
    public final sr5 f6174y;

    /* JADX INFO: renamed from: z */
    public final jc4 f6175z;

    /* JADX INFO: renamed from: K */
    public boolean f6155K = false;

    /* JADX INFO: renamed from: R */
    public final AtomicInteger f6162R = new AtomicInteger(0);

    public gu5(cw5 cw5Var) {
        Context applicationContext;
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        boolean z = false;
        Context context = cw5Var.f3295a;
        sl4 sl4Var = new sl4(5);
        this.f6167c = sl4Var;
        nz1.f11488z = sl4Var;
        this.f6165a = context;
        this.f6166b = cw5Var.f3299e;
        this.f6158N = cw5Var.f3296b;
        this.f6149E = cw5Var.f3302h;
        boolean z2 = true;
        this.f6159O = true;
        int i = 2;
        if (qy5.f14464b == null && context != null) {
            Object obj = qy5.f14463a;
            synchronized (obj) {
                try {
                    if (qy5.f14464b == null) {
                        synchronized (obj) {
                            try {
                                px5 px5Var = qy5.f14464b;
                                Context applicationContext2 = context.getApplicationContext();
                                if (applicationContext2 == null) {
                                    applicationContext2 = context;
                                }
                                if (px5Var == null || px5Var.f13750a != applicationContext2) {
                                    if (px5Var != null) {
                                        Iterator it = rx5.f15075a.values().iterator();
                                        if (it.hasNext()) {
                                            if (it.next() != null) {
                                                throw new ClassCastException();
                                            }
                                            throw null;
                                        }
                                        xy5.m11429a();
                                    }
                                    qy5.f14464b = new px5(applicationContext2, jd1.m6414T(new dy5(applicationContext2, i)));
                                    qy5.f14465c.incrementAndGet();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f6175z = jc4.f8332b;
        tw5 tw5Var = new tw5(context, null, iw5.f7579a, InterfaceC2596o9.f11668g, ae1.f230c);
        String strConcat = "com.google.android.gms.measurement#".concat(String.valueOf(context.getPackageName()));
        nc4 nc4VarM7717b = nc4.m7717b();
        nc4VarM7717b.f11100d = new kx4(strConcat, new String[0], z);
        tw5Var.m1432b(0, nc4VarM7717b.m7718a());
        AtomicReference atomicReference = ay5.f1213k;
        if (atomicReference.get() == null) {
            try {
                applicationContext = context.getApplicationContext();
            } catch (NullPointerException unused) {
                ay5.m1296b();
                g36.m4014E(Level.WARNING, (Executor) ay5.f1215m.get(), null, "context.getApplicationContext() yielded NullPointerException", new Object[0]);
                applicationContext = null;
            }
            if (applicationContext != null) {
                while (!atomicReference.compareAndSet(null, applicationContext) && atomicReference.get() == null) {
                }
            }
        }
        Long l = cw5Var.f3300f;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            this.f6175z.getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.f6163S = jCurrentTimeMillis;
        Long l2 = cw5Var.f3301g;
        if (l2 != null) {
            jElapsedRealtime = l2.longValue();
        } else {
            this.f6175z.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.f6164T = jElapsedRealtime;
        fh5 fh5Var = new fh5(this);
        fh5Var.f5058d = sl4.f15542c;
        this.f6168d = fh5Var;
        bt5 bt5Var = new bt5(this);
        bt5Var.m7309R();
        this.f6169e = bt5Var;
        cs5 cs5Var = new cs5(this);
        cs5Var.m7309R();
        this.f6170f = cs5Var;
        j46 j46Var = new j46(this);
        j46Var.m7309R();
        this.f6173x = j46Var;
        this.f6174y = new sr5(new f55(11, cw5Var, this));
        this.f6147C = new dn5(this);
        zy5 zy5Var = new zy5(this);
        zy5Var.m11057Q();
        this.f6145A = zy5Var;
        zx5 zx5Var = new zx5(this);
        zx5Var.m11057Q();
        this.f6146B = zx5Var;
        f26 f26Var = new f26(this);
        f26Var.m11057Q();
        this.f6172w = f26Var;
        iy5 iy5Var = new iy5(this);
        iy5Var.m7309R();
        this.f6148D = iy5Var;
        au5 au5Var = new au5(this);
        au5Var.m7309R();
        this.f6171v = au5Var;
        qn5 qn5Var = cw5Var.f3298d;
        if (qn5Var != null && qn5Var.f14274b != 0) {
            z2 = false;
        }
        if (this.f6165a.getApplicationContext() instanceof Application) {
            m4322l(zx5Var);
            if (((gu5) zx5Var.f19021a).f6165a.getApplicationContext() instanceof Application) {
                Application application = (Application) ((gu5) zx5Var.f19021a).f6165a.getApplicationContext();
                if (zx5Var.f20823c == null) {
                    zx5Var.f20823c = new rw0(zx5Var, i);
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(zx5Var.f20823c);
                    application.registerActivityLifecycleCallbacks(zx5Var.f20823c);
                    cs5 cs5Var2 = ((gu5) zx5Var.f19021a).f6170f;
                    m4323m(cs5Var2);
                    cs5Var2.f3244C.m12035a("Registered activity lifecycle callback");
                }
            }
        } else {
            m4323m(cs5Var);
            cs5Var.f3251x.m12035a("Application context is not an Application");
        }
        au5Var.m1249X(new eo3(this, cw5Var, 22, z));
    }

    /* JADX INFO: renamed from: j */
    public static final void m4320j(up5 up5Var) {
        if (up5Var != null) {
            return;
        }
        C0522cg.m1953m("Component not created");
    }

    /* JADX INFO: renamed from: k */
    public static final void m4321k(xj0 xj0Var) {
        if (xj0Var != null) {
            return;
        }
        C0522cg.m1953m("Component not created");
    }

    /* JADX INFO: renamed from: l */
    public static final void m4322l(wq5 wq5Var) {
        if (wq5Var == null) {
            C0522cg.m1953m("Component not created");
        } else {
            if (wq5Var.f18511b) {
                return;
            }
            C0522cg.m1953m("Component not initialized: ".concat(String.valueOf(wq5Var.getClass())));
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m4323m(lv5 lv5Var) {
        if (lv5Var == null) {
            C0522cg.m1953m("Component not created");
        } else {
            if (lv5Var.f10211b) {
                return;
            }
            C0522cg.m1953m("Component not initialized: ".concat(String.valueOf(lv5Var.getClass())));
        }
    }

    /* JADX INFO: renamed from: s */
    public static gu5 m4324s(Context context, qn5 qn5Var, Long l, Long l2) {
        Bundle bundle;
        if (qn5Var != null) {
            Bundle bundle2 = qn5Var.f14276d;
            qn5Var = new qn5(qn5Var.f14273a, qn5Var.f14274b, qn5Var.f14275c, bundle2, null);
        }
        lh0.m7228k(context);
        lh0.m7228k(context.getApplicationContext());
        if (f6144U == null) {
            synchronized (gu5.class) {
                try {
                    if (f6144U == null) {
                        f6144U = new gu5(new cw5(context, qn5Var, l, l2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (qn5Var != null && (bundle = qn5Var.f14276d) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            lh0.m7228k(f6144U);
            f6144U.f6158N = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        lh0.m7228k(f6144U);
        return f6144U;
    }

    @Override // p000.nv5
    /* JADX INFO: renamed from: a */
    public final sl4 mo2080a() {
        return this.f6167c;
    }

    @Override // p000.nv5
    /* JADX INFO: renamed from: b */
    public final cs5 mo2082b() {
        cs5 cs5Var = this.f6170f;
        m4323m(cs5Var);
        return cs5Var;
    }

    @Override // p000.nv5
    /* JADX INFO: renamed from: c */
    public final au5 mo2084c() {
        au5 au5Var = this.f6171v;
        m4323m(au5Var);
        return au5Var;
    }

    @Override // p000.nv5
    /* JADX INFO: renamed from: d */
    public final Context mo2086d() {
        return this.f6165a;
    }

    @Override // p000.nv5
    /* JADX INFO: renamed from: e */
    public final jc4 mo2088e() {
        return this.f6175z;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4325f() {
        return m4326g() == 0;
    }

    /* JADX INFO: renamed from: g */
    public final int m4326g() {
        au5 au5Var = this.f6171v;
        m4323m(au5Var);
        au5Var.mo1242N();
        fh5 fh5Var = this.f6168d;
        if (fh5Var.m3633c0()) {
            return 1;
        }
        m4323m(au5Var);
        au5Var.mo1242N();
        if (!this.f6159O) {
            return 8;
        }
        bt5 bt5Var = this.f6169e;
        m4321k(bt5Var);
        bt5Var.mo1242N();
        Boolean boolValueOf = bt5Var.m1640S().contains("measurement_enabled") ? Boolean.valueOf(bt5Var.m1640S().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        sl4 sl4Var = ((gu5) fh5Var.f19021a).f6167c;
        Boolean boolM3632b0 = fh5Var.m3632b0("firebase_analytics_collection_enabled");
        if (boolM3632b0 != null) {
            return boolM3632b0.booleanValue() ? 0 : 4;
        }
        return (this.f6158N == null || this.f6158N.booleanValue()) ? 0 : 7;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX INFO: renamed from: h */
    public final boolean m4327h() {
        j46 j46Var;
        Context context;
        boolean z = false;
        if (!this.f6155K) {
            C0522cg.m1953m("AppMeasurement is not initialized");
            return false;
        }
        au5 au5Var = this.f6171v;
        m4323m(au5Var);
        au5Var.mo1242N();
        Boolean bool = this.f6156L;
        jc4 jc4Var = this.f6175z;
        if (bool == null || this.f6157M == 0) {
            jc4Var.getClass();
            this.f6157M = SystemClock.elapsedRealtime();
            j46Var = this.f6173x;
            m4321k(j46Var);
            if (j46Var.m6303s0("android.permission.INTERNET") && j46Var.m6303s0("android.permission.ACCESS_NETWORK_STATE")) {
                context = this.f6165a;
                if (cy4.m2831a(context).m11533c() || this.f6168d.m3622R() || (j46.m6248K0(context) && j46.m6257j0(context))) {
                    z = true;
                }
            }
            this.f6156L = Boolean.valueOf(z);
            if (z) {
                this.f6156L = Boolean.valueOf(j46Var.m6281U(m4333r().m6580V()));
            }
        } else if (!bool.booleanValue()) {
            jc4Var.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.f6157M) > 1000) {
                jc4Var.getClass();
                this.f6157M = SystemClock.elapsedRealtime();
                j46Var = this.f6173x;
                m4321k(j46Var);
                if (j46Var.m6303s0("android.permission.INTERNET")) {
                    context = this.f6165a;
                    if (cy4.m2831a(context).m11533c()) {
                        z = true;
                    } else {
                        z = true;
                    }
                }
                this.f6156L = Boolean.valueOf(z);
                if (z) {
                    this.f6156L = Boolean.valueOf(j46Var.m6281U(m4333r().m6580V()));
                }
            }
        }
        return this.f6156L.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX INFO: renamed from: i */
    public final void m4328i(int i, Throwable th, byte[] bArr) {
        cs5 cs5Var;
        cs5 cs5Var2;
        int i2 = i;
        cs5 cs5Var3 = this.f6170f;
        if (i2 == 200 || i2 == 204) {
            if (th == null) {
                bt5 bt5Var = this.f6169e;
                m4321k(bt5Var);
                bt5Var.f1738I.m10124b(true);
                if (bArr != null || bArr.length == 0) {
                    m4323m(cs5Var3);
                    cs5Var3.f3243B.m12035a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    if (TextUtils.isEmpty(strOptString)) {
                        m4323m(cs5Var3);
                        cs5Var3.f3243B.m12035a("Deferred Deep Link is empty.");
                        return;
                    }
                    String strOptString2 = jSONObject.optString("gclid", "");
                    String strOptString3 = jSONObject.optString("gbraid", "");
                    String strOptString4 = jSONObject.optString("gad_source", "");
                    double dOptDouble = jSONObject.optDouble(Constants.TIMESTAMP, 0.0d);
                    Bundle bundle = new Bundle();
                    j46 j46Var = this.f6173x;
                    m4321k(j46Var);
                    gu5 gu5Var = (gu5) j46Var.f19021a;
                    if (TextUtils.isEmpty(strOptString)) {
                        cs5Var2 = cs5Var3;
                    } else {
                        Context context = gu5Var.f6165a;
                        cs5Var2 = cs5Var3;
                        try {
                            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                            if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                                if (!TextUtils.isEmpty(strOptString3)) {
                                    bundle.putString("gbraid", strOptString3);
                                }
                                if (!TextUtils.isEmpty(strOptString4)) {
                                    bundle.putString("gad_source", strOptString4);
                                }
                                bundle.putString("gclid", strOptString2);
                                bundle.putString("_cis", "ddp");
                                this.f6146B.m12098V(TtmlNode.TEXT_EMPHASIS_AUTO, "_cmp", bundle);
                                if (TextUtils.isEmpty(strOptString)) {
                                    return;
                                }
                                try {
                                    SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                                    editorEdit.putString("deeplink", strOptString);
                                    editorEdit.putLong(Constants.TIMESTAMP, Double.doubleToRawLongBits(dOptDouble));
                                    if (editorEdit.commit()) {
                                        Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                        Context context2 = gu5Var.f6165a;
                                        if (Build.VERSION.SDK_INT < 34) {
                                            context2.sendBroadcast(intent);
                                            return;
                                        } else {
                                            context2.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                            return;
                                        }
                                    }
                                    return;
                                } catch (RuntimeException e) {
                                    cs5 cs5Var4 = ((gu5) j46Var.f19021a).f6170f;
                                    m4323m(cs5Var4);
                                    cs5Var4.f3248f.m12036b(e, "Failed to persist Deferred Deep Link. exception");
                                    return;
                                }
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            cs5Var = cs5Var2;
                            m4323m(cs5Var);
                            cs5Var.f3248f.m12036b(e, "Failed to parse the Deferred Deep Link response. exception");
                            return;
                        }
                    }
                    m4323m(cs5Var2);
                    cs5Var = cs5Var2;
                    try {
                        cs5Var.f3251x.m12038d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                        return;
                    } catch (JSONException e3) {
                        e = e3;
                        m4323m(cs5Var);
                        cs5Var.f3248f.m12036b(e, "Failed to parse the Deferred Deep Link response. exception");
                        return;
                    }
                } catch (JSONException e4) {
                    e = e4;
                    cs5Var = cs5Var3;
                }
            }
        } else if (i2 == 304) {
            i2 = 304;
            if (th == null) {
                bt5 bt5Var2 = this.f6169e;
                m4321k(bt5Var2);
                bt5Var2.f1738I.m10124b(true);
                if (bArr != null) {
                }
                m4323m(cs5Var3);
                cs5Var3.f3243B.m12035a("Deferred Deep Link response empty.");
                return;
            }
        }
        m4323m(cs5Var3);
        cs5Var3.f3251x.m12037c(Integer.valueOf(i2), th, "Network Request for Deferred Deep Link failed. response, exception");
    }

    /* JADX INFO: renamed from: n */
    public final sr5 m4329n() {
        return this.f6174y;
    }

    /* JADX INFO: renamed from: o */
    public final pr5 m4330o() {
        m4322l(this.f6150F);
        return this.f6150F;
    }

    /* JADX INFO: renamed from: p */
    public final a16 m4331p() {
        m4322l(this.f6151G);
        return this.f6151G;
    }

    /* JADX INFO: renamed from: q */
    public final jk5 m4332q() {
        m4323m(this.f6152H);
        return this.f6152H;
    }

    /* JADX INFO: renamed from: r */
    public final jr5 m4333r() {
        m4322l(this.f6153I);
        return this.f6153I;
    }
}
