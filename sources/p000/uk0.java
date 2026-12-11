package p000;

import android.app.job.JobParameters;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.google.android.gms.measurement.internal.C0538b;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uk0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17052a;

    /* JADX INFO: renamed from: b */
    public Object f17053b;

    /* JADX INFO: renamed from: c */
    public Object f17054c;

    /* JADX INFO: renamed from: d */
    public Object f17055d;

    public uk0(a16 a16Var, AtomicReference atomicReference, t56 t56Var) {
        this.f17052a = 19;
        this.f17054c = atomicReference;
        this.f17053b = t56Var;
        Objects.requireNonNull(a16Var);
        this.f17055d = a16Var;
    }

    /* JADX INFO: renamed from: a */
    private final void m10395a() {
        pk5 pk5Var;
        rk5 rk5Var = (rk5) this.f17054c;
        t56 t56Var = (t56) this.f17053b;
        iv5 iv5Var = (iv5) this.f17055d;
        iv5Var.getClass();
        C0538b c0538b = iv5Var.f7556a;
        if ("_cmp".equals(rk5Var.f14853a) && (pk5Var = rk5Var.f14854b) != null) {
            Bundle bundle = pk5Var.f13517a;
            if (bundle.size() != 0) {
                String string = bundle.getString("_cis");
                if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                    c0538b.mo2082b().f3242A.m12036b(rk5Var.toString(), "Event has been filtered ");
                    rk5Var = new rk5("_cmpx", pk5Var, rk5Var.f14855c, rk5Var.f14856d, rk5Var.f14857e);
                }
            }
        }
        String str = rk5Var.f14853a;
        pt5 pt5Var = c0538b.f2483a;
        d46 d46Var = c0538b.f2489v;
        C0538b.m2059U(pt5Var);
        String str2 = t56Var.f15895a;
        sl5 sl5Var = TextUtils.isEmpty(str2) ? null : (sl5) pt5Var.f13681z.m346b(str2);
        if (sl5Var == null) {
            c0538b.mo2082b().f3244C.m12036b(t56Var.f15895a, "EES not loaded for");
            c0538b.m2076W();
            c0538b.m2098j(rk5Var, t56Var);
            return;
        }
        try {
            jf4 jf4Var = sl5Var.f15554c;
            C0538b.m2059U(d46Var);
            HashMap mapM2867C0 = d46.m2867C0(true, rk5Var.f14854b.m8914l());
            String strM10758H = vx5.m10758H(str, tx3.f16557l, tx3.f16552g);
            if (strM10758H == null) {
                strM10758H = str;
            }
            if (sl5Var.m9867a(new i65(strM10758H, rk5Var.f14856d, mapM2867C0))) {
                if (((i65) jf4Var.f8404c).equals((i65) jf4Var.f8403b)) {
                    c0538b.m2076W();
                    c0538b.m2098j(rk5Var, t56Var);
                } else {
                    c0538b.mo2082b().f3244C.m12036b(str, "EES edited event");
                    C0538b.m2059U(d46Var);
                    rk5 rk5VarM2868S = d46.m2868S((i65) jf4Var.f8404c);
                    c0538b.m2076W();
                    c0538b.m2098j(rk5VarM2868S, t56Var);
                }
                if (((ArrayList) jf4Var.f8405d).isEmpty()) {
                    return;
                }
                for (i65 i65Var : (ArrayList) jf4Var.f8405d) {
                    c0538b.mo2082b().f3244C.m12036b(i65Var.f7013a, "EES logging created event");
                    C0538b.m2059U(d46Var);
                    rk5 rk5VarM2868S2 = d46.m2868S(i65Var);
                    c0538b.m2076W();
                    c0538b.m2098j(rk5VarM2868S2, t56Var);
                }
                return;
            }
        } catch (nn5 unused) {
            c0538b.mo2082b().f3248f.m12037c(t56Var.f15896b, str, "EES error. appId, eventName");
        }
        c0538b.mo2082b().f3244C.m12036b(str, "EES was not applied to event");
        c0538b.m2076W();
        c0538b.m2098j(rk5Var, t56Var);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x012d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0133  */
    /* JADX WARN: Code duplicated, block: B:44:0x0144  */
    /* JADX WARN: Code duplicated, block: B:46:0x014a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0150  */
    /* JADX WARN: Code duplicated, block: B:51:0x0172  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c6 A[Catch: SQLiteException -> 0x01d1, TRY_LEAVE, TryCatch #8 {SQLiteException -> 0x01d1, blocks: (B:52:0x01a7, B:54:0x01c6), top: B:83:0x01a7 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:63:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:65:0x0202  */
    /* JADX WARN: Code duplicated, block: B:66:0x020b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0255  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    private final void m10396b() throws Throwable {
        int i;
        long j;
        int i2;
        Cursor cursorQuery;
        b46 b46Var;
        String str;
        int i3;
        C0538b c0538b;
        x36 x36Var;
        C0538b c0538b2;
        qj5 qj5Var;
        Long lValueOf;
        ContentValues contentValues;
        cs5 cs5Var;
        iv5 iv5Var = (iv5) this.f17054c;
        t56 t56Var = (t56) this.f17053b;
        gb5 gb5Var = (gb5) this.f17055d;
        C0538b c0538b3 = iv5Var.f7556a;
        c0538b3.m2076W();
        String str2 = t56Var.f15895a;
        lh0.m7228k(str2);
        HashMap map = c0538b3.f2477T;
        c0538b3.mo2084c().mo1242N();
        c0538b3.m2105m0();
        qj5 qj5Var2 = c0538b3.f2485c;
        C0538b.m2059U(qj5Var2);
        long j2 = gb5Var.f5758a;
        long j3 = gb5Var.f5760c;
        qj5Var2.mo1242N();
        qj5Var2.m4804P();
        Cursor cursor = null;
        b46VarM9279r0 = null;
        b46 b46VarM9279r0 = null;
        try {
            cursorQuery = qj5Var2.m9235F0().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "rowId=?", new String[]{String.valueOf(j2)}, null, null, null, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(1);
                        lh0.m7228k(string);
                        j = j3;
                        try {
                            try {
                                try {
                                    c0538b3 = c0538b3;
                                    i2 = 1;
                                    cursorQuery = cursorQuery;
                                    i = 4;
                                    j = j;
                                    try {
                                        b46VarM9279r0 = qj5Var2.m9279r0(string, j2, cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                                        cursorQuery.close();
                                    } catch (SQLiteException e) {
                                        e = e;
                                        cursorQuery = cursorQuery;
                                        try {
                                            cs5 cs5Var2 = ((gu5) qj5Var2.f19021a).f6170f;
                                            gu5.m4323m(cs5Var2);
                                            cs5Var2.f3248f.m12037c(Long.valueOf(j2), e, "Error to querying MeasurementBatch from upload_queue. rowId");
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor = cursorQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    i2 = 1;
                                    i = 4;
                                    cursorQuery = cursorQuery;
                                    cs5 cs5Var3 = ((gu5) qj5Var2.f19021a).f6170f;
                                    gu5.m4323m(cs5Var3);
                                    cs5Var3.f3248f.m12037c(Long.valueOf(j2), e, "Error to querying MeasurementBatch from upload_queue. rowId");
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    b46Var = b46VarM9279r0;
                                    if (b46Var == null) {
                                        c0538b3.mo2082b().f3251x.m12037c(str2, Long.valueOf(j2), "[sgtm] Queued batch doesn't exist. appId, rowId");
                                        return;
                                    }
                                    str = b46Var.f1313c;
                                    i3 = gb5Var.f5759b;
                                    if (i3 == i2) {
                                        c0538b = c0538b3;
                                        if (i3 == 3) {
                                            x36Var = (x36) map.get(str);
                                            if (x36Var == null) {
                                                x36Var = new x36(c0538b);
                                                map.put(str, x36Var);
                                            } else {
                                                x36Var.f18701b += i2;
                                                x36Var.f18702c = x36Var.m11172a();
                                            }
                                            c0538b.mo2088e().getClass();
                                            c0538b.mo2082b().f3244C.m12038d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str2, str, Long.valueOf((x36Var.f18702c - System.currentTimeMillis()) / 1000));
                                        }
                                        qj5 qj5Var3 = c0538b.f2485c;
                                        C0538b.m2059U(qj5Var3);
                                        Long lValueOf2 = Long.valueOf(gb5Var.f5758a);
                                        qj5Var3.m9262a0(lValueOf2);
                                        c0538b.mo2082b().f3244C.m12037c(str2, lValueOf2, "[sgtm] increased batch retry count after failed client upload. appId, rowId");
                                        return;
                                    }
                                    if (map.containsKey(str)) {
                                        map.remove(str);
                                    }
                                    c0538b2 = c0538b3;
                                    qj5 qj5Var4 = c0538b2.f2485c;
                                    C0538b.m2059U(qj5Var4);
                                    Long lValueOf3 = Long.valueOf(j2);
                                    qj5Var4.m9254V(lValueOf3);
                                    c0538b2.mo2082b().f3244C.m12037c(str2, lValueOf3, "[sgtm] queued batch deleted after successful client upload. appId, rowId");
                                    if (j > 0) {
                                        qj5Var = c0538b2.f2485c;
                                        C0538b.m2059U(qj5Var);
                                        gu5 gu5Var = (gu5) qj5Var.f19021a;
                                        qj5Var.mo1242N();
                                        qj5Var.m4804P();
                                        lValueOf = Long.valueOf(j);
                                        contentValues = new ContentValues();
                                        contentValues.put("upload_type", Integer.valueOf(i2));
                                        jc4 jc4Var = gu5Var.f6175z;
                                        cs5Var = gu5Var.f6170f;
                                        jc4Var.getClass();
                                        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                                        try {
                                            if (qj5Var.m9235F0().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j), str2, String.valueOf(i)}) != 1) {
                                                gu5.m4323m(cs5Var);
                                                cs5Var.f3251x.m12037c(str2, lValueOf, "Google Signal pending batch not updated. appId, rowId");
                                            }
                                            c0538b2.mo2082b().f3244C.m12037c(str2, Long.valueOf(j), "[sgtm] queued Google Signal batch updated. appId, signalRowId");
                                            c0538b2.m2117t(str2);
                                        } catch (SQLiteException e3) {
                                            gu5.m4323m(cs5Var);
                                            cs5Var.f3248f.m12038d("Failed to update google Signal pending batch. appid, rowId", str2, Long.valueOf(j), e3);
                                            throw e3;
                                        }
                                    }
                                }
                            } catch (SQLiteException e4) {
                                e = e4;
                                i2 = 1;
                            }
                        } catch (SQLiteException e5) {
                            e = e5;
                            c0538b3 = c0538b3;
                            i = 4;
                            i2 = 1;
                            cursorQuery = cursorQuery;
                            j = j;
                        }
                    } else {
                        c0538b3 = c0538b3;
                        i = 4;
                        j = j3;
                        i2 = 1;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (SQLiteException e6) {
                    e = e6;
                    c0538b3 = c0538b3;
                    i = 4;
                    j = j3;
                    i2 = 1;
                    cursorQuery = cursorQuery;
                }
            } catch (Throwable th3) {
                th = th3;
                cursorQuery = cursorQuery;
            }
        } catch (SQLiteException e7) {
            e = e7;
            c0538b3 = c0538b3;
            i = 4;
            j = j3;
            i2 = 1;
            cursorQuery = null;
        } catch (Throwable th4) {
            th = th4;
        }
        b46Var = b46VarM9279r0;
        if (b46Var == null) {
            c0538b3.mo2082b().f3251x.m12037c(str2, Long.valueOf(j2), "[sgtm] Queued batch doesn't exist. appId, rowId");
            return;
        }
        str = b46Var.f1313c;
        i3 = gb5Var.f5759b;
        if (i3 == i2) {
            c0538b = c0538b3;
            if (i3 == 3) {
                x36Var = (x36) map.get(str);
                if (x36Var == null) {
                    x36Var = new x36(c0538b);
                    map.put(str, x36Var);
                } else {
                    x36Var.f18701b += i2;
                    x36Var.f18702c = x36Var.m11172a();
                }
                c0538b.mo2088e().getClass();
                c0538b.mo2082b().f3244C.m12038d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str2, str, Long.valueOf((x36Var.f18702c - System.currentTimeMillis()) / 1000));
            }
            qj5 qj5Var5 = c0538b.f2485c;
            C0538b.m2059U(qj5Var5);
            Long lValueOf4 = Long.valueOf(gb5Var.f5758a);
            qj5Var5.m9262a0(lValueOf4);
            c0538b.mo2082b().f3244C.m12037c(str2, lValueOf4, "[sgtm] increased batch retry count after failed client upload. appId, rowId");
            return;
        }
        if (map.containsKey(str)) {
            map.remove(str);
        }
        c0538b2 = c0538b3;
        qj5 qj5Var6 = c0538b2.f2485c;
        C0538b.m2059U(qj5Var6);
        Long lValueOf5 = Long.valueOf(j2);
        qj5Var6.m9254V(lValueOf5);
        c0538b2.mo2082b().f3244C.m12037c(str2, lValueOf5, "[sgtm] queued batch deleted after successful client upload. appId, rowId");
        if (j > 0) {
            qj5Var = c0538b2.f2485c;
            C0538b.m2059U(qj5Var);
            gu5 gu5Var2 = (gu5) qj5Var.f19021a;
            qj5Var.mo1242N();
            qj5Var.m4804P();
            lValueOf = Long.valueOf(j);
            contentValues = new ContentValues();
            contentValues.put("upload_type", Integer.valueOf(i2));
            jc4 jc4Var2 = gu5Var2.f6175z;
            cs5Var = gu5Var2.f6170f;
            jc4Var2.getClass();
            contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
            if (qj5Var.m9235F0().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j), str2, String.valueOf(i)}) != 1) {
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12037c(str2, lValueOf, "Google Signal pending batch not updated. appId, rowId");
            }
            c0538b2.mo2082b().f3244C.m12037c(str2, Long.valueOf(j), "[sgtm] queued Google Signal batch updated. appId, signalRowId");
            c0538b2.m2117t(str2);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m10397c() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = (AtomicReference) this.f17054c;
        synchronized (atomicReference2) {
            try {
                try {
                    a16 a16Var = (a16) this.f17055d;
                    gu5 gu5Var = (gu5) a16Var.f19021a;
                    bt5 bt5Var = gu5Var.f6169e;
                    gu5.m4321k(bt5Var);
                    if (bt5Var.m1643V().m10746i(tv5.ANALYTICS_STORAGE)) {
                        zq5 zq5Var = a16Var.f29d;
                        if (zq5Var != null) {
                            atomicReference2.set(zq5Var.mo5769h((t56) this.f17053b));
                            String str = (String) atomicReference2.get();
                            if (str != null) {
                                zx5 zx5Var = ((gu5) a16Var.f19021a).f6146B;
                                gu5.m4322l(zx5Var);
                                zx5Var.f20827v.set(str);
                                bt5 bt5Var2 = gu5Var.f6169e;
                                gu5.m4321k(bt5Var2);
                                bt5Var2.f1748v.m10238j(str);
                            }
                            a16Var.m103b0();
                            atomicReference = (AtomicReference) this.f17054c;
                            atomicReference.notify();
                            return;
                        }
                        cs5 cs5Var = gu5Var.f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3248f.m12035a("Failed to get app instance id");
                    } else {
                        cs5 cs5Var2 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3253z.m12035a("Analytics storage consent denied; will not get app instance id");
                        zx5 zx5Var2 = ((gu5) a16Var.f19021a).f6146B;
                        gu5.m4322l(zx5Var2);
                        zx5Var2.f20827v.set(null);
                        bt5 bt5Var3 = gu5Var.f6169e;
                        gu5.m4321k(bt5Var3);
                        bt5Var3.f1748v.m10238j(null);
                        atomicReference2.set(null);
                    }
                    atomicReference2.notify();
                } catch (RemoteException e) {
                    cs5 cs5Var3 = ((gu5) ((a16) this.f17055d).f19021a).f6170f;
                    gu5.m4323m(cs5Var3);
                    cs5Var3.f3248f.m12036b(e, "Failed to get app instance id");
                    atomicReference = (AtomicReference) this.f17054c;
                }
            } catch (Throwable th) {
                ((AtomicReference) this.f17054c).notify();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m10398d() {
        j46 j46Var;
        tm5 tm5Var = (tm5) this.f17053b;
        a16 a16Var = (a16) this.f17055d;
        String strMo5769h = null;
        try {
            try {
                gu5 gu5Var = (gu5) a16Var.f19021a;
                bt5 bt5Var = gu5Var.f6169e;
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4321k(bt5Var);
                if (bt5Var.m1643V().m10746i(tv5.ANALYTICS_STORAGE)) {
                    zq5 zq5Var = a16Var.f29d;
                    if (zq5Var != null) {
                        strMo5769h = zq5Var.mo5769h((t56) this.f17054c);
                        if (strMo5769h != null) {
                            zx5 zx5Var = gu5Var.f6146B;
                            gu5.m4322l(zx5Var);
                            zx5Var.f20827v.set(strMo5769h);
                            gu5.m4321k(bt5Var);
                            bt5Var.f1748v.m10238j(strMo5769h);
                        }
                        a16Var.m103b0();
                        j46Var = ((gu5) a16Var.f19021a).f6173x;
                        gu5.m4321k(j46Var);
                        j46Var.m6266C0(strMo5769h, tm5Var);
                    }
                    gu5.m4323m(cs5Var);
                    cs5Var.f3248f.m12035a("Failed to get app instance id");
                } else {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3253z.m12035a("Analytics storage consent denied; will not get app instance id");
                    zx5 zx5Var2 = gu5Var.f6146B;
                    gu5.m4322l(zx5Var2);
                    zx5Var2.f20827v.set(null);
                    gu5.m4321k(bt5Var);
                    bt5Var.f1748v.m10238j(null);
                }
                j46Var = gu5Var.f6173x;
            } catch (RemoteException e) {
                cs5 cs5Var2 = ((gu5) a16Var.f19021a).f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12036b(e, "Failed to get app instance id");
            }
            gu5.m4321k(j46Var);
            j46Var.m6266C0(strMo5769h, tm5Var);
        } catch (Throwable th) {
            j46 j46Var2 = ((gu5) a16Var.f19021a).f6173x;
            gu5.m4321k(j46Var2);
            j46Var2.m6266C0(null, tm5Var);
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        k23 k23Var;
        j23 j23Var;
        Socket socketM6659g;
        double d;
        long j;
        int i;
        Task taskM10346f;
        SSLSession session = null;
        Object objCall = null;
        boolean zBooleanValue = true;
        int i2 = 0;
        switch (this.f17052a) {
            case 0:
                ((ag2) this.f17055d).f288f.start((AbstractC2583nz) this.f17054c, (fl2) this.f17053b);
                return;
            case 1:
                ((zk0) this.f17055d).f20592a.onClose((j64) this.f17054c, (fl2) this.f17053b);
                return;
            case 2:
                eg2 eg2Var = (eg2) this.f17055d;
                a70 a70Var = eg2Var.f4364r;
                gf1 gf1Var = (gf1) this.f17054c;
                Executor executor = eg2Var.f4354h;
                x60 x60Var = (x60) this.f17053b;
                a70Var.getClass();
                jd1.m6448t(executor, "executor");
                jd1.m6448t(x60Var, "source");
                z60 z60Var = new z60(gf1Var, executor);
                if (((x60) a70Var.f137a) != x60Var) {
                    executor.execute(gf1Var);
                    return;
                } else {
                    ((ArrayList) a70Var.f138b).add(z60Var);
                    return;
                }
            case 3:
                x60 x60Var2 = (x60) this.f17053b;
                m92 m92Var = (m92) this.f17054c;
                xf2 xf2Var = (xf2) this.f17055d;
                eg2 eg2Var2 = xf2Var.f18928p;
                if (xf2Var != eg2Var2.f4370x) {
                    return;
                }
                eg2Var2.f4371y = m92Var;
                eg2Var2.f4322E.m2001h(m92Var);
                if (x60Var2 != x60.f18737e) {
                    xf2Var.f18928p.f4332O.mo4752r("Entering {0} state with picker: {1}", new Object[]{x60Var2, m92Var}, 2);
                    xf2Var.f18928p.f4364r.m187b(x60Var2);
                    return;
                }
                return;
            case 4:
                try {
                    ((CountDownLatch) this.f17054c).await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                ll3 ll3Var = new ll3(new i23());
                try {
                    try {
                        k23 k23Var2 = (k23) this.f17055d;
                        dj1 dj1Var = k23Var2.f8888N;
                        if (dj1Var == null) {
                            socketM6659g = k23Var2.f8875A.createSocket(k23Var2.f8890a.getAddress(), ((k23) this.f17055d).f8890a.getPort());
                        } else {
                            SocketAddress socketAddress = dj1Var.f3734a;
                            if (!(socketAddress instanceof InetSocketAddress)) {
                                throw new k64(j64.f8226n.m6334h("Unsupported SocketAddress implementation " + ((k23) this.f17055d).f8888N.f3734a.getClass()));
                            }
                            socketM6659g = k23.m6659g(k23Var2, dj1Var.f3735b, (InetSocketAddress) socketAddress, dj1Var.f3736c, dj1Var.f3737d);
                        }
                        k23 k23Var3 = (k23) this.f17055d;
                        SSLSocketFactory sSLSocketFactory = k23Var3.f8876B;
                        Socket socket = socketM6659g;
                        if (sSLSocketFactory != null) {
                            String host = k23Var3.f8891b;
                            URI uriM6753a = kf1.m6753a(host);
                            if (uriM6753a.getHost() != null) {
                                host = uriM6753a.getHost();
                            }
                            SSLSocket sSLSocketM9446a = r23.m9446a(sSLSocketFactory, socketM6659g, host, ((k23) this.f17055d).m6665k(), ((k23) this.f17055d).f8879E);
                            session = sSLSocketM9446a.getSession();
                            socket = sSLSocketM9446a;
                        }
                        socket.setTcpNoDelay(true);
                        ll3 ll3Var2 = new ll3(ym4.m11675H(socket));
                        try {
                            ((C1313df) this.f17053b).m3069b(ym4.m11673F(socket), socket);
                            k23 k23Var4 = (k23) this.f17055d;
                            C3045yf c3045yf = k23Var4.f8910u;
                            c3045yf.getClass();
                            se3 se3Var = new se3(c3045yf);
                            se3Var.m9825p(vx5.f17942b, socket.getRemoteSocketAddress());
                            se3Var.m9825p(vx5.f17943c, socket.getLocalSocketAddress());
                            se3Var.m9825p(vx5.f17944d, session);
                            se3Var.m9825p(g36.f5581a, session == null ? uv3.f17275a : uv3.f17276b);
                            k23Var4.f8910u = se3Var.m9818h();
                            k23 k23Var5 = (k23) this.f17055d;
                            k23Var5.f8896g.getClass();
                            k23Var5.f8909t = new j23(k23Var5, new mi1(ll3Var2));
                            synchronized (((k23) this.f17055d).f8900k) {
                                if (session != null) {
                                    try {
                                        new xp0(session);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                break;
                            }
                            return;
                        } catch (k64 e) {
                            e = e;
                            ll3Var = ll3Var2;
                            ((k23) this.f17055d).m6671r(0, ms0.INTERNAL_ERROR, e.f8974a);
                            k23Var = (k23) this.f17055d;
                            k23Var.f8896g.getClass();
                            j23Var = new j23(k23Var, new mi1(ll3Var));
                            k23Var.f8909t = j23Var;
                            return;
                        } catch (Exception e2) {
                            e = e2;
                            ll3Var = ll3Var2;
                            ((k23) this.f17055d).m6669o(e);
                            k23Var = (k23) this.f17055d;
                            k23Var.f8896g.getClass();
                            j23Var = new j23(k23Var, new mi1(ll3Var));
                            k23Var.f8909t = j23Var;
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            ll3Var = ll3Var2;
                            k23 k23Var6 = (k23) this.f17055d;
                            k23Var6.f8896g.getClass();
                            k23Var6.f8909t = new j23(k23Var6, new mi1(ll3Var));
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (k64 e3) {
                    e = e3;
                } catch (Exception e4) {
                    e = e4;
                }
                break;
            case 5:
                q83 q83Var = (q83) this.f17055d;
                q83Var.f13992l = Long.valueOf(q83Var.f13989i.m11360h());
                for (i83 i83Var : ((q83) this.f17055d).f13986f.f8259a.values()) {
                    se3 se3Var2 = i83Var.f7042c;
                    ((AtomicLong) se3Var2.f15404b).set(0L);
                    ((AtomicLong) se3Var2.f15405c).set(0L);
                    se3 se3Var3 = i83Var.f7041b;
                    i83Var.f7041b = i83Var.f7042c;
                    i83Var.f7042c = se3Var3;
                }
                l83 l83Var = (l83) this.f17054c;
                AbstractC3062yw abstractC3062yw = (AbstractC3062yw) this.f17053b;
                er1 er1VarM5732i = ir1.m5732i();
                if (l83Var.f9731e != null) {
                    er1VarM5732i.m12027c(new k83(l83Var, abstractC3062yw, 1));
                }
                if (l83Var.f9732f != null) {
                    er1VarM5732i.m12027c(new k83(l83Var, abstractC3062yw, 0));
                }
                fr1 fr1VarListIterator = er1VarM5732i.m3438g().listIterator(0);
                while (fr1VarListIterator.hasNext()) {
                    k83 k83Var = (k83) fr1VarListIterator.next();
                    q83 q83Var2 = (q83) this.f17055d;
                    j83 j83Var = q83Var2.f13986f;
                    long jLongValue = q83Var2.f13992l.longValue();
                    switch (k83Var.f9005a) {
                        case 0:
                            l83 l83Var2 = k83Var.f9006b;
                            ArrayList<i83> arrayListM9167h = q83.m9167h(j83Var, ((Integer) l83Var2.f9732f.f1866d).intValue());
                            int size = arrayListM9167h.size();
                            by3 by3Var = l83Var2.f9732f;
                            if (size >= ((Integer) by3Var.f1865c).intValue() && arrayListM9167h.size() != 0) {
                                for (i83 i83Var2 : arrayListM9167h) {
                                    if (j83Var.m6355b() >= l83Var2.f9730d.intValue()) {
                                    }
                                    if (i83Var2.m4858c() >= ((Integer) by3Var.f1866d).intValue()) {
                                        if (((AtomicLong) i83Var2.f7042c.f15405c).get() / i83Var2.m4858c() > ((double) ((Integer) by3Var.f1863a).intValue()) / 100.0d) {
                                            k83Var.f9007c.mo4752r("FailurePercentage algorithm detected outlier: {0}, failureRate={1}", new Object[]{i83Var2, Double.valueOf(((AtomicLong) i83Var2.f7042c.f15405c).get() / i83Var2.m4858c())}, 1);
                                            if (new Random().nextInt(100) < ((Integer) by3Var.f1864b).intValue()) {
                                                i83Var2.m4857b(jLongValue);
                                            }
                                        }
                                    }
                                    break;
                                }
                            }
                            break;
                        default:
                            l83 l83Var3 = k83Var.f9006b;
                            ArrayList<i83> arrayListM9167h2 = q83.m9167h(j83Var, ((Integer) l83Var3.f9731e.f9773e).intValue());
                            int size2 = arrayListM9167h2.size();
                            lb4 lb4Var = l83Var3.f9731e;
                            if (size2 >= ((Integer) lb4Var.f9772d).intValue() && arrayListM9167h2.size() != 0) {
                                ArrayList arrayList = new ArrayList();
                                for (i83 i83Var3 : arrayListM9167h2) {
                                    arrayList.add(Double.valueOf(((AtomicLong) i83Var3.f7042c.f15404b).get() / i83Var3.m4858c()));
                                    jLongValue = jLongValue;
                                }
                                long j2 = jLongValue;
                                Iterator it = arrayList.iterator();
                                double dDoubleValue = 0.0d;
                                while (it.hasNext()) {
                                    dDoubleValue = ((Double) it.next()).doubleValue() + dDoubleValue;
                                }
                                double size3 = dDoubleValue / ((double) arrayList.size());
                                Iterator it2 = arrayList.iterator();
                                double d2 = 0.0d;
                                while (it2.hasNext()) {
                                    double dDoubleValue2 = ((Double) it2.next()).doubleValue() - size3;
                                    d2 = (dDoubleValue2 * dDoubleValue2) + d2;
                                }
                                double dSqrt = Math.sqrt(d2 / ((double) arrayList.size()));
                                double dIntValue = size3 - (((double) (((Integer) lb4Var.f9770b).intValue() / 1000.0f)) * dSqrt);
                                for (i83 i83Var4 : arrayListM9167h2) {
                                    double d3 = dSqrt;
                                    if (j83Var.m6355b() >= l83Var3.f9730d.intValue()) {
                                    }
                                    if (((AtomicLong) i83Var4.f7042c.f15404b).get() / i83Var4.m4858c() < dIntValue) {
                                        d = dIntValue;
                                        k83Var.f9007c.mo4752r("SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", new Object[]{i83Var4, Double.valueOf(((AtomicLong) i83Var4.f7042c.f15404b).get() / i83Var4.m4858c()), Double.valueOf(size3), Double.valueOf(d3), Double.valueOf(d)}, 1);
                                        if (new Random().nextInt(100) < ((Integer) lb4Var.f9771c).intValue()) {
                                            j = j2;
                                            i83Var4.m4857b(j);
                                        }
                                        j2 = j;
                                        dIntValue = d;
                                        dSqrt = d3;
                                    } else {
                                        d = dIntValue;
                                    }
                                    j = j2;
                                    j2 = j;
                                    dIntValue = d;
                                    dSqrt = d3;
                                    break;
                                }
                            }
                            break;
                    }
                }
                q83 q83Var3 = (q83) this.f17055d;
                j83 j83Var2 = q83Var3.f13986f;
                Long l = q83Var3.f13992l;
                for (i83 i83Var5 : j83Var2.f8259a.values()) {
                    if (!i83Var5.m4859d()) {
                        int i3 = i83Var5.f7044e;
                        i83Var5.f7044e = i3 == 0 ? 0 : i3 - 1;
                    }
                    if (i83Var5.m4859d()) {
                        if (l.longValue() > Math.min(i83Var5.f7040a.f9728b.longValue() * ((long) i83Var5.f7044e), Math.max(i83Var5.f7040a.f9728b.longValue(), i83Var5.f7040a.f9729c.longValue())) + i83Var5.f7043d.longValue()) {
                            i83Var5.m4860e();
                        }
                    }
                }
                return;
            case 6:
                try {
                    zBooleanValue = ((Boolean) ((ListenableFuture) this.f17055d).get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused2) {
                }
                ((lg3) this.f17054c).onExecuted((gx4) this.f17053b, zBooleanValue);
                return;
            case 7:
                ao3 ao3Var = (ao3) this.f17055d;
                C2566nj c2566nj = (C2566nj) this.f17054c;
                ao3Var.m1196b(c2566nj, (TaskCompletionSource) this.f17053b);
                ((AtomicInteger) ao3Var.f1034i.f18596c).set(0);
                double dMin = Math.min(3600000.0d, Math.pow(ao3Var.f1027b, ao3Var.m1195a()) * (60000.0d / ao3Var.f1026a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dMin / 1000.0d)) + " s for report: " + c2566nj.f11182b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                try {
                    Thread.sleep((long) dMin);
                    return;
                } catch (InterruptedException unused3) {
                    return;
                }
            case 8:
                try {
                    objCall = ((i51) this.f17054c).call();
                    break;
                } catch (Exception unused4) {
                }
                ((Handler) this.f17055d).post(new eo3(i2, (j51) this.f17053b, objCall));
                return;
            case 9:
                ((ix4) this.f17054c).f7594f.m7198f((p54) this.f17053b, (se3) this.f17055d);
                return;
            case 10:
                ((dd0) this.f17055d).execute((ya4) this.f17054c);
                return;
            case 11:
                ((xb5) this.f17053b).mo1353d((TaskCompletionSource) this.f17055d, (ua5) ((kx4) this.f17054c).f9527a);
                return;
            case 12:
                y62 y62Var = (y62) this.f17054c;
                C1474gb c1474gb = (C1474gb) this.f17055d;
                if (c1474gb.f5730b > 0) {
                    Bundle bundle = (Bundle) c1474gb.f5732d;
                    y62Var.onCreate(bundle != null ? bundle.getBundle((String) this.f17053b) : null);
                }
                if (c1474gb.f5730b >= 2) {
                    y62Var.onStart();
                }
                if (c1474gb.f5730b >= 3) {
                    y62Var.onResume();
                }
                if (c1474gb.f5730b >= 4) {
                    y62Var.onStop();
                }
                if (c1474gb.f5730b >= 5) {
                    y62Var.onDestroy();
                    return;
                }
                return;
            case 13:
                u00 u00Var = (u00) this.f17053b;
                Intent intent = u00Var.f16650a;
                String stringExtra = intent.getStringExtra("google.message_id");
                if (stringExtra == null) {
                    stringExtra = intent.getStringExtra("message_id");
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    taskM10346f = Tasks.forResult(null);
                } else {
                    Bundle bundle2 = new Bundle();
                    Intent intent2 = u00Var.f16650a;
                    String stringExtra2 = intent2.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent2.getStringExtra("message_id");
                    }
                    bundle2.putString("google.message_id", stringExtra2);
                    Intent intent3 = u00Var.f16650a;
                    Integer numValueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
                    if (numValueOf != null) {
                        bundle2.putInt("google.product_id", numValueOf.intValue());
                    }
                    Context context = (Context) this.f17054c;
                    bundle2.putBoolean("supports_message_handled", true);
                    u96 u96VarM10342e = u96.m10342e(context);
                    synchronized (u96VarM10342e) {
                        i = u96VarM10342e.f16848b;
                        u96VarM10342e.f16848b = i + 1;
                    }
                    taskM10346f = u96VarM10342e.m10346f(new v56(i, 2, bundle2, 0));
                }
                taskM10346f.addOnCompleteListener(wm0.f18456e, new f55((CountDownLatch) this.f17055d, 9));
                return;
            case 14:
                C0538b c0538b = ((iv5) this.f17055d).f7556a;
                c0538b.m2076W();
                kd5 kd5Var = (kd5) this.f17054c;
                Object objM3542i = kd5Var.f9121c.m3542i();
                t56 t56Var = (t56) this.f17053b;
                if (objM3542i == null) {
                    c0538b.m2083b0(kd5Var, t56Var);
                    return;
                } else {
                    c0538b.m2081a0(kd5Var, t56Var);
                    return;
                }
            case 15:
                m10395a();
                return;
            case 16:
                iv5 iv5Var = (iv5) this.f17055d;
                iv5Var.f7556a.m2076W();
                iv5Var.f7556a.m2094h((String) this.f17053b, (rk5) this.f17054c);
                return;
            case 17:
                C0538b c0538b2 = ((iv5) this.f17055d).f7556a;
                c0538b2.m2076W();
                f46 f46Var = (f46) this.f17054c;
                Object objM3542i2 = f46Var.m3542i();
                t56 t56Var2 = (t56) this.f17053b;
                if (objM3542i2 == null) {
                    c0538b2.m2078Y(f46Var.f4816b, t56Var2);
                    return;
                } else {
                    c0538b2.m2077X(f46Var, t56Var2);
                    return;
                }
            case 18:
                m10396b();
                return;
            case 19:
                m10397c();
                return;
            case 20:
                m10398d();
                return;
            case 21:
                a16 a16Var = (a16) this.f17054c;
                t56 t56Var3 = (t56) this.f17053b;
                gb5 gb5Var = (gb5) this.f17055d;
                gu5 gu5Var = (gu5) a16Var.f19021a;
                zq5 zq5Var = a16Var.f29d;
                if (zq5Var == null) {
                    cs5 cs5Var = gu5Var.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3248f.m12035a("[sgtm] Discarding data. Failed to update batch upload status.");
                    return;
                }
                try {
                    zq5Var.mo5768g(t56Var3, gb5Var);
                    a16Var.m103b0();
                    return;
                } catch (RemoteException e5) {
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12037c(Long.valueOf(gb5Var.f5758a), e5, "[sgtm] Failed to update batch upload status, rowId, exception");
                    return;
                }
            case 22:
                o16 o16Var = (o16) this.f17054c;
                cs5 cs5Var3 = (cs5) this.f17053b;
                JobParameters jobParameters = (JobParameters) this.f17055d;
                cs5Var3.f3244C.m12035a("AppMeasurementJobService processed last upload request.");
                ((h16) o16Var.f11540a).zzb(jobParameters, false);
                return;
            case 23:
                C0017ab c0017ab = (C0017ab) this.f17054c;
                a04 a04Var = (a04) this.f17053b;
                ja6 ja6Var = (ja6) this.f17055d;
                try {
                    Object objM10624b = va1.m10624b(a04Var);
                    a04 a04Var2 = (a04) c0017ab.f184f;
                    a04Var2.m10223l(objM10624b);
                    ja6Var.m10225n(a04Var2);
                    return;
                } catch (Throwable unused5) {
                    ja6Var.m10225n(a04Var);
                    return;
                }
            default:
                if (((bm3) this.f17054c).f1638a != null) {
                    xh2.m11303i();
                    return;
                }
                nc6 nc6Var = (nc6) this.f17053b;
                RunnableC2679q runnableC2679q = (RunnableC2679q) this.f17055d;
                lc6 lc6VarM3593c = fb6.m3593c();
                nc6 nc6VarM3592b = fb6.m3592b(lc6VarM3593c, nc6Var);
                try {
                    runnableC2679q.run();
                    Unit unit = Unit.INSTANCE;
                    fb6.m3592b(lc6VarM3593c, nc6VarM3592b);
                    return;
                } catch (Throwable th4) {
                    try {
                        za6.m11909a(th4);
                        throw th4;
                    } catch (Throwable th5) {
                        fb6.m3592b(lc6VarM3593c, nc6VarM3592b);
                        throw th5;
                    }
                }
        }
    }

    public String toString() {
        switch (this.f17052a) {
            case 10:
                return ((Runnable) this.f17053b).toString() + "(scheduled in SynchronizationContext)";
            case 24:
                RunnableC2679q runnableC2679q = (RunnableC2679q) this.f17055d;
                StringBuilder sb = new StringBuilder(runnableC2679q.toString().length() + 14);
                sb.append("propagating=[");
                sb.append(runnableC2679q);
                sb.append("]");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ uk0(Object obj, Object obj2, Object obj3, int i) {
        this.f17052a = i;
        this.f17055d = obj;
        this.f17054c = obj2;
        this.f17053b = obj3;
    }

    public /* synthetic */ uk0(Object obj, Object obj2, Object obj3, int i, boolean z) {
        this.f17052a = i;
        this.f17054c = obj;
        this.f17053b = obj2;
        this.f17055d = obj3;
    }

    public /* synthetic */ uk0(int i) {
        this.f17052a = i;
    }
}
