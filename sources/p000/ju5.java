package p000;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.measurement.internal.C0538b;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ju5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8734a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ t56 f8735b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ iv5 f8736c;

    public /* synthetic */ ju5(iv5 iv5Var, t56 t56Var, int i) {
        this.f8734a = i;
        this.f8735b = t56Var;
        this.f8736c = iv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = this.f8734a;
        t56 t56Var = this.f8735b;
        iv5 iv5Var = this.f8736c;
        switch (i) {
            case 0:
                iv5Var.f7556a.m2076W();
                iv5Var.f7556a.m2079Z(t56Var);
                break;
            case 1:
                iv5Var.f7556a.m2076W();
                C0538b c0538b = iv5Var.f7556a;
                c0538b.mo2084c().mo1242N();
                c0538b.m2105m0();
                lh0.m7228k(t56Var);
                String str = t56Var.f15895a;
                lh0.m7225h(str);
                int i2 = 0;
                if (c0538b.m2091f0().m3630Z(null, tq5.f16448y0)) {
                    c0538b.mo2088e().getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iM3628X = c0538b.m2091f0().m3628X(null, tq5.f16411h0);
                    c0538b.m2091f0();
                    long jLongValue = jCurrentTimeMillis - ((Long) tq5.f16401e.m9898a(null)).longValue();
                    while (i2 < iM3628X && c0538b.m2066I(jLongValue, null)) {
                        i2++;
                    }
                } else {
                    c0538b.m2091f0();
                    long jIntValue = ((Integer) tq5.f16421l.m9898a(null)).intValue();
                    while (i2 < jIntValue && c0538b.m2066I(0L, str)) {
                        i2++;
                    }
                }
                if (c0538b.m2091f0().m3630Z(null, tq5.f16450z0)) {
                    c0538b.mo2084c().mo1242N();
                    c0538b.m2065H();
                }
                m36 m36Var = c0538b.f2492y;
                int iM10655h = vc4.m10655h(t56Var.f15893T);
                m36Var.mo1242N();
                if (iM10655h == 2 && !m36.m7377R(str)) {
                    pt5 pt5Var = m36Var.f17438b.f2483a;
                    C0538b.m2059U(pt5Var);
                    or5 or5VarM8996a0 = pt5Var.m8996a0(str);
                    if (or5VarM8996a0 != null && or5VarM8996a0.m8635H() && !or5VarM8996a0.m8636I().m3187u().isEmpty()) {
                        c0538b.mo2082b().f3244C.m12036b(str, "[sgtm] Going background, trigger client side upload. appId");
                        c0538b.mo2088e().getClass();
                        c0538b.m2114r(System.currentTimeMillis(), str);
                        break;
                    }
                }
                break;
            case 2:
                iv5Var.f7556a.m2076W();
                C0538b c0538b2 = iv5Var.f7556a;
                c0538b2.mo2084c().mo1242N();
                c0538b2.m2105m0();
                lh0.m7225h(t56Var.f15895a);
                c0538b2.m2087d0(t56Var);
                break;
            case 3:
                iv5Var.f7556a.m2076W();
                C0538b c0538b3 = iv5Var.f7556a;
                if (c0538b3.f2471N != null) {
                    ArrayList arrayList = new ArrayList();
                    c0538b3.f2472O = arrayList;
                    arrayList.addAll(c0538b3.f2471N);
                }
                qj5 qj5Var = c0538b3.f2485c;
                C0538b.m2059U(qj5Var);
                gu5 gu5Var = (gu5) qj5Var.f19021a;
                String str2 = t56Var.f15895a;
                lh0.m7228k(str2);
                lh0.m7225h(str2);
                qj5Var.mo1242N();
                qj5Var.m4804P();
                try {
                    SQLiteDatabase sQLiteDatabaseM9235F0 = qj5Var.m9235F0();
                    String[] strArr = {str2};
                    int iDelete = sQLiteDatabaseM9235F0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("events", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("queue", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseM9235F0.delete("upload_queue", "app_id=?", strArr);
                    if (gu5Var.f6168d.m3630Z(null, tq5.f16397c1)) {
                        iDelete += sQLiteDatabaseM9235F0.delete("no_data_mode_events", "app_id=?", strArr);
                    }
                    int iDelete2 = iDelete + sQLiteDatabaseM9235F0.delete("diagnostic_signals", "app_id=?", strArr);
                    if (iDelete2 > 0) {
                        cs5 cs5Var = gu5Var.f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3244C.m12037c(str2, Integer.valueOf(iDelete2), "Reset analytics data. app, records");
                    }
                } catch (SQLiteException e) {
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12037c(cs5.m2778W(str2), e, "Error resetting analytics data. appId, error");
                }
                if (t56Var.f15902w) {
                    c0538b3.m2079Z(t56Var);
                }
                break;
            case 4:
                iv5Var.f7556a.m2076W();
                C0538b c0538b4 = iv5Var.f7556a;
                c0538b4.mo2084c().mo1242N();
                c0538b4.m2105m0();
                lh0.m7225h(t56Var.f15895a);
                c0538b4.m2107n0(t56Var);
                c0538b4.m2109o0(t56Var);
                break;
            case 5:
                C0538b c0538b5 = iv5Var.f7556a;
                c0538b5.m2076W();
                c0538b5.m2109o0(t56Var);
                break;
            default:
                C0538b c0538b6 = iv5Var.f7556a;
                c0538b6.m2076W();
                c0538b6.m2107n0(t56Var);
                break;
        }
    }
}
