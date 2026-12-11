package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: lb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2454lb extends RatingBar {

    /* JADX INFO: renamed from: a */
    public final bm0 f9762a;

    public C2454lb(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C1261R.attr.ratingBarStyle);
        zc4.m11955a(this, getContext());
        bm0 bm0Var = new bm0(this);
        this.f9762a = bm0Var;
        bm0Var.mo1562r(attributeSet, C1261R.attr.ratingBarStyle);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmap = (Bitmap) this.f9762a.f1637c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
