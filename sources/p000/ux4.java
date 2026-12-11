package p000;

import android.database.Cursor;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ux4 {

    /* JADX INFO: renamed from: a */
    public final WorkDatabase_Impl f17334a;

    /* JADX INFO: renamed from: b */
    public final am0 f17335b;

    /* JADX INFO: renamed from: c */
    public final kb4 f17336c;

    /* JADX INFO: renamed from: d */
    public final kb4 f17337d;

    /* JADX INFO: renamed from: e */
    public final kb4 f17338e;

    /* JADX INFO: renamed from: f */
    public final kb4 f17339f;

    /* JADX INFO: renamed from: g */
    public final kb4 f17340g;

    /* JADX INFO: renamed from: h */
    public final kb4 f17341h;

    /* JADX INFO: renamed from: i */
    public final kb4 f17342i;

    /* JADX INFO: renamed from: j */
    public final kb4 f17343j;

    /* JADX INFO: renamed from: k */
    public final kb4 f17344k;

    public ux4(WorkDatabase_Impl workDatabase_Impl) {
        this.f17334a = workDatabase_Impl;
        this.f17335b = new am0(workDatabase_Impl, 5);
        new kb4(workDatabase_Impl, 8);
        this.f17336c = new kb4(workDatabase_Impl, 9);
        this.f17337d = new kb4(workDatabase_Impl, 10);
        this.f17338e = new kb4(workDatabase_Impl, 11);
        this.f17339f = new kb4(workDatabase_Impl, 12);
        this.f17340g = new kb4(workDatabase_Impl, 13);
        this.f17341h = new kb4(workDatabase_Impl, 14);
        this.f17342i = new kb4(workDatabase_Impl, 15);
        this.f17343j = new kb4(workDatabase_Impl, 4);
        this.f17344k = new kb4(workDatabase_Impl, 5);
        new kb4(workDatabase_Impl, 6);
        new kb4(workDatabase_Impl, 7);
    }

    /* JADX INFO: renamed from: a */
    public final void m10519a(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
        workDatabase_Impl.m1615b();
        kb4 kb4Var = this.f17336c;
        j91 j91VarM9714a = kb4Var.m9714a();
        if (str == null) {
            j91VarM9714a.mo3862N(1);
        } else {
            j91VarM9714a.mo3859B(1, str);
        }
        workDatabase_Impl.m1616c();
        try {
            j91VarM9714a.m6365b();
            workDatabase_Impl.m1621m();
        } finally {
            workDatabase_Impl.m1618j();
            kb4Var.m9715c(j91VarM9714a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m10520b() throws Throwable {
        fr3 fr3Var;
        fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        fr3VarM3858o.mo3860G(1, 200L);
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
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
            int iM11780i12 = AbstractC3062yw.m11780i("backoff_delay_duration", cursorM1619k);
            int iM11780i13 = AbstractC3062yw.m11780i("last_enqueue_time", cursorM1619k);
            int iM11780i14 = AbstractC3062yw.m11780i("minimum_retention_duration", cursorM1619k);
            fr3Var = fr3VarM3858o;
            try {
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
                    i = i3;
                    int i4 = iM11780i15;
                    long j7 = cursorM1619k.getLong(i4);
                    iM11780i15 = i4;
                    int i5 = iM11780i16;
                    boolean z = cursorM1619k.getInt(i5) != 0;
                    iM11780i16 = i5;
                    int i6 = iM11780i17;
                    int iM11784m = AbstractC3062yw.m11784m(cursorM1619k.getInt(i6));
                    iM11780i17 = i6;
                    int i7 = iM11780i18;
                    int i8 = cursorM1619k.getInt(i7);
                    iM11780i18 = i7;
                    int i9 = iM11780i19;
                    int i10 = cursorM1619k.getInt(i9);
                    iM11780i19 = i9;
                    int i11 = iM11780i20;
                    int iM11783l = AbstractC3062yw.m11783l(cursorM1619k.getInt(i11));
                    iM11780i20 = i11;
                    int i12 = iM11780i21;
                    boolean z2 = cursorM1619k.getInt(i12) != 0;
                    iM11780i21 = i12;
                    int i13 = iM11780i22;
                    boolean z3 = cursorM1619k.getInt(i13) != 0;
                    iM11780i22 = i13;
                    int i14 = iM11780i23;
                    boolean z4 = cursorM1619k.getInt(i14) != 0;
                    iM11780i23 = i14;
                    int i15 = iM11780i24;
                    boolean z5 = cursorM1619k.getInt(i15) != 0;
                    iM11780i24 = i15;
                    int i16 = iM11780i25;
                    long j8 = cursorM1619k.getLong(i16);
                    iM11780i25 = i16;
                    int i17 = iM11780i26;
                    long j9 = cursorM1619k.getLong(i17);
                    iM11780i26 = i17;
                    int i18 = iM11780i27;
                    if (!cursorM1619k.isNull(i18)) {
                        blob = cursorM1619k.getBlob(i18);
                    }
                    iM11780i27 = i18;
                    arrayList.add(new tx4(string, iM11785n, string2, string3, hf0VarM4506a, hf0VarM4506a2, j, j2, j3, new l70(iM11783l, z2, z3, z4, z5, j8, j9, AbstractC3062yw.m11774c(blob)), i2, iM11782k, j4, j5, j6, j7, z, iM11784m, i8, i10));
                }
                cursorM1619k.close();
                fr3Var.m3866p();
                return arrayList;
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

    /* JADX INFO: renamed from: c */
    public final ArrayList m10521c(int i) throws Throwable {
        fr3 fr3Var;
        fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))");
        fr3VarM3858o.mo3860G(1, i);
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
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
            int iM11780i12 = AbstractC3062yw.m11780i("backoff_delay_duration", cursorM1619k);
            int iM11780i13 = AbstractC3062yw.m11780i("last_enqueue_time", cursorM1619k);
            int iM11780i14 = AbstractC3062yw.m11780i("minimum_retention_duration", cursorM1619k);
            fr3Var = fr3VarM3858o;
            try {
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
                int i2 = iM11780i14;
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
                    int i3 = cursorM1619k.getInt(iM11780i10);
                    int iM11782k = AbstractC3062yw.m11782k(cursorM1619k.getInt(iM11780i11));
                    long j4 = cursorM1619k.getLong(iM11780i12);
                    long j5 = cursorM1619k.getLong(iM11780i13);
                    int i4 = i2;
                    long j6 = cursorM1619k.getLong(i4);
                    i2 = i4;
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
                    arrayList.add(new tx4(string, iM11785n, string2, string3, hf0VarM4506a, hf0VarM4506a2, j, j2, j3, new l70(iM11783l, z2, z3, z4, z5, j8, j9, AbstractC3062yw.m11774c(blob)), i3, iM11782k, j4, j5, j6, j7, z, iM11784m, i9, i11));
                }
                cursorM1619k.close();
                fr3Var.m3866p();
                return arrayList;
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

    /* JADX INFO: renamed from: d */
    public final ArrayList m10522d() throws Throwable {
        fr3 fr3Var;
        fr3 fr3VarM3858o = fr3.m3858o(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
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
            int iM11780i12 = AbstractC3062yw.m11780i("backoff_delay_duration", cursorM1619k);
            int iM11780i13 = AbstractC3062yw.m11780i("last_enqueue_time", cursorM1619k);
            int iM11780i14 = AbstractC3062yw.m11780i("minimum_retention_duration", cursorM1619k);
            fr3Var = fr3VarM3858o;
            try {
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
                    i = i3;
                    int i4 = iM11780i15;
                    long j7 = cursorM1619k.getLong(i4);
                    iM11780i15 = i4;
                    int i5 = iM11780i16;
                    boolean z = cursorM1619k.getInt(i5) != 0;
                    iM11780i16 = i5;
                    int i6 = iM11780i17;
                    int iM11784m = AbstractC3062yw.m11784m(cursorM1619k.getInt(i6));
                    iM11780i17 = i6;
                    int i7 = iM11780i18;
                    int i8 = cursorM1619k.getInt(i7);
                    iM11780i18 = i7;
                    int i9 = iM11780i19;
                    int i10 = cursorM1619k.getInt(i9);
                    iM11780i19 = i9;
                    int i11 = iM11780i20;
                    int iM11783l = AbstractC3062yw.m11783l(cursorM1619k.getInt(i11));
                    iM11780i20 = i11;
                    int i12 = iM11780i21;
                    boolean z2 = cursorM1619k.getInt(i12) != 0;
                    iM11780i21 = i12;
                    int i13 = iM11780i22;
                    boolean z3 = cursorM1619k.getInt(i13) != 0;
                    iM11780i22 = i13;
                    int i14 = iM11780i23;
                    boolean z4 = cursorM1619k.getInt(i14) != 0;
                    iM11780i23 = i14;
                    int i15 = iM11780i24;
                    boolean z5 = cursorM1619k.getInt(i15) != 0;
                    iM11780i24 = i15;
                    int i16 = iM11780i25;
                    long j8 = cursorM1619k.getLong(i16);
                    iM11780i25 = i16;
                    int i17 = iM11780i26;
                    long j9 = cursorM1619k.getLong(i17);
                    iM11780i26 = i17;
                    int i18 = iM11780i27;
                    if (!cursorM1619k.isNull(i18)) {
                        blob = cursorM1619k.getBlob(i18);
                    }
                    iM11780i27 = i18;
                    arrayList.add(new tx4(string, iM11785n, string2, string3, hf0VarM4506a, hf0VarM4506a2, j, j2, j3, new l70(iM11783l, z2, z3, z4, z5, j8, j9, AbstractC3062yw.m11774c(blob)), i2, iM11782k, j4, j5, j6, j7, z, iM11784m, i8, i10));
                }
                cursorM1619k.close();
                fr3Var.m3866p();
                return arrayList;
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

    /* JADX INFO: renamed from: e */
    public final ArrayList m10523e() {
        fr3 fr3Var;
        fr3 fr3VarM3858o = fr3.m3858o(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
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
            int iM11780i12 = AbstractC3062yw.m11780i("backoff_delay_duration", cursorM1619k);
            int iM11780i13 = AbstractC3062yw.m11780i("last_enqueue_time", cursorM1619k);
            int iM11780i14 = AbstractC3062yw.m11780i("minimum_retention_duration", cursorM1619k);
            fr3Var = fr3VarM3858o;
            try {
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
                    i = i3;
                    int i4 = iM11780i15;
                    long j7 = cursorM1619k.getLong(i4);
                    iM11780i15 = i4;
                    int i5 = iM11780i16;
                    boolean z = cursorM1619k.getInt(i5) != 0;
                    iM11780i16 = i5;
                    int i6 = iM11780i17;
                    int iM11784m = AbstractC3062yw.m11784m(cursorM1619k.getInt(i6));
                    iM11780i17 = i6;
                    int i7 = iM11780i18;
                    int i8 = cursorM1619k.getInt(i7);
                    iM11780i18 = i7;
                    int i9 = iM11780i19;
                    int i10 = cursorM1619k.getInt(i9);
                    iM11780i19 = i9;
                    int i11 = iM11780i20;
                    int iM11783l = AbstractC3062yw.m11783l(cursorM1619k.getInt(i11));
                    iM11780i20 = i11;
                    int i12 = iM11780i21;
                    boolean z2 = cursorM1619k.getInt(i12) != 0;
                    iM11780i21 = i12;
                    int i13 = iM11780i22;
                    boolean z3 = cursorM1619k.getInt(i13) != 0;
                    iM11780i22 = i13;
                    int i14 = iM11780i23;
                    boolean z4 = cursorM1619k.getInt(i14) != 0;
                    iM11780i23 = i14;
                    int i15 = iM11780i24;
                    boolean z5 = cursorM1619k.getInt(i15) != 0;
                    iM11780i24 = i15;
                    int i16 = iM11780i25;
                    long j8 = cursorM1619k.getLong(i16);
                    iM11780i25 = i16;
                    int i17 = iM11780i26;
                    long j9 = cursorM1619k.getLong(i17);
                    iM11780i26 = i17;
                    int i18 = iM11780i27;
                    if (!cursorM1619k.isNull(i18)) {
                        blob = cursorM1619k.getBlob(i18);
                    }
                    iM11780i27 = i18;
                    arrayList.add(new tx4(string, iM11785n, string2, string3, hf0VarM4506a, hf0VarM4506a2, j, j2, j3, new l70(iM11783l, z2, z3, z4, z5, j8, j9, AbstractC3062yw.m11774c(blob)), i2, iM11782k, j4, j5, j6, j7, z, iM11784m, i8, i10));
                }
                cursorM1619k.close();
                fr3Var.m3866p();
                return arrayList;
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

    /* JADX INFO: renamed from: f */
    public final int m10524f(String str) {
        fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            fr3VarM3858o.mo3862N(1);
        } else {
            fr3VarM3858o.mo3859B(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
        workDatabase_Impl.m1615b();
        Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
        try {
            int iM11785n = 0;
            if (cursorM1619k.moveToFirst()) {
                Integer numValueOf = cursorM1619k.isNull(0) ? null : Integer.valueOf(cursorM1619k.getInt(0));
                if (numValueOf != null) {
                    iM11785n = AbstractC3062yw.m11785n(numValueOf.intValue());
                }
            }
            return iM11785n;
        } finally {
            cursorM1619k.close();
            fr3VarM3858o.m3866p();
        }
    }

    /* JADX INFO: renamed from: g */
    public final ArrayList m10525g(String str) {
        fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            fr3VarM3858o.mo3862N(1);
        } else {
            fr3VarM3858o.mo3859B(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
        workDatabase_Impl.m1615b();
        Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
        try {
            ArrayList arrayList = new ArrayList(cursorM1619k.getCount());
            while (cursorM1619k.moveToNext()) {
                arrayList.add(cursorM1619k.isNull(0) ? null : cursorM1619k.getString(0));
            }
            return arrayList;
        } finally {
            cursorM1619k.close();
            fr3VarM3858o.m3866p();
        }
    }

    /* JADX INFO: renamed from: h */
    public final tx4 m10526h(String str) {
        fr3 fr3Var;
        fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            fr3VarM3858o.mo3862N(1);
        } else {
            fr3VarM3858o.mo3859B(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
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
            int iM11780i12 = AbstractC3062yw.m11780i("backoff_delay_duration", cursorM1619k);
            int iM11780i13 = AbstractC3062yw.m11780i("last_enqueue_time", cursorM1619k);
            int iM11780i14 = AbstractC3062yw.m11780i("minimum_retention_duration", cursorM1619k);
            fr3Var = fr3VarM3858o;
            try {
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
                tx4 tx4Var = null;
                byte[] blob = null;
                if (cursorM1619k.moveToFirst()) {
                    String string = cursorM1619k.isNull(iM11780i) ? null : cursorM1619k.getString(iM11780i);
                    int iM11785n = AbstractC3062yw.m11785n(cursorM1619k.getInt(iM11780i2));
                    String string2 = cursorM1619k.isNull(iM11780i3) ? null : cursorM1619k.getString(iM11780i3);
                    String string3 = cursorM1619k.isNull(iM11780i4) ? null : cursorM1619k.getString(iM11780i4);
                    hf0 hf0VarM4506a = hf0.m4506a(cursorM1619k.isNull(iM11780i5) ? null : cursorM1619k.getBlob(iM11780i5));
                    hf0 hf0VarM4506a2 = hf0.m4506a(cursorM1619k.isNull(iM11780i6) ? null : cursorM1619k.getBlob(iM11780i6));
                    long j = cursorM1619k.getLong(iM11780i7);
                    long j2 = cursorM1619k.getLong(iM11780i8);
                    long j3 = cursorM1619k.getLong(iM11780i9);
                    int i = cursorM1619k.getInt(iM11780i10);
                    int iM11782k = AbstractC3062yw.m11782k(cursorM1619k.getInt(iM11780i11));
                    long j4 = cursorM1619k.getLong(iM11780i12);
                    long j5 = cursorM1619k.getLong(iM11780i13);
                    long j6 = cursorM1619k.getLong(iM11780i14);
                    long j7 = cursorM1619k.getLong(iM11780i15);
                    boolean z = cursorM1619k.getInt(iM11780i16) != 0;
                    int iM11784m = AbstractC3062yw.m11784m(cursorM1619k.getInt(iM11780i17));
                    int i2 = cursorM1619k.getInt(iM11780i18);
                    int i3 = cursorM1619k.getInt(iM11780i19);
                    int iM11783l = AbstractC3062yw.m11783l(cursorM1619k.getInt(iM11780i20));
                    boolean z2 = cursorM1619k.getInt(iM11780i21) != 0;
                    boolean z3 = cursorM1619k.getInt(iM11780i22) != 0;
                    boolean z4 = cursorM1619k.getInt(iM11780i23) != 0;
                    boolean z5 = cursorM1619k.getInt(iM11780i24) != 0;
                    long j8 = cursorM1619k.getLong(iM11780i25);
                    long j9 = cursorM1619k.getLong(iM11780i26);
                    if (!cursorM1619k.isNull(iM11780i27)) {
                        blob = cursorM1619k.getBlob(iM11780i27);
                    }
                    tx4Var = new tx4(string, iM11785n, string2, string3, hf0VarM4506a, hf0VarM4506a2, j, j2, j3, new l70(iM11783l, z2, z3, z4, z5, j8, j9, AbstractC3062yw.m11774c(blob)), i, iM11782k, j4, j5, j6, j7, z, iM11784m, i2, i3);
                }
                cursorM1619k.close();
                fr3Var.m3866p();
                return tx4Var;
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

    /* JADX INFO: renamed from: i */
    public final ArrayList m10527i(String str) {
        fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            fr3VarM3858o.mo3862N(1);
        } else {
            fr3VarM3858o.mo3859B(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
        workDatabase_Impl.m1615b();
        Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
        try {
            ArrayList arrayList = new ArrayList(cursorM1619k.getCount());
            while (cursorM1619k.moveToNext()) {
                String string = cursorM1619k.isNull(0) ? null : cursorM1619k.getString(0);
                int iM11785n = AbstractC3062yw.m11785n(cursorM1619k.getInt(1));
                string.getClass();
                sx4 sx4Var = new sx4();
                sx4Var.f15747a = string;
                sx4Var.f15748b = iM11785n;
                arrayList.add(sx4Var);
            }
            return arrayList;
        } finally {
            cursorM1619k.close();
            fr3VarM3858o.m3866p();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m10528j(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
        workDatabase_Impl.m1615b();
        kb4 kb4Var = this.f17343j;
        j91 j91VarM9714a = kb4Var.m9714a();
        j91VarM9714a.mo3860G(1, j);
        if (str == null) {
            j91VarM9714a.mo3862N(2);
        } else {
            j91VarM9714a.mo3859B(2, str);
        }
        workDatabase_Impl.m1616c();
        try {
            j91VarM9714a.m6365b();
            workDatabase_Impl.m1621m();
        } finally {
            workDatabase_Impl.m1618j();
            kb4Var.m9715c(j91VarM9714a);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m10529k(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
        workDatabase_Impl.m1615b();
        kb4 kb4Var = this.f17340g;
        j91 j91VarM9714a = kb4Var.m9714a();
        j91VarM9714a.mo3860G(1, j);
        if (str == null) {
            j91VarM9714a.mo3862N(2);
        } else {
            j91VarM9714a.mo3859B(2, str);
        }
        workDatabase_Impl.m1616c();
        try {
            j91VarM9714a.m6365b();
            workDatabase_Impl.m1621m();
        } finally {
            workDatabase_Impl.m1618j();
            kb4Var.m9715c(j91VarM9714a);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m10530l(String str, hf0 hf0Var) throws Throwable {
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
        workDatabase_Impl.m1615b();
        kb4 kb4Var = this.f17339f;
        j91 j91VarM9714a = kb4Var.m9714a();
        byte[] bArrM4507c = hf0.m4507c(hf0Var);
        if (bArrM4507c == null) {
            j91VarM9714a.mo3862N(1);
        } else {
            j91VarM9714a.mo3861H(1, bArrM4507c);
        }
        if (str == null) {
            j91VarM9714a.mo3862N(2);
        } else {
            j91VarM9714a.mo3859B(2, str);
        }
        workDatabase_Impl.m1616c();
        try {
            j91VarM9714a.m6365b();
            workDatabase_Impl.m1621m();
        } finally {
            workDatabase_Impl.m1618j();
            kb4Var.m9715c(j91VarM9714a);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m10531m(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f17334a;
        workDatabase_Impl.m1615b();
        kb4 kb4Var = this.f17337d;
        j91 j91VarM9714a = kb4Var.m9714a();
        j91VarM9714a.mo3860G(1, AbstractC3062yw.m11791v(i));
        if (str == null) {
            j91VarM9714a.mo3862N(2);
        } else {
            j91VarM9714a.mo3859B(2, str);
        }
        workDatabase_Impl.m1616c();
        try {
            j91VarM9714a.m6365b();
            workDatabase_Impl.m1621m();
        } finally {
            workDatabase_Impl.m1618j();
            kb4Var.m9715c(j91VarM9714a);
        }
    }
}
