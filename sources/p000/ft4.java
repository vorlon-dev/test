package p000;

import android.graphics.Matrix;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ft4 extends et4 {

    /* JADX INFO: renamed from: p */
    public static boolean f5397p = true;

    /* JADX INFO: renamed from: q */
    public static boolean f5398q = true;

    /* JADX INFO: renamed from: r */
    public static boolean f5399r = true;

    /* JADX INFO: renamed from: s */
    public static boolean f5400s = true;

    /* JADX INFO: renamed from: V */
    public void mo3884V(View view, int i, int i2, int i3, int i4) {
        if (f5399r) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                f5399r = false;
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public void mo3885W(View view, int i) {
        if (Build.VERSION.SDK_INT != 28) {
            if (f5400s) {
                try {
                    view.setTransitionVisibility(i);
                    return;
                } catch (NoSuchMethodError unused) {
                    f5400s = false;
                    return;
                }
            }
            return;
        }
        if (!gk5.f5988n) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                gk5.f5987m = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            gk5.f5988n = true;
        }
        Field field = gk5.f5987m;
        if (field != null) {
            try {
                gk5.f5987m.setInt(view, (field.getInt(view) & (-13)) | i);
            } catch (IllegalAccessException unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public void mo3886X(View view, Matrix matrix) {
        if (f5397p) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f5397p = false;
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public void mo3887Y(ViewGroup viewGroup, Matrix matrix) {
        if (f5398q) {
            try {
                viewGroup.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f5398q = false;
            }
        }
    }
}
