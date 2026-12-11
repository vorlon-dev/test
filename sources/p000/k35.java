package p000;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.measurement.internal.zzw;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.auth.AuthStateChannelStreamHandler;
import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k35 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8932a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8933b;

    public k35(z35 z35Var) {
        this.f8932a = 1;
        Objects.requireNonNull(z35Var);
        this.f8933b = z35Var;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x016d  */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 3;
        int i2 = 0;
        switch (this.f8932a) {
            case 0:
                l35 l35Var = (l35) ((kd1) this.f8933b).f9110b;
                l35Var.f9651b.m11715e(l35Var.f9651b.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 1:
                ((z35) this.f8933b).f20278s.m7649b(new n60(4, null, null));
                return;
            case 2:
                z45 z45Var = (z45) this.f8933b;
                z45Var.f20314x.lock();
                try {
                    z45Var.m11881j();
                    return;
                } finally {
                    z45Var.f20314x.unlock();
                }
            case 3:
                qt4 qt4Var = (qt4) this.f8933b;
                synchronized (qt4Var.f14388a) {
                    try {
                        if (qt4Var.m9403b()) {
                            Log.e("WakeLock", String.valueOf(qt4Var.f14397j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            qt4Var.m9405d();
                            if (qt4Var.m9403b()) {
                                qt4Var.f14390c = 1;
                                qt4Var.m9406e();
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 4:
                if (((TaskCompletionSource) this.f8933b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 5:
                qj5 qj5Var = (qj5) this.f8933b;
                try {
                    SQLiteDatabase sQLiteDatabaseM9235F0 = qj5Var.m9235F0();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("elapsed_time", (Long) 0L);
                    sQLiteDatabaseM9235F0.update("raw_events", contentValues, null, null);
                    return;
                } catch (SQLiteException e) {
                    cs5 cs5Var = ((gu5) qj5Var.f19021a).f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3248f.m12036b(e, "Failed to remove elapsed times from raw events table");
                    return;
                }
            case 6:
                a16 a16Var = ((r06) this.f8933b).f14508c;
                a16Var.m101Z(new ComponentName(((gu5) a16Var.f19021a).f6165a, "com.google.android.gms.measurement.AppMeasurementService"));
                return;
            case 7:
                a16 a16Var2 = ((r06) ((xx5) this.f8933b).f19273c).f14508c;
                au5 au5Var = ((gu5) a16Var2.f19021a).f6171v;
                gu5.m4323m(au5Var);
                au5Var.m1249X(new o06(a16Var2, i2));
                return;
            case 8:
                u16 u16Var = (u16) this.f8933b;
                f26 f26Var = (f26) u16Var.f16675c.f15405c;
                f26Var.mo1242N();
                gu5 gu5Var = (gu5) f26Var.f19021a;
                cs5 cs5Var2 = gu5Var.f6170f;
                Context context = gu5Var.f6165a;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3243B.m12035a("Application going to the background");
                bt5 bt5Var = gu5Var.f6169e;
                gu5.m4321k(bt5Var);
                bt5Var.f1737H.m10124b(true);
                f26Var.mo1242N();
                f26Var.f4749d = true;
                fh5 fh5Var = gu5Var.f6168d;
                if (!fh5Var.m3634d0()) {
                    long j = u16Var.f16674b;
                    d26 d26Var = f26Var.f4751f;
                    d26Var.m2864a(j, false, false);
                    d26Var.f3410c.m11326c();
                }
                long j2 = u16Var.f16673a;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3242A.m12036b(Long.valueOf(j2), "Application backgrounded at: timestamp_millis");
                zx5 zx5Var = gu5Var.f6146B;
                gu5.m4322l(zx5Var);
                zx5Var.mo1242N();
                gu5 gu5Var2 = (gu5) zx5Var.f19021a;
                zx5Var.m11056P();
                a16 a16VarM4331p = gu5Var2.m4331p();
                a16VarM4331p.mo1242N();
                a16VarM4331p.m11056P();
                if (a16VarM4331p.m97V()) {
                    j46 j46Var = ((gu5) a16VarM4331p.f19021a).f6173x;
                    gu5.m4321k(j46Var);
                    if (j46Var.m6264A0() >= 242600) {
                        a16 a16VarM4331p2 = gu5Var2.m4331p();
                        a16VarM4331p2.mo1242N();
                        a16VarM4331p2.m11056P();
                        a16VarM4331p2.m104c0(new lz5(a16VarM4331p2, a16VarM4331p2.m106e0(true), 2));
                    }
                } else {
                    a16 a16VarM4331p3 = gu5Var2.m4331p();
                    a16VarM4331p3.mo1242N();
                    a16VarM4331p3.m11056P();
                    a16VarM4331p3.m104c0(new lz5(a16VarM4331p3, a16VarM4331p3.m106e0(true), 2));
                }
                if (fh5Var.m3630Z(null, tq5.f16364N0)) {
                    j46 j46Var2 = gu5Var.f6173x;
                    gu5.m4321k(j46Var2);
                    long jM3627W = j46Var2.m6304u0(context.getPackageName(), fh5Var.f5057c) ? 1000L : fh5Var.m3627W(context.getPackageName(), tq5.f16345E);
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3244C.m12036b(Long.valueOf(jM3627W), "[sgtm] Scheduling batch upload with minimum latency in millis");
                    gu5.m4320j(gu5Var.f6154J);
                    gu5Var.f6154J.m7351S(jM3627W);
                    return;
                }
                return;
            case 9:
                throw new RuntimeException(((ExecutionException) this.f8933b).getCause());
            case 10:
                try {
                    va1.m10624b((ListenableFuture) this.f8933b);
                    return;
                } catch (ExecutionException e2) {
                    g36.m4012A().post(new k35(e2, 9));
                    return;
                }
            case 11:
                try {
                    va1.m10624b((v31) this.f8933b);
                    return;
                } catch (Exception e3) {
                    Log.w("PhFlagUpdateRegistry", "Failed to register flag update listener which may lead to stale flags.", e3);
                    return;
                }
            case 12:
                if (((Boolean) ((b56) this.f8933b).f1340c.get()).booleanValue()) {
                    Log.i("PhenotypeProcessReaper", "Killing process to refresh experiment configuration");
                    Process.killProcess(Process.myPid());
                    System.exit(0);
                    return;
                }
                return;
            case 13:
                try {
                    va1.m10624b((w31) this.f8933b);
                    return;
                } catch (Exception e4) {
                    if (Log.isLoggable("StorageInfoHandler", 3)) {
                        Log.d("StorageInfoHandler", "Failed to get storage info from GMS", e4);
                        return;
                    }
                    return;
                }
            case 14:
                ((zzw) this.f8933b).zza();
                return;
            case 15:
                gu5 gu5Var3 = (gu5) this.f8933b;
                j46 j46Var3 = gu5Var3.f6173x;
                zx5 zx5Var2 = gu5Var3.f6146B;
                gu5.m4321k(j46Var3);
                j46Var3.mo1242N();
                if (j46Var3.m6300m0() != 1) {
                    cs5 cs5Var3 = gu5Var3.f6170f;
                    gu5.m4323m(cs5Var3);
                    cs5Var3.f3251x.m12035a("registerTrigger called but app not eligible");
                    return;
                }
                gu5.m4322l(zx5Var2);
                zx5Var2.mo1242N();
                fw5 fw5Var = zx5Var2.f20812A;
                if (fw5Var != null) {
                    fw5Var.m11326c();
                }
                gu5.m4322l(zx5Var2);
                new Thread(new ew5(zx5Var2, i)).start();
                return;
            default:
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f8933b;
                Iterator it = firebaseAuth.f2657c.iterator();
                while (it.hasNext()) {
                    C2833tg c2833tg = (C2833tg) ((g01) it.next());
                    AuthStateChannelStreamHandler.onListen$lambda$0(c2833tg.f16075a, c2833tg.f16076b, c2833tg.f16077c, firebaseAuth);
                }
                return;
        }
    }

    public /* synthetic */ k35(Object obj, int i) {
        this.f8932a = i;
        this.f8933b = obj;
    }
}
