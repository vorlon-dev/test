package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.C0538b;
import p000.cs5;
import p000.gu5;
import p000.h16;
import p000.iv5;
import p000.o16;
import p000.xx5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementService extends Service implements h16 {
    private o16 zza;

    private final o16 zzd() {
        if (this.zza == null) {
            this.zza = new o16(this);
        }
        return this.zza;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        o16 o16VarZzd = zzd();
        o16VarZzd.getClass();
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new iv5(C0538b.m2054C(o16VarZzd.f11540a));
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.v("FA", zzd().f11540a.getClass().getSimpleName().concat(" is starting up."));
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.v("FA", zzd().f11540a.getClass().getSimpleName().concat(" is shutting down."));
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        zzd();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, int i, final int i2) {
        final o16 o16VarZzd = zzd();
        if (intent == null) {
            o16VarZzd.getClass();
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Service service = o16VarZzd.f11540a;
        final cs5 cs5Var = gu5.m4324s(service, null, null, null).f6170f;
        gu5.m4323m(cs5Var);
        String action = intent.getAction();
        cs5Var.f3244C.m12037c(Integer.valueOf(i2), action, "Local AppMeasurementService called. startId, action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        Runnable runnable = new Runnable() { // from class: m16
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Service service2 = o16VarZzd.f11540a;
                h16 h16Var = (h16) service2;
                int i3 = i2;
                if (h16Var.zza(i3)) {
                    cs5Var.f3244C.m12036b(Integer.valueOf(i3), "Local AppMeasurementService processed last upload request. StartId");
                    cs5 cs5Var2 = gu5.m4324s(service2, null, null, null).f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3244C.m12035a("Completed wakeful intent.");
                    h16Var.zzc(intent);
                }
            }
        };
        C0538b c0538bM2054C = C0538b.m2054C(service);
        c0538bM2054C.mo2084c().m1249X(new xx5(o16VarZzd, c0538bM2054C, runnable));
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        zzd();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }

    @Override // p000.h16
    public final boolean zza(int i) {
        return stopSelfResult(i);
    }

    @Override // p000.h16
    public final void zzb(JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.h16
    public final void zzc(Intent intent) {
        WakefulBroadcastReceiver.completeWakefulIntent(intent);
    }
}
