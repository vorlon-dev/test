package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.zen.music.zenmusic.C1261R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cs4 {

    /* JADX INFO: renamed from: a */
    public static WeakHashMap f3237a = null;

    /* JADX INFO: renamed from: b */
    public static Field f3238b = null;

    /* JADX INFO: renamed from: c */
    public static boolean f3239c = false;

    /* JADX INFO: renamed from: d */
    public static final qr4 f3240d = new qr4();

    /* JADX INFO: renamed from: e */
    public static final sr4 f3241e = new sr4();

    /* JADX INFO: renamed from: a */
    public static ws4 m2768a(View view) {
        if (f3237a == null) {
            f3237a = new WeakHashMap();
        }
        ws4 ws4Var = (ws4) f3237a.get(view);
        if (ws4Var != null) {
            return ws4Var;
        }
        ws4 ws4Var2 = new ws4(view);
        f3237a.put(view, ws4Var2);
        return ws4Var2;
    }

    /* JADX INFO: renamed from: b */
    public static void m2769b(View view, fw4 fw4Var) {
        WindowInsets windowInsetsM3970b = fw4Var.m3970b();
        if (windowInsetsM3970b != null) {
            WindowInsets windowInsetsM12033a = Build.VERSION.SDK_INT >= 30 ? zr4.m12033a(view, windowInsetsM3970b) : tr4.m10122a(view, windowInsetsM3970b);
            if (windowInsetsM12033a.equals(windowInsetsM3970b)) {
                return;
            }
            fw4.m3969c(windowInsetsM12033a, view);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2770c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = bs4.f1720d;
        bs4 bs4Var = (bs4) view.getTag(C1261R.id.tag_unhandled_key_event_manager);
        if (bs4Var == null) {
            bs4Var = new bs4();
            bs4Var.f1721a = null;
            bs4Var.f1722b = null;
            bs4Var.f1723c = null;
            view.setTag(C1261R.id.tag_unhandled_key_event_manager, bs4Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = bs4Var.f1721a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = bs4.f1720d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (bs4Var.f1721a == null) {
                            bs4Var.f1721a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = bs4.f1720d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                bs4Var.f1721a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    bs4Var.f1721a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewM1635a = bs4Var.m1635a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewM1635a != null && !KeyEvent.isModifierKey(keyCode)) {
                if (bs4Var.f1722b == null) {
                    bs4Var.f1722b = new SparseArray();
                }
                bs4Var.f1722b.put(keyCode, new WeakReference(viewM1635a));
            }
        }
        return viewM1635a != null;
    }

    /* JADX INFO: renamed from: d */
    public static View.AccessibilityDelegate m2771d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return yr4.m11737a(view);
        }
        if (f3239c) {
            return null;
        }
        if (f3238b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f3238b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f3239c = true;
                return null;
            }
        }
        try {
            Object obj = f3238b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f3239c = true;
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String[] m2772e(C1308db c1308db) {
        return Build.VERSION.SDK_INT >= 31 ? as4.m1214a(c1308db) : (String[]) c1308db.getTag(C1261R.id.tag_on_receive_content_mime_types);
    }

    /* JADX INFO: renamed from: f */
    public static void m2773f(View view, int i) {
        Object tag;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            int i2 = Build.VERSION.SDK_INT;
            Object objM11382a = null;
            if (i2 >= 28) {
                tag = xr4.m11382a(view);
            } else {
                tag = view.getTag(C1261R.id.tag_accessibility_pane_title);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            boolean z = ((CharSequence) tag) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    List<CharSequence> text = accessibilityEventObtain.getText();
                    if (i2 >= 28) {
                        objM11382a = xr4.m11382a(view);
                    } else {
                        Object tag2 = view.getTag(C1261R.id.tag_accessibility_pane_title);
                        if (CharSequence.class.isInstance(tag2)) {
                            objM11382a = tag2;
                        }
                    }
                    text.add((CharSequence) objM11382a);
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            List<CharSequence> text2 = accessibilityEventObtain2.getText();
            if (i2 >= 28) {
                objM11382a = xr4.m11382a(view);
            } else {
                Object tag3 = view.getTag(C1261R.id.tag_accessibility_pane_title);
                if (CharSequence.class.isInstance(tag3)) {
                    objM11382a = tag3;
                }
            }
            text2.add((CharSequence) objM11382a);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static z70 m2774g(View view, z70 z70Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + z70Var + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return as4.m1215b(view, z70Var);
        }
        yc4 yc4Var = (yc4) view.getTag(C1261R.id.tag_on_receive_content_listener);
        j33 j33Var = f3240d;
        if (yc4Var == null) {
            if (view instanceof j33) {
                j33Var = (j33) view;
            }
            return j33Var.mo2948a(z70Var);
        }
        z70 z70VarM11587a = yc4.m11587a(view, z70Var);
        if (z70VarM11587a == null) {
            return null;
        }
        if (view instanceof j33) {
            j33Var = (j33) view;
        }
        return j33Var.mo2948a(z70VarM11587a);
    }

    /* JADX INFO: renamed from: h */
    public static void m2775h(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            yr4.m11738b(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m2776i(View view, C2858u2 c2858u2) {
        if (c2858u2 == null && (m2771d(view) instanceof C2819t2)) {
            c2858u2 = new C2858u2();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c2858u2 == null ? null : c2858u2.f16678b);
    }

    /* JADX INFO: renamed from: j */
    public static void m2777j(View view, CharSequence charSequence) {
        new rr4(C1261R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).m9839f(view, charSequence);
        sr4 sr4Var = f3241e;
        if (charSequence == null) {
            sr4Var.f15660a.remove(view);
            view.removeOnAttachStateChangeListener(sr4Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(sr4Var);
        } else {
            sr4Var.f15660a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(sr4Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(sr4Var);
            }
        }
    }
}
