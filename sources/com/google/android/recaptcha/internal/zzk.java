package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C2569nm;
import p000.ba1;
import p000.lk0;
import p000.mr0;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class zzk extends pa4 implements ba1 {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ zzek zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzsc zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzl zzlVar, zzek zzekVar, long j, zzsc zzscVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzlVar;
        this.zzc = zzekVar;
        this.zzd = j;
        this.zze = zzscVar;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, continuation);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // p000.ba1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        zzen zzenVar;
        Object objM12273constructorimpl;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            zzenVar = (zzen) this.zzf;
            AbstractC2425a.m6890b(obj);
        } else {
            AbstractC2425a.m6890b(obj);
            qa0 qa0Var = (qa0) this.zzf;
            this.zzb.zzb = this.zzc;
            zzek zzekVar = this.zzc;
            zzekVar.zzc(zzekVar.zzd());
            zzen zzenVarZzf = zzekVar.zzf(30);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(ym4.m11689c(qa0Var, null, new zzj((zze) it.next(), this.zzd, this.zze, null), 3));
            }
            lk0[] lk0VarArr = (lk0[]) arrayList.toArray(new lk0[0]);
            lk0[] lk0VarArr2 = (lk0[]) Arrays.copyOf(lk0VarArr, lk0VarArr.length);
            this.zzf = zzenVarZzf;
            this.zza = 1;
            obj = lk0VarArr2.length == 0 ? mr0.f10746a : new C2569nm(lk0VarArr2).m7800a(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzenVar = zzenVarZzf;
        }
        List list = (List) obj;
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!Result.m12279isFailureimpl(((Result) it2.next()).m12282unboximpl())) {
                    zzenVar.zza();
                    objM12273constructorimpl = Result.m12273constructorimpl(Unit.INSTANCE);
                }
            }
            zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzY, null);
            zzenVar.zzb(zzbdVar);
            objM12273constructorimpl = Result.m12273constructorimpl(new Result.Failure(zzbdVar));
        } else {
            zzbd zzbdVar2 = new zzbd(zzbb.zzb, zzba.zzY, null);
            zzenVar.zzb(zzbdVar2);
            objM12273constructorimpl = Result.m12273constructorimpl(new Result.Failure(zzbdVar2));
        }
        return Result.m12272boximpl(objM12273constructorimpl);
    }
}
