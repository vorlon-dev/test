package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ub0 implements kk0, ListenerSet.Event, es3, ab4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f16867a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16868b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f16869c;

    public /* synthetic */ ub0(Object obj, long j, Object obj2) {
        this.f16868b = obj;
        this.f16869c = obj2;
        this.f16867a = j;
    }

    @Override // p000.ab4
    /* JADX INFO: renamed from: a */
    public Object mo311a() {
        C2527ml c2527ml = (C2527ml) this.f16868b;
        C1393em c1393em = (C1393em) this.f16869c;
        gs3 gs3Var = (gs3) c2527ml.f10675f;
        long jM3129a = ((dl4) c2527ml.f10671b).m3129a() + this.f16867a;
        gs3Var.getClass();
        gs3Var.m4305o(new ds3(jM3129a, c1393em));
        return null;
    }

    @Override // p000.es3
    public Object apply(Object obj) {
        String str = (String) this.f16868b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i = ((wb2) this.f16869c).f18202a;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i)});
        try {
            boolean z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.f16867a;
            if (z) {
                sQLiteDatabase.execSQL(n32.m7631g(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(i)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put(Constants.REASON, Integer.valueOf(i));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // p000.kk0
    /* JADX INFO: renamed from: b */
    public void mo209b(uh3 uh3Var) {
        ((vb0) uh3Var.get()).m10635d((String) this.f16868b, this.f16867a, (C3096zl) this.f16869c);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onRenderedFirstFrame((AnalyticsListener.EventTime) this.f16868b, this.f16869c, this.f16867a);
    }

    public /* synthetic */ ub0(String str, long j, C3096zl c3096zl) {
        this.f16868b = str;
        this.f16867a = j;
        this.f16869c = c3096zl;
    }
}
