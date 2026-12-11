package io.ktor.network.sockets;

import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeOfService {
    private final byte value;
    public static final Companion Companion = new Companion(null);
    private static final byte UNDEFINED = m12221constructorimpl((byte) 0);
    private static final byte IPTOS_LOWCOST = m12221constructorimpl((byte) 2);
    private static final byte IPTOS_RELIABILITY = m12221constructorimpl((byte) 4);
    private static final byte IPTOS_THROUGHPUT = m12221constructorimpl((byte) 8);
    private static final byte IPTOS_LOWDELAY = m12221constructorimpl((byte) 16);

    private /* synthetic */ TypeOfService(byte b) {
        this.value = b;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TypeOfService m12220boximpl(byte b) {
        return new TypeOfService(b);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte m12222constructorimpl(int i) {
        return m12221constructorimpl((byte) i);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m12223equalsimpl(byte b, Object obj) {
        return (obj instanceof TypeOfService) && b == ((TypeOfService) obj).m12229unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m12224equalsimpl0(byte b, byte b2) {
        return b == b2;
    }

    /* JADX INFO: renamed from: getIntValue-impl, reason: not valid java name */
    public static final int m12225getIntValueimpl(byte b) {
        return b & 255;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m12226hashCodeimpl(byte b) {
        return Byte.hashCode(b);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m12227toStringimpl(byte b) {
        return "TypeOfService(value=" + ((Object) String.valueOf(b & 255)) + ')';
    }

    public boolean equals(Object obj) {
        return m12223equalsimpl(this.value, obj);
    }

    /* JADX INFO: renamed from: getValue-w2LRezQ, reason: not valid java name */
    public final byte m12228getValuew2LRezQ() {
        return this.value;
    }

    public int hashCode() {
        return m12226hashCodeimpl(this.value);
    }

    public String toString() {
        return m12227toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ byte m12229unboximpl() {
        return this.value;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: getIPTOS_LOWCOST-zieKYfw, reason: not valid java name */
        public final byte m12230getIPTOS_LOWCOSTzieKYfw() {
            return TypeOfService.IPTOS_LOWCOST;
        }

        /* JADX INFO: renamed from: getIPTOS_LOWDELAY-zieKYfw, reason: not valid java name */
        public final byte m12231getIPTOS_LOWDELAYzieKYfw() {
            return TypeOfService.IPTOS_LOWDELAY;
        }

        /* JADX INFO: renamed from: getIPTOS_RELIABILITY-zieKYfw, reason: not valid java name */
        public final byte m12232getIPTOS_RELIABILITYzieKYfw() {
            return TypeOfService.IPTOS_RELIABILITY;
        }

        /* JADX INFO: renamed from: getIPTOS_THROUGHPUT-zieKYfw, reason: not valid java name */
        public final byte m12233getIPTOS_THROUGHPUTzieKYfw() {
            return TypeOfService.IPTOS_THROUGHPUT;
        }

        /* JADX INFO: renamed from: getUNDEFINED-zieKYfw, reason: not valid java name */
        public final byte m12234getUNDEFINEDzieKYfw() {
            return TypeOfService.UNDEFINED;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte m12221constructorimpl(byte b) {
        return b;
    }
}
