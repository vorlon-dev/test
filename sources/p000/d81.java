package p000;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d81 {

    /* JADX INFO: renamed from: a */
    public static final i81 f3503a = new i81();

    /* JADX INFO: renamed from: b */
    public static final k81 f3504b;

    static {
        k81 k81Var = null;
        try {
            k81Var = (k81) p81.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f3504b = k81Var;
    }

    /* JADX INFO: renamed from: a */
    public static final void m2927a(int i, ArrayList arrayList) {
        arrayList.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }
}
