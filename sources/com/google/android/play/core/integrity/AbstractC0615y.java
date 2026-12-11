package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import p000.j25;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.y */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0615y {

    /* JADX INFO: renamed from: b */
    private final String f2634b;

    /* JADX INFO: renamed from: c */
    private final long f2635c;

    /* JADX INFO: renamed from: e */
    private boolean f2637e;

    /* JADX INFO: renamed from: a */
    private final j25 f2633a = new j25("IntegrityDialogWrapper");

    /* JADX INFO: renamed from: d */
    private final Object f2636d = new Object();

    public AbstractC0615y(String str, long j) {
        this.f2634b = str;
        this.f2635c = j;
    }

    /* JADX INFO: renamed from: a */
    public final Task m2190a(Activity activity, int i) {
        synchronized (this.f2636d) {
            try {
                if (this.f2637e) {
                    return Tasks.forResult(0);
                }
                this.f2637e = true;
                j25 j25Var = this.f2633a;
                Object[] objArr = {Integer.valueOf(i)};
                j25Var.getClass();
                if (Log.isLoggable("PlayCore", 3)) {
                    Log.d("PlayCore", j25.m6231c(j25Var.f8130a, "checkAndShowDialog(%s)", objArr));
                }
                Bundle bundle = new Bundle();
                bundle.putInt("dialog.intent.type", i);
                bundle.putString("package.name", this.f2634b);
                bundle.putInt("playcore.integrity.version.major", 1);
                bundle.putInt("playcore.integrity.version.minor", 3);
                bundle.putInt("playcore.integrity.version.patch", 0);
                bundle.putLong("request.token.sid", this.f2635c);
                return mo2142b(activity, bundle);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract Task mo2142b(Activity activity, Bundle bundle);
}
