package p000;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: wb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2952wb extends p82 implements InterfaceC3040yb {

    /* JADX INFO: renamed from: R */
    public CharSequence f18187R;

    /* JADX INFO: renamed from: S */
    public C2828tb f18188S;

    /* JADX INFO: renamed from: T */
    public final Rect f18189T;

    /* JADX INFO: renamed from: U */
    public int f18190U;

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ C3085zb f18191V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2952wb(C3085zb c3085zb, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C1261R.attr.spinnerStyle, 0);
        this.f18191V = c3085zb;
        this.f18189T = new Rect();
        this.f13226D = c3085zb;
        this.f13236N = true;
        this.f13237O.setFocusable(true);
        this.f13227E = new C2867ub(this, 0);
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: d */
    public final CharSequence mo9791d() {
        return this.f18187R;
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: g */
    public final void mo9793g(CharSequence charSequence) {
        this.f18187R = charSequence;
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: j */
    public final void mo9795j(int i) {
        this.f18190U = i;
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: k */
    public final void mo9796k(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        C2359jb c2359jb = this.f13237O;
        boolean zIsShowing = c2359jb.isShowing();
        m10973r();
        c2359jb.setInputMethodMode(2);
        show();
        vo0 vo0Var = this.f13240c;
        vo0Var.setChoiceMode(1);
        vo0Var.setTextDirection(i);
        vo0Var.setTextAlignment(i2);
        C3085zb c3085zb = this.f18191V;
        int selectedItemPosition = c3085zb.getSelectedItemPosition();
        vo0 vo0Var2 = this.f13240c;
        if (c2359jb.isShowing() && vo0Var2 != null) {
            vo0Var2.setListSelectionHidden(false);
            vo0Var2.setSelection(selectedItemPosition);
            if (vo0Var2.getChoiceMode() != 0) {
                vo0Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = c3085zb.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC2696qb viewTreeObserverOnGlobalLayoutListenerC2696qb = new ViewTreeObserverOnGlobalLayoutListenerC2696qb(this, 1);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC2696qb);
        c2359jb.setOnDismissListener(new C2912vb(this, viewTreeObserverOnGlobalLayoutListenerC2696qb));
    }

    @Override // p000.p82, p000.InterfaceC3040yb
    /* JADX INFO: renamed from: m */
    public final void mo8794m(ListAdapter listAdapter) {
        super.mo8794m(listAdapter);
        this.f18188S = (C2828tb) listAdapter;
    }

    /* JADX INFO: renamed from: r */
    public final void m10973r() {
        int i;
        C2359jb c2359jb = this.f13237O;
        Drawable background = c2359jb.getBackground();
        C3085zb c3085zb = this.f18191V;
        Rect rect = c3085zb.f20412w;
        if (background != null) {
            background.getPadding(rect);
            boolean z = dt4.f3901a;
            i = c3085zb.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = c3085zb.getPaddingLeft();
        int paddingRight = c3085zb.getPaddingRight();
        int width = c3085zb.getWidth();
        int i2 = c3085zb.f20411v;
        if (i2 == -2) {
            int iM11910a = c3085zb.m11910a(this.f18188S, c2359jb.getBackground());
            int i3 = (c3085zb.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iM11910a > i3) {
                iM11910a = i3;
            }
            m8796q(Math.max(iM11910a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            m8796q((width - paddingLeft) - paddingRight);
        } else {
            m8796q(i2);
        }
        boolean z2 = dt4.f3901a;
        this.f13243f = c3085zb.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f13242e) - this.f18190U) + i : paddingLeft + this.f18190U + i;
    }
}
