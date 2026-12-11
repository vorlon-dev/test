package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.measurement.internal.C0538b;
import java.util.Objects;
import p000.ao5;
import p000.cs5;
import p000.h16;
import p000.lh0;
import p000.o16;
import p000.qp5;
import p000.sl4;
import p000.uk0;
import p000.xx5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements h16 {
    private o16 zza;

    private final o16 zzd() {
        if (this.zza == null) {
            this.zza = new o16(this);
        }
        return this.zza;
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

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        JobParameters jobParameters2;
        o16 o16VarZzd = zzd();
        Service service = o16VarZzd.f11540a;
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            lh0.m7228k(string);
            C0538b c0538bM2054C = C0538b.m2054C(service);
            cs5 cs5VarMo2082b = c0538bM2054C.mo2082b();
            sl4 sl4Var = c0538bM2054C.f2458A.f6167c;
            cs5VarMo2082b.f3244C.m12036b(string, "Local AppMeasurementJobService called. action");
            jobParameters2 = jobParameters;
            c0538bM2054C.mo2084c().m1249X(new xx5(o16VarZzd, c0538bM2054C, new uk0(o16VarZzd, cs5VarMo2082b, jobParameters2, 22, false)));
        } else {
            jobParameters2 = jobParameters;
        }
        if (Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            lh0.m7228k(string);
            qp5 qp5VarM9312c = qp5.m9312c(service, null);
            xx5 xx5Var = new xx5(6, o16VarZzd, jobParameters2);
            qp5VarM9312c.getClass();
            qp5VarM9312c.m9313a(new ao5(qp5VarM9312c, xx5Var, 1));
        }
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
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
        throw new UnsupportedOperationException();
    }

    @Override // p000.h16
    public final void zzb(JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }

    @Override // p000.h16
    public final void zzc(Intent intent) {
    }
}
