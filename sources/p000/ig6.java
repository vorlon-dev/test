package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.measurement.internal.C0538b;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ig6 {

    /* JADX INFO: renamed from: a */
    public ot5 f7200a;

    /* JADX INFO: renamed from: b */
    public Long f7201b;

    /* JADX INFO: renamed from: c */
    public long f7202c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ g95 f7203d;

    public /* synthetic */ ig6(g95 g95Var) {
        this.f7203d = g95Var;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f8 A[PHI: r6 r16 r17
  0x00f8: PHI (r6v4 android.database.Cursor) = (r6v3 android.database.Cursor), (r6v6 android.database.Cursor) binds: [B:61:0x0123, B:46:0x00f1] A[DONT_GENERATE, DONT_INLINE]
  0x00f8: PHI (r16v5 ot5) = (r16v3 ot5), (r16v9 ot5) binds: [B:61:0x0123, B:46:0x00f1] A[DONT_GENERATE, DONT_INLINE]
  0x00f8: PHI (r17v4 long) = (r17v2 long), (r17v7 long) binds: [B:61:0x0123, B:46:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ea  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32, types: [android.util.Pair] */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX INFO: renamed from: a */
    public final ot5 m4935a(String str, ot5 ot5Var) {
        ?? r5;
        ot5 ot5Var2;
        long j;
        Cursor cursorRawQuery;
        ?? r0;
        Object obj;
        Pair pair;
        String strM8676y = ot5Var.m8676y();
        List listM8673v = ot5Var.m8673v();
        g95 g95Var = this.f7203d;
        C0538b c0538b = g95Var.f17438b;
        C0538b c0538b2 = g95Var.f17438b;
        gu5 gu5Var = (gu5) g95Var.f19021a;
        c0538b.m2101k0();
        tt5 tt5VarM2872Y = d46.m2872Y("_eid", ot5Var);
        Long l = (Long) (tt5VarM2872Y == null ? null : d46.m2878g0(tt5VarM2872Y));
        if (l != null) {
            if (strM8676y.equals("_ep")) {
                c0538b.m2101k0();
                tt5 tt5VarM2872Y2 = d46.m2872Y("_en", ot5Var);
                String str2 = (String) (tt5VarM2872Y2 == null ? null : d46.m2878g0(tt5VarM2872Y2));
                if (TextUtils.isEmpty(str2)) {
                    cs5 cs5Var = gu5Var.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3249v.m12036b(l, "Extra parameter without an event name. eventId");
                    return null;
                }
                if (this.f7200a == null || this.f7201b == null || l.longValue() != this.f7201b.longValue()) {
                    qj5 qj5Var = c0538b.f2485c;
                    C0538b.m2059U(qj5Var);
                    gu5 gu5Var2 = (gu5) qj5Var.f19021a;
                    qj5Var.mo1242N();
                    qj5Var.m4804P();
                    try {
                        try {
                            cursorRawQuery = qj5Var.m9235F0().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    ot5Var2 = null;
                                    try {
                                        try {
                                            Pair pairCreate = Pair.create((ot5) ((nt5) d46.m2886z0(ot5.m8651J(), cursorRawQuery.getBlob(0))).m11222e(), Long.valueOf(cursorRawQuery.getLong(1)));
                                            cursorRawQuery.close();
                                            pair = pairCreate;
                                        } catch (IOException e) {
                                            cs5 cs5Var2 = gu5Var2.f6170f;
                                            gu5.m4323m(cs5Var2);
                                            j = 0;
                                            try {
                                                cs5Var2.f3248f.m12038d("Failed to merge main event. appId, eventId", cs5.m2778W(str), l, e);
                                            } catch (SQLiteException e2) {
                                                e = e2;
                                                cs5 cs5Var3 = gu5Var2.f6170f;
                                                gu5.m4323m(cs5Var3);
                                                cs5Var3.f3248f.m12036b(e, "Error selecting main event");
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                r0 = ot5Var2;
                                                if (r0 != 0) {
                                                }
                                                cs5 cs5Var4 = gu5Var.f6170f;
                                                gu5.m4323m(cs5Var4);
                                                cs5Var4.f3249v.m12037c(str2, l, "Extra parameter without existing main event. eventName, eventId");
                                                return ot5Var2;
                                            }
                                            cursorRawQuery.close();
                                            r0 = ot5Var2;
                                        }
                                    } catch (SQLiteException e3) {
                                        e = e3;
                                        j = 0;
                                        cs5 cs5Var5 = gu5Var2.f6170f;
                                        gu5.m4323m(cs5Var5);
                                        cs5Var5.f3248f.m12036b(e, "Error selecting main event");
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        r0 = ot5Var2;
                                    }
                                } else {
                                    cs5 cs5Var6 = gu5Var2.f6170f;
                                    gu5.m4323m(cs5Var6);
                                    cs5Var6.f3244C.m12035a("Main event not found");
                                    cursorRawQuery.close();
                                    pair = null;
                                    ot5Var2 = null;
                                }
                                j = 0;
                                r0 = pair;
                            } catch (SQLiteException e4) {
                                e = e4;
                                ot5Var2 = null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r5 = strM8676y;
                            if (r5 != 0) {
                                r5.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e5) {
                        e = e5;
                        ot5Var2 = null;
                        j = 0;
                        cursorRawQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        r5 = 0;
                        if (r5 != 0) {
                            r5.close();
                        }
                        throw th;
                    }
                    if (r0 != 0 || (obj = ((Pair) r0).first) == null) {
                        cs5 cs5Var7 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var7);
                        cs5Var7.f3249v.m12037c(str2, l, "Extra parameter without existing main event. eventName, eventId");
                        return ot5Var2;
                    }
                    this.f7200a = (ot5) obj;
                    this.f7202c = ((Long) ((Pair) r0).second).longValue();
                    c0538b2.m2101k0();
                    this.f7201b = (Long) d46.m2874a0("_eid", this.f7200a);
                } else {
                    j = 0;
                }
                long j2 = this.f7202c - 1;
                this.f7202c = j2;
                if (j2 <= j) {
                    qj5 qj5Var2 = c0538b2.f2485c;
                    C0538b.m2059U(qj5Var2);
                    gu5 gu5Var3 = (gu5) qj5Var2.f19021a;
                    qj5Var2.mo1242N();
                    cs5 cs5Var8 = gu5Var3.f6170f;
                    gu5.m4323m(cs5Var8);
                    cs5Var8.f3244C.m12036b(str, "Clearing complex main event info. appId");
                    try {
                        qj5Var2.m9235F0().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e6) {
                        cs5 cs5Var9 = gu5Var3.f6170f;
                        gu5.m4323m(cs5Var9);
                        cs5Var9.f3248f.m12036b(e6, "Error clearing complex main event");
                    }
                } else {
                    qj5 qj5Var3 = c0538b2.f2485c;
                    C0538b.m2059U(qj5Var3);
                    qj5Var3.m9268g0(str, l, this.f7202c, this.f7200a);
                }
                ArrayList arrayList = new ArrayList();
                for (tt5 tt5Var : this.f7200a.m8673v()) {
                    c0538b2.m2101k0();
                    if (d46.m2872Y(tt5Var.m10148u(), ot5Var) == null) {
                        arrayList.add(tt5Var);
                    }
                }
                if (arrayList.isEmpty()) {
                    cs5 cs5Var10 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var10);
                    cs5Var10.f3249v.m12036b(str2, "No unique parameters in main event. eventName");
                } else {
                    arrayList.addAll(listM8673v);
                    listM8673v = arrayList;
                }
                strM8676y = str2;
            } else {
                this.f7201b = l;
                this.f7200a = ot5Var;
                c0538b.m2101k0();
                tt5 tt5VarM2872Y3 = d46.m2872Y("_epc", ot5Var);
                Serializable serializableM2878g0 = tt5VarM2872Y3 == null ? null : d46.m2878g0(tt5VarM2872Y3);
                long jLongValue = ((Long) (serializableM2878g0 != null ? serializableM2878g0 : 0L)).longValue();
                this.f7202c = jLongValue;
                if (jLongValue <= 0) {
                    cs5 cs5Var11 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var11);
                    cs5Var11.f3249v.m12036b(strM8676y, "Complex event with zero extra param count. eventName");
                } else {
                    qj5 qj5Var4 = c0538b.f2485c;
                    C0538b.m2059U(qj5Var4);
                    qj5Var4.m9268g0(str, l, this.f7202c, ot5Var);
                }
            }
        }
        nt5 nt5Var = (nt5) ot5Var.m282k();
        nt5Var.m7835o(strM8676y);
        nt5Var.m11220c();
        ((ot5) nt5Var.f18811b).m8664N();
        nt5Var.m11220c();
        ((ot5) nt5Var.f18811b).m8663M(listM8673v);
        return (ot5) nt5Var.m11222e();
    }
}
