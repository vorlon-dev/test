package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import p000.AbstractC3062yw;
import p000.fr3;
import p000.hf0;
import p000.ix4;
import p000.kx4;
import p000.l70;
import p000.lb4;
import p000.nm0;
import p000.t82;
import p000.tx4;
import p000.u82;
import p000.ux4;
import p000.wx4;
import p000.xc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    /* JADX INFO: renamed from: g */
    public final t82 mo1171g() throws Throwable {
        fr3 fr3Var;
        lb4 lb4Var;
        kx4 kx4Var;
        wx4 wx4Var;
        WorkDatabase workDatabase = ix4.m5792b(this.f17529a).f7591c;
        workDatabase.getClass();
        ux4 ux4VarMo1177t = workDatabase.mo1177t();
        kx4 kx4VarMo1175r = workDatabase.mo1175r();
        wx4 wx4VarMo1178u = workDatabase.mo1178u();
        lb4 lb4VarMo1174q = workDatabase.mo1174q();
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        ux4VarMo1177t.getClass();
        fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        fr3VarM3858o.mo3860G(1, jCurrentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = ux4VarMo1177t.f17334a;
        workDatabase_Impl.m1615b();
        Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
        try {
            int iM11780i = AbstractC3062yw.m11780i(TtmlNode.ATTR_ID, cursorM1619k);
            int iM11780i2 = AbstractC3062yw.m11780i("state", cursorM1619k);
            int iM11780i3 = AbstractC3062yw.m11780i("worker_class_name", cursorM1619k);
            int iM11780i4 = AbstractC3062yw.m11780i("input_merger_class_name", cursorM1619k);
            int iM11780i5 = AbstractC3062yw.m11780i("input", cursorM1619k);
            int iM11780i6 = AbstractC3062yw.m11780i("output", cursorM1619k);
            int iM11780i7 = AbstractC3062yw.m11780i("initial_delay", cursorM1619k);
            int iM11780i8 = AbstractC3062yw.m11780i("interval_duration", cursorM1619k);
            int iM11780i9 = AbstractC3062yw.m11780i("flex_duration", cursorM1619k);
            int iM11780i10 = AbstractC3062yw.m11780i("run_attempt_count", cursorM1619k);
            int iM11780i11 = AbstractC3062yw.m11780i("backoff_policy", cursorM1619k);
            fr3Var = fr3VarM3858o;
            try {
                int iM11780i12 = AbstractC3062yw.m11780i("backoff_delay_duration", cursorM1619k);
                int iM11780i13 = AbstractC3062yw.m11780i("last_enqueue_time", cursorM1619k);
                int iM11780i14 = AbstractC3062yw.m11780i("minimum_retention_duration", cursorM1619k);
                int iM11780i15 = AbstractC3062yw.m11780i("schedule_requested_at", cursorM1619k);
                int iM11780i16 = AbstractC3062yw.m11780i("run_in_foreground", cursorM1619k);
                int iM11780i17 = AbstractC3062yw.m11780i("out_of_quota_policy", cursorM1619k);
                int iM11780i18 = AbstractC3062yw.m11780i("period_count", cursorM1619k);
                int iM11780i19 = AbstractC3062yw.m11780i("generation", cursorM1619k);
                int iM11780i20 = AbstractC3062yw.m11780i("required_network_type", cursorM1619k);
                int iM11780i21 = AbstractC3062yw.m11780i("requires_charging", cursorM1619k);
                int iM11780i22 = AbstractC3062yw.m11780i("requires_device_idle", cursorM1619k);
                int iM11780i23 = AbstractC3062yw.m11780i("requires_battery_not_low", cursorM1619k);
                int iM11780i24 = AbstractC3062yw.m11780i("requires_storage_not_low", cursorM1619k);
                int iM11780i25 = AbstractC3062yw.m11780i("trigger_content_update_delay", cursorM1619k);
                int iM11780i26 = AbstractC3062yw.m11780i("trigger_max_content_delay", cursorM1619k);
                int iM11780i27 = AbstractC3062yw.m11780i("content_uri_triggers", cursorM1619k);
                int i = iM11780i14;
                ArrayList arrayList = new ArrayList(cursorM1619k.getCount());
                while (cursorM1619k.moveToNext()) {
                    byte[] blob = null;
                    String string = cursorM1619k.isNull(iM11780i) ? null : cursorM1619k.getString(iM11780i);
                    int iM11785n = AbstractC3062yw.m11785n(cursorM1619k.getInt(iM11780i2));
                    String string2 = cursorM1619k.isNull(iM11780i3) ? null : cursorM1619k.getString(iM11780i3);
                    String string3 = cursorM1619k.isNull(iM11780i4) ? null : cursorM1619k.getString(iM11780i4);
                    hf0 hf0VarM4506a = hf0.m4506a(cursorM1619k.isNull(iM11780i5) ? null : cursorM1619k.getBlob(iM11780i5));
                    hf0 hf0VarM4506a2 = hf0.m4506a(cursorM1619k.isNull(iM11780i6) ? null : cursorM1619k.getBlob(iM11780i6));
                    long j = cursorM1619k.getLong(iM11780i7);
                    long j2 = cursorM1619k.getLong(iM11780i8);
                    long j3 = cursorM1619k.getLong(iM11780i9);
                    int i2 = cursorM1619k.getInt(iM11780i10);
                    int iM11782k = AbstractC3062yw.m11782k(cursorM1619k.getInt(iM11780i11));
                    long j4 = cursorM1619k.getLong(iM11780i12);
                    long j5 = cursorM1619k.getLong(iM11780i13);
                    int i3 = i;
                    long j6 = cursorM1619k.getLong(i3);
                    int i4 = iM11780i13;
                    int i5 = iM11780i15;
                    long j7 = cursorM1619k.getLong(i5);
                    iM11780i15 = i5;
                    int i6 = iM11780i16;
                    boolean z = cursorM1619k.getInt(i6) != 0;
                    iM11780i16 = i6;
                    int i7 = iM11780i17;
                    int iM11784m = AbstractC3062yw.m11784m(cursorM1619k.getInt(i7));
                    iM11780i17 = i7;
                    int i8 = iM11780i18;
                    int i9 = cursorM1619k.getInt(i8);
                    iM11780i18 = i8;
                    int i10 = iM11780i19;
                    int i11 = cursorM1619k.getInt(i10);
                    iM11780i19 = i10;
                    int i12 = iM11780i20;
                    int iM11783l = AbstractC3062yw.m11783l(cursorM1619k.getInt(i12));
                    iM11780i20 = i12;
                    int i13 = iM11780i21;
                    boolean z2 = cursorM1619k.getInt(i13) != 0;
                    iM11780i21 = i13;
                    int i14 = iM11780i22;
                    boolean z3 = cursorM1619k.getInt(i14) != 0;
                    iM11780i22 = i14;
                    int i15 = iM11780i23;
                    boolean z4 = cursorM1619k.getInt(i15) != 0;
                    iM11780i23 = i15;
                    int i16 = iM11780i24;
                    boolean z5 = cursorM1619k.getInt(i16) != 0;
                    iM11780i24 = i16;
                    int i17 = iM11780i25;
                    long j8 = cursorM1619k.getLong(i17);
                    iM11780i25 = i17;
                    int i18 = iM11780i26;
                    long j9 = cursorM1619k.getLong(i18);
                    iM11780i26 = i18;
                    int i19 = iM11780i27;
                    if (!cursorM1619k.isNull(i19)) {
                        blob = cursorM1619k.getBlob(i19);
                    }
                    iM11780i27 = i19;
                    arrayList.add(new tx4(string, iM11785n, string2, string3, hf0VarM4506a, hf0VarM4506a2, j, j2, j3, new l70(iM11783l, z2, z3, z4, z5, j8, j9, AbstractC3062yw.m11774c(blob)), i2, iM11782k, j4, j5, j6, j7, z, iM11784m, i9, i11));
                    iM11780i13 = i4;
                    i = i3;
                }
                cursorM1619k.close();
                fr3Var.m3866p();
                ArrayList arrayListM10522d = ux4VarMo1177t.m10522d();
                ArrayList arrayListM10520b = ux4VarMo1177t.m10520b();
                if (arrayList.isEmpty()) {
                    lb4Var = lb4VarMo1174q;
                    kx4Var = kx4VarMo1175r;
                    wx4Var = wx4VarMo1178u;
                } else {
                    xc2 xc2VarM11246h = xc2.m11246h();
                    String str = nm0.f11267a;
                    xc2VarM11246h.m11252i(str, "Recently completed work:\n\n");
                    lb4Var = lb4VarMo1174q;
                    kx4Var = kx4VarMo1175r;
                    wx4Var = wx4VarMo1178u;
                    xc2.m11246h().m11252i(str, nm0.m7801a(kx4Var, wx4Var, lb4Var, arrayList));
                }
                if (!arrayListM10522d.isEmpty()) {
                    xc2 xc2VarM11246h2 = xc2.m11246h();
                    String str2 = nm0.f11267a;
                    xc2VarM11246h2.m11252i(str2, "Running work:\n\n");
                    xc2.m11246h().m11252i(str2, nm0.m7801a(kx4Var, wx4Var, lb4Var, arrayListM10522d));
                }
                if (!arrayListM10520b.isEmpty()) {
                    xc2 xc2VarM11246h3 = xc2.m11246h();
                    String str3 = nm0.f11267a;
                    xc2VarM11246h3.m11252i(str3, "Enqueued work:\n\n");
                    xc2.m11246h().m11252i(str3, nm0.m7801a(kx4Var, wx4Var, lb4Var, arrayListM10520b));
                }
                return u82.m10334a();
            } catch (Throwable th) {
                th = th;
                cursorM1619k.close();
                fr3Var.m3866p();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fr3Var = fr3VarM3858o;
        }
    }
}
