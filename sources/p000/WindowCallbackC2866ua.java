package p000;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* JADX INFO: renamed from: ua */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class WindowCallbackC2866ua implements Window.Callback {

    /* JADX INFO: renamed from: a */
    public final Window.Callback f16852a;

    /* JADX INFO: renamed from: b */
    public kd1 f16853b;

    /* JADX INFO: renamed from: c */
    public boolean f16854c;

    /* JADX INFO: renamed from: d */
    public boolean f16855d;

    /* JADX INFO: renamed from: e */
    public boolean f16856e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ LayoutInflaterFactory2C3039ya f16857f;

    public WindowCallbackC2866ua(LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya, Window.Callback callback) {
        this.f16857f = layoutInflaterFactory2C3039ya;
        if (callback != null) {
            this.f16852a = callback;
        } else {
            C0522cg.m1952l("Window callback may not be null");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m10347a(Window.Callback callback) {
        try {
            this.f16854c = true;
            callback.onContentChanged();
        } finally {
            this.f16854c = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10348b(int i, Menu menu) {
        return this.f16852a.onMenuOpened(i, menu);
    }

    /* JADX INFO: renamed from: c */
    public final void m10349c(int i, Menu menu) {
        this.f16852a.onPanelClosed(i, menu);
    }

    /* JADX INFO: renamed from: d */
    public final void m10350d(List list, Menu menu, int i) {
        cv4.m2798a(this.f16852a, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f16852a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f16855d;
        Window.Callback callback = this.f16852a;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f16857f.m11564v(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.f16852a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = this.f16857f;
            layoutInflaterFactory2C3039ya.m11550B();
            AbstractC2902v4 abstractC2902v4 = layoutInflaterFactory2C3039ya.f19500D;
            if (abstractC2902v4 == null || !abstractC2902v4.mo3647k(keyCode, keyEvent)) {
                C2993xa c2993xa = layoutInflaterFactory2C3039ya.f19524b0;
                if (c2993xa == null || !layoutInflaterFactory2C3039ya.m11555G(c2993xa, keyEvent.getKeyCode(), keyEvent)) {
                    if (layoutInflaterFactory2C3039ya.f19524b0 == null) {
                        C2993xa c2993xaM11549A = layoutInflaterFactory2C3039ya.m11549A(0);
                        layoutInflaterFactory2C3039ya.m11556H(c2993xaM11549A, keyEvent);
                        boolean zM11555G = layoutInflaterFactory2C3039ya.m11555G(c2993xaM11549A, keyEvent.getKeyCode(), keyEvent);
                        c2993xaM11549A.f18823k = false;
                        if (zM11555G) {
                        }
                    }
                    return false;
                }
                C2993xa c2993xa2 = layoutInflaterFactory2C3039ya.f19524b0;
                if (c2993xa2 != null) {
                    c2993xa2.f18824l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f16852a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f16852a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f16852a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f16852a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f16852a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f16852a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f16854c) {
            this.f16852a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof kj2)) {
            return this.f16852a.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        kd1 kd1Var = this.f16853b;
        if (kd1Var != null) {
            View view = i == 0 ? new View(((fj4) kd1Var.f9110b).f5089a.f7248a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f16852a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f16852a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.f16852a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        m10348b(i, menu);
        if (i == 108) {
            LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = this.f16857f;
            layoutInflaterFactory2C3039ya.m11550B();
            AbstractC2902v4 abstractC2902v4 = layoutInflaterFactory2C3039ya.f19500D;
            if (abstractC2902v4 != null) {
                abstractC2902v4.mo3639c(true);
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.f16856e) {
            this.f16852a.onPanelClosed(i, menu);
            return;
        }
        m10349c(i, menu);
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = this.f16857f;
        if (i == 108) {
            layoutInflaterFactory2C3039ya.m11550B();
            AbstractC2902v4 abstractC2902v4 = layoutInflaterFactory2C3039ya.f19500D;
            if (abstractC2902v4 != null) {
                abstractC2902v4.mo3639c(false);
                return;
            }
            return;
        }
        if (i == 0) {
            C2993xa c2993xaM11549A = layoutInflaterFactory2C3039ya.m11549A(i);
            if (c2993xaM11549A.f18825m) {
                layoutInflaterFactory2C3039ya.m11563t(c2993xaM11549A, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        dv4.m3206a(this.f16852a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        kj2 kj2Var = menu instanceof kj2 ? (kj2) menu : null;
        if (i == 0 && kj2Var == null) {
            return false;
        }
        if (kj2Var != null) {
            kj2Var.f9293y = true;
        }
        kd1 kd1Var = this.f16853b;
        if (kd1Var != null && i == 0) {
            fj4 fj4Var = (fj4) kd1Var.f9110b;
            if (!fj4Var.f5092d) {
                fj4Var.f5089a.f7259l = true;
                fj4Var.f5092d = true;
            }
        }
        boolean zOnPreparePanel = this.f16852a.onPreparePanel(i, view, menu);
        if (kj2Var != null) {
            kj2Var.f9293y = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        kj2 kj2Var = this.f16857f.m11549A(0).f18820h;
        if (kj2Var != null) {
            m10350d(list, kj2Var, i);
        } else {
            m10350d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return bv4.m1659a(this.f16852a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f16852a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.f16852a.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        if (i != 0) {
            return bv4.m1660b(this.f16852a, callback, i);
        }
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = this.f16857f;
        lb4 lb4Var = new lb4(layoutInflaterFactory2C3039ya.f19546z, callback);
        AbstractC2861u5 abstractC2861u5Mo7698n = layoutInflaterFactory2C3039ya.mo7698n(lb4Var);
        if (abstractC2861u5Mo7698n != null) {
            return lb4Var.m7121b(abstractC2861u5Mo7698n);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f16852a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
