package p000;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nv0 {
    /* JADX INFO: renamed from: a */
    public static wf1 m7871a(mw4 mw4Var, FoldingFeature foldingFeature) {
        vf1 vf1Var;
        c51 c51Var;
        int i;
        int type = foldingFeature.getType();
        if (type != 1) {
            if (type == 2) {
                vf1.Companion.getClass();
                vf1Var = vf1.f17642c;
            }
            return null;
        }
        vf1.Companion.getClass();
        vf1Var = vf1.f17641b;
        int state = foldingFeature.getState();
        if (state != 1) {
            if (state == 2) {
                c51Var = c51.f2052c;
            }
            return null;
        }
        c51Var = c51.f2051b;
        Rect bounds = foldingFeature.getBounds();
        bounds.getClass();
        int i2 = bounds.left;
        int i3 = bounds.top;
        int i4 = bounds.right;
        int i5 = bounds.bottom;
        if (i2 > i4) {
            C0522cg.m1951k(n32.m7628d(i2, i4, "Left must be less than or equal to right, left: ", ", right: "));
            return null;
        }
        if (i3 > i5) {
            C0522cg.m1951k(n32.m7628d(i3, i5, "top must be less than or equal to bottom, top: ", ", bottom: "));
            return null;
        }
        Rect rectM4240a = mw4Var.f10849a.m4240a();
        int i6 = i5 - i3;
        if ((i6 != 0 || i4 - i2 != 0) && (((i = i4 - i2) == rectM4240a.width() || i6 == rectM4240a.height()) && ((i >= rectM4240a.width() || i6 >= rectM4240a.height()) && (i != rectM4240a.width() || i6 != rectM4240a.height())))) {
            Rect bounds2 = foldingFeature.getBounds();
            bounds2.getClass();
            return new wf1(new C1492gq(bounds2), vf1Var, c51Var);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static lw4 m7872b(mw4 mw4Var, WindowLayoutInfo windowLayoutInfo) {
        wf1 wf1VarM7871a;
        windowLayoutInfo.getClass();
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        displayFeatures.getClass();
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                foldingFeature.getClass();
                wf1VarM7871a = m7871a(mw4Var, foldingFeature);
            } else {
                wf1VarM7871a = null;
            }
            if (wf1VarM7871a != null) {
                arrayList.add(wf1VarM7871a);
            }
        }
        return new lw4(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static lw4 m7873c(Context context, WindowLayoutInfo windowLayoutInfo) throws Exception {
        boolean z;
        tv4 nv4Var;
        mw4 mw4Var;
        windowLayoutInfo.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            if (i < 29 || !(context instanceof Activity)) {
                a34.m138k("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
                return null;
            }
            int i2 = pw4.f13733a;
            return m7872b(pw4.m9010a((Activity) context), windowLayoutInfo);
        }
        int i3 = pw4.f13733a;
        if (i >= 30) {
            mw4Var = q80.m9156c(context);
        } else {
            Context baseContext = context;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    a34.m142o(context, " is not a UiContext", "Context ");
                    return null;
                }
                z = baseContext instanceof Activity;
                if (z || (baseContext instanceof InputMethodService)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() == null) {
                    break;
                }
                baseContext = contextWrapper.getBaseContext();
                baseContext.getClass();
            }
            if (z) {
                mw4Var = pw4.m9010a((Activity) context);
            } else {
                if (!(baseContext instanceof InputMethodService)) {
                    throw new IllegalArgumentException(context + " is not a UiContext");
                }
                Object systemService = context.getSystemService("window");
                systemService.getClass();
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                defaultDisplay.getClass();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                Rect rect = new Rect(0, 0, point.x, point.y);
                int i4 = Build.VERSION.SDK_INT;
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
                fw4 fw4VarMo7583b = nv4Var.mo7583b();
                fw4VarMo7583b.getClass();
                mw4Var = new mw4(new C1492gq(rect), fw4VarMo7583b);
            }
        }
        return m7872b(mw4Var, windowLayoutInfo);
    }
}
