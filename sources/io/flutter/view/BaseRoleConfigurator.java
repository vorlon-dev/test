package io.flutter.view;

import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.firebase.firestore.FirebaseFirestoreSettings;
import java.util.List;
import p000.AbstractC1538ho;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class BaseRoleConfigurator implements AccessibilityNodeConfigurator {
    private static final String TAG = "BaseRoleConfigurator";

    private void configureButton(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (semanticsNode.shouldBeTreatedAsButton()) {
            accessibilityNodeInfo.setClassName("android.widget.Button");
        }
    }

    private void configureCheckable(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        boolean zHasFlag = semanticsNode.hasFlag(AccessibilityBridge.Flag.HAS_CHECKED_STATE);
        boolean zHasFlag2 = semanticsNode.hasFlag(AccessibilityBridge.Flag.HAS_TOGGLED_STATE);
        accessibilityNodeInfo.setCheckable(zHasFlag || zHasFlag2);
        if (zHasFlag) {
            if (semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_IN_MUTUALLY_EXCLUSIVE_GROUP)) {
                accessibilityNodeInfo.setClassName("android.widget.RadioButton");
            } else {
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
            setChecked(accessibilityNodeInfo, semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_CHECKED), semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_CHECK_STATE_MIXED));
            return;
        }
        if (zHasFlag2) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            setChecked(accessibilityNodeInfo, semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_TOGGLED), false);
        }
    }

    private void configureClipboard(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (semanticsNode.hasAction(AccessibilityBridge.Action.SET_SELECTION)) {
            accessibilityNodeInfo.addAction(131072);
        }
        if (semanticsNode.hasAction(AccessibilityBridge.Action.COPY)) {
            accessibilityNodeInfo.addAction(16384);
        }
        if (semanticsNode.hasAction(AccessibilityBridge.Action.CUT)) {
            accessibilityNodeInfo.addAction(65536);
        }
        if (semanticsNode.hasAction(AccessibilityBridge.Action.PASTE)) {
            accessibilityNodeInfo.addAction(32768);
        }
        if (semanticsNode.hasAction(AccessibilityBridge.Action.SET_TEXT)) {
            accessibilityNodeInfo.addAction(2097152);
        }
    }

    private void configureCollection(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (semanticsNode.accessibilityBridge.shouldSetCollectionInfo(semanticsNode)) {
            if (semanticsNode.hasAction(AccessibilityBridge.Action.SCROLL_LEFT) || semanticsNode.hasAction(AccessibilityBridge.Action.SCROLL_RIGHT)) {
                if (Build.VERSION.SDK_INT < 33) {
                    accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, semanticsNode.scrollChildren, false));
                    return;
                } else {
                    accessibilityNodeInfo.setCollectionInfo(AbstractC1538ho.m4534c(semanticsNode.scrollChildren));
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 33) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(semanticsNode.scrollChildren, 1, false));
            } else {
                accessibilityNodeInfo.setCollectionInfo(AbstractC1538ho.m4532a(semanticsNode.scrollChildren));
            }
        }
    }

    private void configureCollectionItem(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (semanticsNode.accessibilityBridge.shouldSetCollectionItemInfo(semanticsNode)) {
            AccessibilityBridge.SemanticsNode semanticsNode2 = semanticsNode.parent;
            List<AccessibilityBridge.SemanticsNode> list = semanticsNode2.childrenInTraversalOrder;
            boolean z = (semanticsNode2.hasAction(AccessibilityBridge.Action.SCROLL_LEFT) || semanticsNode2.hasAction(AccessibilityBridge.Action.SCROLL_RIGHT)) ? false : true;
            int iIndexOf = list.indexOf(semanticsNode);
            if (z) {
                if (Build.VERSION.SDK_INT < 33) {
                    accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(iIndexOf, 1, 0, 1, semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_HEADER)));
                    return;
                } else {
                    accessibilityNodeInfo.setCollectionItemInfo(AbstractC1538ho.m4533b(iIndexOf, semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_HEADER)));
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 33) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, iIndexOf, 1, semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_HEADER)));
            } else {
                accessibilityNodeInfo.setCollectionItemInfo(AbstractC1538ho.m4535d(iIndexOf, semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_HEADER)));
            }
        }
    }

    private void configureCustomActions(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        List<AccessibilityBridge.CustomAccessibilityAction> list = semanticsNode.customAccessibilityActions;
        if (list != null) {
            for (AccessibilityBridge.CustomAccessibilityAction customAccessibilityAction : list) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(customAccessibilityAction.resourceId, customAccessibilityAction.label));
            }
        }
    }

    private void configureDismissable(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (semanticsNode.hasAction(AccessibilityBridge.Action.DISMISS)) {
            accessibilityNodeInfo.setDismissable(true);
            accessibilityNodeInfo.addAction(1048576);
        }
    }

    private void configureExpanded(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (Build.VERSION.SDK_INT < 36 || !semanticsNode.hasFlag(AccessibilityBridge.Flag.HAS_EXPANDED_STATE)) {
            return;
        }
        accessibilityNodeInfo.setExpandedState(semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_EXPANDED) ? 3 : 1);
        if (semanticsNode.hasAction(AccessibilityBridge.Action.EXPAND)) {
            accessibilityNodeInfo.addAction(FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW);
        }
        if (semanticsNode.hasAction(AccessibilityBridge.Action.COLLAPSE)) {
            accessibilityNodeInfo.addAction(524288);
        }
    }

    private void configureFocusable(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        accessibilityNodeInfo.setFocusable(semanticsNode.isFocusable());
        AccessibilityBridge.SemanticsNode semanticsNode2 = semanticsNode.accessibilityBridge.inputFocusedSemanticsNode;
        if (semanticsNode2 != null) {
            accessibilityNodeInfo.setFocused(semanticsNode2.f7385id == semanticsNode.f7385id);
        }
        AccessibilityBridge.SemanticsNode semanticsNode3 = semanticsNode.accessibilityBridge.accessibilityFocusedSemanticsNode;
        if (semanticsNode3 != null) {
            accessibilityNodeInfo.setAccessibilityFocused(semanticsNode3.f7385id == semanticsNode.f7385id);
        }
        AccessibilityBridge.SemanticsNode semanticsNode4 = semanticsNode.accessibilityBridge.accessibilityFocusedSemanticsNode;
        if (semanticsNode4 == null || semanticsNode4.f7385id != semanticsNode.f7385id) {
            accessibilityNodeInfo.addAction(64);
        } else {
            accessibilityNodeInfo.addAction(128);
        }
    }

    private void configureHeading(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            accessibilityNodeInfo.setHeading(semanticsNode.headingLevel > 0);
        }
    }

    private void configureImage(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_IMAGE)) {
            accessibilityNodeInfo.setClassName("android.widget.ImageView");
        }
    }

    private void configureLabelAndValue(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        String str;
        if (semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_TEXT_FIELD)) {
            accessibilityNodeInfo.setText(semanticsNode.getValue());
            if (Build.VERSION.SDK_INT >= 28) {
                accessibilityNodeInfo.setHintText(semanticsNode.getTextFieldHint());
            }
        } else if (!semanticsNode.hasFlag(AccessibilityBridge.Flag.SCOPES_ROUTE)) {
            CharSequence valueLabelHint = semanticsNode.getValueLabelHint();
            if (Build.VERSION.SDK_INT < 28 && semanticsNode.tooltip != null) {
                if (valueLabelHint == null) {
                    valueLabelHint = "";
                }
                valueLabelHint = ((Object) valueLabelHint) + "\n" + semanticsNode.tooltip;
            }
            if (valueLabelHint != null) {
                accessibilityNodeInfo.setContentDescription(valueLabelHint);
            }
        }
        if (Build.VERSION.SDK_INT < 28 || (str = semanticsNode.tooltip) == null) {
            return;
        }
        accessibilityNodeInfo.setTooltipText(str);
        if (semanticsNode.getValueLabelHint() == null) {
            accessibilityNodeInfo.setContentDescription(semanticsNode.tooltip);
        }
    }

    private void configureLiveRegion(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_LIVE_REGION)) {
            accessibilityNodeInfo.setLiveRegion(1);
        }
    }

    private void configureScrollable(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        AccessibilityBridge.Action action = AccessibilityBridge.Action.SCROLL_LEFT;
        if (semanticsNode.hasAction(action) || semanticsNode.hasAction(AccessibilityBridge.Action.SCROLL_UP) || semanticsNode.hasAction(AccessibilityBridge.Action.SCROLL_RIGHT) || semanticsNode.hasAction(AccessibilityBridge.Action.SCROLL_DOWN)) {
            accessibilityNodeInfo.setScrollable(true);
            if (semanticsNode.hasFlag(AccessibilityBridge.Flag.HAS_IMPLICIT_SCROLLING)) {
                if (semanticsNode.hasAction(action) || semanticsNode.hasAction(AccessibilityBridge.Action.SCROLL_RIGHT)) {
                    accessibilityNodeInfo.setClassName("android.widget.HorizontalScrollView");
                } else {
                    accessibilityNodeInfo.setClassName("android.widget.ScrollView");
                }
            }
        }
        if (semanticsNode.hasAction(action) || semanticsNode.hasAction(AccessibilityBridge.Action.SCROLL_UP)) {
            accessibilityNodeInfo.addAction(4096);
        }
        if (semanticsNode.hasAction(AccessibilityBridge.Action.SCROLL_RIGHT) || semanticsNode.hasAction(AccessibilityBridge.Action.SCROLL_DOWN)) {
            accessibilityNodeInfo.addAction(8192);
        }
    }

    private void configureSelectable(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        accessibilityNodeInfo.setSelected(semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_SELECTED));
    }

    private void configureSlider(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (!semanticsNode.hasAction(AccessibilityBridge.Action.TAP) && semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_SLIDER)) {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.setClickable(true);
        }
        AccessibilityBridge.Action action = AccessibilityBridge.Action.INCREASE;
        if (semanticsNode.hasAction(action) || semanticsNode.hasAction(AccessibilityBridge.Action.DECREASE)) {
            accessibilityNodeInfo.setClassName("android.widget.SeekBar");
            if (semanticsNode.hasAction(action)) {
                accessibilityNodeInfo.addAction(4096);
            }
            if (semanticsNode.hasAction(AccessibilityBridge.Action.DECREASE)) {
                accessibilityNodeInfo.addAction(8192);
            }
        }
    }

    private void configureTappable(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        if (semanticsNode.hasAction(AccessibilityBridge.Action.TAP)) {
            if (semanticsNode.onTapOverride != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, semanticsNode.onTapOverride.hint));
                accessibilityNodeInfo.setClickable(true);
            } else {
                accessibilityNodeInfo.addAction(16);
                accessibilityNodeInfo.setClickable(true);
            }
        }
        if (semanticsNode.hasAction(AccessibilityBridge.Action.LONG_PRESS)) {
            if (semanticsNode.onLongPressOverride != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, semanticsNode.onLongPressOverride.hint));
                accessibilityNodeInfo.setLongClickable(true);
            } else {
                accessibilityNodeInfo.addAction(32);
                accessibilityNodeInfo.setLongClickable(true);
            }
        }
    }

    private void configureTextField(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        int i;
        int i2;
        if (semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_TEXT_FIELD)) {
            accessibilityNodeInfo.setPassword(semanticsNode.hasFlag(AccessibilityBridge.Flag.IS_OBSCURED));
            AccessibilityBridge.Flag flag = AccessibilityBridge.Flag.IS_READ_ONLY;
            if (!semanticsNode.hasFlag(flag)) {
                accessibilityNodeInfo.setClassName("android.widget.EditText");
            }
            int i3 = 1;
            accessibilityNodeInfo.setEditable(!semanticsNode.hasFlag(flag));
            int i4 = semanticsNode.textSelectionBase;
            if (i4 != -1 && (i2 = semanticsNode.textSelectionExtent) != -1) {
                accessibilityNodeInfo.setTextSelection(i4, i2);
            }
            AccessibilityBridge.SemanticsNode semanticsNode2 = semanticsNode.accessibilityBridge.accessibilityFocusedSemanticsNode;
            if (semanticsNode2 != null && semanticsNode2.f7385id == semanticsNode.f7385id) {
                accessibilityNodeInfo.setLiveRegion(1);
            }
            if (semanticsNode.hasAction(AccessibilityBridge.Action.MOVE_CURSOR_FORWARD_BY_CHARACTER)) {
                accessibilityNodeInfo.addAction(256);
                i = 1;
            } else {
                i = 0;
            }
            if (semanticsNode.hasAction(AccessibilityBridge.Action.MOVE_CURSOR_BACKWARD_BY_CHARACTER)) {
                accessibilityNodeInfo.addAction(512);
            } else {
                i3 = i;
            }
            if (semanticsNode.hasAction(AccessibilityBridge.Action.MOVE_CURSOR_FORWARD_BY_WORD)) {
                accessibilityNodeInfo.addAction(256);
                i3 |= 2;
            }
            if (semanticsNode.hasAction(AccessibilityBridge.Action.MOVE_CURSOR_BACKWARD_BY_WORD)) {
                accessibilityNodeInfo.addAction(512);
                i3 |= 2;
            }
            accessibilityNodeInfo.setMovementGranularities(i3);
            if (semanticsNode.maxValueLength >= 0) {
                String str = semanticsNode.value;
                accessibilityNodeInfo.setMaxTextLength(((str != null ? str.length() : 0) - semanticsNode.currentValueLength) + semanticsNode.maxValueLength);
            }
        }
    }

    private void setChecked(AccessibilityNodeInfo accessibilityNodeInfo, boolean z, boolean z2) {
        int i;
        if (Build.VERSION.SDK_INT < 36) {
            accessibilityNodeInfo.setChecked(z);
            return;
        }
        if (z2) {
            i = 2;
        } else {
            i = z ? 1 : 0;
        }
        accessibilityNodeInfo.setChecked(i);
    }

    @Override // io.flutter.view.AccessibilityNodeConfigurator
    public final void configure(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
        configureFocusable(accessibilityNodeInfo, semanticsNode);
        configureClipboard(accessibilityNodeInfo, semanticsNode);
        configureDismissable(accessibilityNodeInfo, semanticsNode);
        configureTappable(accessibilityNodeInfo, semanticsNode);
        configureLiveRegion(accessibilityNodeInfo, semanticsNode);
        configureSelectable(accessibilityNodeInfo, semanticsNode);
        configureHeading(accessibilityNodeInfo, semanticsNode);
        configureCustomActions(accessibilityNodeInfo, semanticsNode);
        configureTextField(accessibilityNodeInfo, semanticsNode);
        configureButton(accessibilityNodeInfo, semanticsNode);
        configureImage(accessibilityNodeInfo, semanticsNode);
        configureSlider(accessibilityNodeInfo, semanticsNode);
        configureScrollable(accessibilityNodeInfo, semanticsNode);
        configureCollection(accessibilityNodeInfo, semanticsNode);
        configureCollectionItem(accessibilityNodeInfo, semanticsNode);
        configureLabelAndValue(accessibilityNodeInfo, semanticsNode);
        configureCheckable(accessibilityNodeInfo, semanticsNode);
        configureExpanded(accessibilityNodeInfo, semanticsNode);
        configureRole(accessibilityNodeInfo, semanticsNode);
    }

    public void configureRole(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityBridge.SemanticsNode semanticsNode) {
    }
}
