package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a16 extends wq5 {

    /* JADX INFO: renamed from: c */
    public final r06 f28c;

    /* JADX INFO: renamed from: d */
    public zq5 f29d;

    /* JADX INFO: renamed from: e */
    public volatile Boolean f30e;

    /* JADX INFO: renamed from: f */
    public final sz5 f31f;

    /* JADX INFO: renamed from: v */
    public ScheduledExecutorService f32v;

    /* JADX INFO: renamed from: w */
    public final C2562nf f33w;

    /* JADX INFO: renamed from: x */
    public final ArrayList f34x;

    /* JADX INFO: renamed from: y */
    public final sz5 f35y;

    public a16(gu5 gu5Var) {
        super(gu5Var);
        this.f34x = new ArrayList();
        this.f33w = new C2562nf(gu5Var.f6175z);
        this.f28c = new r06(this);
        this.f31f = new sz5(this, gu5Var, 0);
        this.f35y = new sz5(this, gu5Var, 1);
    }

    @Override // p000.wq5
    /* JADX INFO: renamed from: R */
    public final boolean mo93R() {
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final void m94S(AtomicReference atomicReference) {
        mo1242N();
        m11056P();
        m104c0(new uk0(this, atomicReference, m106e0(false)));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX INFO: renamed from: T */
    public final void m95T(Bundle bundle) {
        boolean z;
        boolean zM8936V;
        mo1242N();
        m11056P();
        pk5 pk5Var = new pk5(bundle);
        m102a0();
        gu5 gu5Var = (gu5) this.f19021a;
        if (gu5Var.f6168d.m3630Z(null, tq5.f16382W0)) {
            pr5 pr5VarM4330o = gu5Var.m4330o();
            gu5 gu5Var2 = (gu5) pr5VarM4330o.f19021a;
            j46 j46Var = gu5Var2.f6173x;
            cs5 cs5Var = gu5Var2.f6170f;
            gu5.m4321k(j46Var);
            byte[] bArrM6263y0 = j46.m6263y0(pk5Var);
            if (bArrM6263y0 == null) {
                gu5.m4323m(cs5Var);
                cs5Var.f3249v.m12035a("Null default event parameters; not writing to database");
            } else {
                if (bArrM6263y0.length > 131072) {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3249v.m12035a("Default event parameters too long for local database. Sending directly to service");
                } else {
                    zM8936V = pr5VarM4330o.m8936V(4, bArrM6263y0);
                }
                if (zM8936V) {
                    z = true;
                } else {
                    z = false;
                }
            }
            zM8936V = false;
            if (zM8936V) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        m104c0(new yq5(this, m106e0(false), z, pk5Var, bundle));
    }

    /* JADX INFO: renamed from: U */
    public final void m96U() {
        mo1242N();
        m11056P();
        if (m107f0()) {
            return;
        }
        if (m97V()) {
            r06 r06Var = this.f28c;
            a16 a16Var = r06Var.f14508c;
            a16Var.mo1242N();
            Context context = ((gu5) a16Var.f19021a).f6165a;
            synchronized (r06Var) {
                try {
                    if (r06Var.f14506a) {
                        cs5 cs5Var = ((gu5) r06Var.f14508c.f19021a).f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3244C.m12035a("Connection attempt already in progress");
                        return;
                    } else {
                        if (r06Var.f14507b != null && (r06Var.f14507b.m11719s() || r06Var.f14507b.m11718r())) {
                            cs5 cs5Var2 = ((gu5) r06Var.f14508c.f19021a).f6170f;
                            gu5.m4323m(cs5Var2);
                            cs5Var2.f3244C.m12035a("Already awaiting connection attempt");
                            return;
                        }
                        r06Var.f14507b = new ur5(context, Looper.getMainLooper(), q46.m9033a(context), de1.f3609b, 93, r06Var, r06Var, null);
                        cs5 cs5Var3 = ((gu5) r06Var.f14508c.f19021a).f6170f;
                        gu5.m4323m(cs5Var3);
                        cs5Var3.f3244C.m12035a("Connecting to remote service");
                        r06Var.f14506a = true;
                        lh0.m7228k(r06Var.f14507b);
                        r06Var.f14507b.m11712a();
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        gu5 gu5Var = (gu5) this.f19021a;
        if (gu5Var.f6168d.m3622R()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = gu5Var.f6165a.getPackageManager().queryIntentServices(new Intent().setClassName(gu5Var.f6165a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            cs5 cs5Var4 = gu5Var.f6170f;
            gu5.m4323m(cs5Var4);
            cs5Var4.f3248f.m12035a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(gu5Var.f6165a, "com.google.android.gms.measurement.AppMeasurementService"));
        r06 r06Var2 = this.f28c;
        a16 a16Var2 = r06Var2.f14508c;
        a16Var2.mo1242N();
        Context context2 = ((gu5) a16Var2.f19021a).f6165a;
        r60 r60VarM9466b = r60.m9466b();
        synchronized (r06Var2) {
            try {
                boolean z = r06Var2.f14506a;
                a16 a16Var3 = r06Var2.f14508c;
                if (z) {
                    cs5 cs5Var5 = ((gu5) a16Var3.f19021a).f6170f;
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3244C.m12035a("Connection attempt already in progress");
                } else {
                    cs5 cs5Var6 = ((gu5) a16Var3.f19021a).f6170f;
                    gu5.m4323m(cs5Var6);
                    cs5Var6.f3244C.m12035a("Using local app measurement service");
                    r06Var2.f14506a = true;
                    r60VarM9466b.m9467a(context2, intent, a16Var3.f28c, TsExtractor.TS_STREAM_TYPE_AC3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final boolean m97V() {
        mo1242N();
        m11056P();
        if (this.f30e == null) {
            mo1242N();
            m11056P();
            gu5 gu5Var = (gu5) this.f19021a;
            bt5 bt5Var = gu5Var.f6169e;
            gu5.m4321k(bt5Var);
            bt5Var.mo1242N();
            boolean z = false;
            Boolean boolValueOf = !bt5Var.m1640S().contains("use_service") ? null : Boolean.valueOf(bt5Var.m1640S().getBoolean("use_service", false));
            boolean z2 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                jr5 jr5VarM4333r = ((gu5) this.f19021a).m4333r();
                jr5VarM4333r.m11056P();
                if (jr5VarM4333r.f8646C == 1) {
                    z = true;
                } else {
                    cs5 cs5Var = gu5Var.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3244C.m12035a("Checking service availability");
                    j46 j46Var = gu5Var.f6173x;
                    gu5.m4321k(j46Var);
                    int iM3058c = de1.f3609b.m3058c(((gu5) j46Var.f19021a).f6165a, 12451000);
                    if (iM3058c == 0) {
                        cs5 cs5Var2 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3244C.m12035a("Service available");
                    } else if (iM3058c == 1) {
                        cs5 cs5Var3 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var3);
                        cs5Var3.f3244C.m12035a("Service missing");
                    } else if (iM3058c != 2) {
                        if (iM3058c != 3) {
                            cs5 cs5Var4 = gu5Var.f6170f;
                            if (iM3058c == 9) {
                                gu5.m4323m(cs5Var4);
                                cs5Var4.f3251x.m12035a("Service invalid");
                            } else if (iM3058c != 18) {
                                gu5.m4323m(cs5Var4);
                                cs5Var4.f3251x.m12036b(Integer.valueOf(iM3058c), "Unexpected service status");
                            } else {
                                gu5.m4323m(cs5Var4);
                                cs5Var4.f3251x.m12035a("Service updating");
                            }
                        } else {
                            cs5 cs5Var5 = gu5Var.f6170f;
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3251x.m12035a("Service disabled");
                        }
                        z2 = false;
                    } else {
                        cs5 cs5Var6 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var6);
                        cs5Var6.f3243B.m12035a("Service container out of date");
                        j46 j46Var2 = gu5Var.f6173x;
                        gu5.m4321k(j46Var2);
                        if (j46Var2.m6264A0() >= 17443) {
                            z = boolValueOf == null;
                            z2 = false;
                        }
                    }
                    z = true;
                }
                if (!z && gu5Var.f6168d.m3622R()) {
                    cs5 cs5Var7 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var7);
                    cs5Var7.f3248f.m12035a("No way to upload. Consider using the full version of Analytics");
                } else if (z2) {
                    bt5 bt5Var2 = gu5Var.f6169e;
                    gu5.m4321k(bt5Var2);
                    bt5Var2.mo1242N();
                    SharedPreferences.Editor editorEdit = bt5Var2.m1640S().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z2 = z;
            }
            this.f30e = Boolean.valueOf(z2);
        }
        return this.f30e.booleanValue();
    }

    /* JADX INFO: renamed from: W */
    public final void m98W() {
        mo1242N();
        m11056P();
        r06 r06Var = this.f28c;
        if (r06Var.f14507b != null && (r06Var.f14507b.m11718r() || r06Var.f14507b.m11719s())) {
            r06Var.f14507b.m11714d();
        }
        r06Var.f14507b = null;
        try {
            r60.m9466b().m9468c(((gu5) this.f19021a).f6165a, r06Var);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f29d = null;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m99X() {
        mo1242N();
        m11056P();
        if (!m97V()) {
            return true;
        }
        j46 j46Var = ((gu5) this.f19021a).f6173x;
        gu5.m4321k(j46Var);
        return j46Var.m6264A0() >= ((Integer) tq5.f16356J0.m9898a(null)).intValue();
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m100Y() {
        mo1242N();
        m11056P();
        if (!m97V()) {
            return true;
        }
        j46 j46Var = ((gu5) this.f19021a).f6173x;
        gu5.m4321k(j46Var);
        return j46Var.m6264A0() >= 241200;
    }

    /* JADX INFO: renamed from: Z */
    public final void m101Z(ComponentName componentName) {
        mo1242N();
        if (this.f29d != null) {
            this.f29d = null;
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12036b(componentName, "Disconnected from device MeasurementService");
            mo1242N();
            m96U();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m102a0() {
        ((gu5) this.f19021a).getClass();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m103b0() {
        mo1242N();
        C2562nf c2562nf = this.f33w;
        ((jc4) c2562nf.f11123b).getClass();
        c2562nf.f11122a = SystemClock.elapsedRealtime();
        ((gu5) this.f19021a).getClass();
        this.f31f.m11325b(((Long) tq5.f16385Y.m9898a(null)).longValue());
    }

    /* JADX INFO: renamed from: c0 */
    public final void m104c0(Runnable runnable) {
        mo1242N();
        if (m107f0()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f34x;
        long size = arrayList.size();
        gu5 gu5Var = (gu5) this.f19021a;
        gu5Var.getClass();
        if (size >= 1000) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.f35y.m11325b(60000L);
            m96U();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m105d0() {
        mo1242N();
        gu5 gu5Var = (gu5) this.f19021a;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        zr5 zr5Var = cs5Var.f3244C;
        ArrayList arrayList = this.f34x;
        zr5Var.m12036b(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e) {
                cs5 cs5Var2 = gu5Var.f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12036b(e, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.f35y.m11326c();
    }

    /* JADX INFO: renamed from: e0 */
    public final t56 m106e0(boolean z) {
        long jAbs;
        Pair pair;
        gu5 gu5Var = (gu5) this.f19021a;
        gu5Var.getClass();
        jr5 jr5VarM4333r = gu5Var.m4333r();
        String strM7636l = null;
        if (z) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            gu5 gu5Var2 = (gu5) cs5Var.f19021a;
            bt5 bt5Var = gu5Var2.f6169e;
            gu5.m4321k(bt5Var);
            if (bt5Var.f1746e != null) {
                bt5 bt5Var2 = gu5Var2.f6169e;
                gu5.m4321k(bt5Var2);
                ys5 ys5Var = bt5Var2.f1746e;
                bt5 bt5Var3 = (bt5) ys5Var.f19993e;
                bt5Var3.mo1242N();
                bt5Var3.mo1242N();
                long j = ((bt5) ys5Var.f19993e).m1640S().getLong((String) ys5Var.f19990b, 0L);
                if (j == 0) {
                    ys5Var.m11741b();
                    jAbs = 0;
                } else {
                    ((gu5) bt5Var3.f19021a).f6175z.getClass();
                    jAbs = Math.abs(j - System.currentTimeMillis());
                }
                long j2 = ys5Var.f19989a;
                if (jAbs < j2) {
                    pair = null;
                } else if (jAbs > j2 + j2) {
                    ys5Var.m11741b();
                    pair = null;
                } else {
                    String string = bt5Var3.m1640S().getString((String) ys5Var.f19992d, null);
                    long j3 = bt5Var3.m1640S().getLong((String) ys5Var.f19991c, 0L);
                    ys5Var.m11741b();
                    pair = (string == null || j3 <= 0) ? bt5.f1729O : new Pair(string, Long.valueOf(j3));
                }
                if (pair != null && pair != bt5.f1729O) {
                    String strValueOf = String.valueOf(pair.second);
                    String str = (String) pair.first;
                    strM7636l = n32.m7636l(new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length()), strValueOf, ServerSentEventKt.COLON, str);
                }
            }
        }
        return jr5VarM4333r.m6577S(strM7636l);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m107f0() {
        mo1242N();
        m11056P();
        return this.f29d != null;
    }

    /* JADX WARN: Code duplicated, block: B:258:0x043a A[Catch: all -> 0x0476, TRY_ENTER, TryCatch #52 {all -> 0x0476, blocks: (B:268:0x0466, B:258:0x043a, B:260:0x0440, B:261:0x0443, B:278:0x0487, B:207:0x0371, B:209:0x037b, B:214:0x038c), top: B:395:0x0466 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0452  */
    /* JADX WARN: Code duplicated, block: B:271:0x046d  */
    /* JADX WARN: Code duplicated, block: B:273:0x0472 A[PHI: r4 r6 r23 r24 r26 r36 r37
  0x0472: PHI (r4v15 android.database.sqlite.SQLiteDatabase) = 
  (r4v12 android.database.sqlite.SQLiteDatabase)
  (r4v13 android.database.sqlite.SQLiteDatabase)
  (r4v16 android.database.sqlite.SQLiteDatabase)
 binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
  0x0472: PHI (r6v5 int) = (r6v3 int), (r6v3 int), (r6v6 int) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
  0x0472: PHI (r23v9 int) = (r23v6 int), (r23v7 int), (r23v10 int) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
  0x0472: PHI (r24v9 java.lang.String) = (r24v6 java.lang.String), (r24v7 java.lang.String), (r24v10 java.lang.String) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
  0x0472: PHI (r26v9 java.lang.String) = (r26v6 java.lang.String), (r26v7 java.lang.String), (r26v10 java.lang.String) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
  0x0472: PHI (r36v9 int) = (r36v6 int), (r36v7 int), (r36v10 int) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
  0x0472: PHI (r37v9 java.lang.String) = (r37v6 java.lang.String), (r37v7 java.lang.String), (r37v10 java.lang.String) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:280:0x0496  */
    /* JADX WARN: Code duplicated, block: B:285:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:287:0x04af  */
    /* JADX WARN: Code duplicated, block: B:292:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:293:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:300:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:302:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:304:0x0505  */
    /* JADX WARN: Code duplicated, block: B:305:0x058f  */
    /* JADX WARN: Code duplicated, block: B:316:0x05bc A[Catch: RemoteException -> 0x05ea, TRY_LEAVE, TryCatch #43 {RemoteException -> 0x05ea, blocks: (B:314:0x05b1, B:316:0x05bc), top: B:387:0x05b1 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:337:0x0626  */
    /* JADX WARN: Code duplicated, block: B:339:0x062a  */
    /* JADX WARN: Code duplicated, block: B:341:0x064b  */
    /* JADX WARN: Code duplicated, block: B:347:0x066a  */
    /* JADX WARN: Code duplicated, block: B:353:0x0682  */
    /* JADX WARN: Code duplicated, block: B:361:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:379:0x0657 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x066e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x0597 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x049c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x049c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x049c A[SYNTHETIC] */
    /* JADX INFO: renamed from: g0 */
    public final void m108g0(zq5 zq5Var, AbstractC1554i2 abstractC1554i2, t56 t56Var) throws Throwable {
        ArrayList arrayList;
        gu5 gu5Var;
        Context context;
        cs5 cs5Var;
        int i;
        SQLiteDatabase sQLiteDatabaseM8935U;
        int i2;
        int i3;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursorQuery2;
        long j;
        String str;
        String[] strArr;
        int i4;
        long j2;
        String string;
        pk5 pk5VarCreateFromParcel;
        int i5;
        kd5 kd5VarCreateFromParcel;
        f46 f46VarCreateFromParcel;
        int size;
        int size2;
        int i6;
        nr5 nr5Var;
        AbstractC1554i2 abstractC1554i3;
        sq5 sq5Var;
        gu5 gu5Var2;
        Context context2;
        cs5 cs5Var2;
        long jElapsedRealtime;
        long j3;
        long jCurrentTimeMillis;
        String str2;
        mo1242N();
        m11056P();
        m102a0();
        gu5 gu5Var3 = (gu5) this.f19021a;
        gu5Var3.getClass();
        Context context3 = gu5Var3.f6165a;
        fh5 fh5Var = gu5Var3.f6168d;
        cs5 cs5Var3 = gu5Var3.f6170f;
        jc4 jc4Var = gu5Var3.f6175z;
        int i7 = 100;
        t56 t56Var2 = t56Var;
        int i8 = 0;
        for (int i9 = 100; i8 < 1001 && i9 == i7; i9 = size) {
            ArrayList arrayList2 = new ArrayList();
            pr5 pr5VarM4330o = gu5Var3.m4330o();
            String str3 = "entry";
            int i10 = i7;
            String str4 = "type";
            String str5 = "rowid";
            jc4 jc4Var2 = jc4Var;
            gu5 gu5Var4 = (gu5) pr5VarM4330o.f19021a;
            pr5VarM4330o.mo1242N();
            int i11 = i8;
            if (pr5VarM4330o.f13603d) {
                gu5Var = gu5Var3;
                context = context3;
                cs5Var = cs5Var3;
            } else {
                arrayList = new ArrayList();
                gu5Var = gu5Var3;
                if (((gu5) pr5VarM4330o.f19021a).f6165a.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i12 = 5;
                    context = context3;
                    cs5Var = cs5Var3;
                    int i13 = 0;
                    int i14 = 5;
                    while (true) {
                        if (i13 < i12) {
                            try {
                                sQLiteDatabaseM8935U = pr5VarM4330o.m8935U();
                                if (sQLiteDatabaseM8935U == null) {
                                    try {
                                        try {
                                            pr5VarM4330o.f13603d = true;
                                        } catch (Throwable th) {
                                            th = th;
                                            sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                            cursor = null;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseM8935U != null) {
                                                sQLiteDatabaseM8935U.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused) {
                                        i2 = i13;
                                        str5 = str5;
                                        i3 = 5;
                                        str4 = str4;
                                        cursorQuery = null;
                                        try {
                                            SystemClock.sleep(i14);
                                            i14 += 20;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseM8935U != null) {
                                                sQLiteDatabaseM8935U.close();
                                            }
                                            i13 = i2 + 1;
                                            i12 = i3;
                                            str4 = str4;
                                            str3 = str3;
                                            str5 = str5;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor = cursorQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseM8935U != null) {
                                                sQLiteDatabaseM8935U.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteFullException e) {
                                        e = e;
                                        i2 = i13;
                                        str5 = str5;
                                        i3 = 5;
                                        str4 = str4;
                                        cursorQuery = null;
                                        cs5 cs5Var4 = gu5Var4.f6170f;
                                        gu5.m4323m(cs5Var4);
                                        cs5Var4.f3248f.m12036b(e, "Error reading entries from local database");
                                        pr5VarM4330o.f13603d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseM8935U != null) {
                                            sQLiteDatabaseM8935U.close();
                                        }
                                        i13 = i2 + 1;
                                        i12 = i3;
                                        str4 = str4;
                                        str3 = str3;
                                        str5 = str5;
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        i2 = i13;
                                        str5 = str5;
                                        i3 = 5;
                                        str4 = str4;
                                        cursorQuery = null;
                                        if (sQLiteDatabaseM8935U != null) {
                                            sQLiteDatabaseM8935U.endTransaction();
                                        }
                                        cs5 cs5Var5 = gu5Var4.f6170f;
                                        gu5.m4323m(cs5Var5);
                                        cs5Var5.f3248f.m12036b(e, "Error reading entries from local database");
                                        pr5VarM4330o.f13603d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseM8935U != null) {
                                            sQLiteDatabaseM8935U.close();
                                        }
                                        i13 = i2 + 1;
                                        i12 = i3;
                                        str4 = str4;
                                        str3 = str3;
                                        str5 = str5;
                                    }
                                } else {
                                    sQLiteDatabaseM8935U.beginTransaction();
                                    try {
                                        cursorQuery2 = sQLiteDatabaseM8935U.query("messages", new String[]{str5}, "type=?", new String[]{"3"}, null, null, "rowid desc", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                                        try {
                                            long j4 = -1;
                                            if (cursorQuery2.moveToFirst()) {
                                                i2 = i13;
                                                try {
                                                    j = cursorQuery2.getLong(0);
                                                    try {
                                                        cursorQuery2.close();
                                                    } catch (SQLiteDatabaseLockedException unused2) {
                                                        str5 = str5;
                                                        i3 = 5;
                                                        str4 = str4;
                                                        cursorQuery = null;
                                                        SystemClock.sleep(i14);
                                                        i14 += 20;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseM8935U != null) {
                                                            sQLiteDatabaseM8935U.close();
                                                        }
                                                        i13 = i2 + 1;
                                                        i12 = i3;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        str5 = str5;
                                                    } catch (SQLiteFullException e3) {
                                                        e = e3;
                                                        str5 = str5;
                                                        i3 = 5;
                                                        str4 = str4;
                                                        cursorQuery = null;
                                                        cs5 cs5Var6 = gu5Var4.f6170f;
                                                        gu5.m4323m(cs5Var6);
                                                        cs5Var6.f3248f.m12036b(e, "Error reading entries from local database");
                                                        pr5VarM4330o.f13603d = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseM8935U != null) {
                                                            sQLiteDatabaseM8935U.close();
                                                        }
                                                        i13 = i2 + 1;
                                                        i12 = i3;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        str5 = str5;
                                                    } catch (SQLiteException e4) {
                                                        e = e4;
                                                        str5 = str5;
                                                        i3 = 5;
                                                        str4 = str4;
                                                        cursorQuery = null;
                                                        if (sQLiteDatabaseM8935U != null && sQLiteDatabaseM8935U.inTransaction()) {
                                                            sQLiteDatabaseM8935U.endTransaction();
                                                        }
                                                        cs5 cs5Var7 = gu5Var4.f6170f;
                                                        gu5.m4323m(cs5Var7);
                                                        cs5Var7.f3248f.m12036b(e, "Error reading entries from local database");
                                                        pr5VarM4330o.f13603d = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseM8935U != null) {
                                                            sQLiteDatabaseM8935U.close();
                                                        }
                                                        i13 = i2 + 1;
                                                        i12 = i3;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        str5 = str5;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    i3 = 5;
                                                    if (cursorQuery2 != null) {
                                                        try {
                                                            cursorQuery2.close();
                                                        } catch (SQLiteDatabaseLockedException unused3) {
                                                            cursorQuery = null;
                                                            SystemClock.sleep(i14);
                                                            i14 += 20;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseM8935U != null) {
                                                                sQLiteDatabaseM8935U.close();
                                                            }
                                                            i13 = i2 + 1;
                                                            i12 = i3;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            str5 = str5;
                                                        } catch (SQLiteFullException e5) {
                                                            e = e5;
                                                            cursorQuery = null;
                                                            cs5 cs5Var8 = gu5Var4.f6170f;
                                                            gu5.m4323m(cs5Var8);
                                                            cs5Var8.f3248f.m12036b(e, "Error reading entries from local database");
                                                            pr5VarM4330o.f13603d = true;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseM8935U != null) {
                                                                sQLiteDatabaseM8935U.close();
                                                            }
                                                            i13 = i2 + 1;
                                                            i12 = i3;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            str5 = str5;
                                                        } catch (SQLiteException e6) {
                                                            e = e6;
                                                            cursorQuery = null;
                                                            if (sQLiteDatabaseM8935U != null) {
                                                                sQLiteDatabaseM8935U.endTransaction();
                                                            }
                                                            cs5 cs5Var9 = gu5Var4.f6170f;
                                                            gu5.m4323m(cs5Var9);
                                                            cs5Var9.f3248f.m12036b(e, "Error reading entries from local database");
                                                            pr5VarM4330o.f13603d = true;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseM8935U != null) {
                                                                sQLiteDatabaseM8935U.close();
                                                            }
                                                            i13 = i2 + 1;
                                                            i12 = i3;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            str5 = str5;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            cursor = null;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                            }
                                                            if (sQLiteDatabaseM8935U != null) {
                                                                sQLiteDatabaseM8935U.close();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                i2 = i13;
                                                cursorQuery2.close();
                                                j = -1;
                                            }
                                            if (j != -1) {
                                                str = "rowid<?";
                                                strArr = new String[]{String.valueOf(j)};
                                            } else {
                                                str = null;
                                                strArr = null;
                                            }
                                            try {
                                                String[] strArr2 = {str5, str4, str3};
                                                fh5 fh5Var2 = gu5Var4.f6168d;
                                                sq5 sq5Var2 = tq5.f16382W0;
                                                str5 = str5;
                                                try {
                                                    try {
                                                        int i15 = 4;
                                                        int i16 = 3;
                                                        if (fh5Var2.m3630Z(null, sq5Var2)) {
                                                            i4 = 5;
                                                            try {
                                                                strArr2 = new String[]{str5, str4, str3, "app_version", "app_version_int"};
                                                            } catch (SQLiteDatabaseLockedException unused4) {
                                                                i3 = 5;
                                                                str4 = str4;
                                                                cursorQuery = null;
                                                                SystemClock.sleep(i14);
                                                                i14 += 20;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseM8935U != null) {
                                                                    sQLiteDatabaseM8935U.close();
                                                                }
                                                                i13 = i2 + 1;
                                                                i12 = i3;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            } catch (SQLiteFullException e7) {
                                                                e = e7;
                                                                i3 = 5;
                                                                str4 = str4;
                                                                cursorQuery = null;
                                                                cs5 cs5Var10 = gu5Var4.f6170f;
                                                                gu5.m4323m(cs5Var10);
                                                                cs5Var10.f3248f.m12036b(e, "Error reading entries from local database");
                                                                pr5VarM4330o.f13603d = true;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseM8935U != null) {
                                                                    sQLiteDatabaseM8935U.close();
                                                                }
                                                                i13 = i2 + 1;
                                                                i12 = i3;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            } catch (SQLiteException e8) {
                                                                e = e8;
                                                                i3 = 5;
                                                                str4 = str4;
                                                                cursorQuery = null;
                                                                if (sQLiteDatabaseM8935U != null) {
                                                                    sQLiteDatabaseM8935U.endTransaction();
                                                                }
                                                                cs5 cs5Var11 = gu5Var4.f6170f;
                                                                gu5.m4323m(cs5Var11);
                                                                cs5Var11.f3248f.m12036b(e, "Error reading entries from local database");
                                                                pr5VarM4330o.f13603d = true;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseM8935U != null) {
                                                                    sQLiteDatabaseM8935U.close();
                                                                }
                                                                i13 = i2 + 1;
                                                                i12 = i3;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            }
                                                        } else {
                                                            i4 = 5;
                                                        }
                                                        try {
                                                            cursorQuery = sQLiteDatabaseM8935U.query("messages", strArr2, str, strArr, null, null, "rowid asc", Integer.toString(i10));
                                                            while (cursorQuery.moveToNext()) {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            j4 = cursorQuery.getLong(0);
                                                                            try {
                                                                                int i17 = cursorQuery.getInt(1);
                                                                                str4 = str4;
                                                                                try {
                                                                                    byte[] blob = cursorQuery.getBlob(2);
                                                                                    str3 = str3;
                                                                                    try {
                                                                                        if (gu5Var4.f6168d.m3630Z(null, sq5Var2)) {
                                                                                            try {
                                                                                                string = cursorQuery.getString(i16);
                                                                                                j2 = cursorQuery.getLong(i15);
                                                                                            } catch (SQLiteDatabaseLockedException unused5) {
                                                                                                cursorQuery = cursorQuery;
                                                                                                sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                i3 = 5;
                                                                                                SystemClock.sleep(i14);
                                                                                                i14 += 20;
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseM8935U != null) {
                                                                                                    sQLiteDatabaseM8935U.close();
                                                                                                }
                                                                                                i13 = i2 + 1;
                                                                                                i12 = i3;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                str5 = str5;
                                                                                            } catch (SQLiteFullException e9) {
                                                                                                e = e9;
                                                                                                cursorQuery = cursorQuery;
                                                                                                sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                i3 = 5;
                                                                                                cs5 cs5Var12 = gu5Var4.f6170f;
                                                                                                gu5.m4323m(cs5Var12);
                                                                                                cs5Var12.f3248f.m12036b(e, "Error reading entries from local database");
                                                                                                pr5VarM4330o.f13603d = true;
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseM8935U != null) {
                                                                                                    sQLiteDatabaseM8935U.close();
                                                                                                }
                                                                                                i13 = i2 + 1;
                                                                                                i12 = i3;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                str5 = str5;
                                                                                            } catch (SQLiteException e10) {
                                                                                                e = e10;
                                                                                                cursorQuery = cursorQuery;
                                                                                                sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                i3 = 5;
                                                                                                if (sQLiteDatabaseM8935U != null) {
                                                                                                    sQLiteDatabaseM8935U.endTransaction();
                                                                                                }
                                                                                                cs5 cs5Var13 = gu5Var4.f6170f;
                                                                                                gu5.m4323m(cs5Var13);
                                                                                                cs5Var13.f3248f.m12036b(e, "Error reading entries from local database");
                                                                                                pr5VarM4330o.f13603d = true;
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseM8935U != null) {
                                                                                                    sQLiteDatabaseM8935U.close();
                                                                                                }
                                                                                                i13 = i2 + 1;
                                                                                                i12 = i3;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                str5 = str5;
                                                                                            }
                                                                                        } else {
                                                                                            j2 = 0;
                                                                                            string = null;
                                                                                        }
                                                                                        if (i17 == 0) {
                                                                                            cursorQuery = cursorQuery;
                                                                                            try {
                                                                                                try {
                                                                                                    Parcel parcelObtain = Parcel.obtain();
                                                                                                    try {
                                                                                                        try {
                                                                                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                                                                                            parcelObtain.setDataPosition(0);
                                                                                                            rk5 rk5VarCreateFromParcel = rk5.CREATOR.createFromParcel(parcelObtain);
                                                                                                            parcelObtain.recycle();
                                                                                                            if (rk5VarCreateFromParcel != null) {
                                                                                                                arrayList.add(new nr5(rk5VarCreateFromParcel, string, j2));
                                                                                                            }
                                                                                                        } catch (ts3 unused6) {
                                                                                                            cs5 cs5Var14 = gu5Var4.f6170f;
                                                                                                            gu5.m4323m(cs5Var14);
                                                                                                            cs5Var14.f3248f.m12035a("Failed to load event from local database");
                                                                                                            parcelObtain.recycle();
                                                                                                        }
                                                                                                    } catch (Throwable th5) {
                                                                                                        parcelObtain.recycle();
                                                                                                        throw th5;
                                                                                                    }
                                                                                                } catch (SQLiteDatabaseLockedException unused7) {
                                                                                                    sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                    i3 = 5;
                                                                                                    SystemClock.sleep(i14);
                                                                                                    i14 += 20;
                                                                                                    if (cursorQuery != null) {
                                                                                                        cursorQuery.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseM8935U != null) {
                                                                                                        sQLiteDatabaseM8935U.close();
                                                                                                    }
                                                                                                    i13 = i2 + 1;
                                                                                                    i12 = i3;
                                                                                                    str4 = str4;
                                                                                                    str3 = str3;
                                                                                                    str5 = str5;
                                                                                                } catch (SQLiteFullException e11) {
                                                                                                    e = e11;
                                                                                                    sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                    i3 = 5;
                                                                                                    cs5 cs5Var15 = gu5Var4.f6170f;
                                                                                                    gu5.m4323m(cs5Var15);
                                                                                                    cs5Var15.f3248f.m12036b(e, "Error reading entries from local database");
                                                                                                    pr5VarM4330o.f13603d = true;
                                                                                                    if (cursorQuery != null) {
                                                                                                        cursorQuery.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseM8935U != null) {
                                                                                                        sQLiteDatabaseM8935U.close();
                                                                                                    }
                                                                                                    i13 = i2 + 1;
                                                                                                    i12 = i3;
                                                                                                    str4 = str4;
                                                                                                    str3 = str3;
                                                                                                    str5 = str5;
                                                                                                } catch (SQLiteException e12) {
                                                                                                    e = e12;
                                                                                                    sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                    i3 = 5;
                                                                                                    if (sQLiteDatabaseM8935U != null) {
                                                                                                        sQLiteDatabaseM8935U.endTransaction();
                                                                                                    }
                                                                                                    cs5 cs5Var16 = gu5Var4.f6170f;
                                                                                                    gu5.m4323m(cs5Var16);
                                                                                                    cs5Var16.f3248f.m12036b(e, "Error reading entries from local database");
                                                                                                    pr5VarM4330o.f13603d = true;
                                                                                                    if (cursorQuery != null) {
                                                                                                        cursorQuery.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseM8935U != null) {
                                                                                                        sQLiteDatabaseM8935U.close();
                                                                                                    }
                                                                                                    i13 = i2 + 1;
                                                                                                    i12 = i3;
                                                                                                    str4 = str4;
                                                                                                    str3 = str3;
                                                                                                    str5 = str5;
                                                                                                }
                                                                                            } catch (Throwable th6) {
                                                                                                th = th6;
                                                                                                sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                cursor = cursorQuery;
                                                                                                if (cursor != null) {
                                                                                                    cursor.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseM8935U != null) {
                                                                                                    sQLiteDatabaseM8935U.close();
                                                                                                }
                                                                                                throw th;
                                                                                            }
                                                                                        } else {
                                                                                            cursorQuery = cursorQuery;
                                                                                            if (i17 == 1) {
                                                                                                Parcel parcelObtain2 = Parcel.obtain();
                                                                                                try {
                                                                                                    try {
                                                                                                        parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                                                        parcelObtain2.setDataPosition(0);
                                                                                                        f46VarCreateFromParcel = f46.CREATOR.createFromParcel(parcelObtain2);
                                                                                                        parcelObtain2.recycle();
                                                                                                    } catch (ts3 unused8) {
                                                                                                        cs5 cs5Var17 = gu5Var4.f6170f;
                                                                                                        gu5.m4323m(cs5Var17);
                                                                                                        cs5Var17.f3248f.m12035a("Failed to load user property from local database");
                                                                                                        parcelObtain2.recycle();
                                                                                                        f46VarCreateFromParcel = null;
                                                                                                    }
                                                                                                    if (f46VarCreateFromParcel != null) {
                                                                                                        arrayList.add(new nr5(f46VarCreateFromParcel, string, j2));
                                                                                                    }
                                                                                                } catch (Throwable th7) {
                                                                                                    parcelObtain2.recycle();
                                                                                                    throw th7;
                                                                                                }
                                                                                            } else {
                                                                                                if (i17 == 2) {
                                                                                                    Parcel parcelObtain3 = Parcel.obtain();
                                                                                                    try {
                                                                                                        try {
                                                                                                            parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                                                            parcelObtain3.setDataPosition(0);
                                                                                                            kd5VarCreateFromParcel = kd5.CREATOR.createFromParcel(parcelObtain3);
                                                                                                            parcelObtain3.recycle();
                                                                                                        } catch (ts3 unused9) {
                                                                                                            cs5 cs5Var18 = gu5Var4.f6170f;
                                                                                                            gu5.m4323m(cs5Var18);
                                                                                                            cs5Var18.f3248f.m12035a("Failed to load conditional user property from local database");
                                                                                                            parcelObtain3.recycle();
                                                                                                            kd5VarCreateFromParcel = null;
                                                                                                        }
                                                                                                        if (kd5VarCreateFromParcel != null) {
                                                                                                            arrayList.add(new nr5(kd5VarCreateFromParcel, string, j2));
                                                                                                        }
                                                                                                    } catch (Throwable th8) {
                                                                                                        parcelObtain3.recycle();
                                                                                                        throw th8;
                                                                                                    }
                                                                                                } else if (i17 == 4) {
                                                                                                    try {
                                                                                                        Parcel parcelObtain4 = Parcel.obtain();
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    parcelObtain4.unmarshall(blob, 0, blob.length);
                                                                                                                    parcelObtain4.setDataPosition(0);
                                                                                                                    pk5VarCreateFromParcel = pk5.CREATOR.createFromParcel(parcelObtain4);
                                                                                                                    try {
                                                                                                                        parcelObtain4.recycle();
                                                                                                                    } catch (SQLiteDatabaseLockedException unused10) {
                                                                                                                        sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                                        i3 = 5;
                                                                                                                        SystemClock.sleep(i14);
                                                                                                                        i14 += 20;
                                                                                                                        if (cursorQuery != null) {
                                                                                                                            cursorQuery.close();
                                                                                                                        }
                                                                                                                        if (sQLiteDatabaseM8935U != null) {
                                                                                                                            sQLiteDatabaseM8935U.close();
                                                                                                                        }
                                                                                                                        i13 = i2 + 1;
                                                                                                                        i12 = i3;
                                                                                                                        str4 = str4;
                                                                                                                        str3 = str3;
                                                                                                                        str5 = str5;
                                                                                                                    } catch (SQLiteFullException e13) {
                                                                                                                        e = e13;
                                                                                                                        sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                                        i3 = 5;
                                                                                                                        cs5 cs5Var19 = gu5Var4.f6170f;
                                                                                                                        gu5.m4323m(cs5Var19);
                                                                                                                        cs5Var19.f3248f.m12036b(e, "Error reading entries from local database");
                                                                                                                        pr5VarM4330o.f13603d = true;
                                                                                                                        if (cursorQuery != null) {
                                                                                                                            cursorQuery.close();
                                                                                                                        }
                                                                                                                        if (sQLiteDatabaseM8935U != null) {
                                                                                                                            sQLiteDatabaseM8935U.close();
                                                                                                                        }
                                                                                                                        i13 = i2 + 1;
                                                                                                                        i12 = i3;
                                                                                                                        str4 = str4;
                                                                                                                        str3 = str3;
                                                                                                                        str5 = str5;
                                                                                                                    } catch (SQLiteException e14) {
                                                                                                                        e = e14;
                                                                                                                        sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                                        i3 = 5;
                                                                                                                        if (sQLiteDatabaseM8935U != null) {
                                                                                                                            sQLiteDatabaseM8935U.endTransaction();
                                                                                                                        }
                                                                                                                        cs5 cs5Var110 = gu5Var4.f6170f;
                                                                                                                        gu5.m4323m(cs5Var110);
                                                                                                                        cs5Var110.f3248f.m12036b(e, "Error reading entries from local database");
                                                                                                                        pr5VarM4330o.f13603d = true;
                                                                                                                        if (cursorQuery != null) {
                                                                                                                            cursorQuery.close();
                                                                                                                        }
                                                                                                                        if (sQLiteDatabaseM8935U != null) {
                                                                                                                            sQLiteDatabaseM8935U.close();
                                                                                                                        }
                                                                                                                        i13 = i2 + 1;
                                                                                                                        i12 = i3;
                                                                                                                        str4 = str4;
                                                                                                                        str3 = str3;
                                                                                                                        str5 = str5;
                                                                                                                    }
                                                                                                                } catch (ts3 unused11) {
                                                                                                                    cs5 cs5Var20 = gu5Var4.f6170f;
                                                                                                                    gu5.m4323m(cs5Var20);
                                                                                                                    cs5Var20.f3248f.m12035a("Failed to load default event parameters from local database");
                                                                                                                    parcelObtain4.recycle();
                                                                                                                    pk5VarCreateFromParcel = null;
                                                                                                                }
                                                                                                                if (pk5VarCreateFromParcel != null) {
                                                                                                                    arrayList.add(new nr5(pk5VarCreateFromParcel, string, j2));
                                                                                                                }
                                                                                                                i5 = 3;
                                                                                                            } catch (Throwable th9) {
                                                                                                                th = th9;
                                                                                                                parcelObtain4.recycle();
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } catch (ts3 unused12) {
                                                                                                        } catch (Throwable th10) {
                                                                                                            th = th10;
                                                                                                        }
                                                                                                    } catch (SQLiteDatabaseLockedException unused13) {
                                                                                                        sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                        i3 = 5;
                                                                                                        SystemClock.sleep(i14);
                                                                                                        i14 += 20;
                                                                                                        if (cursorQuery != null) {
                                                                                                            cursorQuery.close();
                                                                                                        }
                                                                                                        if (sQLiteDatabaseM8935U != null) {
                                                                                                            sQLiteDatabaseM8935U.close();
                                                                                                        }
                                                                                                        i13 = i2 + 1;
                                                                                                        i12 = i3;
                                                                                                        str4 = str4;
                                                                                                        str3 = str3;
                                                                                                        str5 = str5;
                                                                                                    } catch (SQLiteFullException e15) {
                                                                                                        e = e15;
                                                                                                        sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                        i3 = 5;
                                                                                                        cs5 cs5Var111 = gu5Var4.f6170f;
                                                                                                        gu5.m4323m(cs5Var111);
                                                                                                        cs5Var111.f3248f.m12036b(e, "Error reading entries from local database");
                                                                                                        pr5VarM4330o.f13603d = true;
                                                                                                        if (cursorQuery != null) {
                                                                                                            cursorQuery.close();
                                                                                                        }
                                                                                                        if (sQLiteDatabaseM8935U != null) {
                                                                                                            sQLiteDatabaseM8935U.close();
                                                                                                        }
                                                                                                        i13 = i2 + 1;
                                                                                                        i12 = i3;
                                                                                                        str4 = str4;
                                                                                                        str3 = str3;
                                                                                                        str5 = str5;
                                                                                                    } catch (SQLiteException e16) {
                                                                                                        e = e16;
                                                                                                        sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                                        i3 = 5;
                                                                                                        if (sQLiteDatabaseM8935U != null) {
                                                                                                            sQLiteDatabaseM8935U.endTransaction();
                                                                                                        }
                                                                                                        cs5 cs5Var112 = gu5Var4.f6170f;
                                                                                                        gu5.m4323m(cs5Var112);
                                                                                                        cs5Var112.f3248f.m12036b(e, "Error reading entries from local database");
                                                                                                        pr5VarM4330o.f13603d = true;
                                                                                                        if (cursorQuery != null) {
                                                                                                            cursorQuery.close();
                                                                                                        }
                                                                                                        if (sQLiteDatabaseM8935U != null) {
                                                                                                            sQLiteDatabaseM8935U.close();
                                                                                                        }
                                                                                                        i13 = i2 + 1;
                                                                                                        i12 = i3;
                                                                                                        str4 = str4;
                                                                                                        str3 = str3;
                                                                                                        str5 = str5;
                                                                                                    }
                                                                                                } else {
                                                                                                    cs5 cs5Var21 = gu5Var4.f6170f;
                                                                                                    i5 = 3;
                                                                                                    if (i17 == 3) {
                                                                                                        gu5.m4323m(cs5Var21);
                                                                                                        cs5Var21.f3244C.m12035a("Skipping app launch break");
                                                                                                    } else {
                                                                                                        gu5.m4323m(cs5Var21);
                                                                                                        cs5Var21.f3248f.m12035a("Unknown record type in local database");
                                                                                                    }
                                                                                                }
                                                                                                i16 = i5;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                sq5Var2 = sq5Var2;
                                                                                                cursorQuery = cursorQuery;
                                                                                                i15 = 4;
                                                                                            }
                                                                                        }
                                                                                        i5 = 3;
                                                                                        i16 = i5;
                                                                                        str4 = str4;
                                                                                        str3 = str3;
                                                                                        sq5Var2 = sq5Var2;
                                                                                        cursorQuery = cursorQuery;
                                                                                        i15 = 4;
                                                                                    } catch (SQLiteDatabaseLockedException unused14) {
                                                                                        cursorQuery = cursorQuery;
                                                                                    } catch (SQLiteFullException e17) {
                                                                                        e = e17;
                                                                                        cursorQuery = cursorQuery;
                                                                                    } catch (SQLiteException e18) {
                                                                                        e = e18;
                                                                                        cursorQuery = cursorQuery;
                                                                                    }
                                                                                } catch (SQLiteDatabaseLockedException unused15) {
                                                                                    str3 = str3;
                                                                                    sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                    i3 = 5;
                                                                                    SystemClock.sleep(i14);
                                                                                    i14 += 20;
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    if (sQLiteDatabaseM8935U != null) {
                                                                                        sQLiteDatabaseM8935U.close();
                                                                                    }
                                                                                    i13 = i2 + 1;
                                                                                    i12 = i3;
                                                                                    str4 = str4;
                                                                                    str3 = str3;
                                                                                    str5 = str5;
                                                                                } catch (SQLiteFullException e19) {
                                                                                    e = e19;
                                                                                    str3 = str3;
                                                                                    sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                    i3 = 5;
                                                                                    cs5 cs5Var113 = gu5Var4.f6170f;
                                                                                    gu5.m4323m(cs5Var113);
                                                                                    cs5Var113.f3248f.m12036b(e, "Error reading entries from local database");
                                                                                    pr5VarM4330o.f13603d = true;
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    if (sQLiteDatabaseM8935U != null) {
                                                                                        sQLiteDatabaseM8935U.close();
                                                                                    }
                                                                                    i13 = i2 + 1;
                                                                                    i12 = i3;
                                                                                    str4 = str4;
                                                                                    str3 = str3;
                                                                                    str5 = str5;
                                                                                } catch (SQLiteException e20) {
                                                                                    e = e20;
                                                                                    str3 = str3;
                                                                                    sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                                                    i3 = 5;
                                                                                    if (sQLiteDatabaseM8935U != null) {
                                                                                        sQLiteDatabaseM8935U.endTransaction();
                                                                                    }
                                                                                    cs5 cs5Var114 = gu5Var4.f6170f;
                                                                                    gu5.m4323m(cs5Var114);
                                                                                    cs5Var114.f3248f.m12036b(e, "Error reading entries from local database");
                                                                                    pr5VarM4330o.f13603d = true;
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    if (sQLiteDatabaseM8935U != null) {
                                                                                        sQLiteDatabaseM8935U.close();
                                                                                    }
                                                                                    i13 = i2 + 1;
                                                                                    i12 = i3;
                                                                                    str4 = str4;
                                                                                    str3 = str3;
                                                                                    str5 = str5;
                                                                                }
                                                                            } catch (SQLiteDatabaseLockedException unused16) {
                                                                                str4 = str4;
                                                                            } catch (SQLiteFullException e21) {
                                                                                e = e21;
                                                                                str4 = str4;
                                                                            } catch (SQLiteException e22) {
                                                                                e = e22;
                                                                                str4 = str4;
                                                                            }
                                                                        } catch (SQLiteDatabaseLockedException unused17) {
                                                                            cursorQuery = cursorQuery;
                                                                            str4 = str4;
                                                                            str3 = str3;
                                                                        } catch (SQLiteFullException e23) {
                                                                            e = e23;
                                                                            cursorQuery = cursorQuery;
                                                                            str4 = str4;
                                                                            str3 = str3;
                                                                        } catch (SQLiteException e24) {
                                                                            e = e24;
                                                                            cursorQuery = cursorQuery;
                                                                            str4 = str4;
                                                                            str3 = str3;
                                                                        }
                                                                    } catch (SQLiteDatabaseLockedException unused18) {
                                                                        cursorQuery = cursorQuery;
                                                                        str4 = str4;
                                                                        str3 = str3;
                                                                    } catch (SQLiteFullException e25) {
                                                                        e = e25;
                                                                        cursorQuery = cursorQuery;
                                                                        str4 = str4;
                                                                        str3 = str3;
                                                                    } catch (SQLiteException e26) {
                                                                        e = e26;
                                                                        cursorQuery = cursorQuery;
                                                                        str4 = str4;
                                                                        str3 = str3;
                                                                    }
                                                                } catch (Throwable th11) {
                                                                    th = th11;
                                                                    cursorQuery = cursorQuery;
                                                                }
                                                            }
                                                            cursorQuery = cursorQuery;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            i = 0;
                                                            sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                            try {
                                                                if (sQLiteDatabaseM8935U.delete("messages", "rowid <= ?", new String[]{Long.toString(j4)}) < arrayList.size()) {
                                                                    cs5 cs5Var22 = gu5Var4.f6170f;
                                                                    gu5.m4323m(cs5Var22);
                                                                    cs5Var22.f3248f.m12035a("Fewer entries removed from local database than expected");
                                                                }
                                                                sQLiteDatabaseM8935U.setTransactionSuccessful();
                                                                sQLiteDatabaseM8935U.endTransaction();
                                                                cursorQuery.close();
                                                                sQLiteDatabaseM8935U.close();
                                                            } catch (SQLiteDatabaseLockedException unused19) {
                                                                i3 = 5;
                                                                SystemClock.sleep(i14);
                                                                i14 += 20;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseM8935U != null) {
                                                                    sQLiteDatabaseM8935U.close();
                                                                }
                                                                i13 = i2 + 1;
                                                                i12 = i3;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            } catch (SQLiteFullException e27) {
                                                                e = e27;
                                                                i3 = 5;
                                                                cs5 cs5Var115 = gu5Var4.f6170f;
                                                                gu5.m4323m(cs5Var115);
                                                                cs5Var115.f3248f.m12036b(e, "Error reading entries from local database");
                                                                pr5VarM4330o.f13603d = true;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseM8935U != null) {
                                                                    sQLiteDatabaseM8935U.close();
                                                                }
                                                                i13 = i2 + 1;
                                                                i12 = i3;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            } catch (SQLiteException e28) {
                                                                e = e28;
                                                                i3 = 5;
                                                                if (sQLiteDatabaseM8935U != null) {
                                                                    sQLiteDatabaseM8935U.endTransaction();
                                                                }
                                                                cs5 cs5Var116 = gu5Var4.f6170f;
                                                                gu5.m4323m(cs5Var116);
                                                                cs5Var116.f3248f.m12036b(e, "Error reading entries from local database");
                                                                pr5VarM4330o.f13603d = true;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseM8935U != null) {
                                                                    sQLiteDatabaseM8935U.close();
                                                                }
                                                                i13 = i2 + 1;
                                                                i12 = i3;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            }
                                                        } catch (SQLiteDatabaseLockedException unused20) {
                                                            str3 = str3;
                                                            sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                            str4 = str4;
                                                            i3 = i4;
                                                            cursorQuery = null;
                                                            SystemClock.sleep(i14);
                                                            i14 += 20;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseM8935U != null) {
                                                                sQLiteDatabaseM8935U.close();
                                                            }
                                                            i13 = i2 + 1;
                                                            i12 = i3;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            str5 = str5;
                                                        }
                                                    } catch (SQLiteFullException e29) {
                                                        e = e29;
                                                        str3 = str3;
                                                        sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                        str4 = str4;
                                                        i3 = 5;
                                                        cursorQuery = null;
                                                        cs5 cs5Var117 = gu5Var4.f6170f;
                                                        gu5.m4323m(cs5Var117);
                                                        cs5Var117.f3248f.m12036b(e, "Error reading entries from local database");
                                                        pr5VarM4330o.f13603d = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseM8935U != null) {
                                                            sQLiteDatabaseM8935U.close();
                                                        }
                                                        i13 = i2 + 1;
                                                        i12 = i3;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        str5 = str5;
                                                    } catch (SQLiteException e30) {
                                                        e = e30;
                                                        str3 = str3;
                                                        sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                        str4 = str4;
                                                        i3 = 5;
                                                        cursorQuery = null;
                                                        if (sQLiteDatabaseM8935U != null) {
                                                            sQLiteDatabaseM8935U.endTransaction();
                                                        }
                                                        cs5 cs5Var118 = gu5Var4.f6170f;
                                                        gu5.m4323m(cs5Var118);
                                                        cs5Var118.f3248f.m12036b(e, "Error reading entries from local database");
                                                        pr5VarM4330o.f13603d = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseM8935U != null) {
                                                            sQLiteDatabaseM8935U.close();
                                                        }
                                                        i13 = i2 + 1;
                                                        i12 = i3;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        str5 = str5;
                                                    }
                                                } catch (SQLiteDatabaseLockedException unused21) {
                                                    str3 = str3;
                                                    sQLiteDatabaseM8935U = sQLiteDatabaseM8935U;
                                                    str4 = str4;
                                                    i3 = 5;
                                                    cursorQuery = null;
                                                    SystemClock.sleep(i14);
                                                    i14 += 20;
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    if (sQLiteDatabaseM8935U != null) {
                                                        sQLiteDatabaseM8935U.close();
                                                    }
                                                    i13 = i2 + 1;
                                                    i12 = i3;
                                                    str4 = str4;
                                                    str3 = str3;
                                                    str5 = str5;
                                                }
                                            } catch (SQLiteDatabaseLockedException unused22) {
                                                str5 = str5;
                                            } catch (SQLiteFullException e31) {
                                                e = e31;
                                                str5 = str5;
                                            } catch (SQLiteException e32) {
                                                e = e32;
                                                str5 = str5;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            i2 = i13;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        i2 = i13;
                                        i3 = 5;
                                        cursorQuery2 = null;
                                    }
                                }
                            } catch (SQLiteDatabaseLockedException unused23) {
                                i2 = i13;
                                str5 = str5;
                                str4 = str4;
                                str3 = str3;
                                i3 = 5;
                                sQLiteDatabaseM8935U = null;
                            } catch (SQLiteFullException e33) {
                                e = e33;
                                i2 = i13;
                                str5 = str5;
                                str4 = str4;
                                str3 = str3;
                                i3 = 5;
                                sQLiteDatabaseM8935U = null;
                            } catch (SQLiteException e34) {
                                e = e34;
                                i2 = i13;
                                str5 = str5;
                                str4 = str4;
                                str3 = str3;
                                i3 = 5;
                                sQLiteDatabaseM8935U = null;
                            } catch (Throwable th14) {
                                th = th14;
                                sQLiteDatabaseM8935U = null;
                            }
                        } else {
                            i = 0;
                            cs5 cs5Var23 = gu5Var4.f6170f;
                            gu5.m4323m(cs5Var23);
                            cs5Var23.f3251x.m12035a("Failed to read events from database in reasonable time");
                            arrayList = null;
                        }
                        i13 = i2 + 1;
                        i12 = i3;
                        str4 = str4;
                        str3 = str3;
                        str5 = str5;
                    }
                } else {
                    context = context3;
                    cs5Var = cs5Var3;
                    i = 0;
                }
                if (arrayList != null) {
                    arrayList2.addAll(arrayList);
                    size = arrayList.size();
                } else {
                    size = i;
                }
                if (abstractC1554i2 != null && size < i10) {
                    arrayList2.add(new nr5(abstractC1554i2, t56Var2.f15897c, t56Var2.f15904y));
                }
                size2 = arrayList2.size();
                i6 = i;
                while (i6 < size2) {
                    nr5Var = (nr5) arrayList2.get(i6);
                    abstractC1554i3 = nr5Var.f11337a;
                    sq5Var = tq5.f16382W0;
                    if (fh5Var.m3630Z(null, sq5Var)) {
                        str2 = nr5Var.f11338b;
                        if (!TextUtils.isEmpty(str2)) {
                            t56Var2 = new t56(t56Var2.f15895a, t56Var2.f15896b, str2, nr5Var.f11339c, t56Var2.f15898d, t56Var2.f15899e, t56Var2.f15900f, t56Var2.f15901v, t56Var2.f15902w, t56Var2.f15903x, t56Var2.f15905z, t56Var2.f15874A, t56Var2.f15875B, t56Var2.f15876C, t56Var2.f15877D, t56Var2.f15878E, t56Var2.f15879F, t56Var2.f15880G, t56Var2.f15881H, t56Var2.f15882I, t56Var2.f15883J, t56Var2.f15884K, t56Var2.f15885L, t56Var2.f15886M, t56Var2.f15887N, t56Var2.f15888O, t56Var2.f15889P, t56Var2.f15890Q, t56Var2.f15891R, t56Var2.f15892S, t56Var2.f15893T, t56Var2.f15894U);
                        }
                    }
                    if (abstractC1554i3 instanceof rk5) {
                        try {
                            jc4Var2.getClass();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                jc4Var2.getClass();
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                try {
                                    try {
                                        zq5Var.mo5757C((rk5) abstractC1554i3, t56Var2);
                                        gu5.m4323m(cs5Var);
                                        cs5Var2 = cs5Var;
                                        try {
                                            cs5Var2.f3244C.m12035a("Logging telemetry for logEvent from database");
                                            if (jf4.f8401f == null) {
                                                gu5Var2 = gu5Var;
                                                context2 = context;
                                                try {
                                                    jf4.f8401f = new jf4(context2, gu5Var2);
                                                } catch (RemoteException e35) {
                                                    e = e35;
                                                    j3 = jCurrentTimeMillis;
                                                    gu5.m4323m(cs5Var2);
                                                    cs5Var2.f3248f.m12036b(e, "Failed to send event to the service");
                                                    if (j3 != 0) {
                                                        if (jf4.f8401f == null) {
                                                            jf4.f8401f = new jf4(context2, gu5Var2);
                                                        }
                                                        jf4 jf4Var = jf4.f8401f;
                                                        jc4Var2.getClass();
                                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                        jc4Var2.getClass();
                                                        jf4Var.m6492v(j3, 13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis2);
                                                    }
                                                }
                                            } else {
                                                gu5Var2 = gu5Var;
                                                context2 = context;
                                            }
                                            jf4 jf4Var2 = jf4.f8401f;
                                            jc4Var2.getClass();
                                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                                            jc4Var2.getClass();
                                            jf4Var2.m6492v(jCurrentTimeMillis, 0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis3);
                                        } catch (RemoteException e36) {
                                            e = e36;
                                            gu5Var2 = gu5Var;
                                            context2 = context;
                                        }
                                    } catch (RemoteException e37) {
                                        e = e37;
                                        gu5Var2 = gu5Var;
                                        context2 = context;
                                        cs5Var2 = cs5Var;
                                        j3 = jCurrentTimeMillis;
                                        gu5.m4323m(cs5Var2);
                                        cs5Var2.f3248f.m12036b(e, "Failed to send event to the service");
                                        if (j3 != 0) {
                                            if (jf4.f8401f == null) {
                                                jf4.f8401f = new jf4(context2, gu5Var2);
                                            }
                                            jf4 jf4Var3 = jf4.f8401f;
                                            jc4Var2.getClass();
                                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                                            jc4Var2.getClass();
                                            jf4Var3.m6492v(j3, 13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis4);
                                        }
                                        i6++;
                                        cs5Var = cs5Var2;
                                        gu5Var = gu5Var2;
                                        context = context2;
                                        size = size;
                                    }
                                } catch (RemoteException e38) {
                                    e = e38;
                                }
                            } catch (RemoteException e39) {
                                e = e39;
                                gu5Var2 = gu5Var;
                                context2 = context;
                                cs5Var2 = cs5Var;
                                jElapsedRealtime = 0;
                            }
                        } catch (RemoteException e40) {
                            e = e40;
                            gu5Var2 = gu5Var;
                            context2 = context;
                            cs5Var2 = cs5Var;
                            jElapsedRealtime = 0;
                            j3 = 0;
                        }
                    } else {
                        gu5Var2 = gu5Var;
                        context2 = context;
                        cs5Var2 = cs5Var;
                        if (abstractC1554i3 instanceof f46) {
                            try {
                                zq5Var.mo5777s((f46) abstractC1554i3, t56Var2);
                            } catch (RemoteException e41) {
                                gu5.m4323m(cs5Var2);
                                cs5Var2.f3248f.m12036b(e41, "Failed to send user property to the service");
                            }
                        } else {
                            if (abstractC1554i3 instanceof kd5) {
                                try {
                                    zq5Var.mo5771j((kd5) abstractC1554i3, t56Var2);
                                } catch (RemoteException e42) {
                                    gu5.m4323m(cs5Var2);
                                    cs5Var2.f3248f.m12036b(e42, "Failed to send conditional user property to the service");
                                }
                            } else if (fh5Var.m3630Z(null, sq5Var) || !(abstractC1554i3 instanceof pk5)) {
                                gu5.m4323m(cs5Var2);
                                cs5Var2.f3248f.m12035a("Discarding data. Unrecognized parcel type.");
                            } else {
                                try {
                                    zq5Var.mo5755A(((pk5) abstractC1554i3).m8914l(), t56Var2);
                                } catch (RemoteException e43) {
                                    gu5.m4323m(cs5Var2);
                                    cs5Var2.f3248f.m12036b(e43, "Failed to send default event parameters to the service");
                                }
                            }
                            i6++;
                            cs5Var = cs5Var2;
                            gu5Var = gu5Var2;
                            context = context2;
                            size = size;
                        }
                    }
                    i6++;
                    cs5Var = cs5Var2;
                    gu5Var = gu5Var2;
                    context = context2;
                    size = size;
                }
                cs5Var3 = cs5Var;
                gu5Var3 = gu5Var;
                context3 = context;
                jc4Var = jc4Var2;
                i7 = 100;
                i8 = i11 + 1;
            }
            i = 0;
            arrayList = null;
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = i;
            }
            if (abstractC1554i2 != null) {
                arrayList2.add(new nr5(abstractC1554i2, t56Var2.f15897c, t56Var2.f15904y));
            }
            size2 = arrayList2.size();
            i6 = i;
            while (i6 < size2) {
                nr5Var = (nr5) arrayList2.get(i6);
                abstractC1554i3 = nr5Var.f11337a;
                sq5Var = tq5.f16382W0;
                if (fh5Var.m3630Z(null, sq5Var)) {
                    str2 = nr5Var.f11338b;
                    if (!TextUtils.isEmpty(str2)) {
                        t56Var2 = new t56(t56Var2.f15895a, t56Var2.f15896b, str2, nr5Var.f11339c, t56Var2.f15898d, t56Var2.f15899e, t56Var2.f15900f, t56Var2.f15901v, t56Var2.f15902w, t56Var2.f15903x, t56Var2.f15905z, t56Var2.f15874A, t56Var2.f15875B, t56Var2.f15876C, t56Var2.f15877D, t56Var2.f15878E, t56Var2.f15879F, t56Var2.f15880G, t56Var2.f15881H, t56Var2.f15882I, t56Var2.f15883J, t56Var2.f15884K, t56Var2.f15885L, t56Var2.f15886M, t56Var2.f15887N, t56Var2.f15888O, t56Var2.f15889P, t56Var2.f15890Q, t56Var2.f15891R, t56Var2.f15892S, t56Var2.f15893T, t56Var2.f15894U);
                    }
                }
                if (abstractC1554i3 instanceof rk5) {
                    jc4Var2.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    jc4Var2.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    zq5Var.mo5757C((rk5) abstractC1554i3, t56Var2);
                    gu5.m4323m(cs5Var);
                    cs5Var2 = cs5Var;
                    cs5Var2.f3244C.m12035a("Logging telemetry for logEvent from database");
                    if (jf4.f8401f == null) {
                        gu5Var2 = gu5Var;
                        context2 = context;
                        jf4.f8401f = new jf4(context2, gu5Var2);
                    } else {
                        gu5Var2 = gu5Var;
                        context2 = context;
                    }
                    jf4 jf4Var4 = jf4.f8401f;
                    jc4Var2.getClass();
                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                    jc4Var2.getClass();
                    jf4Var4.m6492v(jCurrentTimeMillis, 0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis5);
                } else {
                    gu5Var2 = gu5Var;
                    context2 = context;
                    cs5Var2 = cs5Var;
                    if (abstractC1554i3 instanceof f46) {
                        zq5Var.mo5777s((f46) abstractC1554i3, t56Var2);
                    } else {
                        if (abstractC1554i3 instanceof kd5) {
                            zq5Var.mo5771j((kd5) abstractC1554i3, t56Var2);
                        } else if (fh5Var.m3630Z(null, sq5Var)) {
                            gu5.m4323m(cs5Var2);
                            cs5Var2.f3248f.m12035a("Discarding data. Unrecognized parcel type.");
                        } else {
                            gu5.m4323m(cs5Var2);
                            cs5Var2.f3248f.m12035a("Discarding data. Unrecognized parcel type.");
                        }
                        i6++;
                        cs5Var = cs5Var2;
                        gu5Var = gu5Var2;
                        context = context2;
                        size = size;
                    }
                }
                i6++;
                cs5Var = cs5Var2;
                gu5Var = gu5Var2;
                context = context2;
                size = size;
            }
            cs5Var3 = cs5Var;
            gu5Var3 = gu5Var;
            context3 = context;
            jc4Var = jc4Var2;
            i7 = 100;
            i8 = i11 + 1;
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m109h0(kd5 kd5Var) {
        boolean zM8936V;
        mo1242N();
        m11056P();
        gu5 gu5Var = (gu5) this.f19021a;
        gu5Var.getClass();
        pr5 pr5VarM4330o = gu5Var.m4330o();
        gu5 gu5Var2 = (gu5) pr5VarM4330o.f19021a;
        gu5.m4321k(gu5Var2.f6173x);
        byte[] bArrM6263y0 = j46.m6263y0(kd5Var);
        if (bArrM6263y0.length > 131072) {
            cs5 cs5Var = gu5Var2.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3249v.m12035a("Conditional user property too long for local database. Sending directly to service");
            zM8936V = false;
        } else {
            zM8936V = pr5VarM4330o.m8936V(2, bArrM6263y0);
        }
        m104c0(new j23(this, m106e0(true), zM8936V, new kd5(kd5Var)));
    }
}
