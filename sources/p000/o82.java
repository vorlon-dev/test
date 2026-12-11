package p000;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o82 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ p82 f11661a;

    public o82(p82 p82Var) {
        this.f11661a = p82Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        p82 p82Var = this.f11661a;
        l82 l82Var = p82Var.f13229G;
        Handler handler = p82Var.f13233K;
        C2359jb c2359jb = p82Var.f13237O;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && c2359jb != null && c2359jb.isShowing() && x >= 0 && x < c2359jb.getWidth() && y >= 0 && y < c2359jb.getHeight()) {
            handler.postDelayed(l82Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(l82Var);
        return false;
    }
}
