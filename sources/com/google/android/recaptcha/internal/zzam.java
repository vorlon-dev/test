package com.google.android.recaptcha.internal;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.bm3;
import p000.d40;
import p000.e40;
import p000.pa4;
import p000.q65;
import p000.qa0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class zzam extends pa4 implements ba1 {
    Object zza;
    int zzb;
    final /* synthetic */ zzan zzc;
    final /* synthetic */ zzen zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzam(zzan zzanVar, zzen zzenVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzanVar;
        this.zzd = zzenVar;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzam(this.zzc, this.zzd, continuation);
    }

    @Override // p000.ba1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzam) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        bm3 bm3Var;
        Exception e;
        Throwable th;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            bm3Var = (bm3) this.zza;
            try {
                AbstractC2425a.m6890b(obj);
            } catch (Exception e2) {
                e = e2;
                d40 d40VarZzf = this.zzc.zzf();
                th = (Throwable) bm3Var.f1638a;
                if (th == null) {
                    th = e;
                }
                ((e40) d40VarZzf).m3297O(th);
                this.zzc.zze = zzao.zza;
                this.zzd.zzb(new zzbd(zzbb.zzb, zzba.zza, e.getMessage()));
            }
        } else {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var2 = new bm3();
            try {
                zzal zzalVar = new zzal(this.zzc, this.zzd, bm3Var2, null);
                this.zza = bm3Var2;
                this.zzb = 1;
                if (q65.m9063C(60000L, zzalVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e3) {
                bm3Var = bm3Var2;
                e = e3;
                d40 d40VarZzf2 = this.zzc.zzf();
                th = (Throwable) bm3Var.f1638a;
                if (th == null) {
                    th = e;
                }
                ((e40) d40VarZzf2).m3297O(th);
                this.zzc.zze = zzao.zza;
                this.zzd.zzb(new zzbd(zzbb.zzb, zzba.zza, e.getMessage()));
            }
        }
        return Unit.INSTANCE;
    }
}
