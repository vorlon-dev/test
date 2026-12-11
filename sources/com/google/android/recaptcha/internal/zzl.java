package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.mr0;
import p000.si0;
import p000.u30;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzl {
    private final List zza;
    private zzek zzb;

    public /* synthetic */ zzl(List list, int i, si0 si0Var) {
        this.zza = new ArrayList();
        zze[] zzeVarArr = (zze[]) mr0.f10746a.toArray(new zze[0]);
        zzh((zze[]) Arrays.copyOf(zzeVarArr, zzeVarArr.length));
    }

    private final void zzh(zze... zzeVarArr) {
        List list = this.zza;
        list.getClass();
        zzeVarArr.getClass();
        List listAsList = Arrays.asList(zzeVarArr);
        listAsList.getClass();
        list.addAll(listAsList);
    }

    public final Object zzb(String str, long j, Continuation continuation) {
        return u30.m10298q(new zzh(this, str, j, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object zzc(long j, zzsc zzscVar, zzek zzekVar, Continuation continuation) {
        zzi zziVar;
        if (continuation instanceof zzi) {
            zziVar = (zzi) continuation;
            int i = zziVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziVar = new zzi(this, continuation);
            }
        } else {
            zziVar = new zzi(this, continuation);
        }
        Object objM10298q = zziVar.zza;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zziVar.zzc;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10298q);
            zzk zzkVar = new zzk(this, zzekVar, j, zzscVar, null);
            zziVar.zzc = 1;
            objM10298q = u30.m10298q(zzkVar, zziVar);
            if (objM10298q == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM10298q);
        }
        return ((Result) objM10298q).m12282unboximpl();
    }

    public final List zzd() {
        return this.zza;
    }

    public final void zzf(zze... zzeVarArr) {
        zzh((zze[]) Arrays.copyOf(zzeVarArr, 1));
    }

    public final void zzg(zzsr zzsrVar) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zze) it.next()).zzk(zzsrVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzl() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
