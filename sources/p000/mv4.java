package p000;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mv4 extends tv4 {

    /* JADX INFO: renamed from: e */
    public static Field f10831e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f10832f = false;

    /* JADX INFO: renamed from: g */
    public static Constructor f10833g = null;

    /* JADX INFO: renamed from: h */
    public static boolean f10834h = false;

    /* JADX INFO: renamed from: c */
    public WindowInsets f10835c;

    /* JADX INFO: renamed from: d */
    public jx1 f10836d;

    public mv4() {
        this.f10835c = m7582f();
    }

    /* JADX INFO: renamed from: f */
    private static WindowInsets m7582f() {
        if (!f10832f) {
            try {
                f10831e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
            }
            f10832f = true;
        }
        Field field = f10831e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e2);
            }
        }
        if (!f10834h) {
            try {
                f10833g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
            }
            f10834h = true;
        }
        Constructor constructor = f10833g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
            }
        }
        return null;
    }

    @Override // p000.tv4
    /* JADX INFO: renamed from: b */
    public fw4 mo7583b() {
        m10158a();
        fw4 fw4VarM3969c = fw4.m3969c(this.f10835c, null);
        cw4 cw4Var = fw4VarM3969c.f5432a;
        cw4Var.mo2818u(null);
        cw4Var.mo2820w(this.f10836d);
        cw4Var.mo2817t(null);
        cw4Var.mo2822y(this.f16527a);
        cw4Var.mo2823z(this.f16528b);
        return fw4VarM3969c;
    }

    @Override // p000.tv4
    /* JADX INFO: renamed from: d */
    public void mo7584d(jx1 jx1Var) {
        this.f10836d = jx1Var;
    }

    @Override // p000.tv4
    /* JADX INFO: renamed from: e */
    public void mo7585e(jx1 jx1Var) {
        WindowInsets windowInsets = this.f10835c;
        if (windowInsets != null) {
            this.f10835c = windowInsets.replaceSystemWindowInsets(jx1Var.f8770a, jx1Var.f8771b, jx1Var.f8772c, jx1Var.f8773d);
        }
    }

    public mv4(fw4 fw4Var) {
        super(fw4Var);
        this.f10835c = fw4Var.m3970b();
    }
}
