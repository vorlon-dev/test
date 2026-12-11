package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: nb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2558nb extends SeekBar {

    /* JADX INFO: renamed from: a */
    public final C2599ob f11076a;

    public C2558nb(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C1261R.attr.seekBarStyle);
        zc4.m11955a(this, getContext());
        C2599ob c2599ob = new C2599ob(this);
        this.f11076a = c2599ob;
        c2599ob.mo1562r(attributeSet, C1261R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C2599ob c2599ob = this.f11076a;
        C2558nb c2558nb = c2599ob.f11699f;
        Drawable drawable = c2599ob.f11700v;
        if (drawable != null && drawable.isStateful() && drawable.setState(c2558nb.getDrawableState())) {
            c2558nb.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f11076a.f11700v;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f11076a.m8024Y(canvas);
    }
}
