package p000;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ct3 {
    /* JADX INFO: renamed from: a */
    public static dt3 m2789a(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            dt3 dt3Var = new dt3();
            new LinkedHashMap();
            dt3Var.f3900a = new w92(nr0.f11321a);
            return dt3Var;
        }
        ClassLoader classLoader = dt3.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        tg2 tg2Var = new tg2(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            tg2Var.put(str, bundle.get(str));
        }
        tg2 tg2VarM10025b = tg2Var.m10025b();
        dt3 dt3Var2 = new dt3();
        new LinkedHashMap();
        dt3Var2.f3900a = new w92(tg2VarM10025b);
        return dt3Var2;
    }
}
