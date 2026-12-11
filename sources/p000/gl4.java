package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gl4 {

    /* JADX INFO: renamed from: a */
    public final String f6014a;

    /* JADX INFO: renamed from: b */
    public final EnumC1486a f6015b;

    /* JADX INFO: renamed from: c */
    public final String f6016c;

    /* JADX INFO: renamed from: d */
    public final EnumC1487b f6017d;

    /* JADX INFO: renamed from: e */
    public final Object f6018e;

    public gl4(JSONObject jSONObject) throws JSONException {
        EnumC1486a enumC1486a;
        jSONObject.getClass();
        String string = jSONObject.getString(TtmlNode.ATTR_ID);
        string.getClass();
        this.f6014a = string;
        EnumC1486a.a aVar = EnumC1486a.Companion;
        String string2 = jSONObject.getString("kind");
        aVar.getClass();
        EnumC1486a[] enumC1486aArrValues = EnumC1486a.values();
        int length = enumC1486aArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC1486a = EnumC1486a.UNKNOWN;
                break;
            }
            enumC1486a = enumC1486aArrValues[i];
            if (v74.m10599M0(enumC1486a.value, string2, true)) {
                break;
            } else {
                i++;
            }
        }
        this.f6015b = enumC1486a;
        this.f6016c = jSONObject.optString("property", null);
        EnumC1487b.a aVar2 = EnumC1487b.Companion;
        String string3 = jSONObject.getString("operator");
        aVar2.getClass();
        for (EnumC1487b enumC1487b : EnumC1487b.values()) {
            if (v74.m10599M0(enumC1487b.text, string3, true)) {
                this.f6017d = enumC1487b;
                this.f6018e = jSONObject.opt("value");
            }
        }
        enumC1487b = EnumC1487b.EQUAL_TO;
        this.f6017d = enumC1487b;
        this.f6018e = jSONObject.opt("value");
    }

    public final String toString() {
        return "Trigger{triggerId='" + this.f6014a + "', kind=" + this.f6015b + ", property='" + this.f6016c + "', operatorType=" + this.f6017d + ", value=" + this.f6018e + '}';
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gl4$a[], still in use, count: 1, list:
  (r0v1 gl4$a[]) from 0x0038: CONSTRUCTOR (r0v1 gl4$a[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
    /* JADX INFO: renamed from: gl4$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class EnumC1486a {
        TIME_SINCE_LAST_IN_APP("min_time_since"),
        SESSION_TIME("session_time"),
        CUSTOM("custom"),
        UNKNOWN("unknown");

        private static final /* synthetic */ gs0 $ENTRIES;
        public static final a Companion = new a(null);
        private final String value;

        static {
            $ENTRIES = new hs0(new EnumC1486a[]{r0, r1, r2, r3});
        }

        private EnumC1486a(String str) {
            super(str, i);
            this.value = str;
        }

        public static EnumC1486a valueOf(String str) {
            return (EnumC1486a) Enum.valueOf(EnumC1486a.class, str);
        }

        public static EnumC1486a[] values() {
            return (EnumC1486a[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.value;
        }

        /* JADX INFO: renamed from: gl4$a$a */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class a {
            public /* synthetic */ a(si0 si0Var) {
                this();
            }

            private a() {
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gl4$b[], still in use, count: 1, list:
  (r0v1 gl4$b[]) from 0x0075: CONSTRUCTOR (r0v1 gl4$b[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:118) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
    /* JADX INFO: renamed from: gl4$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class EnumC1487b {
        GREATER_THAN("greater"),
        LESS_THAN("less"),
        EQUAL_TO("equal"),
        NOT_EQUAL_TO("not_equal"),
        LESS_THAN_OR_EQUAL_TO("less_or_equal"),
        GREATER_THAN_OR_EQUAL_TO("greater_or_equal"),
        EXISTS("exists"),
        NOT_EXISTS("not_exists"),
        CONTAINS("in");

        private static final /* synthetic */ gs0 $ENTRIES;
        public static final a Companion = new a(null);
        private final String text;

        static {
            $ENTRIES = new hs0(new EnumC1487b[]{r0, r1, r2, r3, r4, r5, r6, r7, r8});
        }

        private EnumC1487b(String str) {
            super(str, i);
            this.text = str;
        }

        public static EnumC1487b valueOf(String str) {
            return (EnumC1487b) Enum.valueOf(EnumC1487b.class, str);
        }

        public static EnumC1487b[] values() {
            return (EnumC1487b[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.text;
        }

        /* JADX INFO: renamed from: gl4$b$a */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class a {
            public /* synthetic */ a(si0 si0Var) {
                this();
            }

            private a() {
            }
        }
    }
}
