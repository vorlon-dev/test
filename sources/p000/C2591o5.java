package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: o5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2591o5 extends C1516hb implements InterfaceC2690q5 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2643p5 f11599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2591o5(C2643p5 c2643p5, Context context) {
        super(context, null, C1261R.attr.actionOverflowButtonStyle);
        this.f11599d = c2643p5;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        w95.m10960v(this, getContentDescription());
        setOnTouchListener(new C2401k5(this, this));
    }

    @Override // p000.InterfaceC2690q5
    /* JADX INFO: renamed from: b */
    public final boolean mo434b() {
        return false;
    }

    @Override // p000.InterfaceC2690q5
    /* JADX INFO: renamed from: c */
    public final boolean mo435c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f11599d.m8739l();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
