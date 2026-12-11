package com.google.firebase.auth.internal;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;
import p000.AbstractC2606oe;
import p000.InterfaceC2792sg;
import p000.bm0;
import p000.g36;
import p000.i95;
import p000.kx4;
import p000.lh0;
import p000.lm5;
import p000.m21;
import p000.sj5;
import p000.wl5;
import p000.yj5;
import p000.za5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class zzbe extends BroadcastReceiver {
    private final WeakReference<Activity> zza;
    private final TaskCompletionSource<InterfaceC2792sg> zzb;
    private final FirebaseAuth zzc;
    private final m21 zzd;
    private final /* synthetic */ C0620b zze;

    public zzbe(C0620b c0620b, Activity activity, TaskCompletionSource<InterfaceC2792sg> taskCompletionSource, FirebaseAuth firebaseAuth, m21 m21Var) {
        Objects.requireNonNull(c0620b);
        this.zze = c0620b;
        this.zza = new WeakReference<>(activity);
        this.zzb = taskCompletionSource;
        this.zzc = firebaseAuth;
        this.zzd = m21Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.zza.get() == null) {
            Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
            this.zzb.setException(za5.m11906a(new Status(17499, "Activity that started the web operation is no longer alive; see logcat for details", null, null)));
            C0620b.m2246c(context);
            return;
        }
        if (!intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            HashMap map = lm5.f10089a;
            if (!intent.hasExtra("com.google.firebase.auth.internal.STATUS")) {
                if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
                    this.zzb.setException(za5.m11906a(g36.m4036w("WEB_CONTEXT_CANCELED")));
                    C0620b.m2246c(context);
                    return;
                }
                return;
            }
            lh0.m7223f(intent.hasExtra("com.google.firebase.auth.internal.STATUS"));
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.firebase.auth.internal.STATUS");
            this.zzb.setException(za5.m11906a((Status) (byteArrayExtra != null ? AbstractC2606oe.m8103s(byteArrayExtra, creator) : null)));
            C0620b.m2246c(context);
            return;
        }
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
        if ("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(stringExtra)) {
            C0620b c0620b = this.zze;
            TaskCompletionSource<InterfaceC2792sg> taskCompletionSource = this.zzb;
            Task taskAddOnSuccessListener = this.zzc.m2225k(C0620b.m2245a(intent)).addOnSuccessListener(new sj5(c0620b, taskCompletionSource, context, 0));
            kx4 kx4Var = new kx4();
            kx4Var.f9527a = taskCompletionSource;
            kx4Var.f9528b = context;
            Objects.requireNonNull(c0620b);
            taskAddOnSuccessListener.addOnFailureListener(kx4Var);
            return;
        }
        if ("com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(stringExtra)) {
            C0620b c0620b2 = this.zze;
            TaskCompletionSource<InterfaceC2792sg> taskCompletionSource2 = this.zzb;
            m21 m21Var = this.zzd;
            wl5 wl5VarM2245a = C0620b.m2245a(intent);
            m21Var.getClass();
            FirebaseAuth.getInstance(C0618a.m2197f(((i95) m21Var).f7080c)).m2229o(m21Var, wl5VarM2245a).addOnSuccessListener(new yj5(c0620b2, taskCompletionSource2, context, 0)).addOnFailureListener(new bm0(c0620b2, taskCompletionSource2, context));
            return;
        }
        if (!"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(stringExtra)) {
            this.zzb.setException(za5.m11906a(g36.m4036w("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ")")));
            return;
        }
        C0620b c0620b3 = this.zze;
        TaskCompletionSource<InterfaceC2792sg> taskCompletionSource3 = this.zzb;
        m21 m21Var2 = this.zzd;
        wl5 wl5VarM2245a2 = C0620b.m2245a(intent);
        m21Var2.getClass();
        FirebaseAuth.getInstance(C0618a.m2197f(((i95) m21Var2).f7080c)).m2232w(m21Var2, wl5VarM2245a2).addOnSuccessListener(new sj5(c0620b3, taskCompletionSource3, context, 1)).addOnFailureListener(new yj5(c0620b3, taskCompletionSource3, context, 1));
    }
}
