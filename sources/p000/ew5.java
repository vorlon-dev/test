package p000;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ew5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4633a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zx5 f4634b;

    public /* synthetic */ ew5(zx5 zx5Var, int i) {
        this.f4633a = i;
        this.f4634b = zx5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4633a;
        zx5 zx5Var = this.f4634b;
        switch (i) {
            case 0:
                zx5Var.m12114l0();
                break;
            case 1:
                v45 v45Var = zx5Var.f20817F;
                gu5 gu5Var = (gu5) v45Var.f17465b;
                au5 au5Var = gu5Var.f6171v;
                zx5 zx5Var2 = gu5Var.f6146B;
                bt5 bt5Var = gu5Var.f6169e;
                gu5.m4323m(au5Var);
                au5Var.mo1242N();
                if (v45Var.m10580i()) {
                    if (v45Var.m10579h()) {
                        gu5.m4321k(bt5Var);
                        bt5Var.f1741L.m10238j(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        gu5.m4322l(zx5Var2);
                        zx5Var2.m12098V(TtmlNode.TEXT_EMPHASIS_AUTO, "_cmpx", bundle);
                    } else {
                        gu5.m4321k(bt5Var);
                        u11 u11Var = bt5Var.f1741L;
                        String strM10237i = u11Var.m10237i();
                        if (TextUtils.isEmpty(strM10237i)) {
                            cs5 cs5Var = gu5Var.f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3249v.m12035a("Cache still valid but referrer not found");
                        } else {
                            long j = 3600000;
                            long jM11090a = bt5Var.f1742M.m11090a() / 3600000;
                            Uri uri = Uri.parse(strM10237i);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                                j = j;
                            }
                            ((Bundle) pair.second).putLong("_cc", (jM11090a - 1) * j);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            gu5.m4322l(zx5Var2);
                            zx5Var2.m12098V(str2, "_cmp", (Bundle) pair.second);
                        }
                        u11Var.m10238j(null);
                    }
                    gu5.m4321k(bt5Var);
                    bt5Var.f1742M.m11091b(0L);
                    break;
                }
                break;
            case 2:
                zx5Var.mo1242N();
                gu5 gu5Var2 = (gu5) zx5Var.f19021a;
                bt5 bt5Var2 = gu5Var2.f6169e;
                cs5 cs5Var2 = gu5Var2.f6170f;
                gu5.m4321k(bt5Var2);
                ts5 ts5Var = bt5Var2.f1738I;
                if (ts5Var.m10123a()) {
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3243B.m12035a("Deferred Deep Link already retrieved. Not fetching again.");
                } else {
                    ws5 ws5Var = bt5Var2.f1739J;
                    long jM11090a2 = ws5Var.m11090a();
                    ws5Var.m11091b(1 + jM11090a2);
                    if (jM11090a2 >= 5) {
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3251x.m12035a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        ts5Var.m10124b(true);
                    } else {
                        if (zx5Var.f20819H == null) {
                            zx5Var.f20819H = new fw5(zx5Var, gu5Var2, 3);
                        }
                        zx5Var.f20819H.m11325b(0L);
                    }
                }
                break;
            default:
                zx5Var.m12114l0();
                break;
        }
    }
}
