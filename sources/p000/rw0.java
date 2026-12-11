package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.C0618a;
import java.util.ArrayDeque;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rw0 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15049a;

    /* JADX INFO: renamed from: b */
    public final Object f15050b;

    public rw0() {
        this.f15049a = 0;
        this.f15050b = new ArrayDeque(10);
    }

    /* JADX INFO: renamed from: a */
    public void m9680a(Intent intent) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f15050b;
        Bundle bundle = null;
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                String string = extras.getString("google.message_id");
                if (string == null) {
                    string = extras.getString("message_id");
                }
                if (!TextUtils.isEmpty(string)) {
                    if (arrayDeque.contains(string)) {
                        return;
                    } else {
                        arrayDeque.add(string);
                    }
                }
                bundle = extras.getBundle("gcm.n.analytics_data");
            }
        } catch (RuntimeException e) {
            Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e);
        }
        if (bundle == null ? false : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(bundle.getString("google.c.a.e"))) {
            if (bundle != null) {
                if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(bundle.getString("google.c.a.tc"))) {
                    InterfaceC1430f8 interfaceC1430f8 = (InterfaceC1430f8) C0618a.m2196e().m2202c(InterfaceC1430f8.class);
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
                    }
                    if (interfaceC1430f8 != null) {
                        String string2 = bundle.getString("google.c.a.c_id");
                        C1470g8 c1470g8 = (C1470g8) interfaceC1430f8;
                        if (!vl5.f17758c.contains("fcm")) {
                            qp5 qp5Var = c1470g8.f5679a.f2452a;
                            qp5Var.m9313a(new un5(qp5Var, "fcm", "_ln", (Object) string2, true));
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("source", "Firebase");
                        bundle2.putString("medium", "notification");
                        bundle2.putString("campaign", string2);
                        c1470g8.m4070a("fcm", "_cmp", bundle2);
                    } else {
                        Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
                    }
                } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                }
            }
            q65.m9090r(bundle, "_no");
        }
    }

    /* JADX INFO: renamed from: j */
    public void m9681j(tn5 tn5Var, Bundle bundle) {
        zy5 zy5Var;
        gu5 gu5Var;
        Uri uri;
        zx5 zx5Var = (zx5) this.f15050b;
        try {
            try {
                gu5 gu5Var2 = (gu5) zx5Var.f19021a;
                cs5 cs5Var = gu5Var2.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3244C.m12035a("onActivityCreated");
                Intent intent = tn5Var.f16304c;
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null || !data.isHierarchical()) {
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            String string = extras.getString("com.android.vending.referral_url");
                            if (!TextUtils.isEmpty(string)) {
                                data = Uri.parse(string);
                                uri = data;
                            }
                        }
                        uri = null;
                    } else {
                        uri = data;
                    }
                    if (uri != null && uri.isHierarchical()) {
                        gu5.m4321k(gu5Var2.f6173x);
                        String str = j46.m6251R0(intent) ? "gs" : TtmlNode.TEXT_EMPHASIS_AUTO;
                        String queryParameter = uri.getQueryParameter("referrer");
                        boolean z = bundle == null;
                        au5 au5Var = gu5Var2.f6171v;
                        gu5.m4323m(au5Var);
                        au5Var.m1249X(new yq5(this, z, uri, str, queryParameter));
                        gu5Var = (gu5) zx5Var.f19021a;
                    }
                    zy5Var = gu5Var.f6145A;
                }
                gu5Var = (gu5) zx5Var.f19021a;
            } catch (RuntimeException e) {
                cs5 cs5Var2 = ((gu5) zx5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12036b(e, "Throwable caught in onActivityCreated");
            }
            zy5Var = gu5Var.f6145A;
        } finally {
            zy5Var = ((gu5) zx5Var.f19021a).f6145A;
            gu5.m4322l(zy5Var);
            zy5Var.m12125V(tn5Var, bundle);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m9682k(tn5 tn5Var) {
        zy5 zy5Var = ((gu5) ((zx5) this.f15050b).f19021a).f6145A;
        gu5.m4322l(zy5Var);
        synchronized (zy5Var.f20850A) {
            try {
                if (Objects.equals(zy5Var.f20855v, tn5Var)) {
                    zy5Var.f20855v = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((gu5) zy5Var.f19021a).f6168d.m3634d0()) {
            zy5Var.f20854f.remove(Integer.valueOf(tn5Var.f16302a));
        }
    }

    /* JADX INFO: renamed from: l */
    public void m9683l(tn5 tn5Var) {
        gu5 gu5Var = (gu5) ((zx5) this.f15050b).f19021a;
        zy5 zy5Var = gu5Var.f6145A;
        gu5.m4322l(zy5Var);
        synchronized (zy5Var.f20850A) {
            zy5Var.f20859z = false;
            zy5Var.f20856w = true;
        }
        gu5 gu5Var2 = (gu5) zy5Var.f19021a;
        gu5Var2.f6175z.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (gu5Var2.f6168d.m3634d0()) {
            oy5 oy5VarM12128Y = zy5Var.m12128Y(tn5Var);
            zy5Var.f20852d = zy5Var.f20851c;
            zy5Var.f20851c = null;
            au5 au5Var = gu5Var2.f6171v;
            gu5.m4323m(au5Var);
            au5Var.m1249X(new vy5(zy5Var, oy5VarM12128Y, jElapsedRealtime));
        } else {
            zy5Var.f20851c = null;
            au5 au5Var2 = gu5Var2.f6171v;
            gu5.m4323m(au5Var2);
            au5Var2.m1249X(new RunnableC2814sz(zy5Var, jElapsedRealtime));
        }
        f26 f26Var = gu5Var.f6172w;
        gu5.m4322l(f26Var);
        gu5 gu5Var3 = (gu5) f26Var.f19021a;
        gu5Var3.f6175z.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        au5 au5Var3 = gu5Var3.f6171v;
        gu5.m4323m(au5Var3);
        au5Var3.m1249X(new q16(f26Var, jElapsedRealtime2, 1));
    }

    /* JADX INFO: renamed from: m */
    public void m9684m(tn5 tn5Var) {
        gu5 gu5Var = (gu5) ((zx5) this.f15050b).f19021a;
        f26 f26Var = gu5Var.f6172w;
        gu5.m4322l(f26Var);
        gu5 gu5Var2 = (gu5) f26Var.f19021a;
        gu5Var2.f6175z.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        au5 au5Var = gu5Var2.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new q16(f26Var, jElapsedRealtime, 0));
        zy5 zy5Var = gu5Var.f6145A;
        gu5.m4322l(zy5Var);
        Object obj = zy5Var.f20850A;
        synchronized (obj) {
            try {
                zy5Var.f20859z = true;
                if (!Objects.equals(tn5Var, zy5Var.f20855v)) {
                    synchronized (obj) {
                        zy5Var.f20855v = tn5Var;
                        zy5Var.f20856w = false;
                        gu5 gu5Var3 = (gu5) zy5Var.f19021a;
                        if (gu5Var3.f6168d.m3634d0()) {
                            zy5Var.f20857x = null;
                            au5 au5Var2 = gu5Var3.f6171v;
                            gu5.m4323m(au5Var2);
                            au5Var2.m1249X(new ty5(zy5Var, 1));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        gu5 gu5Var4 = (gu5) zy5Var.f19021a;
        if (!gu5Var4.f6168d.m3634d0()) {
            zy5Var.f20851c = zy5Var.f20857x;
            au5 au5Var3 = gu5Var4.f6171v;
            gu5.m4323m(au5Var3);
            au5Var3.m1249X(new ty5(zy5Var, 0));
            return;
        }
        zy5Var.m12126W(tn5Var.f16303b, zy5Var.m12128Y(tn5Var), false);
        dn5 dn5Var = ((gu5) zy5Var.f19021a).f6147C;
        gu5.m4320j(dn5Var);
        gu5 gu5Var5 = (gu5) dn5Var.f19021a;
        gu5Var5.f6175z.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        au5 au5Var4 = gu5Var5.f6171v;
        gu5.m4323m(au5Var4);
        au5Var4.m1249X(new RunnableC2814sz(dn5Var, jElapsedRealtime2));
    }

    /* JADX INFO: renamed from: n */
    public void m9685n(tn5 tn5Var, Bundle bundle) {
        oy5 oy5Var;
        zy5 zy5Var = ((gu5) ((zx5) this.f15050b).f19021a).f6145A;
        gu5.m4322l(zy5Var);
        if (!((gu5) zy5Var.f19021a).f6168d.m3634d0() || bundle == null || (oy5Var = (oy5) zy5Var.f20854f.get(Integer.valueOf(tn5Var.f16302a))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(TtmlNode.ATTR_ID, oy5Var.f13028c);
        bundle2.putString("name", oy5Var.f13026a);
        bundle2.putString("referrer_name", oy5Var.f13027b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f15049a) {
            case 0:
                Intent intent = activity.getIntent();
                if (intent != null) {
                    if (Build.VERSION.SDK_INT > 25) {
                        m9680a(intent);
                    } else {
                        new Handler(Looper.getMainLooper()).post(new tu0(1, this, intent));
                    }
                    break;
                }
                break;
            case 1:
                ((qp5) this.f15050b).m9313a(new io5(this, bundle, activity));
                break;
            default:
                m9681j(tn5.m10077i(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f15049a) {
            case 0:
                break;
            case 1:
                ((qp5) this.f15050b).m9313a(new lp5(this, activity, 4));
                break;
            default:
                m9682k(tn5.m10077i(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.f15049a) {
            case 0:
                break;
            case 1:
                ((qp5) this.f15050b).m9313a(new lp5(this, activity, 2));
                break;
            default:
                m9683l(tn5.m10077i(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.f15049a) {
            case 0:
                break;
            case 1:
                ((qp5) this.f15050b).m9313a(new lp5(this, activity, 1));
                break;
            default:
                m9684m(tn5.m10077i(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f15049a) {
            case 0:
                break;
            case 1:
                mm5 mm5Var = new mm5();
                ((qp5) this.f15050b).m9313a(new io5(this, activity, mm5Var));
                Bundle bundleM7540u = mm5Var.m7540u(50L);
                if (bundleM7540u != null) {
                    bundle.putAll(bundleM7540u);
                }
                break;
            default:
                m9685n(tn5.m10077i(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f15049a) {
            case 1:
                ((qp5) this.f15050b).m9313a(new lp5(this, activity, 0));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f15049a) {
            case 1:
                ((qp5) this.f15050b).m9313a(new lp5(this, activity, 3));
                break;
        }
    }

    public /* synthetic */ rw0(Object obj, int i) {
        this.f15049a = i;
        this.f15050b = obj;
    }

    /* JADX INFO: renamed from: b */
    private final void m9672b(Activity activity) {
    }

    /* JADX INFO: renamed from: c */
    private final void m9673c(Activity activity) {
    }

    /* JADX INFO: renamed from: d */
    private final void m9674d(Activity activity) {
    }

    /* JADX INFO: renamed from: f */
    private final void m9676f(Activity activity) {
    }

    /* JADX INFO: renamed from: g */
    private final void m9677g(Activity activity) {
    }

    /* JADX INFO: renamed from: h */
    private final void m9678h(Activity activity) {
    }

    /* JADX INFO: renamed from: i */
    private final void m9679i(Activity activity) {
    }

    /* JADX INFO: renamed from: e */
    private final void m9675e(Activity activity, Bundle bundle) {
    }
}
