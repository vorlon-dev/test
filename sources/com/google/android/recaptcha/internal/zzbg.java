package com.google.android.recaptcha.internal;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.pa4;
import p000.qa0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class zzbg extends pa4 implements ba1 {
    public zzbg(Continuation continuation) {
        super(2, continuation);
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbg(continuation);
    }

    @Override // p000.ba1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbg) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        Thread.currentThread().setPriority(8);
        return Unit.INSTANCE;
    }
}
