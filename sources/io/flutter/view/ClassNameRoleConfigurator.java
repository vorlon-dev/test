package io.flutter.view;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ClassNameRoleConfigurator extends BaseRoleConfigurator {
    private final String className;

    public ClassNameRoleConfigurator(String str) {
        this.className = str;
    }

    @Override // io.flutter.view.BaseRoleConfigurator
    public void configureRole(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        accessibilityNodeInfo.setClassName(this.className);
    }
}
