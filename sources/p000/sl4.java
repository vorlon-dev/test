package p000;

import android.os.Bundle;
import android.os.Looper;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sl4 implements ul4, ea0, bh6, vg5, al5, dl5, p46 {

    /* JADX INFO: renamed from: b */
    public static sl4 f15541b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15551a;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ sl4 f15542c = new sl4(7);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ sl4 f15543d = new sl4(8);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ sl4 f15544e = new sl4(9);

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ sl4 f15545f = new sl4(10);

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ sl4 f15546v = new sl4(11);

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ sl4 f15547w = new sl4(12);

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ sl4 f15548x = new sl4(13);

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ sl4 f15549y = new sl4(15);

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ sl4 f15550z = new sl4(16);

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ sl4 f15532A = new sl4(17);

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ sl4 f15533B = new sl4(18);

    /* JADX INFO: renamed from: C */
    public static final /* synthetic */ sl4 f15534C = new sl4(20);

    /* JADX INFO: renamed from: D */
    public static final /* synthetic */ sl4 f15535D = new sl4(21);

    /* JADX INFO: renamed from: E */
    public static final /* synthetic */ sl4 f15536E = new sl4(22);

    /* JADX INFO: renamed from: F */
    public static final /* synthetic */ sl4 f15537F = new sl4(23);

    /* JADX INFO: renamed from: G */
    public static final /* synthetic */ sl4 f15538G = new sl4(25);

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ sl4 f15539H = new sl4(26);

    /* JADX INFO: renamed from: I */
    public static final /* synthetic */ sl4 f15540I = new sl4(28);

    public /* synthetic */ sl4(int i) {
        this.f15551a = i;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m9864e() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: g */
    public static final ya5 m9865g(Object obj, Object obj2) {
        ya5 ya5VarM11570a = (ya5) obj;
        ya5 ya5Var = (ya5) obj2;
        if (!ya5Var.isEmpty()) {
            if (!ya5VarM11570a.f19561a) {
                ya5VarM11570a = ya5VarM11570a.m11570a();
            }
            ya5VarM11570a.m11571d();
            if (!ya5Var.isEmpty()) {
                ya5VarM11570a.putAll(ya5Var);
            }
        }
        return ya5VarM11570a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [bm0] */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // p000.dl5
    /* JADX INFO: renamed from: a */
    public Object mo3130a(bm0 bm0Var, Class cls) throws GeneralSecurityException {
        e75 e75VarM149E0;
        List list;
        e75 e75VarM149E1;
        List list2;
        e75 e75VarM149E2;
        List arrayList;
        x46 x46Var = (x46) a46.f83b.f84a.get();
        HashMap map = x46Var.f18715b;
        if (!map.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for ".concat(String.valueOf(cls)));
        }
        eo5 eo5Var = (eo5) map.get(cls);
        ?? r2 = 0;
        bm0 bm0Var2 = new bm0(29, (boolean) r2);
        bm0Var2.f1636b = x46Var;
        bm0Var2.f1637c = eo5Var;
        switch (eo5Var.f4512a) {
            case 0:
                return oq4.m8585Y(bm0Var, bm0Var2);
            case 1:
                if (!m56.m7387a(bm0Var)) {
                    nl5.m7797e("keyset doesn't contain a valid primary key");
                    return null;
                }
                HashMap map2 = new HashMap();
                while (r2 < ((List) bm0Var.f1636b).size()) {
                    em5 em5VarM1533I = bm0Var.m1533I(r2);
                    if (em5VarM1533I.f4475c.equals(ll5.f10055c)) {
                        dc0 dc0VarM3424a = em5VarM1533I.m3424a();
                        if (dc0VarM3424a instanceof qv5) {
                            e75VarM149E0 = ((qv5) dc0VarM3424a).f14421l;
                        } else {
                            if (!(dc0VarM3424a instanceof a36)) {
                                throw new GeneralSecurityException(n32.m7634j("Cannot get output prefix for key of class ", dc0VarM3424a.getClass().getName(), " with parameters ", String.valueOf(dc0VarM3424a.mo150w0())));
                            }
                            e75VarM149E0 = ((a36) dc0VarM3424a).m149E0();
                        }
                        dp5 dp5Var = new dp5(23);
                        byte[] bArr = e75VarM149E0.f4142a;
                        if (bArr.length != 0 && bArr.length != 5) {
                            nl5.m7797e("PrefixMap only supports 0 and 5 byte prefixes");
                            return null;
                        }
                        if (map2.containsKey(e75VarM149E0)) {
                            list = (List) map2.get(e75VarM149E0);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            map2.put(e75VarM149E0, arrayList2);
                            list = arrayList2;
                        }
                        list.add(dp5Var);
                    }
                    r2++;
                }
                bm0Var.m1536L();
                bm0Var.m1544U();
                return new qw5();
            case 2:
                return AbstractC2606oe.m8095l0(bm0Var, bm0Var2);
            case 3:
                return AbstractC3062yw.m11768D(bm0Var, bm0Var2);
            case 4:
                if (!m56.m7387a(bm0Var)) {
                    nl5.m7797e("keyset doesn't contain a valid primary key");
                    return null;
                }
                em5 em5VarM1544U = bm0Var.m1544U();
                HashMap map3 = new HashMap();
                for (int i = 0; i < ((List) bm0Var.f1636b).size(); i++) {
                    em5 em5VarM1533I2 = bm0Var.m1533I(i);
                    if (em5VarM1533I2.f4475c.equals(ll5.f10055c)) {
                        v66 v66Var = (v66) bm0Var2.mo175e(em5VarM1533I2);
                        dc0 dc0VarM3424a2 = em5VarM1533I2.m3424a();
                        if (dc0VarM3424a2 instanceof h66) {
                            e75VarM149E1 = ((h66) dc0VarM3424a2).mo4435D0();
                        } else {
                            if (!(dc0VarM3424a2 instanceof a36)) {
                                throw new GeneralSecurityException(n32.m7634j("Cannot get output prefix for key of class ", dc0VarM3424a2.getClass().getName(), " with parameters ", String.valueOf(dc0VarM3424a2.mo150w0())));
                            }
                            e75VarM149E1 = ((a36) dc0VarM3424a2).m149E0();
                        }
                        byte[] bArr2 = e75VarM149E1.f4142a;
                        if (bArr2.length != 0 && bArr2.length != 5) {
                            nl5.m7797e("PrefixMap only supports 0 and 5 byte prefixes");
                            return null;
                        }
                        if (map3.containsKey(e75VarM149E1)) {
                            list2 = (List) map3.get(e75VarM149E1);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            map3.put(e75VarM149E1, arrayList3);
                            list2 = arrayList3;
                        }
                        list2.add(v66Var);
                    }
                }
                return new v66();
            default:
                if (!m56.m7387a(bm0Var)) {
                    nl5.m7797e("keyset doesn't contain a valid primary key");
                    return null;
                }
                HashMap map4 = new HashMap();
                for (int i2 = 0; i2 < ((List) bm0Var.f1636b).size(); i2++) {
                    em5 em5VarM1533I3 = bm0Var.m1533I(i2);
                    if (em5VarM1533I3.f4475c.equals(ll5.f10055c)) {
                        rm5 rm5Var = (rm5) bm0Var2.mo175e(em5VarM1533I3);
                        dc0 dc0VarM3424a3 = em5VarM1533I3.m3424a();
                        if (dc0VarM3424a3 instanceof h66) {
                            e75VarM149E2 = ((h66) dc0VarM3424a3).mo4435D0();
                        } else {
                            if (!(dc0VarM3424a3 instanceof a36)) {
                                throw new GeneralSecurityException(n32.m7634j("Cannot get output prefix for key of class ", dc0VarM3424a3.getClass().getName(), " with parameters ", String.valueOf(dc0VarM3424a3.mo150w0())));
                            }
                            e75VarM149E2 = ((a36) dc0VarM3424a3).m149E0();
                        }
                        q26 q26Var = new q26(rm5Var, em5VarM1533I3.f4476d);
                        byte[] bArr3 = e75VarM149E2.f4142a;
                        if (bArr3.length != 0 && bArr3.length != 5) {
                            nl5.m7797e("PrefixMap only supports 0 and 5 byte prefixes");
                            return null;
                        }
                        if (map4.containsKey(e75VarM149E2)) {
                            arrayList = (List) map4.get(e75VarM149E2);
                        } else {
                            arrayList = new ArrayList();
                            map4.put(e75VarM149E2, arrayList);
                        }
                        arrayList.add(q26Var);
                    }
                }
                bm0Var.m1536L();
                new q26((rm5) bm0Var2.mo175e(bm0Var.m1544U()), bm0Var.m1544U().f4476d);
                new o46(map4);
                return new c76();
        }
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public Object mo1598b(dc0 dc0Var) {
        switch (this.f15551a) {
            case 24:
                xp0 xp0Var = xp0.f19108v;
                w92 w92Var = ((a36) dc0Var).f67j;
                a36.m147D0(w92Var, xp0Var);
                return new b75((yk5) j26.f8132d.m6234a(yk5.class, (String) w92Var.f18165b).m10836a((xg5) w92Var.f18166c), jd1.m6430h0((xm5) w92Var.f18168e, (Integer) w92Var.f18169f).m3329b());
            case 27:
                return lg6.m7200c((so5) dc0Var);
            default:
                return b75.m1338c((zo5) dc0Var);
        }
    }

    @Override // p000.ul4
    /* JADX INFO: renamed from: c */
    public Bundle mo9866c() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 0);
        return bundle;
    }

    @Override // p000.bh6
    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object mo1496d(String str, Provider provider) {
        return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
    }

    @Override // p000.vg5
    /* JADX INFO: renamed from: f */
    public /* synthetic */ String mo9001f(String str, String str2) {
        return null;
    }

    @Override // p000.al5
    /* JADX INFO: renamed from: zza */
    public Object mo12157zza() {
        switch (this.f15551a) {
            case 8:
                return new Boolean(((Boolean) nd5.f11108a.get()).booleanValue());
            case 9:
                return new Boolean(((Boolean) ie5.f7167a.get()).booleanValue());
            case 10:
                List list = tq5.f16389a;
                return (String) vd5.f17609a.get();
            case 11:
                List list2 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(1000L, 69, "measurement.upload.max_error_events_per_day").get()).longValue());
            case 12:
                List list3 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 20, "measurement.store.max_stored_events_per_app").get()).longValue());
            case 13:
                List list4 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(45, "measurement.sgtm.upload.backoff_http_codes", "404,429,503,504").get();
            case 14:
            case 19:
            case 24:
            default:
                List list5 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(32, "measurement.rb.attribution.app_allowlist", "").get();
            case 15:
                List list6 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(5000L, 47, "measurement.sgtm.upload.max_queued_batches").get()).longValue());
            case 16:
                List list7 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(600000L, 48, "measurement.sgtm.upload.min_delay_after_background").get();
            case 17:
                List list8 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(3600000L, 79, "measurement.upload.window_interval").get();
            case 18:
                List list9 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(500L, 28, "measurement.upload.minimum_delay").get();
            case 20:
                List list10 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(6L, 76, "measurement.upload.retry_count").get()).longValue());
            case 21:
                List list11 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(200L, 22, "measurement.audience.filter_result_max_count").get()).longValue());
            case 22:
                List list12 = tq5.f16389a;
                xe5.f18922b.get();
                return (Boolean) ye5.f19634a.m1535K(0, "measurement.test.boolean_flag", false).get();
            case 23:
                List list13 = tq5.f16389a;
                xe5.f18922b.get();
                return (Long) ye5.f19634a.m1543T(-1L, 4, "measurement.test.long_flag").get();
            case 25:
                List list14 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(500L, 19, "measurement.upload.max_event_parameter_value_length").get()).longValue());
            case 26:
                List list15 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(100L, 67, "measurement.upload.max_bundles").get()).longValue());
        }
    }
}
