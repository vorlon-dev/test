package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import p000.c93;
import p000.jh2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjb {
    public static final Map zza() {
        LinkedHashMap linkedHashMapM6507M = jh2.m6507M(new c93(-4, zzba.zzo), new c93(-12, zzba.zzp), new c93(-6, zzba.zzk), new c93(-11, zzba.zzm), new c93(-13, zzba.zzq), new c93(-14, zzba.zzr), new c93(-2, zzba.zzl), new c93(-7, zzba.zzs), new c93(-5, zzba.zzt), new c93(-9, zzba.zzu), new c93(-8, zzba.zzE), new c93(-15, zzba.zzn), new c93(-1, zzba.zzv), new c93(-3, zzba.zzx), new c93(-10, zzba.zzy));
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            linkedHashMapM6507M.put(-16, zzba.zzw);
        }
        if (i >= 27) {
            linkedHashMapM6507M.put(1, zzba.zzA);
            linkedHashMapM6507M.put(2, zzba.zzB);
            linkedHashMapM6507M.put(0, zzba.zzC);
            linkedHashMapM6507M.put(3, zzba.zzD);
        }
        if (i >= 29) {
            linkedHashMapM6507M.put(4, zzba.zzz);
        }
        return linkedHashMapM6507M;
    }
}
