package p000;

import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fn5 implements zv5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5148a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5149b;

    public /* synthetic */ fn5(Object obj, int i) {
        this.f5148a = i;
        this.f5149b = obj;
    }

    @Override // p000.zv5
    /* JADX INFO: renamed from: a */
    public final void mo3705a(String str, String str2, Bundle bundle, long j) {
        int i = this.f5148a;
        Object obj = this.f5149b;
        switch (i) {
            case 0:
                wx4 wx4Var = (wx4) obj;
                if (((HashSet) wx4Var.f18595b).contains(str2)) {
                    Bundle bundle2 = new Bundle();
                    xr1 xr1Var = vl5.f17756a;
                    String strM10758H = vx5.m10758H(str2, tx3.f16557l, tx3.f16552g);
                    if (strM10758H != null) {
                        str2 = strM10758H;
                    }
                    bundle2.putString("events", str2);
                    ((kx4) wx4Var.f18596c).m6999t(2, bundle2);
                    break;
                }
                break;
            default:
                if (str != null && !vl5.f17756a.contains(str2)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("name", str2);
                    bundle3.putLong("timestampInMillis", j);
                    bundle3.putBundle("params", bundle);
                    ((kx4) ((m75) obj).f10401b).m6999t(3, bundle3);
                    break;
                }
                break;
        }
    }
}
