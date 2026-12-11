package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.ArrayList;

/* JADX INFO: renamed from: z4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3073z4 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20289a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20290b;

    public /* synthetic */ C3073z4(Object obj, int i) {
        this.f20289a = i;
        this.f20290b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f20289a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f20290b;
                actionBarOverlayLayout.f528L = null;
                actionBarOverlayLayout.f543y = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f20289a;
        Object obj = this.f20290b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.f528L = null;
                actionBarOverlayLayout.f543y = false;
                break;
            case 1:
                C1380e9 c1380e9 = (C1380e9) obj;
                ArrayList arrayList = new ArrayList(c1380e9.f4156e);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ColorStateList colorStateList = ((yh2) arrayList.get(i2)).f19677b.f350D;
                    if (colorStateList != null) {
                        c1380e9.setTintList(colorStateList);
                    }
                }
                break;
            default:
                ((nk4) obj).m7781n();
                animator.removeListener(this);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f20289a) {
            case 1:
                C1380e9 c1380e9 = (C1380e9) this.f20290b;
                ArrayList arrayList = new ArrayList(c1380e9.f4156e);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ai2 ai2Var = ((yh2) arrayList.get(i)).f19677b;
                    ColorStateList colorStateList = ai2Var.f350D;
                    if (colorStateList != null) {
                        c1380e9.setTint(colorStateList.getColorForState(ai2Var.f354H, colorStateList.getDefaultColor()));
                    }
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
