package p000;

import android.animation.ValueAnimator;
import android.view.View;
import com.zen.music.zenmusic.liquid.LiquidGlassBackdropView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w72 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18126a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f18127b;

    public /* synthetic */ w72(View view, int i) {
        this.f18126a = i;
        this.f18127b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f18126a;
        View view = this.f18127b;
        switch (i) {
            case 0:
                LiquidGlassBackdropView.startAnim$lambda$0$0((LiquidGlassBackdropView) view, valueAnimator);
                break;
            default:
                n33 n33Var = n33.f10950a;
                view.getClass();
                valueAnimator.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                view.setBackgroundColor(((Integer) animatedValue).intValue());
                break;
        }
    }
}
