package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import java.util.HashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000.a34;
import p000.b65;
import p000.by5;
import p000.en5;
import p000.l11;
import p000.lh0;
import p000.qp5;
import p000.tn5;
import p000.wn5;
import p000.wz0;
import p000.xn5;
import p000.xz0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: c */
    public static volatile FirebaseAnalytics f2651c;

    /* JADX INFO: renamed from: a */
    public final qp5 f2652a;

    /* JADX INFO: renamed from: b */
    public b65 f2653b;

    public FirebaseAnalytics(qp5 qp5Var) {
        lh0.m7228k(qp5Var);
        this.f2652a = qp5Var;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (f2651c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f2651c == null) {
                        f2651c = new FirebaseAnalytics(qp5.m9312c(context, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2651c;
    }

    public static by5 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        qp5 qp5VarM9312c = qp5.m9312c(context, bundle);
        if (qp5VarM9312c == null) {
            return null;
        }
        return new en5(qp5VarM9312c);
    }

    /* JADX INFO: renamed from: a */
    public final void m2208a(HashMap map) {
        Bundle bundle = new Bundle();
        wz0 wz0Var = (wz0) map.get(xz0.f19284a);
        if (wz0Var != null) {
            int iOrdinal = wz0Var.ordinal();
            if (iOrdinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (iOrdinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        wz0 wz0Var2 = (wz0) map.get(xz0.f19285b);
        if (wz0Var2 != null) {
            int iOrdinal2 = wz0Var2.ordinal();
            if (iOrdinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (iOrdinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        wz0 wz0Var3 = (wz0) map.get(xz0.f19286c);
        if (wz0Var3 != null) {
            int iOrdinal3 = wz0Var3.ordinal();
            if (iOrdinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (iOrdinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        wz0 wz0Var4 = (wz0) map.get(xz0.f19287d);
        if (wz0Var4 != null) {
            int iOrdinal4 = wz0Var4.ordinal();
            if (iOrdinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (iOrdinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        qp5 qp5Var = this.f2652a;
        qp5Var.getClass();
        qp5Var.m9313a(new wn5(qp5Var, bundle, 1));
    }

    /* JADX INFO: renamed from: b */
    public final ExecutorService m2209b() {
        b65 b65Var;
        synchronized (FirebaseAnalytics.class) {
            try {
                if (this.f2653b == null) {
                    this.f2653b = new b65(0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                }
                b65Var = this.f2653b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b65Var;
    }

    public String getFirebaseInstanceId() {
        try {
            Object obj = l11.f9590m;
            return (String) Tasks.await(l11.m7025d(C0618a.m2196e()).m7028c(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            a34.m140m(e);
            return null;
        } catch (ExecutionException e2) {
            a34.m140m(e2.getCause());
            return null;
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        tn5 tn5VarM10077i = tn5.m10077i(activity);
        qp5 qp5Var = this.f2652a;
        qp5Var.getClass();
        qp5Var.m9313a(new xn5(qp5Var, tn5VarM10077i, str, str2));
    }
}
