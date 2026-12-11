package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.media3.common.C0104C;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import p000.C2865u9;
import p000.i25;
import p000.j25;
import p000.p15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.as */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class BinderC0560as extends i25 {

    /* JADX INFO: renamed from: a */
    final TaskCompletionSource f2544a;

    /* JADX INFO: renamed from: b */
    final p15 f2545b;

    /* JADX INFO: renamed from: c */
    private final j25 f2546c;

    /* JADX INFO: renamed from: d */
    private final String f2547d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0599k f2548e;

    /* JADX INFO: renamed from: f */
    private final Activity f2549f;

    public BinderC0560as(Context context, InterfaceC0599k interfaceC0599k, Activity activity, TaskCompletionSource taskCompletionSource, p15 p15Var) {
        super("com.google.android.play.core.integrity.protocol.IRequestDialogCallback");
        this.f2546c = new j25("RequestDialogCallbackImpl");
        this.f2547d = context.getPackageName();
        this.f2548e = interfaceC0599k;
        this.f2544a = taskCompletionSource;
        this.f2549f = activity;
        this.f2545b = p15Var;
    }

    @Override // p000.i25
    /* JADX INFO: renamed from: b */
    public final void mo2152b(Bundle bundle) {
        this.f2545b.m8720d(this.f2544a);
        this.f2546c.m6233b("onRequestDialog(%s)", this.f2547d);
        C2865u9 c2865u9Mo2181a = this.f2548e.mo2181a(bundle);
        if (c2865u9Mo2181a != null) {
            this.f2544a.trySetException(c2865u9Mo2181a);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("dialog.intent");
        if (pendingIntent == null) {
            j25 j25Var = this.f2546c;
            Object[] objArr = {this.f2547d};
            j25Var.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", j25.m6231c(j25Var.f8130a, "onRequestDialog(%s): got null dialog intent", objArr));
            }
            this.f2544a.trySetResult(0);
            return;
        }
        Intent intent = new Intent(this.f2549f, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.setFlags(C0104C.BUFFER_FLAG_LAST_SAMPLE);
        intent.putExtra("result_receiver", new ResultReceiverC0559ar(this, this.f2545b.m8718a()));
        j25 j25Var2 = this.f2546c;
        Object[] objArr2 = new Object[0];
        j25Var2.getClass();
        if (Log.isLoggable("PlayCore", 3)) {
            Log.d("PlayCore", j25.m6231c(j25Var2.f8130a, "Starting dialog intent...", objArr2));
        }
        this.f2549f.startActivityForResult(intent, 0);
    }
}
