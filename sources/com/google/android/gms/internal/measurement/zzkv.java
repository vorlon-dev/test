package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.InterfaceC2870ue;
import p000.a04;
import p000.pl4;
import p000.ql4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class zzkv extends BroadcastReceiver {
    final /* synthetic */ AtomicBoolean zza;
    final /* synthetic */ Context zzb;
    final /* synthetic */ a04 zzc;
    final /* synthetic */ InterfaceC2870ue zzd;
    final /* synthetic */ Executor zze;

    public zzkv(AtomicBoolean atomicBoolean, Context context, a04 a04Var, InterfaceC2870ue interfaceC2870ue, Executor executor) {
        this.zza = atomicBoolean;
        this.zzb = context;
        this.zzc = a04Var;
        this.zzd = interfaceC2870ue;
        this.zze = executor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.zza.compareAndSet(false, true)) {
            try {
                this.zzb.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                Log.w("DirectBootUtils", "Failed to unregister receiver", e);
            }
            a04 a04Var = this.zzc;
            InterfaceC2870ue interfaceC2870ue = this.zzd;
            Executor executor = this.zze;
            ql4 ql4Var = new ql4();
            ql4Var.f14238x = new pl4(ql4Var, interfaceC2870ue);
            executor.execute(ql4Var);
            a04Var.m10225n(ql4Var);
        }
    }
}
