package p000;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pw4 implements ow4 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f13733a = 0;

    static {
        new ArrayList(new C2698qd(new Integer[]{1, 2, 4, 8, 16, 32, 64, 128}, true));
    }

    /* JADX INFO: renamed from: a */
    public static mw4 m9010a(Activity activity) throws Exception {
        Rect rect;
        tv4 nv4Var;
        fw4 fw4VarMo7583b;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            rect = q80.m9155a(activity);
        } else if (i >= 29) {
            Configuration configuration = activity.getResources().getConfiguration();
            try {
                Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(configuration);
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                objInvoke.getClass();
                rect = new Rect((Rect) objInvoke);
            } catch (IllegalAccessException e) {
                Log.w("pw4", e);
                rect = m9011b(activity);
            } catch (NoSuchFieldException e2) {
                Log.w("pw4", e2);
                rect = m9011b(activity);
            } catch (NoSuchMethodException e3) {
                Log.w("pw4", e3);
                rect = m9011b(activity);
            } catch (InvocationTargetException e4) {
                Log.w("pw4", e4);
                rect = m9011b(activity);
            }
        } else if (i >= 28) {
            rect = m9011b(activity);
        } else {
            rect = new Rect();
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            defaultDisplay.getRectSize(rect);
            if (!activity.isInMultiWindowMode()) {
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                Resources resources = activity.getResources();
                int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                int i2 = rect.bottom + dimensionPixelSize;
                if (i2 == point.y) {
                    rect.bottom = i2;
                } else {
                    int i3 = rect.right + dimensionPixelSize;
                    if (i3 == point.x) {
                        rect.right = i3;
                    }
                }
            }
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30) {
            if (i4 >= 36) {
                nv4Var = new sv4();
            } else if (i4 >= 35) {
                nv4Var = new rv4();
            } else if (i4 >= 34) {
                nv4Var = new qv4();
            } else if (i4 >= 31) {
                nv4Var = new pv4();
            } else if (i4 >= 30) {
                nv4Var = new ov4();
            } else {
                nv4Var = i4 >= 29 ? new nv4() : new mv4();
            }
            fw4VarMo7583b = nv4Var.mo7583b();
            fw4VarMo7583b.getClass();
        } else {
            if (i4 < 30) {
                throw new Exception("Incompatible SDK version");
            }
            fw4VarMo7583b = q80.f13961a.m9158b(activity);
        }
        return new mw4(new C1492gq(rect), fw4VarMo7583b);
    }

    /* JADX INFO: renamed from: b */
    public static Rect m9011b(Activity activity) {
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                objInvoke.getClass();
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                objInvoke2.getClass();
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException e) {
            Log.w("pw4", e);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchFieldException e2) {
            Log.w("pw4", e2);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchMethodException e3) {
            Log.w("pw4", e3);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (InvocationTargetException e4) {
            Log.w("pw4", e4);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getClass();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
            } else {
                int i2 = rect.right + dimensionPixelSize;
                if (i2 == point.x) {
                    rect.right = i2;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, objNewInstance);
                Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(objNewInstance);
                if (obj2 instanceof DisplayCutout) {
                    displayCutout = (DisplayCutout) obj2;
                }
            } catch (ClassNotFoundException e5) {
                Log.w("pw4", e5);
            } catch (IllegalAccessException e6) {
                Log.w("pw4", e6);
            } catch (InstantiationException e7) {
                Log.w("pw4", e7);
            } catch (NoSuchFieldException e8) {
                Log.w("pw4", e8);
            } catch (NoSuchMethodException e9) {
                Log.w("pw4", e9);
            } catch (InvocationTargetException e10) {
                Log.w("pw4", e10);
            }
            if (displayCutout != null) {
                if (rect.left == displayCutout.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                    rect.right = displayCutout.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutout.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                    rect.bottom = displayCutout.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }
}
