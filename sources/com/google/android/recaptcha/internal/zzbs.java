package com.google.android.recaptcha.internal;

import android.content.Context;
import p000.de1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbs {
    private final de1 zza;

    public zzbs() {
        this.zza = de1.f3609b;
    }

    public final int zza(Context context) {
        int iMo1926b = this.zza.mo1926b(context);
        return (iMo1926b == 1 || iMo1926b == 3 || iMo1926b == 9) ? 4 : 3;
    }

    public zzbs(de1 de1Var) {
        this.zza = de1Var;
    }
}
