package io.ktor.websocket;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC1340e1;
import p000.AbstractC2606oe;
import p000.C0455b1;
import p000.ba0;
import p000.gs0;
import p000.j10;
import p000.jh2;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CloseReason {
    private final short code;
    private final String message;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CloseReason(Codes codes, String str) {
        this(codes.getCode(), str);
        codes.getClass();
        str.getClass();
    }

    public static /* synthetic */ CloseReason copy$default(CloseReason closeReason, short s, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            s = closeReason.code;
        }
        if ((i & 2) != 0) {
            str = closeReason.message;
        }
        return closeReason.copy(s, str);
    }

    public final short component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final CloseReason copy(short s, String str) {
        str.getClass();
        return new CloseReason(s, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloseReason)) {
            return false;
        }
        CloseReason closeReason = (CloseReason) obj;
        return this.code == closeReason.code && nz1.m7903b(this.message, closeReason.message);
    }

    public final short getCode() {
        return this.code;
    }

    public final Codes getKnownReason() {
        return Codes.Companion.byCode(this.code);
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return this.message.hashCode() + (Short.hashCode(this.code) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloseReason(reason=");
        Object knownReason = getKnownReason();
        if (knownReason == null) {
            knownReason = Short.valueOf(this.code);
        }
        sb.append(knownReason);
        sb.append(", message=");
        return ba0.m1379r(sb, this.message, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum Codes {
        NORMAL(1000),
        GOING_AWAY(1001),
        PROTOCOL_ERROR(1002),
        CANNOT_ACCEPT(1003),
        CLOSED_ABNORMALLY(1006),
        NOT_CONSISTENT(1007),
        VIOLATED_POLICY(1008),
        TOO_BIG(1009),
        NO_EXTENSION(1010),
        INTERNAL_ERROR(1011),
        SERVICE_RESTART(1012),
        TRY_AGAIN_LATER(1013);

        public static final Codes UNEXPECTED_CONDITION;
        private static final Map<Short, Codes> byCodeMap;
        private final short code;
        private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
        public static final Companion Companion = new Companion(null);

        static {
            int i = 0;
            List entries = getEntries();
            int iM6505K = jh2.m6505K(j10.m6215t0(entries, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM6505K < 16 ? 16 : iM6505K);
            C0455b1 c0455b1 = new C0455b1((AbstractC1340e1) entries, i);
            while (c0455b1.hasNext()) {
                Object next = c0455b1.next();
                linkedHashMap.put(Short.valueOf(((Codes) next).code), next);
            }
            byCodeMap = linkedHashMap;
            UNEXPECTED_CONDITION = INTERNAL_ERROR;
        }

        Codes(short s) {
            this.code = s;
        }

        public static gs0 getEntries() {
            return $ENTRIES;
        }

        public final short getCode() {
            return this.code;
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Companion {
            public /* synthetic */ Companion(si0 si0Var) {
                this();
            }

            public final Codes byCode(short s) {
                return (Codes) Codes.byCodeMap.get(Short.valueOf(s));
            }

            private Companion() {
            }

            public static /* synthetic */ void getUNEXPECTED_CONDITION$annotations() {
            }
        }
    }

    public CloseReason(short s, String str) {
        str.getClass();
        this.code = s;
        this.message = str;
    }
}
