package io.flutter.view;

import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ProgressBarRoleConfigurator extends BaseRoleConfigurator {
    @Override // io.flutter.view.BaseRoleConfigurator
    public void configureRole(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        float f;
        float f2;
        accessibilityNodeInfo.setClassName("android.widget.ProgressBar");
        if (semanticsNode.value != null) {
            String str = semanticsNode.minValue;
            if (str != null) {
                try {
                    f = Float.parseFloat(str);
                } catch (NumberFormatException unused) {
                    f = Float.NEGATIVE_INFINITY;
                }
            } else {
                f = Float.NEGATIVE_INFINITY;
            }
            String str2 = semanticsNode.maxValue;
            if (str2 != null) {
                try {
                    f2 = Float.parseFloat(str2);
                } catch (NumberFormatException unused2) {
                    f2 = Float.POSITIVE_INFINITY;
                }
            } else {
                f2 = Float.POSITIVE_INFINITY;
            }
            try {
                accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, f, f2, Float.parseFloat(semanticsNode.value)));
            } catch (NumberFormatException unused3) {
                if (Build.VERSION.SDK_INT >= 36) {
                    accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(3, 0.0f, 0.0f, 0.0f));
                } else {
                    accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, 0.0f, 0.0f));
                }
            }
        }
    }
}
