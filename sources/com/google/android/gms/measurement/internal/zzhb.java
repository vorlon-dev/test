package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;
import p000.lh0;
import p000.ls5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class zzhb extends BroadcastReceiver {
    private final C0538b zza;
    private boolean zzb;
    private boolean zzc;

    public zzhb(C0538b c0538b) {
        lh0.m7228k(c0538b);
        this.zza = c0538b;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C0538b c0538b = this.zza;
        c0538b.m2105m0();
        String action = intent.getAction();
        c0538b.mo2082b().f3244C.m12036b(action, "NetworkBroadcastReceiver received action");
        if (!ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(action)) {
            c0538b.mo2082b().f3251x.m12036b(action, "NetworkBroadcastReceiver received unknown action");
            return;
        }
        ls5 ls5Var = c0538b.f2484b;
        C0538b.m2059U(ls5Var);
        boolean zM7301S = ls5Var.m7301S();
        if (this.zzc != zM7301S) {
            this.zzc = zM7301S;
            c0538b.mo2084c().m1249X(new RunnableC0537a(this, zM7301S));
        }
    }

    public final void zza() {
        C0538b c0538b = this.zza;
        c0538b.m2105m0();
        c0538b.mo2084c().mo1242N();
        if (this.zzb) {
            return;
        }
        c0538b.f2458A.f6165a.registerReceiver(this, new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION));
        ls5 ls5Var = c0538b.f2484b;
        C0538b.m2059U(ls5Var);
        this.zzc = ls5Var.m7301S();
        c0538b.mo2082b().f3244C.m12036b(Boolean.valueOf(this.zzc), "Registering connectivity change receiver. Network connected");
        this.zzb = true;
    }

    public final void zzb() {
        C0538b c0538b = this.zza;
        c0538b.m2105m0();
        c0538b.mo2084c().mo1242N();
        c0538b.mo2084c().mo1242N();
        if (this.zzb) {
            c0538b.mo2082b().f3244C.m12035a("Unregistering connectivity change receiver");
            this.zzb = false;
            this.zzc = false;
            try {
                c0538b.f2458A.f6165a.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.zza.mo2082b().f3248f.m12036b(e, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    public final /* synthetic */ C0538b zzc() {
        return this.zza;
    }
}
