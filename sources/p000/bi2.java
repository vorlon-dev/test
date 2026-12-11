package p000;

import android.R;
import android.content.res.ColorStateList;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bi2 extends C2407kb {

    /* JADX INFO: renamed from: v */
    public static final int[][] f1557v = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e */
    public ColorStateList f1558e;

    /* JADX INFO: renamed from: f */
    public boolean f1559f;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f1558e == null) {
            int iM10185m = tx3.m10185m(this, C1261R.attr.colorControlActivated);
            int iM10185m2 = tx3.m10185m(this, C1261R.attr.colorOnSurface);
            int iM10185m3 = tx3.m10185m(this, C1261R.attr.colorSurface);
            this.f1558e = new ColorStateList(f1557v, new int[]{tx3.m10189q(iM10185m3, iM10185m, 1.0f), tx3.m10189q(iM10185m3, iM10185m2, 0.54f), tx3.m10189q(iM10185m3, iM10185m2, 0.38f), tx3.m10189q(iM10185m3, iM10185m2, 0.38f)});
        }
        return this.f1558e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f1559f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f1559f = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
