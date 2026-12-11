package com.google.android.recaptcha;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class Recaptcha$getClient$1 extends z80 {
    /* synthetic */ Object zza;
    final /* synthetic */ Recaptcha zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recaptcha$getClient$1(Recaptcha recaptcha, Continuation continuation) {
        super(continuation);
        this.zzb = recaptcha;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objM12133getClientBWLJW6A = this.zzb.m12133getClientBWLJW6A(null, null, 0L, this);
        return objM12133getClientBWLJW6A == vz1.getCOROUTINE_SUSPENDED() ? objM12133getClientBWLJW6A : Result.m12272boximpl(objM12133getClientBWLJW6A);
    }
}
