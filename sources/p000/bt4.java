package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bt4 {

    /* JADX INFO: renamed from: a */
    public static final ft4 f1727a;

    /* JADX INFO: renamed from: b */
    public static final C1404ew f1728b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f1727a = new gt4();
        } else {
            f1727a = new ft4();
        }
        f1728b = new C1404ew(5, Float.class, "translationAlpha");
        new C1404ew(6, Rect.class, "clipBounds");
    }

    /* JADX INFO: renamed from: a */
    public static void m1639a(View view, int i, int i2, int i3, int i4) {
        f1727a.mo3884V(view, i, i2, i3, i4);
    }
}
