package p000;

import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;

/* JADX INFO: renamed from: w2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2942w2 {
    /* JADX INFO: renamed from: a */
    public static final void m10818a(View view, View view2) {
        if (view2 == view) {
            return;
        }
        if (Build.VERSION.SDK_INT < 30) {
            view2.setSystemUiVisibility((view.getSystemUiVisibility() & 14359) | (view2.getSystemUiVisibility() & (-14360)));
            return;
        }
        WindowInsetsController windowInsetsController = view2.getWindowInsetsController();
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (windowInsetsController == null || rootWindowInsets == null) {
            return;
        }
        int[] iArr = {WindowInsets.Type.statusBars(), WindowInsets.Type.navigationBars()};
        for (int i = 0; i < 2; i++) {
            int i2 = iArr[i];
            if (rootWindowInsets.isVisible(i2)) {
                windowInsetsController.show(i2);
            } else {
                windowInsetsController.hide(i2);
            }
        }
        WindowInsetsController windowInsetsController2 = view.getWindowInsetsController();
        if (windowInsetsController2 == null) {
            return;
        }
        windowInsetsController.setSystemBarsBehavior(windowInsetsController2.getSystemBarsBehavior());
        windowInsetsController.setSystemBarsAppearance(windowInsetsController2.getSystemBarsAppearance(), 24);
    }

    /* JADX INFO: renamed from: b */
    public static Icon m10819b(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    /* JADX INFO: renamed from: c */
    public static void m10820c(int i) {
        SdkExtensions.getExtensionVersion(i);
    }

    /* JADX INFO: renamed from: d */
    public static CharSequence m10821d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    /* JADX INFO: renamed from: e */
    public static void m10822e(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-257) : systemUiVisibility | 256);
        window.setDecorFitsSystemWindows(z);
    }

    /* JADX INFO: renamed from: f */
    public static void m10823f(Window window, boolean z) {
        window.setDecorFitsSystemWindows(z);
    }

    /* JADX INFO: renamed from: g */
    public static void m10824g(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }

    /* JADX INFO: renamed from: h */
    public static void m10825h(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
