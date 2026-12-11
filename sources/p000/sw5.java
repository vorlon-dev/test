package p000;

import android.os.Bundle;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sw5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15729a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f15730b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ zx5 f15731c;

    public /* synthetic */ sw5(zx5 zx5Var, Bundle bundle, int i) {
        this.f15729a = i;
        this.f15730b = bundle;
        this.f15731c = zx5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f15729a;
        Bundle bundle = this.f15730b;
        zx5 zx5Var = this.f15731c;
        switch (i) {
            case 0:
                zx5Var.mo1242N();
                zx5Var.m11056P();
                String string = bundle.getString("name");
                String string2 = bundle.getString(TtmlNode.ATTR_TTS_ORIGIN);
                lh0.m7225h(string);
                lh0.m7225h(string2);
                lh0.m7228k(bundle.get("value"));
                gu5 gu5Var = (gu5) zx5Var.f19021a;
                if (!gu5Var.m4325f()) {
                    cs5 cs5Var = gu5Var.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3244C.m12035a("Conditional property not set since app measurement is disabled");
                } else {
                    f46 f46Var = new f46(bundle.getLong("triggered_timestamp"), bundle.get("value"), string, string2);
                    try {
                        j46 j46Var = gu5Var.f6173x;
                        gu5.m4321k(j46Var);
                        bundle.getString("app_id");
                        rk5 rk5VarM6306w0 = j46Var.m6306w0(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, 0L, true);
                        gu5.m4321k(j46Var);
                        bundle.getString("app_id");
                        rk5 rk5VarM6306w1 = j46Var.m6306w0(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, 0L, true);
                        bundle.getString("app_id");
                        gu5Var.m4331p().m109h0(new kd5(bundle.getString("app_id"), string2, f46Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), rk5VarM6306w1, bundle.getLong("trigger_timeout"), rk5VarM6306w0, bundle.getLong("time_to_live"), j46Var.m6306w0(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, 0L, true)));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
            case 1:
                zx5Var.mo1242N();
                zx5Var.m11056P();
                String string3 = bundle.getString("name");
                lh0.m7225h(string3);
                gu5 gu5Var2 = (gu5) zx5Var.f19021a;
                if (!gu5Var2.m4325f()) {
                    cs5 cs5Var2 = gu5Var2.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3244C.m12035a("Conditional property not cleared since app measurement is disabled");
                } else {
                    f46 f46Var2 = new f46(0L, null, string3, "");
                    try {
                        j46 j46Var2 = gu5Var2.f6173x;
                        gu5.m4321k(j46Var2);
                        bundle.getString("app_id");
                        gu5Var2.m4331p().m109h0(new kd5(bundle.getString("app_id"), "", f46Var2, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), j46Var2.m6306w0(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), 0L, true)));
                    } catch (IllegalArgumentException unused2) {
                        return;
                    }
                }
                break;
            default:
                l95 l95Var = zx5Var.f20822K;
                gu5 gu5Var3 = (gu5) zx5Var.f19021a;
                if (!bundle.isEmpty()) {
                    bt5 bt5Var = gu5Var3.f6169e;
                    j46 j46Var3 = gu5Var3.f6173x;
                    fh5 fh5Var = gu5Var3.f6168d;
                    cs5 cs5Var3 = gu5Var3.f6170f;
                    gu5.m4321k(bt5Var);
                    Bundle bundle2 = new Bundle(bt5Var.f1743N.m1703t());
                    for (String str : bundle.keySet()) {
                        Object obj = bundle.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            gu5.m4321k(j46Var3);
                            if (j46.m6253b1(obj)) {
                                j46.m6254g0(l95Var, null, 27, null, null, 0);
                            }
                            gu5.m4323m(cs5Var3);
                            cs5Var3.f3253z.m12037c(str, obj, "Invalid default event parameter type. Name, value");
                        } else if (j46.m6262t0(str)) {
                            gu5.m4323m(cs5Var3);
                            cs5Var3.f3253z.m12036b(str, "Invalid default event parameter name. Name");
                        } else if (obj == null) {
                            bundle2.remove(str);
                        } else {
                            gu5.m4321k(j46Var3);
                            fh5Var.getClass();
                            if (j46Var3.m6277S("param", str, 500, obj)) {
                                j46Var3.m6298f0(bundle2, str, obj);
                            }
                        }
                    }
                    gu5.m4321k(j46Var3);
                    j46 j46Var4 = ((gu5) fh5Var.f19021a).f6173x;
                    gu5.m4321k(j46Var4);
                    int i2 = j46Var4.m6308z0(201500000) ? 100 : 25;
                    if (bundle2.size() > i2) {
                        int i3 = 0;
                        for (String str2 : new TreeSet(bundle2.keySet())) {
                            i3++;
                            if (i3 > i2) {
                                bundle2.remove(str2);
                            }
                        }
                        gu5.m4321k(j46Var3);
                        j46.m6254g0(l95Var, null, 26, null, null, 0);
                        gu5.m4323m(cs5Var3);
                        cs5Var3.f3253z.m12035a("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                    bundle = bundle2;
                }
                bt5 bt5Var2 = gu5Var3.f6169e;
                gu5.m4321k(bt5Var2);
                bt5Var2.f1743N.m1683B(bundle);
                gu5Var3.m4331p().m95T(bundle);
                break;
        }
    }
}
