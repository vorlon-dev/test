package p000;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ro0 {

    /* JADX INFO: renamed from: a */
    public static final Method f14917a;

    /* JADX INFO: renamed from: b */
    public static final Method f14918b;

    /* JADX INFO: renamed from: c */
    public static final Method f14919c;

    /* JADX INFO: renamed from: d */
    public static final boolean f14920d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            f14917a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f14918b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f14919c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f14920d = true;
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
}
