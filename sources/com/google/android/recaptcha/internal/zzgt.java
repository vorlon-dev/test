package com.google.android.recaptcha.internal;

import java.lang.reflect.Proxy;
import p000.nl5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgt implements zzgx {
    public static final zzgt zza = new zzgt();

    private zzgt() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i, zzgd zzgdVar, zzue... zzueVarArr) throws zzce {
        int length = zzueVarArr.length;
        if (length != 4 && length != 5) {
            nl5.m7795c(4, 3, null);
            return;
        }
        Object objZza = zzgdVar.zzc().zza(zzueVarArr[0]);
        if (true != (objZza instanceof Integer)) {
            objZza = null;
        }
        Integer num = (Integer) objZza;
        if (num == null) {
            nl5.m7795c(4, 5, null);
            return;
        }
        int iIntValue = num.intValue();
        Object objZza2 = zzgdVar.zzc().zza(zzueVarArr[1]);
        if (true != (objZza2 instanceof Integer)) {
            objZza2 = null;
        }
        Integer num2 = (Integer) objZza2;
        if (num2 == null) {
            nl5.m7795c(4, 5, null);
            return;
        }
        int iIntValue2 = num2.intValue();
        Object objZza3 = zzgdVar.zzc().zza(zzueVarArr[2]);
        if (true != (objZza3 instanceof String)) {
            objZza3 = null;
        }
        String str = (String) objZza3;
        if (str == null) {
            nl5.m7795c(4, 5, null);
            return;
        }
        String strZza = zzgdVar.zzh().zza(str);
        Object objZza4 = zzgdVar.zzc().zza(zzueVarArr[3]);
        if (true != (objZza4 instanceof String)) {
            objZza4 = null;
        }
        String str2 = (String) objZza4;
        if (str2 == null) {
            nl5.m7795c(4, 5, null);
            return;
        }
        String strZza2 = zzgdVar.zzh().zza(str2);
        Object objZza5 = length == 5 ? zzgdVar.zzc().zza(zzueVarArr[4]) : null;
        zzfz zzfzVar = new zzfz(iIntValue2);
        try {
            Class clsZza = zzgc.zza(strZza);
            zzgdVar.zzc().zze(iIntValue, Proxy.newProxyInstance(clsZza.getClassLoader(), new Class[]{clsZza}, new zzga(zzfzVar, strZza2, objZza5)));
            zzgdVar.zzc().zze(i, zzfzVar);
        } catch (Exception e) {
            nl5.m7795c(6, 20, e);
        }
    }
}
