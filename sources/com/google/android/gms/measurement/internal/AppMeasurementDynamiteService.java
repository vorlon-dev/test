package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p000.C0522cg;
import p000.C1478ge;
import p000.RunnableC2679q;
import p000.an5;
import p000.au5;
import p000.cs5;
import p000.cu5;
import p000.dn5;
import p000.eo3;
import p000.f36;
import p000.gu5;
import p000.iy5;
import p000.j46;
import p000.jf4;
import p000.jr5;
import p000.js5;
import p000.lh0;
import p000.my5;
import p000.nw5;
import p000.o13;
import p000.oy5;
import p000.pk5;
import p000.pm5;
import p000.pn5;
import p000.pw5;
import p000.qn5;
import p000.rk5;
import p000.rw0;
import p000.sl4;
import p000.sw5;
import p000.t46;
import p000.tm5;
import p000.tn5;
import p000.tq5;
import p000.vk0;
import p000.wm5;
import p000.wx4;
import p000.x26;
import p000.xx5;
import p000.yn1;
import p000.yq5;
import p000.zr5;
import p000.zv5;
import p000.zx5;
import p000.zy5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementDynamiteService extends pm5 {

    /* JADX INFO: renamed from: a */
    public gu5 f2453a;

    /* JADX INFO: renamed from: b */
    public final C1478ge f2454b;

    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        this.f2453a = null;
        this.f2454b = new C1478ge(0);
    }

    @Override // p000.qm5
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        m2052c();
        dn5 dn5Var = this.f2453a.f6147C;
        gu5.m4320j(dn5Var);
        dn5Var.m3134P(j, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m2052c() {
        if (this.f2453a != null) {
            return;
        }
        C0522cg.m1953m("Attempting to perform action before initialize.");
    }

    @Override // p000.qm5
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m12105c0(str, str2, bundle);
    }

    @Override // p000.qm5
    public void clearMeasurementEnabled(long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m11056P();
        au5 au5Var = ((gu5) zx5Var.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new eo3(zx5Var, null, 27, false));
    }

    @Override // p000.qm5
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        m2052c();
        dn5 dn5Var = this.f2453a.f6147C;
        gu5.m4320j(dn5Var);
        dn5Var.m3135Q(j, str);
    }

    @Override // p000.qm5
    public void generateEventId(tm5 tm5Var) throws RemoteException {
        m2052c();
        j46 j46Var = this.f2453a.f6173x;
        gu5.m4321k(j46Var);
        long jM6274N0 = j46Var.m6274N0();
        m2052c();
        j46 j46Var2 = this.f2453a.f6173x;
        gu5.m4321k(j46Var2);
        j46Var2.m6267D0(tm5Var, jM6274N0);
    }

    @Override // p000.qm5
    public void getAppInstanceId(tm5 tm5Var) throws RemoteException {
        m2052c();
        au5 au5Var = this.f2453a.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new cu5(this, tm5Var, 0));
    }

    @Override // p000.qm5
    public void getCachedAppInstanceId(tm5 tm5Var) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        m2053u((String) zx5Var.f20827v.get(), tm5Var);
    }

    @Override // p000.qm5
    public void getConditionalUserProperties(String str, String str2, tm5 tm5Var) throws RemoteException {
        m2052c();
        au5 au5Var = this.f2453a.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new RunnableC2679q(this, tm5Var, str, str2, 11));
    }

    @Override // p000.qm5
    public void getCurrentScreenClass(tm5 tm5Var) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zy5 zy5Var = ((gu5) zx5Var.f19021a).f6145A;
        gu5.m4322l(zy5Var);
        oy5 oy5Var = zy5Var.f20851c;
        m2053u(oy5Var != null ? oy5Var.f13027b : null, tm5Var);
    }

    @Override // p000.qm5
    public void getCurrentScreenName(tm5 tm5Var) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zy5 zy5Var = ((gu5) zx5Var.f19021a).f6145A;
        gu5.m4322l(zy5Var);
        oy5 oy5Var = zy5Var.f20851c;
        m2053u(oy5Var != null ? oy5Var.f13026a : null, tm5Var);
    }

    @Override // p000.qm5
    public void getGmpAppId(tm5 tm5Var) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        m2053u(zx5Var.m12106d0(), tm5Var);
    }

    @Override // p000.qm5
    public void getMaxUserProperties(String str, tm5 tm5Var) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        lh0.m7225h(str);
        ((gu5) zx5Var.f19021a).getClass();
        m2052c();
        j46 j46Var = this.f2453a.f6173x;
        gu5.m4321k(j46Var);
        j46Var.m6268E0(tm5Var, 25);
    }

    @Override // p000.qm5
    public void getSessionId(tm5 tm5Var) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        au5 au5Var = ((gu5) zx5Var.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new eo3(zx5Var, tm5Var));
    }

    @Override // p000.qm5
    public void getTestFlag(tm5 tm5Var, int i) throws RemoteException {
        m2052c();
        if (i == 0) {
            j46 j46Var = this.f2453a.f6173x;
            gu5.m4321k(j46Var);
            zx5 zx5Var = this.f2453a.f6146B;
            gu5.m4322l(zx5Var);
            AtomicReference atomicReference = new AtomicReference();
            au5 au5Var = ((gu5) zx5Var.f19021a).f6171v;
            gu5.m4323m(au5Var);
            j46Var.m6266C0((String) au5Var.m1250Y(atomicReference, 15000L, "String test flag value", new pw5(zx5Var, atomicReference, 1)), tm5Var);
            return;
        }
        if (i == 1) {
            j46 j46Var2 = this.f2453a.f6173x;
            gu5.m4321k(j46Var2);
            zx5 zx5Var2 = this.f2453a.f6146B;
            gu5.m4322l(zx5Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            au5 au5Var2 = ((gu5) zx5Var2.f19021a).f6171v;
            gu5.m4323m(au5Var2);
            j46Var2.m6267D0(tm5Var, ((Long) au5Var2.m1250Y(atomicReference2, 15000L, "long test flag value", new pw5(zx5Var2, atomicReference2, 2))).longValue());
            return;
        }
        if (i == 2) {
            j46 j46Var3 = this.f2453a.f6173x;
            gu5.m4321k(j46Var3);
            zx5 zx5Var3 = this.f2453a.f6146B;
            gu5.m4322l(zx5Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            au5 au5Var3 = ((gu5) zx5Var3.f19021a).f6171v;
            gu5.m4323m(au5Var3);
            double dDoubleValue = ((Double) au5Var3.m1250Y(atomicReference3, 15000L, "double test flag value", new pw5(zx5Var3, atomicReference3, 4))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                tm5Var.mo7538J(bundle);
                return;
            } catch (RemoteException e) {
                cs5 cs5Var = ((gu5) j46Var3.f19021a).f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12036b(e, "Error returning double value to wrapper");
                return;
            }
        }
        if (i == 3) {
            j46 j46Var4 = this.f2453a.f6173x;
            gu5.m4321k(j46Var4);
            zx5 zx5Var4 = this.f2453a.f6146B;
            gu5.m4322l(zx5Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            au5 au5Var4 = ((gu5) zx5Var4.f19021a).f6171v;
            gu5.m4323m(au5Var4);
            j46Var4.m6268E0(tm5Var, ((Integer) au5Var4.m1250Y(atomicReference4, 15000L, "int test flag value", new pw5(zx5Var4, atomicReference4, 3))).intValue());
            return;
        }
        if (i != 4) {
            return;
        }
        j46 j46Var5 = this.f2453a.f6173x;
        gu5.m4321k(j46Var5);
        zx5 zx5Var5 = this.f2453a.f6146B;
        gu5.m4322l(zx5Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        au5 au5Var5 = ((gu5) zx5Var5.f19021a).f6171v;
        gu5.m4323m(au5Var5);
        j46Var5.m6270G0(tm5Var, ((Boolean) au5Var5.m1250Y(atomicReference5, 15000L, "boolean test flag value", new pw5(zx5Var5, atomicReference5, 0))).booleanValue());
    }

    @Override // p000.qm5
    public void getUserProperties(String str, String str2, boolean z, tm5 tm5Var) throws RemoteException {
        m2052c();
        au5 au5Var = this.f2453a.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new yq5(this, tm5Var, str, str2, z));
    }

    @Override // p000.qm5
    public void initForTests(Map map) throws RemoteException {
        m2052c();
    }

    @Override // p000.qm5
    public void initialize(yn1 yn1Var, qn5 qn5Var, long j) throws RemoteException {
        gu5 gu5Var = this.f2453a;
        if (gu5Var == null) {
            Context context = (Context) o13.m7943U(yn1Var);
            lh0.m7228k(context);
            this.f2453a = gu5.m4324s(context, qn5Var, Long.valueOf(j), null);
        } else {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12035a("Attempting to initialize multiple times");
        }
    }

    @Override // p000.qm5
    public void initializeWithElapsedTime(yn1 yn1Var, qn5 qn5Var, long j, long j2) {
        gu5 gu5Var = this.f2453a;
        if (gu5Var == null) {
            Context context = (Context) o13.m7943U(yn1Var);
            lh0.m7228k(context);
            this.f2453a = gu5.m4324s(context, qn5Var, Long.valueOf(j), Long.valueOf(j2));
        } else {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12035a("Attempting to initialize multiple times");
        }
    }

    @Override // p000.qm5
    public void isDataCollectionEnabled(tm5 tm5Var) throws RemoteException {
        m2052c();
        au5 au5Var = this.f2453a.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new cu5(this, tm5Var, 1));
    }

    @Override // p000.qm5
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m12096T(str, str2, bundle, z, z2, j, 0L);
    }

    @Override // p000.qm5
    public void logEventAndBundle(String str, String str2, Bundle bundle, tm5 tm5Var, long j) throws RemoteException {
        m2052c();
        lh0.m7225h(str2);
        String str3 = true != this.f2453a.f6168d.m3630Z(null, tq5.f16406f1) ? "app" : TtmlNode.TEXT_EMPHASIS_AUTO;
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", str3);
        rk5 rk5Var = new rk5(str2, new pk5(bundle), str3, j, 0L);
        au5 au5Var = this.f2453a.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new RunnableC2679q(this, tm5Var, rk5Var, str, 6));
    }

    @Override // p000.qm5
    public void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m12096T(str, str2, bundle, z, z2, j, j2);
    }

    @Override // p000.qm5
    public void logHealthData(int i, String str, yn1 yn1Var, yn1 yn1Var2, yn1 yn1Var3) throws RemoteException {
        m2052c();
        Object objM7943U = yn1Var == null ? null : o13.m7943U(yn1Var);
        Object objM7943U2 = yn1Var2 == null ? null : o13.m7943U(yn1Var2);
        Object objM7943U3 = yn1Var3 != null ? o13.m7943U(yn1Var3) : null;
        cs5 cs5Var = this.f2453a.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.m2785X(i, true, false, str, objM7943U, objM7943U2, objM7943U3);
    }

    @Override // p000.qm5
    public void onActivityCreated(yn1 yn1Var, Bundle bundle, long j) throws RemoteException {
        m2052c();
        Activity activity = (Activity) o13.m7943U(yn1Var);
        lh0.m7228k(activity);
        onActivityCreatedByScionActivityInfo(tn5.m10077i(activity), bundle, j);
    }

    @Override // p000.qm5
    public void onActivityCreatedByScionActivityInfo(tn5 tn5Var, Bundle bundle, long j) {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        rw0 rw0Var = zx5Var.f20823c;
        if (rw0Var != null) {
            zx5 zx5Var2 = this.f2453a.f6146B;
            gu5.m4322l(zx5Var2);
            zx5Var2.m12110h0();
            rw0Var.m9681j(tn5Var, bundle);
        }
    }

    @Override // p000.qm5
    public void onActivityDestroyed(yn1 yn1Var, long j) throws RemoteException {
        m2052c();
        Activity activity = (Activity) o13.m7943U(yn1Var);
        lh0.m7228k(activity);
        onActivityDestroyedByScionActivityInfo(tn5.m10077i(activity), j);
    }

    @Override // p000.qm5
    public void onActivityDestroyedByScionActivityInfo(tn5 tn5Var, long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        rw0 rw0Var = zx5Var.f20823c;
        if (rw0Var != null) {
            zx5 zx5Var2 = this.f2453a.f6146B;
            gu5.m4322l(zx5Var2);
            zx5Var2.m12110h0();
            rw0Var.m9682k(tn5Var);
        }
    }

    @Override // p000.qm5
    public void onActivityPaused(yn1 yn1Var, long j) throws RemoteException {
        m2052c();
        Activity activity = (Activity) o13.m7943U(yn1Var);
        lh0.m7228k(activity);
        onActivityPausedByScionActivityInfo(tn5.m10077i(activity), j);
    }

    @Override // p000.qm5
    public void onActivityPausedByScionActivityInfo(tn5 tn5Var, long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        rw0 rw0Var = zx5Var.f20823c;
        if (rw0Var != null) {
            zx5 zx5Var2 = this.f2453a.f6146B;
            gu5.m4322l(zx5Var2);
            zx5Var2.m12110h0();
            rw0Var.m9683l(tn5Var);
        }
    }

    @Override // p000.qm5
    public void onActivityResumed(yn1 yn1Var, long j) throws RemoteException {
        m2052c();
        Activity activity = (Activity) o13.m7943U(yn1Var);
        lh0.m7228k(activity);
        onActivityResumedByScionActivityInfo(tn5.m10077i(activity), j);
    }

    @Override // p000.qm5
    public void onActivityResumedByScionActivityInfo(tn5 tn5Var, long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        rw0 rw0Var = zx5Var.f20823c;
        if (rw0Var != null) {
            zx5 zx5Var2 = this.f2453a.f6146B;
            gu5.m4322l(zx5Var2);
            zx5Var2.m12110h0();
            rw0Var.m9684m(tn5Var);
        }
    }

    @Override // p000.qm5
    public void onActivitySaveInstanceState(yn1 yn1Var, tm5 tm5Var, long j) throws RemoteException {
        m2052c();
        Activity activity = (Activity) o13.m7943U(yn1Var);
        lh0.m7228k(activity);
        onActivitySaveInstanceStateByScionActivityInfo(tn5.m10077i(activity), tm5Var, j);
    }

    @Override // p000.qm5
    public void onActivitySaveInstanceStateByScionActivityInfo(tn5 tn5Var, tm5 tm5Var, long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        rw0 rw0Var = zx5Var.f20823c;
        Bundle bundle = new Bundle();
        if (rw0Var != null) {
            zx5 zx5Var2 = this.f2453a.f6146B;
            gu5.m4322l(zx5Var2);
            zx5Var2.m12110h0();
            rw0Var.m9685n(tn5Var, bundle);
        }
        try {
            tm5Var.mo7538J(bundle);
        } catch (RemoteException e) {
            cs5 cs5Var = this.f2453a.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(e, "Error returning bundle value to wrapper");
        }
    }

    @Override // p000.qm5
    public void onActivityStarted(yn1 yn1Var, long j) throws RemoteException {
        m2052c();
        Activity activity = (Activity) o13.m7943U(yn1Var);
        lh0.m7228k(activity);
        onActivityStartedByScionActivityInfo(tn5.m10077i(activity), j);
    }

    @Override // p000.qm5
    public void onActivityStartedByScionActivityInfo(tn5 tn5Var, long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        if (zx5Var.f20823c != null) {
            zx5 zx5Var2 = this.f2453a.f6146B;
            gu5.m4322l(zx5Var2);
            zx5Var2.m12110h0();
        }
    }

    @Override // p000.qm5
    public void onActivityStopped(yn1 yn1Var, long j) throws RemoteException {
        m2052c();
        Activity activity = (Activity) o13.m7943U(yn1Var);
        lh0.m7228k(activity);
        onActivityStoppedByScionActivityInfo(tn5.m10077i(activity), j);
    }

    @Override // p000.qm5
    public void onActivityStoppedByScionActivityInfo(tn5 tn5Var, long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        if (zx5Var.f20823c != null) {
            zx5 zx5Var2 = this.f2453a.f6146B;
            gu5.m4322l(zx5Var2);
            zx5Var2.m12110h0();
        }
    }

    @Override // p000.qm5
    public void performAction(Bundle bundle, tm5 tm5Var, long j) throws RemoteException {
        m2052c();
        tm5Var.mo7538J(null);
    }

    @Override // p000.qm5
    public void registerOnMeasurementEventListener(an5 an5Var) throws RemoteException {
        Object t46Var;
        m2052c();
        C1478ge c1478ge = this.f2454b;
        synchronized (c1478ge) {
            try {
                t46Var = (zv5) c1478ge.get(Integer.valueOf(an5Var.zzf()));
                if (t46Var == null) {
                    t46Var = new t46(this, an5Var);
                    c1478ge.put(Integer.valueOf(an5Var.zzf()), t46Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m11056P();
        if (zx5Var.f20825e.add(t46Var)) {
            return;
        }
        cs5 cs5Var = ((gu5) zx5Var.f19021a).f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3251x.m12035a("OnEventListener already registered");
    }

    @Override // p000.qm5
    @Deprecated
    public void resetAnalyticsData(long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.f20827v.set(null);
        au5 au5Var = ((gu5) zx5Var.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new nw5(zx5Var, j, 1));
    }

    @Override // p000.qm5
    public void resetAnalyticsDataWithElapsedTime(long j, long j2) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.f20827v.set(null);
        au5 au5Var = ((gu5) zx5Var.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new nw5(zx5Var, j, 1));
    }

    @Override // p000.qm5
    public void retrieveAndUploadBatches(wm5 wm5Var) {
        my5 my5Var;
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m11056P();
        gu5 gu5Var = (gu5) zx5Var.f19021a;
        au5 au5Var = gu5Var.f6171v;
        gu5.m4323m(au5Var);
        if (au5Var.m1246U()) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        au5 au5Var2 = gu5Var.f6171v;
        gu5.m4323m(au5Var2);
        if (Thread.currentThread() == au5Var2.f1104d) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12035a("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        boolean zM9864e = sl4.m9864e();
        cs5 cs5Var3 = gu5Var.f6170f;
        if (zM9864e) {
            gu5.m4323m(cs5Var3);
            cs5Var3.f3248f.m12035a("Cannot retrieve and upload batches from main thread");
            return;
        }
        gu5.m4323m(cs5Var3);
        cs5Var3.f3244C.m12035a("[sgtm] Started client-side batch upload work.");
        boolean z = false;
        boolean z2 = false;
        int size = 0;
        int i = 0;
        while (!z2) {
            cs5 cs5Var4 = gu5Var.f6170f;
            gu5.m4323m(cs5Var4);
            cs5Var4.f3244C.m12035a("[sgtm] Getting upload batches from service (FE)");
            AtomicReference atomicReference = new AtomicReference();
            au5 au5Var3 = gu5Var.f6171v;
            gu5.m4323m(au5Var3);
            au5Var3.m1250Y(atomicReference, 10000L, "[sgtm] Getting upload batches", new pw5(zx5Var, atomicReference, 6, z));
            f36 f36Var = (f36) atomicReference.get();
            if (f36Var == null) {
                break;
            }
            List list = f36Var.f4760a;
            if (list.isEmpty()) {
                break;
            }
            cs5 cs5Var5 = gu5Var.f6170f;
            gu5.m4323m(cs5Var5);
            cs5Var5.f3244C.m12036b(Integer.valueOf(list.size()), "[sgtm] Retrieved upload batches. count");
            size += list.size();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                x26 x26Var = (x26) it.next();
                try {
                    URL url = new URI(x26Var.f18683c).toURL();
                    AtomicReference atomicReference2 = new AtomicReference();
                    jr5 jr5VarM4333r = ((gu5) zx5Var.f19021a).m4333r();
                    jr5VarM4333r.m11056P();
                    lh0.m7228k(jr5VarM4333r.f8655v);
                    String str = jr5VarM4333r.f8655v;
                    gu5 gu5Var2 = (gu5) zx5Var.f19021a;
                    cs5 cs5Var6 = gu5Var2.f6170f;
                    gu5.m4323m(cs5Var6);
                    zr5 zr5Var = cs5Var6.f3244C;
                    Long lValueOf = Long.valueOf(x26Var.f18681a);
                    zr5Var.m12038d("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, x26Var.f18683c, Integer.valueOf(x26Var.f18682b.length));
                    if (!TextUtils.isEmpty(x26Var.f18687v)) {
                        cs5 cs5Var7 = gu5Var2.f6170f;
                        gu5.m4323m(cs5Var7);
                        cs5Var7.f3244C.m12037c(lValueOf, x26Var.f18687v, "[sgtm] Uploading data from app. row_id");
                    }
                    HashMap map = new HashMap();
                    Bundle bundle = x26Var.f18684d;
                    for (String str2 : bundle.keySet()) {
                        String string = bundle.getString(str2);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(str2, string);
                        }
                    }
                    iy5 iy5Var = gu5Var2.f6148D;
                    gu5.m4323m(iy5Var);
                    byte[] bArr = x26Var.f18682b;
                    jf4 jf4Var = new jf4(zx5Var, atomicReference2, x26Var, 27);
                    iy5Var.m7308Q();
                    lh0.m7228k(url);
                    lh0.m7228k(bArr);
                    au5 au5Var4 = ((gu5) iy5Var.f19021a).f6171v;
                    gu5.m4323m(au5Var4);
                    au5Var4.m1252a0(new js5(iy5Var, str, url, bArr, map, jf4Var));
                    try {
                        j46 j46Var = gu5Var2.f6173x;
                        gu5.m4321k(j46Var);
                        gu5 gu5Var3 = (gu5) j46Var.f19021a;
                        gu5Var3.f6175z.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis() + 60000;
                        synchronized (atomicReference2) {
                            for (long jCurrentTimeMillis2 = 60000; atomicReference2.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis()) {
                                try {
                                    atomicReference2.wait(jCurrentTimeMillis2);
                                    gu5Var3.f6175z.getClass();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } catch (InterruptedException unused) {
                        cs5 cs5Var8 = ((gu5) zx5Var.f19021a).f6170f;
                        gu5.m4323m(cs5Var8);
                        cs5Var8.f3251x.m12035a("[sgtm] Interrupted waiting for uploading batch");
                    }
                    my5Var = atomicReference2.get() == null ? my5.UNKNOWN : (my5) atomicReference2.get();
                } catch (MalformedURLException | URISyntaxException e) {
                    cs5 cs5Var9 = ((gu5) zx5Var.f19021a).f6170f;
                    gu5.m4323m(cs5Var9);
                    cs5Var9.f3248f.m12038d("[sgtm] Bad upload url for row_id", x26Var.f18683c, Long.valueOf(x26Var.f18681a), e);
                    my5Var = my5.FAILURE;
                }
                if (my5Var != my5.SUCCESS) {
                    if (my5Var == my5.BACKOFF) {
                        z2 = true;
                        break;
                    }
                } else {
                    i++;
                }
            }
            z = false;
        }
        cs5 cs5Var10 = gu5Var.f6170f;
        gu5.m4323m(cs5Var10);
        cs5Var10.f3244C.m12037c(Integer.valueOf(size), Integer.valueOf(i), "[sgtm] Completed client-side batch upload work. total, success");
        try {
            wm5Var.zze();
        } catch (RemoteException e2) {
            gu5 gu5Var4 = this.f2453a;
            lh0.m7228k(gu5Var4);
            cs5 cs5Var11 = gu5Var4.f6170f;
            gu5.m4323m(cs5Var11);
            cs5Var11.f3251x.m12036b(e2, "Failed to call IDynamiteUploadBatchesCallback");
        }
    }

    @Override // p000.qm5
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        m2052c();
        gu5 gu5Var = this.f2453a;
        if (bundle == null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Conditional user property must not be null");
        } else {
            zx5 zx5Var = gu5Var.f6146B;
            gu5.m4322l(zx5Var);
            zx5Var.m12104b0(bundle, j);
        }
    }

    @Override // p000.qm5
    public void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m12111i0(bundle, -20, j);
    }

    @Override // p000.qm5
    public void setCurrentScreen(yn1 yn1Var, String str, String str2, long j) throws RemoteException {
        m2052c();
        Activity activity = (Activity) o13.m7943U(yn1Var);
        lh0.m7228k(activity);
        setCurrentScreenByScionActivityInfo(tn5.m10077i(activity), str, str2, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r2 > 500) goto L27;
     */
    @Override // p000.qm5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreenByScionActivityInfo(p000.tn5 r5, java.lang.String r6, java.lang.String r7, long r8) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(tn5, java.lang.String, java.lang.String, long):void");
    }

    @Override // p000.qm5
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m11056P();
        au5 au5Var = ((gu5) zx5Var.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new vk0(zx5Var, z));
    }

    @Override // p000.qm5
    public void setDefaultEventParameters(Bundle bundle) {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        au5 au5Var = ((gu5) zx5Var.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new sw5(zx5Var, bundle2, 2));
    }

    @Override // p000.qm5
    public void setEventInterceptor(an5 an5Var) throws RemoteException {
        m2052c();
        boolean z = false;
        wx4 wx4Var = new wx4(this, an5Var, 25, z);
        au5 au5Var = this.f2453a.f6171v;
        gu5.m4323m(au5Var);
        boolean zM1246U = au5Var.m1246U();
        gu5 gu5Var = this.f2453a;
        if (!zM1246U) {
            au5 au5Var2 = gu5Var.f6171v;
            gu5.m4323m(au5Var2);
            au5Var2.m1249X(new eo3(this, wx4Var, 29, z));
            return;
        }
        zx5 zx5Var = gu5Var.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.mo1242N();
        zx5Var.m11056P();
        wx4 wx4Var2 = zx5Var.f20824d;
        if (wx4Var != wx4Var2) {
            lh0.m7231n(wx4Var2 == null, "EventInterceptor already set.");
        }
        zx5Var.f20824d = wx4Var;
    }

    @Override // p000.qm5
    public void setInstanceIdProvider(pn5 pn5Var) throws RemoteException {
        m2052c();
    }

    @Override // p000.qm5
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        Boolean boolValueOf = Boolean.valueOf(z);
        zx5Var.m11056P();
        au5 au5Var = ((gu5) zx5Var.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new eo3(zx5Var, boolValueOf, 27, false));
    }

    @Override // p000.qm5
    public void setMinimumSessionDuration(long j) throws RemoteException {
        m2052c();
    }

    @Override // p000.qm5
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        au5 au5Var = ((gu5) zx5Var.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new nw5(zx5Var, j, 0));
    }

    @Override // p000.qm5
    public void setSgtmDebugInfo(Intent intent) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        gu5 gu5Var = (gu5) zx5Var.f19021a;
        Uri data = intent.getData();
        if (data == null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3242A.m12035a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3242A.m12035a("[sgtm] Preview Mode was not enabled.");
            gu5Var.f6168d.f5057c = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        cs5 cs5Var3 = gu5Var.f6170f;
        gu5.m4323m(cs5Var3);
        cs5Var3.f3242A.m12036b(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
        gu5Var.f6168d.f5057c = queryParameter2;
    }

    @Override // p000.qm5
    public void setUserId(String str, long j) throws RemoteException {
        m2052c();
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        gu5 gu5Var = (gu5) zx5Var.f19021a;
        if (str != null && TextUtils.isEmpty(str)) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12035a("User ID must be non-empty or null");
        } else {
            au5 au5Var = gu5Var.f6171v;
            gu5.m4323m(au5Var);
            au5Var.m1249X(new xx5(0, zx5Var, str));
            zx5Var.m12101Y(null, "_id", str, true, j);
        }
    }

    @Override // p000.qm5
    public void setUserProperty(String str, String str2, yn1 yn1Var, boolean z, long j) throws RemoteException {
        m2052c();
        Object objM7943U = o13.m7943U(yn1Var);
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m12101Y(str, str2, objM7943U, z, j);
    }

    /* JADX INFO: renamed from: u */
    public final void m2053u(String str, tm5 tm5Var) {
        m2052c();
        j46 j46Var = this.f2453a.f6173x;
        gu5.m4321k(j46Var);
        j46Var.m6266C0(str, tm5Var);
    }

    @Override // p000.qm5
    public void unregisterOnMeasurementEventListener(an5 an5Var) throws RemoteException {
        Object t46Var;
        m2052c();
        C1478ge c1478ge = this.f2454b;
        synchronized (c1478ge) {
            t46Var = (zv5) c1478ge.remove(Integer.valueOf(an5Var.zzf()));
        }
        if (t46Var == null) {
            t46Var = new t46(this, an5Var);
        }
        zx5 zx5Var = this.f2453a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m11056P();
        if (zx5Var.f20825e.remove(t46Var)) {
            return;
        }
        cs5 cs5Var = ((gu5) zx5Var.f19021a).f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3251x.m12035a("OnEventListener had not been registered");
    }

    @Override // p000.qm5
    public void setConsent(Bundle bundle, long j) throws RemoteException {
    }
}
