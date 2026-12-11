package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.hls.HlsInterstitialsAdsLoader;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.local.LocalStore;
import com.google.firebase.firestore.local.TargetData;
import com.google.firebase.firestore.model.SnapshotVersion;
import com.google.firebase.firestore.remote.FirestoreChannel;
import com.google.firebase.firestore.remote.RemoteEvent;
import com.google.firebase.firestore.util.Supplier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bd0 implements Continuation, ab4, DefaultTrackSelector.TrackInfo.Factory, OnCompleteListener, Consumer, Supplier, es3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1449a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1450b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1451c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1452d;

    public /* synthetic */ bd0(FirestoreChannel firestoreChannel, TaskCompletionSource taskCompletionSource, Object obj) {
        this.f1449a = 3;
        this.f1451c = firestoreChannel;
        this.f1450b = taskCompletionSource;
        this.f1452d = obj;
    }

    @Override // p000.ab4
    /* JADX INFO: renamed from: a */
    public Object mo311a() {
        lj0 lj0Var = (lj0) this.f1450b;
        C1393em c1393em = (C1393em) this.f1451c;
        C0527cl c0527cl = (C0527cl) this.f1452d;
        gs3 gs3Var = lj0Var.f9978d;
        gs3Var.getClass();
        wf3 wf3Var = c1393em.f4466c;
        String str = c0527cl.f2328a;
        String str2 = c1393em.f4464a;
        String strM10245C = u30.m10245C("SQLiteEventStore");
        if (Log.isLoggable(strM10245C, 3)) {
            Log.d(strM10245C, "Storing event with priority=" + wf3Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) gs3Var.m4305o(new bd0(gs3Var, c0527cl, c1393em, 10))).getClass();
        lj0Var.f9975a.m7334M(c1393em, 1, false);
        return null;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        int i = this.f1449a;
        Object obj2 = this.f1452d;
        Object obj3 = this.f1451c;
        Object obj4 = this.f1450b;
        switch (i) {
            case 5:
                HlsInterstitialsAdsLoader.lambda$handleContentTimelineChanged$1((AdsMediaSource) obj4, obj3, (Timeline) obj2, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            case 6:
                ((HlsInterstitialsAdsLoader.Listener) obj).onStart((MediaItem) obj4, obj3, (AdViewProvider) obj2);
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) obj4).lambda$upstreamDiscarded$4((MediaSource.MediaPeriodId) obj3, (MediaLoadData) obj2, (MediaSourceEventListener) obj);
                break;
        }
    }

    @Override // p000.es3
    public Object apply(Object obj) throws Throwable {
        long jInsert;
        Cursor cursor;
        gs3 gs3Var;
        wb2 wb2Var;
        int i = this.f1449a;
        int i2 = 6;
        int i3 = 5;
        int i4 = 4;
        int i5 = 3;
        wb2 wb2Var2 = wb2.CACHE_FULL;
        int i6 = 2;
        int i7 = 1;
        Object obj2 = this.f1452d;
        Object obj3 = this.f1451c;
        Object obj4 = this.f1450b;
        int i8 = 0;
        switch (i) {
            case 10:
                gs3 gs3Var2 = (gs3) obj4;
                C0527cl c0527cl = (C0527cl) obj3;
                sr0 sr0Var = c0527cl.f2330c;
                String str = c0527cl.f2328a;
                C1393em c1393em = (C1393em) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = gs3Var2.m4304b().compileStatement("PRAGMA page_size").simpleQueryForLong() * gs3Var2.m4304b().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C1319dl c1319dl = gs3Var2.f6114d;
                if (jSimpleQueryForLong >= c1319dl.f3769a) {
                    gs3Var2.m4307z(1L, wb2Var2, str);
                    return -1L;
                }
                Long lM4302i = gs3.m4302i(sQLiteDatabase, c1393em);
                if (lM4302i != null) {
                    jInsert = lM4302i.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", c1393em.f4464a);
                    contentValues.put("priority", Integer.valueOf(xf3.m11288a(c1393em.f4466c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = c1393em.f4465b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i9 = c1319dl.f3773e;
                byte[] bArr2 = sr0Var.f15655b;
                boolean z = bArr2.length <= i9;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(c0527cl.f2331d));
                contentValues2.put("uptime_ms", Long.valueOf(c0527cl.f2332e));
                contentValues2.put("payload_encoding", sr0Var.f15654a.f18512a);
                contentValues2.put("code", c0527cl.f2329b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", c0527cl.f2334g);
                contentValues2.put("pseudonymous_id", c0527cl.f2335h);
                contentValues2.put("experiment_ids_clear_blob", c0527cl.f2336i);
                contentValues2.put("experiment_ids_encrypted_blob", c0527cl.f2337j);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i9));
                    for (int i10 = 1; i10 <= iCeil; i10++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i10 - 1) * i9, Math.min(i10 * i9, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i10));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(c0527cl.f2333f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            case 11:
                gs3 gs3Var3 = (gs3) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                C1393em c1393em2 = (C1393em) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i11 = cursor2.getInt(7) != 0 ? i7 : 0;
                    C0483bl c0483bl = new C0483bl();
                    c0483bl.f1614h = new HashMap();
                    String string = cursor2.getString(i7);
                    if (string == null) {
                        C0522cg.m1954n("Null transportName");
                        return null;
                    }
                    c0483bl.f1607a = string;
                    c0483bl.f1612f = Long.valueOf(cursor2.getLong(i6));
                    c0483bl.f1613g = Long.valueOf(cursor2.getLong(3));
                    if (i11 != 0) {
                        String string2 = cursor2.getString(4);
                        c0483bl.f1611e = new sr0(string2 == null ? gs3.f6110f : new wr0(string2), cursor2.getBlob(5));
                        gs3Var = gs3Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        wr0 wr0Var = string3 == null ? gs3.f6110f : new wr0(string3);
                        Cursor cursorQuery = gs3Var3.m4304b().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr3 = new byte[length];
                            int i12 = 0;
                            int length2 = 0;
                            while (i12 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i12);
                                gs3 gs3Var4 = gs3Var3;
                                cursor = cursorQuery;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
                                    length2 += bArr4.length;
                                    i12++;
                                    cursorQuery = cursor;
                                    gs3Var3 = gs3Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            gs3Var = gs3Var3;
                            cursorQuery.close();
                            c0483bl.f1611e = new sr0(wr0Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        c0483bl.f1609c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        c0483bl.f1610d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        c0483bl.f1608b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        c0483bl.f1615i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        c0483bl.f1616j = cursor2.getBlob(11);
                    }
                    arrayList.add(new C2750rl(j, c1393em2, c0483bl.m1512b()));
                    gs3Var3 = gs3Var;
                    i6 = 2;
                    i7 = 1;
                }
                return null;
            default:
                gs3 gs3Var5 = (gs3) obj4;
                HashMap map = (HashMap) obj3;
                lb4 lb4Var = (lb4) obj2;
                ArrayList arrayList3 = (ArrayList) lb4Var.f9771c;
                Cursor cursor3 = (Cursor) obj;
                gs3Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i8);
                    int i13 = cursor3.getInt(1);
                    wb2 wb2Var3 = wb2.REASON_UNKNOWN;
                    if (i13 != 0) {
                        if (i13 == 1) {
                            wb2Var3 = wb2.MESSAGE_TOO_OLD;
                        } else if (i13 == 2) {
                            wb2Var = wb2Var2;
                        } else if (i13 == i5) {
                            wb2Var3 = wb2.PAYLOAD_TOO_BIG;
                        } else if (i13 == i4) {
                            wb2Var3 = wb2.MAX_RETRIES_REACHED;
                        } else if (i13 == i3) {
                            wb2Var3 = wb2.INVALID_PAYLOD;
                        } else if (i13 == i2) {
                            wb2Var3 = wb2.SERVER_ERROR;
                        } else {
                            u30.m10304v("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i13));
                        }
                        wb2Var = wb2Var3;
                    } else {
                        wb2Var = wb2Var3;
                    }
                    long j2 = cursor3.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new xb2(j2, wb2Var));
                    i2 = 6;
                    i3 = 5;
                    i4 = 4;
                    i5 = 3;
                    i8 = 0;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i14 = lc2.f9787c;
                    new ArrayList();
                    arrayList3.add(new lc2((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jM3129a = gs3Var5.f6112b.m3129a();
                SQLiteDatabase sQLiteDatabaseM4304b = gs3Var5.m4304b();
                sQLiteDatabaseM4304b.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseM4304b.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        we4 we4Var = new we4(cursorRawQuery.getLong(0), jM3129a);
                        cursorRawQuery.close();
                        sQLiteDatabaseM4304b.setTransactionSuccessful();
                        sQLiteDatabaseM4304b.endTransaction();
                        lb4Var.f9770b = we4Var;
                        lb4Var.f9772d = new ld1(new r64(gs3Var5.m4304b().compileStatement("PRAGMA page_size").simpleQueryForLong() * gs3Var5.m4304b().compileStatement("PRAGMA page_count").simpleQueryForLong(), C1319dl.f3768f.f3769a));
                        lb4Var.f9773e = (String) gs3Var5.f6115e.get();
                        return new i00((we4) lb4Var.f9770b, Collections.unmodifiableList(arrayList3), (ld1) lb4Var.f9772d, (String) lb4Var.f9773e);
                    } catch (Throwable th3) {
                        cursorRawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    sQLiteDatabaseM4304b.endTransaction();
                    throw th4;
                }
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectTextTrack$4((DefaultTrackSelector.Parameters) this.f1450b, (String) this.f1451c, (String) this.f1452d, i, trackGroup, iArr);
    }

    @Override // com.google.firebase.firestore.util.Supplier
    public Object get() {
        int i = this.f1449a;
        Object obj = this.f1452d;
        Object obj2 = this.f1451c;
        LocalStore localStore = (LocalStore) this.f1450b;
        switch (i) {
            case 7:
                return localStore.lambda$applyRemoteEvent$6((RemoteEvent) obj2, (SnapshotVersion) obj);
            default:
                return localStore.lambda$applyBundledDocuments$11((yr1) obj2, (TargetData) obj);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i = this.f1449a;
        Object obj = this.f1452d;
        Object obj2 = this.f1451c;
        Object obj3 = this.f1450b;
        switch (i) {
            case 3:
                ((FirestoreChannel) obj2).lambda$runRpc$2((TaskCompletionSource) obj3, obj, task);
                break;
            default:
                ((FirestoreChannel) obj3).lambda$runStreamingResponseRpc$1((FirestoreChannel.StreamingListener) obj2, obj, task);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f1450b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1451c;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.f1452d;
        if (task.isSuccessful()) {
            taskCompletionSource.trySetResult(task.getResult());
        } else if (task.getException() != null) {
            taskCompletionSource.trySetException(task.getException());
        } else if (atomicBoolean.getAndSet(true)) {
            cancellationTokenSource.cancel();
        }
        return Tasks.forResult(null);
    }

    public /* synthetic */ bd0(Object obj, Object obj2, Object obj3, int i) {
        this.f1449a = i;
        this.f1450b = obj;
        this.f1451c = obj2;
        this.f1452d = obj3;
    }
}
