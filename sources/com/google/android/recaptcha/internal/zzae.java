package com.google.android.recaptcha.internal;

import android.content.Context;
import java.nio.charset.StandardCharsets;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.qa0;
import p000.u30;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzae implements zzy {
    private final zzek zza;
    private final Context zzb;
    private final zzan zzc;
    private boolean zzd = true;
    private String zze = "";
    private final zzbs zzf;

    public zzae(zzek zzekVar, Context context, qa0 qa0Var, zzan zzanVar, zzbs zzbsVar) {
        this.zza = zzekVar;
        this.zzb = context;
        this.zzc = zzanVar;
        this.zzf = zzbsVar;
    }

    private static final String zzi(zzle zzleVar) {
        zzkh zzkhVarZzg = zzkh.zzg();
        byte[] bArrZzl = zzleVar.zzl();
        byte[] bArrZzd = zzjz.zza().zza(zzkhVarZzg.zzi(bArrZzl, 0, bArrZzl.length), StandardCharsets.UTF_8).zzd();
        zzle zzleVarZzk = zzle.zzk(bArrZzd, 0, bArrZzd.length);
        zzkh zzkhVarZzh = zzkh.zzh();
        byte[] bArrZzl2 = zzleVarZzk.zzl();
        return zzkhVarZzh.zzi(bArrZzl2, 0, bArrZzl2.length);
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final zzek zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzc(String str, Continuation continuation) {
        return u30.m10298q(new zzac(this, str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzd(zzse zzseVar, Continuation continuation) {
        zzad zzadVar;
        zzen zzenVarZzc;
        zzen zzenVar;
        if (continuation instanceof zzad) {
            zzadVar = (zzad) continuation;
            int i = zzadVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzadVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzadVar = new zzad(this, continuation);
            }
        } else {
            zzadVar = new zzad(this, continuation);
        }
        Object obj = zzadVar.zzb;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zzadVar.zzd;
        if (i2 != 0) {
            if (i2 == 1) {
                zzen zzenVar2 = zzadVar.zze;
                zzae zzaeVar = (zzae) zzadVar.zza;
                AbstractC2425a.m6890b(obj);
                zzenVarZzc = zzenVar2;
                this = zzaeVar;
            } else {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zzenVar = (zzen) zzadVar.zza;
                AbstractC2425a.m6890b(obj);
            }
            zzenVar.zza();
            return Unit.INSTANCE;
        }
        AbstractC2425a.m6890b(obj);
        zzenVarZzc = zzz.zzc(this);
        if (this.zzf.zza(this.zzb) != 3 || zzseVar.zzf() == 0) {
            this.zzd = false;
            zzenVarZzc.zzb(new zzbd(zzbb.zzb, zzba.zzab, null));
            return Unit.INSTANCE;
        }
        this.zze = zzi(zzseVar.zzg());
        zzan zzanVar = this.zzc;
        long jZzf = zzseVar.zzf();
        zzadVar.zza = this;
        zzadVar.zze = zzenVarZzc;
        zzadVar.zzd = 1;
        if (zzanVar.zzd(jZzf, zzadVar) != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzan zzanVar2 = this.zzc;
        zzadVar.zza = zzenVarZzc;
        zzadVar.zze = null;
        zzadVar.zzd = 2;
        if (zzanVar2.zze(zzadVar) != coroutine_suspended) {
            zzenVar = zzenVarZzc;
            zzenVar.zza();
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final void zze(zzsr zzsrVar) {
        this.zze = zzi(zzsrVar.zzf());
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final boolean zzf() {
        return this.zzd;
    }
}
