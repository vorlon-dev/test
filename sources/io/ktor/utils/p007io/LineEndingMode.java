package io.ktor.utils.p007io;

import java.util.ArrayList;
import java.util.List;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@InternalAPI
public final class LineEndingMode {
    private static final int Any;

    /* JADX INFO: renamed from: CR */
    private static final int f7441CR;
    private static final int CRLF;
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: LF */
    private static final int f7442LF;
    private static final List<LineEndingMode> values;
    private final int mode;

    static {
        int iM12254constructorimpl = m12254constructorimpl(1);
        f7441CR = iM12254constructorimpl;
        int iM12254constructorimpl2 = m12254constructorimpl(2);
        f7442LF = iM12254constructorimpl2;
        int iM12254constructorimpl3 = m12254constructorimpl(4);
        CRLF = iM12254constructorimpl3;
        Any = m12254constructorimpl(7);
        values = i10.m4763p0(m12253boximpl(iM12254constructorimpl), m12253boximpl(iM12254constructorimpl2), m12253boximpl(iM12254constructorimpl3));
    }

    private /* synthetic */ LineEndingMode(int i) {
        this.mode = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ LineEndingMode m12253boximpl(int i) {
        return new LineEndingMode(i);
    }

    /* JADX INFO: renamed from: contains-lTjpP64, reason: not valid java name */
    public static final boolean m12255containslTjpP64(int i, int i2) {
        return (i2 | i) == i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m12256equalsimpl(int i, Object obj) {
        return (obj instanceof LineEndingMode) && i == ((LineEndingMode) obj).m12261unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m12257equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m12258hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: plus-1Ter-O4, reason: not valid java name */
    public static final int m12259plus1TerO4(int i, int i2) {
        return m12254constructorimpl(i | i2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m12260toStringimpl(int i) {
        if (m12257equalsimpl0(i, f7441CR)) {
            return "CR";
        }
        if (m12257equalsimpl0(i, f7442LF)) {
            return "LF";
        }
        if (m12257equalsimpl0(i, CRLF)) {
            return "CRLF";
        }
        List<LineEndingMode> list = values;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (m12255containslTjpP64(i, ((LineEndingMode) obj).m12261unboximpl())) {
                arrayList.add(obj);
            }
        }
        return arrayList.toString();
    }

    public boolean equals(Object obj) {
        return m12256equalsimpl(this.mode, obj);
    }

    public int hashCode() {
        return m12258hashCodeimpl(this.mode);
    }

    public String toString() {
        return m12260toStringimpl(this.mode);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m12261unboximpl() {
        return this.mode;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: getAny-f0jXZW8, reason: not valid java name */
        public final int m12262getAnyf0jXZW8() {
            return LineEndingMode.Any;
        }

        /* JADX INFO: renamed from: getCR-f0jXZW8, reason: not valid java name */
        public final int m12263getCRf0jXZW8() {
            return LineEndingMode.f7441CR;
        }

        /* JADX INFO: renamed from: getCRLF-f0jXZW8, reason: not valid java name */
        public final int m12264getCRLFf0jXZW8() {
            return LineEndingMode.CRLF;
        }

        /* JADX INFO: renamed from: getLF-f0jXZW8, reason: not valid java name */
        public final int m12265getLFf0jXZW8() {
            return LineEndingMode.f7442LF;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m12254constructorimpl(int i) {
        return i;
    }
}
