package p000;

import java.util.Iterator;
import java.util.Set;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v12 o94[], still in use, count: 1, list:
  (r0v12 o94[]) from 0x0153: CONSTRUCTOR (r0v12 o94[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:340) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class o94 {
    SUBSCRIBED(1),
    NO_PERMISSION(0),
    UNSUBSCRIBE(-2),
    MISSING_JETPACK_LIBRARY(-3),
    MISSING_FIREBASE_FCM_LIBRARY(-4),
    OUTDATED_JETPACK_LIBRARY(-5),
    INVALID_FCM_SENDER_ID(-6),
    OUTDATED_GOOGLE_PLAY_SERVICES_APP(-7),
    FIREBASE_FCM_INIT_ERROR(-8),
    FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE(-9),
    FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER(-11),
    FIREBASE_FCM_ERROR_MISC_EXCEPTION(-12),
    MANUALLY_UNSUBSCRIBED(-22),
    HMS_TOKEN_TIMEOUT(-25),
    HMS_ARGUMENTS_INVALID(-26),
    HMS_API_EXCEPTION_OTHER(-27),
    MISSING_HMS_PUSHKIT_LIBRARY(-28),
    FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED(-29),
    DISABLED_FROM_REST_API(-31),
    FIREBASE_FCM_FID_DEFAULT_APP_MISSING(-32),
    FIREBASE_FCM_FID_REGISTER_API_UNAVAILABLE(-33),
    FIREBASE_FCM_FID_REGISTRATION_FAILED(-34),
    ERROR(9999);

    private static final /* synthetic */ gs0 $ENTRIES;
    public static final C2597a Companion;
    private static final Set<o94> REMOTE_DISABLES;
    private static final Set<o94> RETRYABLE_TOKEN_ERRORS;
    private final int value;

    static {
        o94 o94Var = FIREBASE_FCM_INIT_ERROR;
        o94 o94Var2 = FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE;
        o94 o94Var3 = FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER;
        o94 o94Var4 = FIREBASE_FCM_ERROR_MISC_EXCEPTION;
        o94 o94Var5 = MANUALLY_UNSUBSCRIBED;
        o94 o94Var6 = HMS_TOKEN_TIMEOUT;
        o94 o94Var7 = HMS_API_EXCEPTION_OTHER;
        o94 o94Var8 = FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED;
        o94 o94Var9 = DISABLED_FROM_REST_API;
        o94 o94Var10 = FIREBASE_FCM_FID_REGISTRATION_FAILED;
        $ENTRIES = new hs0(o94VarArr);
        Companion = new C2597a(null);
        RETRYABLE_TOKEN_ERRORS = i15.m4789u(o94Var, o94Var2, o94Var3, o94Var4, o94Var6, o94Var7, o94Var8, o94Var10);
        REMOTE_DISABLES = i15.m4789u(o94Var5, o94Var9);
    }

    private o94(int i) {
        super(str, i);
        this.value = i;
    }

    public static o94 valueOf(String str) {
        return (o94) Enum.valueOf(o94.class, str);
    }

    public static o94[] values() {
        return (o94[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b */
    public final int m8012b() {
        return this.value;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8013c() {
        return RETRYABLE_TOKEN_ERRORS.contains(this);
    }

    /* JADX INFO: renamed from: o94$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2597a {
        public /* synthetic */ C2597a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static o94 m8014a(int i) {
            o94 o94Var;
            o94[] o94VarArrValues = o94.values();
            int length = o94VarArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    o94Var = null;
                    break;
                }
                o94Var = o94VarArrValues[i2];
                if (o94Var.m8012b() == i) {
                    break;
                }
                i2++;
            }
            if (o94Var != null) {
                return o94Var;
            }
            o94 o94Var2 = o94.SUBSCRIBED;
            return i < o94Var2.m8012b() ? o94.ERROR : o94Var2;
        }

        /* JADX INFO: renamed from: b */
        public static o94 m8015b(Integer num) {
            Object next;
            Iterator it = o94.REMOTE_DISABLES.iterator();
            while (it.hasNext()) {
                next = it.next();
                int iM8012b = ((o94) next).m8012b();
                if (num != null && iM8012b == num.intValue()) {
                    return (o94) next;
                }
            }
            next = null;
            return (o94) next;
        }

        private C2597a() {
        }
    }
}
