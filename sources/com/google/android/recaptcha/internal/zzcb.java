package com.google.android.recaptcha.internal;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.dr2;
import p000.fr2;
import p000.nz1;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcb {
    private Object zza;
    private final dr2 zzb = new fr2();

    public zzcb(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zza(Object obj, Continuation continuation) {
        zzby zzbyVar;
        fr2 fr2Var;
        dr2 dr2Var;
        if (continuation instanceof zzby) {
            zzbyVar = (zzby) continuation;
            int i = zzbyVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbyVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbyVar = new zzby(this, continuation);
            }
        } else {
            zzbyVar = new zzby(this, continuation);
        }
        Object obj2 = zzbyVar.zzb;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zzbyVar.zzd;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj2);
            dr2 dr2Var2 = this.zzb;
            zzbyVar.zze = this;
            zzbyVar.zzf = (zzje) obj;
            zzbyVar.zza = dr2Var2;
            zzbyVar.zzd = 1;
            fr2Var = (fr2) dr2Var2;
            if (fr2Var.m3855d(zzbyVar) == coroutine_suspended) {
                dr2Var = fr2Var;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dr2 dr2Var3 = (dr2) zzbyVar.zza;
            obj = zzbyVar.zzf;
            zzcb zzcbVar = zzbyVar.zze;
            AbstractC2425a.m6890b(obj2);
            dr2Var = dr2Var3;
            this = zzcbVar;
        }
        try {
            dr2Var = fr2Var;
            return Boolean.valueOf(nz1.m7903b(this.zza, obj));
        } finally {
            ((fr2) dr2Var).m3857f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzb(Object[] objArr, Continuation continuation) {
        zzbz zzbzVar;
        fr2 fr2Var;
        dr2 dr2Var;
        if (continuation instanceof zzbz) {
            zzbzVar = (zzbz) continuation;
            int i = zzbzVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbzVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbzVar = new zzbz(this, continuation);
            }
        } else {
            zzbzVar = new zzbz(this, continuation);
        }
        Object obj = zzbzVar.zzb;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zzbzVar.zzd;
        boolean z = true;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            dr2 dr2Var2 = this.zzb;
            zzbzVar.zze = this;
            zzbzVar.zzf = (zzje[]) objArr;
            zzbzVar.zza = dr2Var2;
            zzbzVar.zzd = 1;
            fr2Var = (fr2) dr2Var2;
            if (fr2Var.m3855d(zzbzVar) == coroutine_suspended) {
                dr2Var = fr2Var;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dr2 dr2Var3 = (dr2) zzbzVar.zza;
            objArr = zzbzVar.zzf;
            zzcb zzcbVar = zzbzVar.zze;
            AbstractC2425a.m6890b(obj);
            dr2Var = dr2Var3;
            this = zzcbVar;
        }
        try {
            dr2Var = fr2Var;
            Object obj2 = this.zza;
            objArr.getClass();
            if (AbstractC2606oe.m8054I(objArr, obj2) < 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        } finally {
            ((fr2) dr2Var).m3857f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzc(Object obj, Continuation continuation) {
        zzca zzcaVar;
        fr2 fr2Var;
        dr2 dr2Var;
        if (continuation instanceof zzca) {
            zzcaVar = (zzca) continuation;
            int i = zzcaVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcaVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcaVar = new zzca(this, continuation);
            }
        } else {
            zzcaVar = new zzca(this, continuation);
        }
        Object obj2 = zzcaVar.zzb;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zzcaVar.zzd;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj2);
            dr2 dr2Var2 = this.zzb;
            zzcaVar.zze = this;
            zzcaVar.zzf = (zzje) obj;
            zzcaVar.zza = dr2Var2;
            zzcaVar.zzd = 1;
            fr2Var = (fr2) dr2Var2;
            if (fr2Var.m3855d(zzcaVar) == coroutine_suspended) {
                dr2Var = fr2Var;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dr2 dr2Var3 = (dr2) zzcaVar.zza;
            obj = zzcaVar.zzf;
            zzcb zzcbVar = zzcaVar.zze;
            AbstractC2425a.m6890b(obj2);
            dr2Var = dr2Var3;
            this = zzcbVar;
        }
        try {
            dr2Var = fr2Var;
            this.zza = obj;
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            ((fr2) dr2Var).m3857f(null);
        }
    }
}
