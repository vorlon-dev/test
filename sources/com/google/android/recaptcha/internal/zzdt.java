package com.google.android.recaptcha.internal;

import android.app.Application;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.google.android.recaptcha.RecaptchaAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.af4;
import p000.f12;
import p000.g36;
import p000.h10;
import p000.j10;
import p000.jh2;
import p000.lh0;
import p000.nz1;
import p000.q65;
import p000.qw3;
import p000.tw3;
import p000.tx3;
import p000.vz1;
import p000.w52;
import p000.xp0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdt {
    private final String zza;
    private final zzek zzb;
    private final zzl zzc;
    private final w52 zzd;
    private final w52 zze;
    private final w52 zzf;
    private final w52 zzg;
    private final w52 zzh;
    private final zzbi zzi;

    public zzdt(String str, zzbi zzbiVar, zzek zzekVar, zzl zzlVar) {
        this.zza = str;
        this.zzi = zzbiVar;
        this.zzb = zzekVar;
        this.zzc = zzlVar;
        int i = zzav.zza;
        this.zzd = tx3.m10191s(zzdm.zza);
        this.zze = tx3.m10191s(zzdn.zza);
        this.zzf = tx3.m10191s(zzdo.zza);
        this.zzg = tx3.m10191s(zzdp.zza);
        this.zzh = tx3.m10191s(zzdq.zza);
    }

    public static final /* synthetic */ zzbr zzd(zzdt zzdtVar) {
        return (zzbr) zzdtVar.zze.getValue();
    }

    public static final /* synthetic */ zzff zzg(zzdt zzdtVar) {
        return (zzff) zzdtVar.zzd.getValue();
    }

    public static final /* synthetic */ zzfj zzh(zzdt zzdtVar) {
        return (zzfj) zzdtVar.zzg.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Application zzr() {
        return (Application) this.zzh.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbd zzs(Exception exc, zzbd zzbdVar) {
        return !zzx() ? new zzbd(zzbb.zzc, zzba.zzao, exc.getMessage()) : zzbdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbf zzt() {
        return (zzbf) this.zzf.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzek zzu(String str) {
        zzek zzekVarZza = this.zzb.zza();
        zzekVarZza.zzc(str);
        return zzekVarZza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zzv(zzsc zzscVar, long j, Continuation continuation) throws Throwable {
        zzdj zzdjVar;
        Object objZzc;
        qw3 children;
        if (continuation instanceof zzdj) {
            zzdjVar = (zzdj) continuation;
            int i = zzdjVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdjVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdjVar = new zzdj(this, continuation);
            }
        } else {
            zzdjVar = new zzdj(this, continuation);
        }
        zzdj zzdjVar2 = zzdjVar;
        Object obj = zzdjVar2.zzb;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zzdjVar2.zzd;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            zzy(zzscVar.zzO());
            Iterator it = zzw().iterator();
            while (it.hasNext()) {
                this.zzc.zzf((zze) it.next());
            }
            zzl zzlVar = this.zzc;
            zzek zzekVar = this.zzb;
            zzdjVar2.zza = this;
            zzdjVar2.zzd = 1;
            objZzc = zzlVar.zzc(j, zzscVar, zzekVar, zzdjVar2);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Throwable th = (Throwable) zzdjVar2.zza;
            AbstractC2425a.m6890b(obj);
            throw th;
        }
        this = (zzdt) zzdjVar2.zza;
        AbstractC2425a.m6890b(obj);
        objZzc = ((Result) obj).m12282unboximpl();
        Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(objZzc);
        if (thM12276exceptionOrNullimpl == null) {
            return Unit.INSTANCE;
        }
        f12 f12Var = (f12) this.zzi.zzd().getCoroutineContext().get(xp0.f19105d);
        if (f12Var != null && (children = f12Var.getChildren()) != null) {
            Iterator it2 = children.iterator();
            while (it2.hasNext()) {
                ((f12) it2.next()).cancel(null);
            }
        }
        List listM10162U = tw3.m10162U(g36.m4022h(this.zzi.zzd().getCoroutineContext()).getChildren());
        zzdjVar2.zza = thM12276exceptionOrNullimpl;
        zzdjVar2.zzd = 2;
        if (lh0.m7207F(listM10162U, zzdjVar2) != coroutine_suspended) {
            throw thM12276exceptionOrNullimpl;
        }
        return coroutine_suspended;
    }

    private final List zzw() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zzv(zzr(), this.zzb.zza(), this.zzi, null, 8, null));
        arrayList.add(new zzja(this.zzb, this.zzi));
        return h10.m4386b1(arrayList);
    }

    private final boolean zzx() {
        NetworkCapabilities networkCapabilities;
        int i = zzav.zza;
        try {
            Object systemService = zzr().getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static final void zzy(String str) throws zzbd {
        try {
            zzrv zzrvVarZzj = zzrv.zzj(zzbt.zza(str));
            int i = zzav.zza;
            ((zzfu) tx3.m10191s(zzde.zza).getValue()).zza(zzrvVarZzj);
        } catch (Exception e) {
            throw new zzbd(zzbb.zzl, zzba.zzan, e.getMessage());
        }
    }

    public final zzsp zzi(RecaptchaAction recaptchaAction, zzsi zzsiVar, zzsc zzscVar) {
        zzso zzsoVarZzf = zzsp.zzf();
        zzsoVarZzf.zzs(this.zza);
        zzsoVarZzf.zze(recaptchaAction.getAction());
        zzsoVarZzf.zzf(zzscVar.zzN());
        zzsoVarZzf.zzq(zzscVar.zzM());
        zzsoVarZzf.zzr(zzsiVar);
        return (zzsp) zzsoVarZzf.zzk();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzl(String str, long j, Continuation continuation) throws zzbd {
        zzdd zzddVar;
        Exception e;
        zzen zzenVar;
        zzbd e2;
        af4 e3;
        if (continuation instanceof zzdd) {
            zzddVar = (zzdd) continuation;
            int i = zzddVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzddVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzddVar = new zzdd(this, continuation);
            }
        } else {
            zzddVar = new zzdd(this, continuation);
        }
        Object obj = zzddVar.zza;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zzddVar.zzc;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            zzen zzenVarZzf = zzu(str).zzf(27);
            try {
                zzl zzlVar = this.zzc;
                zzddVar.zzd = zzenVarZzf;
                zzddVar.zzc = 1;
                Object objZzb = zzlVar.zzb(str, j, zzddVar);
                if (objZzb == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objZzb;
                zzenVar = zzenVarZzf;
            } catch (af4 e4) {
                e3 = e4;
                zzenVar = zzenVarZzf;
                zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzb, e3.getMessage());
                zzenVar.zzb(zzbdVar);
                throw zzbdVar;
            } catch (zzbd e5) {
                e2 = e5;
                zzenVar = zzenVarZzf;
                zzenVar.zzb(e2);
                throw e2;
            } catch (Exception e6) {
                e = e6;
                zzenVar = zzenVarZzf;
                zzbd zzbdVar2 = new zzbd(zzbb.zzb, zzba.zzaa, e.getMessage());
                zzenVar.zzb(zzbdVar2);
                throw zzbdVar2;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zzenVar = zzddVar.zzd;
            try {
                AbstractC2425a.m6890b(obj);
            } catch (af4 e7) {
                e3 = e7;
                zzbd zzbdVar3 = new zzbd(zzbb.zzb, zzba.zzb, e3.getMessage());
                zzenVar.zzb(zzbdVar3);
                throw zzbdVar3;
            } catch (zzbd e8) {
                e2 = e8;
                zzenVar.zzb(e2);
                throw e2;
            } catch (Exception e9) {
                e = e9;
                zzbd zzbdVar4 = new zzbd(zzbb.zzb, zzba.zzaa, e.getMessage());
                zzenVar.zzb(zzbdVar4);
                throw zzbdVar4;
            }
        }
        zzsi zzsiVar = (zzsi) obj;
        zzenVar.zza();
        return zzsiVar;
    }

    public final Object zzm(zzsp zzspVar, String str, long j, Continuation continuation) {
        return ym4.m11678K(this.zzi.zza().getCoroutineContext(), new zzdg(this, str, j, zzspVar, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzn(zzsc zzscVar, long j, Continuation continuation) throws zzbd {
        zzdk zzdkVar;
        if (continuation instanceof zzdk) {
            zzdkVar = (zzdk) continuation;
            int i = zzdkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdkVar = new zzdk(this, continuation);
            }
        } else {
            zzdkVar = new zzdk(this, continuation);
        }
        Object obj = zzdkVar.zza;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zzdkVar.zzc;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                zzdl zzdlVar = new zzdl(this, zzscVar, j, null);
                zzdkVar.zzc = 1;
                if (q65.m9063C(j, zzdlVar, zzdkVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        } catch (af4 e) {
            throw new zzbd(zzbb.zzb, zzba.zzb, e.getMessage());
        } catch (zzbd e2) {
            throw e2;
        } catch (Exception e3) {
            throw new zzbd(zzbb.zzb, zzba.zzap, e3.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzo(long j, Continuation continuation) throws zzbd {
        zzdr zzdrVar;
        zzen zzenVarZzf;
        Exception e;
        zzdt zzdtVar;
        zzen zzenVar;
        zzbd e2;
        af4 e3;
        if (continuation instanceof zzdr) {
            zzdrVar = (zzdr) continuation;
            int i = zzdrVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdrVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdrVar = new zzdr(this, continuation);
            }
        } else {
            zzdrVar = new zzdr(this, continuation);
        }
        Object obj = zzdrVar.zza;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zzdrVar.zzc;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            zzenVarZzf = this.zzb.zzf(22);
            try {
                zzds zzdsVar = new zzds(this, zzenVarZzf, null);
                zzdrVar.zzd = this;
                zzdrVar.zze = zzenVarZzf;
                zzdrVar.zzc = 1;
                Object objM9063C = q65.m9063C(j, zzdsVar, zzdrVar);
                if (objM9063C == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzdtVar = this;
                zzenVar = zzenVarZzf;
                obj = objM9063C;
            } catch (af4 e4) {
                e3 = e4;
                zzdtVar = this;
                zzenVar = zzenVarZzf;
                zzbd zzbdVarZzs = zzdtVar.zzs(e3, new zzbd(zzbb.zzc, zzba.zzb, e3.getMessage()));
                zzenVar.zzb(zzbdVarZzs);
                throw zzbdVarZzs;
            } catch (zzbd e5) {
                e2 = e5;
                if (nz1.m7903b(e2.zzb(), zzbb.zzc)) {
                    e2 = this.zzs(e2, e2);
                }
                zzenVarZzf.zzb(e2);
                throw e2;
            } catch (Exception e6) {
                e = e6;
                zzdtVar = this;
                zzenVar = zzenVarZzf;
                zzbd zzbdVarZzs2 = zzdtVar.zzs(e, new zzbd(zzbb.zzc, zzba.zzaw, e.getMessage()));
                zzenVar.zzb(zzbdVarZzs2);
                throw zzbdVarZzs2;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zzenVar = zzdrVar.zze;
            zzdtVar = zzdrVar.zzd;
            try {
                AbstractC2425a.m6890b(obj);
            } catch (af4 e7) {
                e3 = e7;
                zzbd zzbdVarZzs3 = zzdtVar.zzs(e3, new zzbd(zzbb.zzc, zzba.zzb, e3.getMessage()));
                zzenVar.zzb(zzbdVarZzs3);
                throw zzbdVarZzs3;
            } catch (zzbd e8) {
                e2 = e8;
                zzenVarZzf = zzenVar;
                this = zzdtVar;
                if (nz1.m7903b(e2.zzb(), zzbb.zzc)) {
                    e2 = this.zzs(e2, e2);
                }
                zzenVarZzf.zzb(e2);
                throw e2;
            } catch (Exception e9) {
                e = e9;
                zzbd zzbdVarZzs4 = zzdtVar.zzs(e, new zzbd(zzbb.zzc, zzba.zzaw, e.getMessage()));
                zzenVar.zzb(zzbdVarZzs4);
                throw zzbdVarZzs4;
            }
        }
        return (zzsc) obj;
    }

    public final void zzq(String str, zzsr zzsrVar) {
        zzen zzenVarZzf = zzu(str).zzf(29);
        try {
            List<zzst> listZzk = zzsrVar.zzk();
            int iM6505K = jh2.m6505K(j10.m6215t0(listZzk, 10));
            if (iM6505K < 16) {
                iM6505K = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM6505K);
            for (zzst zzstVar : listZzk) {
                linkedHashMap.put(zzstVar.zzg(), zzstVar.zzi());
            }
            zzt().zzb(linkedHashMap);
            this.zzc.zzg(zzsrVar);
            zzenVarZzf.zza();
        } catch (zzbd e) {
            zzenVarZzf.zzb(e);
        } catch (Exception e2) {
            zzenVarZzf.zzb(new zzbd(zzbb.zzb, zzba.zzas, e2.getMessage()));
        }
    }
}
