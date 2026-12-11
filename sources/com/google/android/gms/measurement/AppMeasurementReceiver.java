package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.legacy.content.WakefulBroadcastReceiver;
import p000.cs5;
import p000.gt5;
import p000.gu5;
import p000.zr5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver {
    private gt5 zza;

    public BroadcastReceiver.PendingResult doGoAsync() {
        return goAsync();
    }

    public void doStartService(Context context, Intent intent) {
        WakefulBroadcastReceiver.startWakefulService(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.zza == null) {
            this.zza = new gt5(this);
        }
        gt5 gt5Var = this.zza;
        gt5Var.getClass();
        cs5 cs5Var = gu5.m4324s(context, null, null, null).f6170f;
        gu5.m4323m(cs5Var);
        zr5 zr5Var = cs5Var.f3244C;
        zr5 zr5Var2 = cs5Var.f3251x;
        if (intent == null) {
            zr5Var2.m12035a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        zr5Var.m12036b(action, "Local receiver got");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                zr5Var2.m12035a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            zr5Var.m12035a("Starting wakeful intent.");
            gt5Var.f6131a.doStartService(context, className);
        }
    }
}
