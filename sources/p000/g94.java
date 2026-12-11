package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 g94[], still in use, count: 1, list:
  (r0v1 g94[]) from 0x00a7: CONSTRUCTOR (r0v1 g94[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:168) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class g94 {
    IOS_PUSH("iOSPush"),
    ANDROID_PUSH("AndroidPush"),
    FIREOS_PUSH("FireOSPush"),
    CHROME_EXTENSION("ChromeExtensionPush"),
    CHROME_PUSH("ChromePush"),
    WINDOWS_PUSH("WindowsPush"),
    SAFARI_PUSH("SafariPush"),
    SAFARI_PUSH_LEGACY("SafariLegacyPush"),
    FIREFOX_PUSH("FirefoxPush"),
    MACOS_PUSH("macOSPush"),
    EMAIL("Email"),
    HUAWEI_PUSH("HuaweiPush"),
    SMS("SMS");

    private static final /* synthetic */ gs0 $ENTRIES;
    public static final C1472a Companion = new C1472a(null);
    private final String value;

    static {
        $ENTRIES = new hs0(new g94[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12});
    }

    private g94(String str) {
        super(str, i);
        this.value = str;
    }

    public static g94 valueOf(String str) {
        return (g94) Enum.valueOf(g94.class, str);
    }

    public static g94[] values() {
        return (g94[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m4080a() {
        return this.value;
    }

    /* JADX INFO: renamed from: g94$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1472a {
        public /* synthetic */ C1472a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static g94 m4081a(vk1 vk1Var) {
            vk1Var.getClass();
            int i = f94.f4906a[vk1Var.ordinal()];
            if (i == 1) {
                return g94.ANDROID_PUSH;
            }
            if (i == 2) {
                return g94.FIREOS_PUSH;
            }
            if (i == 3) {
                return g94.HUAWEI_PUSH;
            }
            C0522cg.m1945e();
            return null;
        }

        private C1472a() {
        }
    }
}
