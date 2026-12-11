package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000.au5;
import p000.cs5;
import p000.gu5;
import p000.k35;
import p000.tq5;
import p000.ze5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzw extends BroadcastReceiver {
    private final gu5 zza;

    public zzw(gu5 gu5Var) {
        this.zza = gu5Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            cs5 cs5Var = this.zza.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12035a("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            cs5 cs5Var2 = this.zza.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3251x.m12035a("App receiver called with null action");
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -1928239649) {
            if (iHashCode == 1279883384 && action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                gu5 gu5Var = this.zza;
                cs5 cs5Var3 = gu5Var.f6170f;
                gu5.m4323m(cs5Var3);
                cs5Var3.f3244C.m12035a("[sgtm] App Receiver notified batches are available");
                au5 au5Var = gu5Var.f6171v;
                gu5.m4323m(au5Var);
                au5Var.m1249X(new k35(this, 14));
                return;
            }
        } else if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            gu5 gu5Var2 = this.zza;
            ze5.m11973a();
            if (gu5Var2.f6168d.m3630Z(null, tq5.f16368P0)) {
                cs5 cs5Var4 = gu5Var2.f6170f;
                gu5.m4323m(cs5Var4);
                cs5Var4.f3244C.m12035a("App receiver notified triggers are available");
                au5 au5Var2 = gu5Var2.f6171v;
                gu5.m4323m(au5Var2);
                au5Var2.m1249X(new k35(gu5Var2, 15));
                return;
            }
            return;
        }
        cs5 cs5Var5 = this.zza.f6170f;
        gu5.m4323m(cs5Var5);
        cs5Var5.f3251x.m12035a("App receiver called with unknown action");
    }

    public final void zza() {
        gu5 gu5Var = this.zza;
        gu5.m4320j(gu5Var.f6154J);
        gu5Var.f6154J.m7351S(((Long) tq5.f16343D.m9898a(null)).longValue());
    }
}
