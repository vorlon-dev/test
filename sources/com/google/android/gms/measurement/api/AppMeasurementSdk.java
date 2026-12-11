package com.google.android.gms.measurement.api;

import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import java.util.ArrayList;
import p000.ao5;
import p000.fn5;
import p000.kp5;
import p000.mm5;
import p000.mo5;
import p000.qp5;
import p000.un5;
import p000.zn5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementSdk {

    /* JADX INFO: renamed from: a */
    public final qp5 f2452a;

    public AppMeasurementSdk(qp5 qp5Var) {
        this.f2452a = qp5Var;
    }

    public static AppMeasurementSdk getInstance(Context context) {
        return qp5.m9312c(context, null).f14312b;
    }

    /* JADX INFO: renamed from: a */
    public final void m2051a(fn5 fn5Var) {
        qp5 qp5Var = this.f2452a;
        ArrayList arrayList = qp5Var.f14313c;
        synchronized (arrayList) {
            for (int i = 0; i < arrayList.size(); i++) {
                try {
                    if (fn5Var.equals(((Pair) arrayList.get(i)).first)) {
                        Log.w("FA", "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            kp5 kp5Var = new kp5(fn5Var);
            arrayList.add(new Pair(fn5Var, kp5Var));
            if (qp5Var.f14316f != null) {
                try {
                    qp5Var.f14316f.registerOnMeasurementEventListener(kp5Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            qp5Var.m9313a(new ao5(qp5Var, kp5Var, 2));
        }
    }

    public void beginAdUnitExposure(String str) {
        qp5 qp5Var = this.f2452a;
        qp5Var.m9313a(new zn5(qp5Var, str, 1));
    }

    public void endAdUnitExposure(String str) {
        qp5 qp5Var = this.f2452a;
        qp5Var.m9313a(new zn5(qp5Var, str, 2));
    }

    public long generateEventId() {
        return this.f2452a.m9315d();
    }

    public String getAppInstanceId() {
        mm5 mm5Var = new mm5();
        qp5 qp5Var = this.f2452a;
        qp5Var.m9313a(new mo5(qp5Var, mm5Var, 1));
        return mm5Var.m7539c(50L);
    }

    public String getGmpAppId() {
        mm5 mm5Var = new mm5();
        qp5 qp5Var = this.f2452a;
        qp5Var.m9313a(new mo5(qp5Var, mm5Var, 0));
        return mm5Var.m7539c(500L);
    }

    public void logEvent(String str, String str2, Bundle bundle) {
        qp5 qp5Var = this.f2452a;
        qp5Var.m9313a(new un5(qp5Var, str, str2, bundle, true));
    }
}
