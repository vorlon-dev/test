package com.google.android.recaptcha.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import p000.jh2;
import p000.l91;
import p000.o52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class zzat extends o52 implements l91 {
    public static final zzat zza = new zzat();

    public zzat() {
        super(0);
    }

    public static final Map zza() {
        Map map = zzav.zzc;
        LinkedHashMap linkedHashMap = new LinkedHashMap(jh2.m6505K(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((zzaw) entry.getValue()).zzb());
        }
        return linkedHashMap;
    }

    @Override // p000.l91
    public final /* bridge */ /* synthetic */ Object invoke() {
        return zza();
    }
}
