package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p000.c22;
import p000.da0;
import p000.e40;
import p000.lk0;
import p000.tx3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbx {
    public static final lk0 zza(Task task) {
        final e40 e40VarM10176a = tx3.m10176a();
        task.addOnCompleteListener(zzbv.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzbu
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                da0 da0Var = e40VarM10176a;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((e40) da0Var).m3297O(exception);
                } else if (task2.isCanceled()) {
                    ((c22) da0Var).cancel(null);
                } else {
                    ((e40) da0Var).m1801z(task2.getResult());
                }
            }
        });
        return new zzbw(e40VarM10176a);
    }
}
