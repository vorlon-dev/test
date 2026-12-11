package io.flutter.view;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class RoleConfiguratorFactory {
    private static final AccessibilityNodeConfigurator progressBarConfigurator = new ProgressBarRoleConfigurator();
    private static final AccessibilityNodeConfigurator sliderConfigurator = new SliderRoleConfigurator();
    private static final AccessibilityNodeConfigurator comboBoxConfigurator = new ComboBoxRoleConfigurator();
    private static final AccessibilityNodeConfigurator menuConfigurator = new MenuRoleConfigurator();
    private static final AccessibilityNodeConfigurator listViewConfigurator = new ClassNameRoleConfigurator("android.widget.ListView");
    private static final AccessibilityNodeConfigurator radioGroupConfigurator = new ClassNameRoleConfigurator("android.widget.RadioGroup");
    private static final AccessibilityNodeConfigurator menuItemConfigurator = new ClassNameRoleConfigurator("android.view.MenuItem");
    private static final AccessibilityNodeConfigurator genericConfigurator = new BaseRoleConfigurator();

    /* JADX INFO: renamed from: io.flutter.view.RoleConfiguratorFactory$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C17971 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$view$AccessibilityBridge$Role;

        static {
            int[] iArr = new int[AccessibilityBridge.Role.values().length];
            $SwitchMap$io$flutter$view$AccessibilityBridge$Role = iArr;
            try {
                iArr[AccessibilityBridge.Role.PROGRESS_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$flutter$view$AccessibilityBridge$Role[AccessibilityBridge.Role.SLIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$flutter$view$AccessibilityBridge$Role[AccessibilityBridge.Role.COMBO_BOX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$flutter$view$AccessibilityBridge$Role[AccessibilityBridge.Role.MENU.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$flutter$view$AccessibilityBridge$Role[AccessibilityBridge.Role.LIST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$flutter$view$AccessibilityBridge$Role[AccessibilityBridge.Role.RADIO_GROUP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$flutter$view$AccessibilityBridge$Role[AccessibilityBridge.Role.MENU_ITEM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$flutter$view$AccessibilityBridge$Role[AccessibilityBridge.Role.MENU_ITEM_CHECKBOX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$flutter$view$AccessibilityBridge$Role[AccessibilityBridge.Role.MENU_ITEM_RADIO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$flutter$view$AccessibilityBridge$Role[AccessibilityBridge.Role.NONE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static AccessibilityNodeConfigurator getConfigurator(AccessibilityBridge.Role role) {
        switch (C17971.$SwitchMap$io$flutter$view$AccessibilityBridge$Role[role.ordinal()]) {
            case 1:
                return progressBarConfigurator;
            case 2:
                return sliderConfigurator;
            case 3:
                return comboBoxConfigurator;
            case 4:
                return menuConfigurator;
            case 5:
                return listViewConfigurator;
            case 6:
                return radioGroupConfigurator;
            case 7:
            case 8:
            case 9:
                return menuItemConfigurator;
            default:
                return genericConfigurator;
        }
    }
}
