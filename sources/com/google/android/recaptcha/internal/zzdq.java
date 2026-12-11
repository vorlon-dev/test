package com.google.android.recaptcha.internal;

import android.app.Application;
import p000.l91;
import p000.o52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdq extends o52 implements l91 {
    public static final zzdq zza = new zzdq();

    public zzdq() {
        super(0);
    }

    @Override // p000.l91
    public final Object invoke() throws zzbd {
        int i = zzav.zza;
        Object objZzb = zzau.zza().zzb(735120228);
        if (objZzb != null) {
            return (Application) objZzb;
        }
        throw new zzbd(zzbb.zzb, zzba.zzax, null);
    }
}
