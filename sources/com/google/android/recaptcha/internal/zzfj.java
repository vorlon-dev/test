package com.google.android.recaptcha.internal;

import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.tx3;
import p000.u30;
import p000.vz1;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfj {
    private final w52 zza;

    public zzfj() {
        int i = zzav.zza;
        this.zza = tx3.m10191s(zzfi.zza);
    }

    public static final /* synthetic */ zzex zza(zzfj zzfjVar) {
        return (zzex) zzfjVar.zza.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object zzc(zzfj zzfjVar, zzbr zzbrVar, zzsp zzspVar, Continuation continuation) throws Throwable {
        zzfg zzfgVar;
        if (continuation instanceof zzfg) {
            zzfgVar = (zzfg) continuation;
            int i = zzfgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzfgVar = new zzfg(zzfjVar, continuation);
            }
        } else {
            zzfgVar = new zzfg(zzfjVar, continuation);
        }
        Object obj = zzfgVar.zza;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zzfgVar.zzc;
        if (i2 != 0) {
            if (i2 == 1) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        zzfh zzfhVar = new zzfh(zzfjVar, zzbrVar, zzspVar, null);
        zzfgVar.zzc = 1;
        Object objM10298q = u30.m10298q(zzfhVar, zzfgVar);
        return objM10298q == coroutine_suspended ? coroutine_suspended : objM10298q;
    }

    public final Object zzb(zzbr zzbrVar, zzsp zzspVar, Continuation continuation) {
        return zzc(this, zzbrVar, zzspVar, continuation);
    }
}
