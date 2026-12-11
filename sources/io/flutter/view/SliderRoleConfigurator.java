package io.flutter.view;

import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class SliderRoleConfigurator extends BaseRoleConfigurator {
    @Override // io.flutter.view.BaseRoleConfigurator
    public void configureRole(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        float f;
        float f2;
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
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
                String strSubstring = semanticsNode.value;
                boolean z = strSubstring != null && strSubstring.endsWith("%");
                if (z) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                }
                float fM7625a = Float.parseFloat(strSubstring);
                if (z && f2 != Float.POSITIVE_INFINITY && f != Float.NEGATIVE_INFINITY) {
                    fM7625a = n32.m7625a(f2, f, fM7625a / 100.0f, f);
                }
                accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, f, f2, fM7625a));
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
