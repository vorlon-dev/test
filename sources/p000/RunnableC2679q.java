package p000;

import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.C0538b;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: renamed from: q */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC2679q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13785a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13786b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13787c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f13788d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f13789e;

    public RunnableC2679q(zx5 zx5Var, AtomicReference atomicReference, String str, String str2) {
        this.f13785a = 8;
        this.f13786b = atomicReference;
        this.f13787c = str;
        this.f13788d = str2;
        Objects.requireNonNull(zx5Var);
        this.f13789e = zx5Var;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0443  */
    /* JADX WARN: Code duplicated, block: B:126:0x0458 A[LOOP:1: B:124:0x0452->B:126:0x0458, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x04a8 A[Catch: pa5 -> 0x0511, LOOP:2: B:129:0x049e->B:131:0x04a8, LOOP_END, TryCatch #12 {pa5 -> 0x0511, blocks: (B:128:0x0491, B:129:0x049e, B:131:0x04a8, B:132:0x04de, B:134:0x04f9), top: B:193:0x0491 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x04f9 A[Catch: pa5 -> 0x0511, TRY_LEAVE, TryCatch #12 {pa5 -> 0x0511, blocks: (B:128:0x0491, B:129:0x049e, B:131:0x04a8, B:132:0x04de, B:134:0x04f9), top: B:193:0x0491 }] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        x26 x26Var;
        zt5 zt5Var;
        int i;
        long jElapsedRealtime = 0;
        byte[] bArrMo5772k = null;
        switch (this.f13785a) {
            case 0:
                ((g23) this.f13789e).m3999e((j64) this.f13786b, (k00) this.f13787c, (fl2) this.f13788d);
                return;
            case 1:
                ViewOnKeyListenerC0448aw viewOnKeyListenerC0448aw = (ViewOnKeyListenerC0448aw) ((kd1) this.f13789e).f9110b;
                rj2 rj2Var = (rj2) this.f13787c;
                C3109zv c3109zv = (C3109zv) this.f13786b;
                if (c3109zv != null) {
                    viewOnKeyListenerC0448aw.f1141O = true;
                    c3109zv.f20760b.m6831c(false);
                    viewOnKeyListenerC0448aw.f1141O = false;
                }
                if (rj2Var.isEnabled() && rj2Var.hasSubMenu()) {
                    ((kj2) this.f13788d).m6837q(rj2Var, null, 4);
                    return;
                }
                return;
            case 2:
                ((l00) ((fl0) this.f13789e).f5117b).mo1553h((j64) this.f13786b, (k00) this.f13787c, (fl2) this.f13788d);
                return;
            case 3:
                uf2 uf2Var = (uf2) this.f13789e;
                uf2Var.f16987z = true;
                uf2Var.f16982u.mo1553h((j64) this.f13786b, (k00) this.f13787c, (fl2) this.f13788d);
                return;
            case 4:
                synchronized (((r14) this.f13789e)) {
                    try {
                        if (((p14) this.f13786b).f13068b == 0) {
                            try {
                                ((q14) this.f13787c).mo6397u(this.f13788d);
                                ((r14) this.f13789e).f14519a.remove((q14) this.f13787c);
                                if (((r14) this.f13789e).f14519a.isEmpty()) {
                                    ((r14) this.f13789e).f14521c.shutdown();
                                    ((r14) this.f13789e).f14521c = null;
                                }
                            } catch (Throwable th) {
                                ((r14) this.f13789e).f14519a.remove((q14) this.f13787c);
                                if (((r14) this.f13789e).f14519a.isEmpty()) {
                                    ((r14) this.f13789e).f14521c.shutdown();
                                    ((r14) this.f13789e).f14521c = null;
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 5:
                iv5 iv5Var = (iv5) this.f13786b;
                String str = (String) this.f13787c;
                c36 c36Var = (c36) this.f13788d;
                hr5 hr5Var = (hr5) this.f13789e;
                C0538b c0538b = iv5Var.f7556a;
                c0538b.m2076W();
                c0538b.mo2084c().mo1242N();
                c0538b.m2105m0();
                qj5 qj5Var = c0538b.f2485c;
                C0538b.m2059U(qj5Var);
                List<b46> listM9250T = qj5Var.m9250T(str, c36Var, ((Integer) tq5.f16339B.m9898a(null)).intValue());
                ArrayList arrayList = new ArrayList();
                for (b46 b46Var : listM9250T) {
                    String str2 = b46Var.f1313c;
                    long j = b46Var.f1318h;
                    long j2 = b46Var.f1311a;
                    if (c0538b.m2116s(str, str2)) {
                        int i2 = b46Var.f1319i;
                        if (i2 > 0) {
                            if (i2 <= ((Integer) tq5.f16449z.m9898a(bArrMo5772k)).intValue()) {
                                long jMin = Math.min(((Long) tq5.f16445x.m9898a(bArrMo5772k)).longValue() * (1 << (i2 - 1)), ((Long) tq5.f16447y.m9898a(bArrMo5772k)).longValue());
                                c0538b.mo2088e().getClass();
                                if (System.currentTimeMillis() >= jMin + j) {
                                    bundle = new Bundle();
                                    for (Map.Entry entry : b46Var.f1314d.entrySet()) {
                                        bundle.putString((String) entry.getKey(), (String) entry.getValue());
                                    }
                                    x26Var = new x26(b46Var.f1311a, b46Var.f1312b.m8008a(), b46Var.f1313c, bundle, b46Var.f1315e.f11474a, b46Var.f1317g, "");
                                    try {
                                        zt5Var = (zt5) d46.m2886z0(eu5.m3451A(), x26Var.f18682b);
                                        for (i = 0; i < ((eu5) zt5Var.f18811b).m3461u(); i++) {
                                            fu5 fu5Var = (fu5) ((eu5) zt5Var.f18811b).m3462v(i).m282k();
                                            c0538b.mo2088e().getClass();
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            fu5Var.m11220c();
                                            ((hu5) fu5Var.f18811b).m4672j0(jCurrentTimeMillis);
                                            zt5Var.m11220c();
                                            ((eu5) zt5Var.f18811b).m3453C(i, (hu5) fu5Var.m11222e());
                                        }
                                        x26Var.f18682b = ((eu5) zt5Var.m11222e()).m8008a();
                                        if (Log.isLoggable(c0538b.mo2082b().m2786Y(), 2)) {
                                            d46 d46Var = c0538b.f2489v;
                                            C0538b.m2059U(d46Var);
                                            x26Var.f18687v = d46Var.m2895p0((eu5) zt5Var.m11222e());
                                        }
                                        arrayList.add(x26Var);
                                    } catch (pa5 unused) {
                                        c0538b.mo2082b().f3251x.m12036b(str, "Failed to parse queued batch. appId");
                                    }
                                }
                            }
                            c0538b.mo2082b().f3244C.m12038d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str, Long.valueOf(j2), Long.valueOf(j));
                        } else {
                            bundle = new Bundle();
                            while (r6.hasNext()) {
                                bundle.putString((String) entry.getKey(), (String) entry.getValue());
                            }
                            x26Var = new x26(b46Var.f1311a, b46Var.f1312b.m8008a(), b46Var.f1313c, bundle, b46Var.f1315e.f11474a, b46Var.f1317g, "");
                            zt5Var = (zt5) d46.m2886z0(eu5.m3451A(), x26Var.f18682b);
                            while (i < ((eu5) zt5Var.f18811b).m3461u()) {
                                fu5 fu5Var2 = (fu5) ((eu5) zt5Var.f18811b).m3462v(i).m282k();
                                c0538b.mo2088e().getClass();
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                fu5Var2.m11220c();
                                ((hu5) fu5Var2.f18811b).m4672j0(jCurrentTimeMillis2);
                                zt5Var.m11220c();
                                ((eu5) zt5Var.f18811b).m3453C(i, (hu5) fu5Var2.m11222e());
                            }
                            x26Var.f18682b = ((eu5) zt5Var.m11222e()).m8008a();
                            if (Log.isLoggable(c0538b.mo2082b().m2786Y(), 2)) {
                                d46 d46Var2 = c0538b.f2489v;
                                C0538b.m2059U(d46Var2);
                                x26Var.f18687v = d46Var2.m2895p0((eu5) zt5Var.m11222e());
                            }
                            arrayList.add(x26Var);
                        }
                        bArrMo5772k = null;
                    } else {
                        c0538b.mo2082b().f3244C.m12038d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str, Long.valueOf(j2), b46Var.f1313c);
                    }
                }
                try {
                    hr5Var.mo3443K(new f36(arrayList));
                    c0538b.mo2082b().f3244C.m12037c(str, Integer.valueOf(arrayList.size()), "[sgtm] Sending queued upload batches to client. appId, count");
                    return;
                } catch (RemoteException e) {
                    c0538b.mo2082b().f3248f.m12037c(str, e, "[sgtm] Failed to return upload batches for app");
                    return;
                }
            case 6:
                a16 a16VarM4331p = ((AppMeasurementDynamiteService) this.f13789e).f2453a.m4331p();
                tm5 tm5Var = (tm5) this.f13786b;
                rk5 rk5Var = (rk5) this.f13787c;
                String str3 = (String) this.f13788d;
                a16VarM4331p.mo1242N();
                a16VarM4331p.m11056P();
                gu5 gu5Var = (gu5) a16VarM4331p.f19021a;
                j46 j46Var = gu5Var.f6173x;
                gu5.m4321k(j46Var);
                if (de1.f3609b.m3058c(((gu5) j46Var.f19021a).f6165a, 12451000) == 0) {
                    a16VarM4331p.m104c0(new RunnableC2679q(a16VarM4331p, rk5Var, str3, tm5Var, 12));
                    return;
                }
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12035a("Not bundling data. Service unavailable or out of date");
                j46 j46Var2 = gu5Var.f6173x;
                gu5.m4321k(j46Var2);
                j46Var2.m6269F0(tm5Var, new byte[0]);
                return;
            case 7:
                iv5 iv5Var2 = (iv5) this.f13786b;
                Bundle bundle2 = (Bundle) this.f13787c;
                String str4 = (String) this.f13788d;
                t56 t56Var = (t56) this.f13789e;
                boolean zIsEmpty = bundle2.isEmpty();
                C0538b c0538b2 = iv5Var2.f7556a;
                if (zIsEmpty) {
                    qj5 qj5Var2 = c0538b2.f2485c;
                    C0538b.m2059U(qj5Var2);
                    qj5Var2.mo1242N();
                    qj5Var2.m4804P();
                    try {
                        qj5Var2.m9235F0().execSQL("delete from default_event_params where app_id=?", new String[]{str4});
                        return;
                    } catch (SQLiteException e2) {
                        cs5 cs5Var2 = ((gu5) qj5Var2.f19021a).f6170f;
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3248f.m12036b(e2, "Error clearing default event params");
                        return;
                    }
                }
                qj5 qj5Var3 = c0538b2.f2485c;
                C0538b.m2059U(qj5Var3);
                gu5 gu5Var2 = (gu5) qj5Var3.f19021a;
                qj5Var3.mo1242N();
                qj5Var3.m4804P();
                lk5 lk5Var = new lk5((gu5) qj5Var3.f19021a, "", str4, "dep", 0L, 0L, 0L, bundle2);
                d46 d46Var3 = qj5Var3.f17438b.f2489v;
                C0538b.m2059U(d46Var3);
                byte[] bArrM8008a = d46Var3.m2894o0(lk5Var).m8008a();
                cs5 cs5Var3 = gu5Var2.f6170f;
                gu5.m4323m(cs5Var3);
                cs5Var3.f3244C.m12037c(str4, Integer.valueOf(bArrM8008a.length), "Saving default event parameters, appId, data size");
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str4);
                contentValues.put(Constants.PARAMETERS, bArrM8008a);
                try {
                    if (qj5Var3.m9235F0().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                        gu5.m4323m(cs5Var3);
                        cs5Var3.f3248f.m12036b(cs5.m2778W(str4), "Failed to insert default event parameters (got -1). appId");
                    }
                } catch (SQLiteException e3) {
                    gu5.m4323m(cs5Var3);
                    cs5Var3.f3248f.m12037c(cs5.m2778W(str4), e3, "Error storing default event parameters. appId");
                }
                qj5 qj5Var4 = c0538b2.f2485c;
                C0538b.m2059U(qj5Var4);
                long j3 = t56Var.f15892S;
                try {
                    if (qj5Var4.m9273l0("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str4, String.valueOf(j3)}, 0L) <= 0 && qj5Var4.m9273l0("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str4, String.valueOf(j3)}, 0L) > 0) {
                        qj5 qj5Var5 = c0538b2.f2485c;
                        C0538b.m2059U(qj5Var5);
                        qj5Var5.m9269h0(str4, Long.valueOf(j3), null, bundle2);
                        return;
                    }
                    return;
                } catch (SQLiteException e4) {
                    cs5 cs5Var4 = ((gu5) qj5Var4.f19021a).f6170f;
                    gu5.m4323m(cs5Var4);
                    cs5Var4.f3248f.m12036b(e4, "Error checking backfill conditions");
                    return;
                }
            case 8:
                String str5 = (String) this.f13787c;
                String str6 = (String) this.f13788d;
                a16 a16VarM4331p2 = ((gu5) ((zx5) this.f13789e).f19021a).m4331p();
                AtomicReference atomicReference = (AtomicReference) this.f13786b;
                a16VarM4331p2.mo1242N();
                a16VarM4331p2.m11056P();
                a16VarM4331p2.m104c0(new vp3(a16VarM4331p2, atomicReference, str5, str6, a16VarM4331p2.m106e0(false), 3));
                return;
            case 9:
                a04 a04Var = (a04) this.f13786b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f13787c;
                Context context = (Context) this.f13788d;
                BroadcastReceiver broadcastReceiver = (BroadcastReceiver) this.f13789e;
                if ((a04Var.f16647a instanceof C3022y) && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        context.unregisterReceiver(broadcastReceiver);
                        return;
                    } catch (IllegalArgumentException e5) {
                        Log.w("DirectBootUtils", "Failed to unregister receiver", e5);
                        return;
                    }
                }
                return;
            case 10:
                r55 r55Var = sy5.f15763a;
                Level level = (Level) this.f13786b;
                AbstractC1344e5 abstractC1344e5 = (AbstractC1344e5) r55Var.f14600b;
                boolean zMo210b = abstractC1344e5.mo210b(level);
                String str7 = abstractC1344e5.f4074a;
                ((r65) m65.f10380a).getClass();
                y65.f19452b.mo2922a(str7, level, zMo210b);
                ((td6) ((td6) (!zMo210b ? r55.f14598f : new yd6(r55Var, level)).mo342a((Throwable) this.f13787c)).zzn()).mo343b((String) this.f13788d, (Object[]) this.f13789e);
                return;
            case 11:
                a16 a16VarM4331p3 = ((AppMeasurementDynamiteService) this.f13789e).f2453a.m4331p();
                tm5 tm5Var2 = (tm5) this.f13786b;
                String str8 = (String) this.f13787c;
                String str9 = (String) this.f13788d;
                a16VarM4331p3.mo1242N();
                a16VarM4331p3.m11056P();
                a16VarM4331p3.m104c0(new vp3(a16VarM4331p3, str8, str9, a16VarM4331p3.m106e0(false), tm5Var2, 4));
                return;
            case 12:
                tm5 tm5Var3 = (tm5) this.f13788d;
                a16 a16Var = (a16) this.f13789e;
                try {
                    try {
                        zq5 zq5Var = a16Var.f29d;
                        if (zq5Var != null) {
                            bArrMo5772k = zq5Var.mo5772k((String) this.f13787c, (rk5) this.f13786b);
                            a16Var.m103b0();
                            j46 j46Var3 = ((gu5) a16Var.f19021a).f6173x;
                            gu5.m4321k(j46Var3);
                            j46Var3.m6269F0(tm5Var3, bArrMo5772k);
                            return;
                        }
                        gu5 gu5Var3 = (gu5) a16Var.f19021a;
                        cs5 cs5Var5 = gu5Var3.f6170f;
                        gu5.m4323m(cs5Var5);
                        cs5Var5.f3248f.m12035a("Discarding data. Failed to send event to service to bundle");
                        j46 j46Var4 = gu5Var3.f6173x;
                        gu5.m4321k(j46Var4);
                        j46Var4.m6269F0(tm5Var3, null);
                        return;
                    } catch (Throwable th3) {
                        j46 j46Var5 = ((gu5) a16Var.f19021a).f6173x;
                        gu5.m4321k(j46Var5);
                        j46Var5.m6269F0(tm5Var3, null);
                        throw th3;
                    }
                } catch (RemoteException e6) {
                    cs5 cs5Var6 = ((gu5) a16Var.f19021a).f6170f;
                    gu5.m4323m(cs5Var6);
                    cs5Var6.f3248f.m12036b(e6, "Failed to send event to the service to bundle");
                }
                break;
            case 13:
                a16 a16Var2 = (a16) this.f13786b;
                AtomicReference atomicReference2 = (AtomicReference) this.f13787c;
                t56 t56Var2 = (t56) this.f13788d;
                Bundle bundle3 = (Bundle) this.f13789e;
                synchronized (atomicReference2) {
                    try {
                        zq5 zq5Var2 = a16Var2.f29d;
                        if (zq5Var2 != null) {
                            zq5Var2.mo5780z(t56Var2, bundle3, new ez5(a16Var2, atomicReference2));
                            a16Var2.m103b0();
                            return;
                        } else {
                            cs5 cs5Var7 = ((gu5) a16Var2.f19021a).f6170f;
                            gu5.m4323m(cs5Var7);
                            cs5Var7.f3248f.m12035a("Failed to request trigger URIs; not connected to service");
                            return;
                        }
                    } catch (RemoteException e7) {
                        cs5 cs5Var8 = ((gu5) a16Var2.f19021a).f6170f;
                        gu5.m4323m(cs5Var8);
                        cs5Var8.f3248f.m12036b(e7, "Failed to request trigger URIs; remote exception");
                        atomicReference2.notifyAll();
                    }
                }
                break;
            case 14:
                a16 a16Var3 = (a16) this.f13786b;
                AtomicReference atomicReference3 = (AtomicReference) this.f13787c;
                t56 t56Var3 = (t56) this.f13788d;
                c36 c36Var2 = (c36) this.f13789e;
                synchronized (atomicReference3) {
                    try {
                        zq5 zq5Var3 = a16Var3.f29d;
                        if (zq5Var3 != null) {
                            zq5Var3.mo5773l(t56Var3, c36Var2, new gz5(a16Var3, atomicReference3));
                            a16Var3.m103b0();
                            return;
                        } else {
                            cs5 cs5Var9 = ((gu5) a16Var3.f19021a).f6170f;
                            gu5.m4323m(cs5Var9);
                            cs5Var9.f3248f.m12035a("[sgtm] Failed to get upload batches; not connected to service");
                            return;
                        }
                    } catch (RemoteException e8) {
                        cs5 cs5Var10 = ((gu5) a16Var3.f19021a).f6170f;
                        gu5.m4323m(cs5Var10);
                        cs5Var10.f3248f.m12036b(e8, "[sgtm] Failed to get upload batches; remote exception");
                        atomicReference3.notifyAll();
                    }
                }
                break;
            default:
                C0538b c0538b3 = (C0538b) ((l95) this.f13789e).f9750b;
                j46 j46VarM2103l0 = c0538b3.m2103l0();
                c0538b3.mo2088e().getClass();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (c0538b3.m2091f0().m3630Z(null, tq5.f16403e1)) {
                    c0538b3.mo2088e().getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                }
                Bundle bundle4 = (Bundle) this.f13788d;
                String str10 = (String) this.f13787c;
                String str11 = (String) this.f13786b;
                rk5 rk5VarM6306w0 = j46VarM2103l0.m6306w0(str10, bundle4, TtmlNode.TEXT_EMPHASIS_AUTO, jCurrentTimeMillis3, jElapsedRealtime, false);
                lh0.m7228k(rk5VarM6306w0);
                c0538b3.m2094h(str11, rk5VarM6306w0);
                return;
        }
    }

    public /* synthetic */ RunnableC2679q(Object obj, Object obj2, Object obj3, Object obj4, int i, boolean z) {
        this.f13785a = i;
        this.f13786b = obj;
        this.f13787c = obj2;
        this.f13788d = obj3;
        this.f13789e = obj4;
    }

    public /* synthetic */ RunnableC2679q(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f13785a = i;
        this.f13789e = obj;
        this.f13786b = obj2;
        this.f13787c = obj3;
        this.f13788d = obj4;
    }
}
