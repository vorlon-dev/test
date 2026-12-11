package com.google.android.recaptcha.internal;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class zzds extends pa4 implements ba1 {
    int zza;
    final /* synthetic */ zzdt zzb;
    final /* synthetic */ zzen zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzds(zzdt zzdtVar, zzen zzenVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdtVar;
        this.zzc = zzenVar;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzds(this.zzb, this.zzc, continuation);
    }

    @Override // p000.ba1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzds) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        AbstractC2425a.m6890b(obj);
        if (i == 0) {
            zzdt zzdtVar = this.zzb;
            this.zza = 1;
            obj = ym4.m11678K(zzdtVar.zzi.zza().getCoroutineContext(), new zzdh(zzdtVar, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzsc zzscVar = (zzsc) obj;
        this.zzc.zza();
        return zzscVar;
    }
}
