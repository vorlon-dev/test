package p000;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fu3 {

    /* JADX INFO: renamed from: a */
    public final eu3 f5409a;

    public fu3(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f5409a = new du3(nestedScrollView);
        } else {
            this.f5409a = new xp0(27);
        }
    }
}
