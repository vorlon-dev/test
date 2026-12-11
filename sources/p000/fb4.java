package p000;

import android.R;
import android.app.Activity;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fb4 {

    /* JADX INFO: renamed from: a */
    public static final fb4 f4931a = new fb4();

    private fb4() {
    }

    /* JADX INFO: renamed from: a */
    public static int[] m3589a(WindowInsets windowInsets, int i) {
        DisplayCutout displayCutout;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            insets.getClass();
            ct4 ct4Var = ct4.f3260a;
            int i3 = insets.top;
            ct4Var.getClass();
            return new int[]{ct4.m2793d(i3), ct4.m2793d(insets.bottom), ct4.m2793d(insets.right), ct4.m2793d(insets.left)};
        }
        int[] iArr = {windowInsets.getStableInsetTop(), windowInsets.getStableInsetBottom(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetLeft()};
        boolean z = (i & 4) != 0;
        boolean z2 = (i & 2) != 0;
        int[] iArrCopyOf = Arrays.copyOf(iArr, 4);
        if (z) {
            iArrCopyOf[0] = 0;
        }
        if (z2) {
            int i4 = iArrCopyOf[3];
            int i5 = iArrCopyOf[2];
            boolean z3 = i4 > i5;
            boolean z4 = i5 > i4;
            iArrCopyOf[1] = 0;
            if (z3) {
                iArrCopyOf[3] = 0;
            }
            if (z4) {
                iArrCopyOf[2] = 0;
            }
        }
        if (i2 >= 28 && (displayCutout = windowInsets.getDisplayCutout()) != null) {
            iArrCopyOf[0] = Math.max(iArrCopyOf[0], displayCutout.getSafeInsetTop());
            iArrCopyOf[1] = Math.max(iArrCopyOf[1], displayCutout.getSafeInsetBottom());
            iArrCopyOf[2] = Math.max(iArrCopyOf[2], displayCutout.getSafeInsetRight());
            iArrCopyOf[3] = Math.max(iArrCopyOf[3], displayCutout.getSafeInsetLeft());
        }
        int length = iArrCopyOf.length;
        int[] iArr2 = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            ct4 ct4Var2 = ct4.f3260a;
            int i7 = iArrCopyOf[i6];
            ct4Var2.getClass();
            iArr2[i6] = ct4.m2793d(i7);
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: b */
    public static int[] m3590b(Activity activity) {
        int iM2793d;
        int iM2793d2;
        DisplayCutout cutout;
        activity.getClass();
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        View viewFindViewById = activity.getWindow().findViewById(R.id.content);
        ct4 ct4Var = ct4.f3260a;
        int top = rect.top - viewFindViewById.getTop();
        ct4Var.getClass();
        int iM2793d3 = ct4.m2793d(top);
        int iM2793d4 = ct4.m2793d(viewFindViewById.getBottom() - rect.bottom);
        if (Build.VERSION.SDK_INT != 29 || (cutout = activity.getWindowManager().getDefaultDisplay().getCutout()) == null) {
            iM2793d = 0;
            iM2793d2 = 0;
        } else {
            iM2793d = ct4.m2793d(cutout.getSafeInsetRight());
            iM2793d2 = ct4.m2793d(cutout.getSafeInsetLeft());
        }
        return new int[]{iM2793d3, iM2793d4, iM2793d, iM2793d2};
    }
}
