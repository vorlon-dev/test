package p000;

import java.util.LinkedHashSet;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SDK_IDENTITY_VERIFICATION' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uw0 {
    private static final /* synthetic */ gs0 $ENTRIES;
    private static final /* synthetic */ uw0[] $VALUES;
    public static final uw0 SDK_CUSTOM_LOGGING;
    public static final uw0 SDK_DEVICE_GESTURE_DISABLED;
    public static final uw0 SDK_DISPATCHER_BOOTSTRAP;
    public static final uw0 SDK_EVENT_DEVICE_GESTURE;
    public static final uw0 SDK_IDENTITY_VERIFICATION;
    private final tw0 activationMode;
    private final String key;

    static {
        tw0 tw0Var = tw0.IMMEDIATE;
        uw0 uw0Var = new uw0("SDK_IDENTITY_VERIFICATION", 0, "sdk_identity_verification", tw0Var);
        SDK_IDENTITY_VERIFICATION = uw0Var;
        tw0 tw0Var2 = tw0.APP_STARTUP;
        uw0 uw0Var2 = new uw0("SDK_CUSTOM_LOGGING", 1, "sdk_custom_logging", tw0Var2);
        SDK_CUSTOM_LOGGING = uw0Var2;
        uw0 uw0Var3 = new uw0("SDK_EVENT_DEVICE_GESTURE", 2, "sdk_event_device_gesture", tw0Var);
        SDK_EVENT_DEVICE_GESTURE = uw0Var3;
        uw0 uw0Var4 = new uw0("SDK_DEVICE_GESTURE_DISABLED", 3, "sdk_device_gesture_disabled", tw0Var);
        SDK_DEVICE_GESTURE_DISABLED = uw0Var4;
        uw0 uw0Var5 = new uw0("SDK_DISPATCHER_BOOTSTRAP", 4, "sdk_dispatcher_bootstrap", tw0Var2);
        SDK_DISPATCHER_BOOTSTRAP = uw0Var5;
        uw0[] uw0VarArr = {uw0Var, uw0Var2, uw0Var3, uw0Var4, uw0Var5};
        $VALUES = uw0VarArr;
        $ENTRIES = new hs0(uw0VarArr);
    }

    private uw0(String str, int i, String str2, tw0 tw0Var) {
        super(str, i);
        this.key = str2;
        this.activationMode = tw0Var;
    }

    /* JADX INFO: renamed from: b */
    public static gs0 m10515b() {
        return $ENTRIES;
    }

    public static uw0 valueOf(String str) {
        return (uw0) Enum.valueOf(uw0.class, str);
    }

    public static uw0[] values() {
        return (uw0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final tw0 m10516a() {
        return this.activationMode;
    }

    /* JADX INFO: renamed from: c */
    public final String m10517c() {
        return this.key;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10518d(LinkedHashSet linkedHashSet) {
        return linkedHashSet.contains(this.key);
    }
}
