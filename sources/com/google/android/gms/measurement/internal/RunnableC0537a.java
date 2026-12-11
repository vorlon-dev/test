package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteDatabase;
import p000.bf0;
import p000.cs5;
import p000.d16;
import p000.fh5;
import p000.g95;
import p000.gu5;
import p000.l95;
import p000.lh0;
import p000.ls5;
import p000.pt5;
import p000.qj5;
import p000.sq5;
import p000.t26;
import p000.tq5;
import p000.ws5;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0537a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2455a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2456b;

    public RunnableC0537a(zzhb zzhbVar, boolean z) {
        this.f2456b = zzhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2455a;
        Object obj = this.f2456b;
        switch (i) {
            case 0:
                ((zzhb) obj).zzc().m2071N();
                break;
            default:
                C0538b c0538b = (C0538b) obj;
                c0538b.mo2084c().mo1242N();
                c0538b.f2493z = new l95(c0538b);
                qj5 qj5Var = new qj5(c0538b);
                qj5Var.m4805Q();
                c0538b.f2485c = qj5Var;
                pt5 pt5Var = c0538b.f2483a;
                fh5 fh5VarM2091f0 = c0538b.m2091f0();
                lh0.m7228k(pt5Var);
                fh5VarM2091f0.f5058d = pt5Var;
                d16 d16Var = new d16(c0538b);
                d16Var.m4805Q();
                c0538b.f2491x = d16Var;
                g95 g95Var = new g95(c0538b);
                g95Var.m4805Q();
                c0538b.f2488f = g95Var;
                ls5 ls5Var = new ls5(c0538b, 1);
                ls5Var.m4805Q();
                c0538b.f2490w = ls5Var;
                t26 t26Var = new t26(c0538b);
                t26Var.m4805Q();
                c0538b.f2487e = t26Var;
                c0538b.f2486d = new zzhb(c0538b);
                if (c0538b.f2464G != c0538b.f2465H) {
                    c0538b.mo2082b().f3248f.m12037c(Integer.valueOf(c0538b.f2464G), Integer.valueOf(c0538b.f2465H), "Not all upload components initialized");
                }
                c0538b.f2459B.set(true);
                c0538b.mo2082b().f3244C.m12035a("UploadController is now fully initialized");
                c0538b.mo2084c().mo1242N();
                qj5 qj5Var2 = c0538b.f2485c;
                C0538b.m2059U(qj5Var2);
                qj5Var2.m9260Y();
                qj5 qj5Var3 = c0538b.f2485c;
                C0538b.m2059U(qj5Var3);
                qj5Var3.mo1242N();
                qj5Var3.m4804P();
                if (qj5Var3.m9286z0()) {
                    sq5 sq5Var = tq5.f16440u0;
                    if (((Long) sq5Var.m9898a(null)).longValue() != 0) {
                        SQLiteDatabase sQLiteDatabaseM9235F0 = qj5Var3.m9235F0();
                        gu5 gu5Var = (gu5) qj5Var3.f19021a;
                        gu5Var.f6175z.getClass();
                        int iDelete = sQLiteDatabaseM9235F0.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(sq5Var.m9898a(null))});
                        if (iDelete > 0) {
                            cs5 cs5Var = gu5Var.f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3244C.m12036b(Integer.valueOf(iDelete), "Deleted stale trigger uris. rowsDeleted");
                        }
                    }
                }
                if (c0538b.f2491x.f3384w.m11090a() == 0) {
                    ws5 ws5Var = c0538b.f2491x.f3384w;
                    c0538b.mo2088e().getClass();
                    ws5Var.m11091b(System.currentTimeMillis());
                }
                c0538b.m2071N();
                break;
        }
    }

    public RunnableC0537a(C0538b c0538b, bf0 bf0Var) {
        this.f2456b = c0538b;
    }
}
