package p000;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xf3 {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f18929a = new SparseArray();

    /* JADX INFO: renamed from: b */
    public static final HashMap f18930b;

    static {
        HashMap map = new HashMap();
        f18930b = map;
        map.put(wf3.f18290a, 0);
        map.put(wf3.f18291b, 1);
        map.put(wf3.f18292c, 2);
        for (wf3 wf3Var : map.keySet()) {
            f18929a.append(((Integer) f18930b.get(wf3Var)).intValue(), wf3Var);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m11288a(wf3 wf3Var) {
        Integer num = (Integer) f18930b.get(wf3Var);
        if (num != null) {
            return num.intValue();
        }
        a73.m202m(wf3Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static wf3 m11289b(int i) {
        wf3 wf3Var = (wf3) f18929a.get(i);
        if (wf3Var != null) {
            return wf3Var;
        }
        C0522cg.m1952l(n32.m7629e(i, "Unknown Priority for value "));
        return null;
    }
}
