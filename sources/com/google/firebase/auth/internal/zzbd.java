package com.google.firebase.auth.internal;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;
import p000.AbstractC2606oe;
import p000.g36;
import p000.lh0;
import p000.lm5;
import p000.za5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class zzbd extends BroadcastReceiver {
    private final WeakReference<Activity> zza;
    private final TaskCompletionSource<String> zzb;
    private final /* synthetic */ C0620b zzc;

    public zzbd(C0620b c0620b, Activity activity, TaskCompletionSource<String> taskCompletionSource) {
        Objects.requireNonNull(c0620b);
        this.zzc = c0620b;
        this.zza = new WeakReference<>(activity);
        this.zzb = taskCompletionSource;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.zza.get() == null) {
            Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
            this.zzb.setException(za5.m11906a(new Status(17499, "Activity that started the web operation is no longer alive; see logcat for details", null, null)));
            C0620b.m2246c(context);
            return;
        }
        if (intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
            boolean zEquals = "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(stringExtra);
            TaskCompletionSource<String> taskCompletionSource = this.zzb;
            if (zEquals) {
                taskCompletionSource.setResult(intent.getStringExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN"));
                C0620b.m2246c(context);
                return;
            } else {
                taskCompletionSource.setException(za5.m11906a(g36.m4036w("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ")")));
                return;
            }
        }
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
    }
}
