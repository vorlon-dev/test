package com.google.android.recaptcha.internal;

import p000.n32;
import p000.o74;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbj implements Comparable {
    private int zza;
    private long zzb;
    private long zzc;

    public final String toString() {
        String strM7991l1 = o74.m7991l1(10, String.valueOf(this.zzb / ((long) this.zza)));
        String strM7991l2 = o74.m7991l1(10, String.valueOf(this.zzc));
        return n32.m7636l(vc4.m10666s("avgExecutionTime: ", strM7991l1, " us| maxExecutionTime: ", strM7991l2, " us| totalTime: "), o74.m7991l1(10, String.valueOf(this.zzb)), " us| #Usages: ", o74.m7991l1(5, String.valueOf(this.zza)));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzbj zzbjVar) {
        return Long.valueOf(this.zzb).compareTo(Long.valueOf(zzbjVar.zzb));
    }

    public final int zzb() {
        return this.zza;
    }

    public final long zzc() {
        return this.zzc;
    }

    public final long zzd() {
        return this.zzb;
    }

    public final void zze(long j) {
        this.zzc = j;
    }

    public final void zzf(long j) {
        this.zzb = j;
    }

    public final void zzg(int i) {
        this.zza = i;
    }
}
