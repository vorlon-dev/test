package p000;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;

/* JADX INFO: renamed from: wa */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2951wa extends ContentFrameLayout {

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ LayoutInflaterFactory2C3039ya f18178x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2951wa(LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya, t80 t80Var) {
        super(t80Var);
        this.f18178x = layoutInflaterFactory2C3039ya;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f18178x.m11564v(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = this.f18178x;
                layoutInflaterFactory2C3039ya.m11563t(layoutInflaterFactory2C3039ya.m11549A(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(vx5.m10766e(getContext(), i));
    }
}
