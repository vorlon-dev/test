package io.flutter.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import p000.C0522cg;
import p000.a34;
import p000.eh1;
import p000.fw4;
import p000.mv4;
import p000.n32;
import p000.nv4;
import p000.ov4;
import p000.ow4;
import p000.pv4;
import p000.pw4;
import p000.q80;
import p000.qv4;
import p000.rv4;
import p000.sv4;
import p000.tv4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewUtils {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface DisplayUpdater {
        void updateDisplayMetrics(float f, float f2, float f3);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface ViewVisitor {
        boolean run(View view);
    }

    public static void calculateMaximumDisplayMetrics(Context context, DisplayUpdater displayUpdater) {
        Rect rect;
        tv4 nv4Var;
        fw4 fw4VarMo7583b;
        Activity activity = getActivity(context);
        if (activity != null) {
            ow4.Companion.getClass();
            int i = pw4.f13733a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                rect = q80.m9157d(activity);
            } else {
                Object systemService = activity.getSystemService("window");
                systemService.getClass();
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                defaultDisplay.getClass();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i2 < 30) {
                if (i2 >= 36) {
                    nv4Var = new sv4();
                } else if (i2 >= 35) {
                    nv4Var = new rv4();
                } else if (i2 >= 34) {
                    nv4Var = new qv4();
                } else if (i2 >= 31) {
                    nv4Var = new pv4();
                } else if (i2 >= 30) {
                    nv4Var = new ov4();
                } else {
                    nv4Var = i2 >= 29 ? new nv4() : new mv4();
                }
                fw4VarMo7583b = nv4Var.mo7583b();
                fw4VarMo7583b.getClass();
            } else {
                if (i2 < 30) {
                    throw new Exception("Incompatible SDK version");
                }
                fw4VarMo7583b = q80.f13961a.m9158b(activity);
            }
            int i3 = rect.left;
            int i4 = rect.top;
            int i5 = rect.right;
            int i6 = rect.bottom;
            if (i3 > i5) {
                C0522cg.m1951k(n32.m7628d(i3, i5, "Left must be less than or equal to right, left: ", ", right: "));
            } else if (i4 > i6) {
                C0522cg.m1951k(n32.m7628d(i4, i6, "top must be less than or equal to bottom, top: ", ", bottom: "));
            } else {
                fw4VarMo7583b.getClass();
                displayUpdater.updateDisplayMetrics(new Rect(i3, i4, i5, i6).width(), new Rect(i3, i4, i5, i6).height(), context.getResources().getDisplayMetrics().density);
            }
        }
    }

    public static boolean childHasFocus(View view) {
        return traverseHierarchy(view, new a34(18));
    }

    public static Activity getActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return getActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean hasChildViewOfType(View view, Class<? extends View>[] clsArr) {
        return traverseHierarchy(view, new eh1(clsArr, 22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasChildViewOfType$0(Class[] clsArr, View view) {
        for (Class cls : clsArr) {
            if (cls.isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    public static boolean traverseHierarchy(View view, ViewVisitor viewVisitor) {
        if (view != null) {
            if (viewVisitor.run(view)) {
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    if (traverseHierarchy(viewGroup.getChildAt(i), viewVisitor)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
