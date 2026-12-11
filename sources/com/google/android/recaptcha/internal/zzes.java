package com.google.android.recaptcha.internal;

import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Timer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.gk5;
import p000.lr0;
import p000.qa0;
import p000.rw3;
import p000.uz1;
import p000.y12;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzes implements zzeo {
    private static Timer zza;
    private final Context zzb;
    private final zzet zzc;
    private final qa0 zzd;
    private final zzei zze;

    public zzes(Context context, zzet zzetVar, qa0 qa0Var) {
        this.zzb = context;
        this.zzc = zzetVar;
        this.zzd = qa0Var;
        zzei zzeiVar = null;
        try {
            zzei zzeiVar2 = zzei.zzd;
            zzeiVar2 = zzeiVar2 == null ? new zzei(context, null) : zzeiVar2;
            zzei.zzd = zzeiVar2;
            zzeiVar = zzeiVar2;
        } catch (Exception unused) {
        }
        this.zze = zzeiVar;
        zzh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg() throws IOException {
        ArrayList<List> arrayList;
        Iterator it;
        zzei zzeiVar;
        zzei zzeiVar2 = this.zze;
        if (zzeiVar2 != null) {
            List listZzd = zzeiVar2.zzd();
            listZzd.getClass();
            gk5.m4206d(20, 20);
            Continuation continuation = null;
            int i = 1;
            if (listZzd instanceof RandomAccess) {
                int size = listZzd.size();
                arrayList = new ArrayList((size / 20) + (size % 20 == 0 ? 0 : 1));
                for (int i2 = 0; i2 >= 0 && i2 < size; i2 += 20) {
                    int i3 = size - i2;
                    if (20 <= i3) {
                        i3 = 20;
                    }
                    ArrayList arrayList2 = new ArrayList(i3);
                    for (int i4 = 0; i4 < i3; i4++) {
                        arrayList2.add(listZzd.get(i4 + i2));
                    }
                    arrayList.add(arrayList2);
                }
            } else {
                arrayList = new ArrayList();
                Iterator it2 = listZzd.iterator();
                it2.getClass();
                if (it2.hasNext()) {
                    y12 y12Var = new y12(it2, continuation, i);
                    rw3 rw3Var = new rw3();
                    rw3Var.f15056c = uz1.createCoroutineUnintercepted(y12Var, rw3Var, rw3Var);
                    it = rw3Var;
                } else {
                    it = lr0.f10146a;
                }
                while (it.hasNext()) {
                    arrayList.add((List) it.next());
                }
            }
            for (List<zzej> list : arrayList) {
                zzrd zzrdVarZzi = zzrf.zzi();
                ArrayList arrayList3 = new ArrayList();
                for (zzej zzejVar : list) {
                    try {
                        zztx zztxVarZzk = zztx.zzk(zzkh.zzg().zzj(zzejVar.zzc()));
                        int iZzN = zztxVarZzk.zzN();
                        int i5 = iZzN - 1;
                        if (iZzN == 0) {
                            throw null;
                        }
                        if (i5 == 0) {
                            zzrdVarZzi.zzq(zztxVarZzk.zzf());
                        } else if (i5 == 1) {
                            zzrdVarZzi.zzr(zztxVarZzk.zzg());
                        } else {
                            if (i5 != 2) {
                                C0522cg.m1945e();
                                return;
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                        arrayList3.add(zzejVar);
                    } catch (Exception unused) {
                        zzei zzeiVar3 = this.zze;
                        if (zzeiVar3 != null) {
                            zzeiVar3.zzf(zzejVar);
                        }
                    }
                }
                if (zzrdVarZzi.zzf() + zzrdVarZzi.zze() != 0) {
                    if (this.zzc.zza(((zzrf) zzrdVarZzi.zzk()).zzd()) && (zzeiVar = this.zze) != null) {
                        zzeiVar.zza(arrayList3);
                    }
                }
            }
        }
    }

    private final void zzh() {
        if (zza == null) {
            Timer timer = new Timer();
            zza = timer;
            timer.schedule(new zzep(this), 120000L, 120000L);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzeo
    public final void zza(zztx zztxVar) {
        ym4.m11704s(this.zzd, null, new zzer(this, zztxVar, null), 3);
        zzh();
    }
}
