package p000;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qk5 {

    /* JADX INFO: renamed from: a */
    public static final zc2 f14230a = new zc2("GetTokenResultFactory", new String[0]);

    /* JADX INFO: renamed from: a */
    public static hc1 m9291a(String str) {
        Map map;
        try {
            map = sk5.m9856c(str);
        } catch (g75 e) {
            f14230a.m11950b(e, "Error parsing token claims", new Object[0]);
            map = new HashMap();
        }
        hc1 hc1Var = new hc1();
        hc1Var.f6497a = str;
        hc1Var.f6498b = map;
        return hc1Var;
    }
}
