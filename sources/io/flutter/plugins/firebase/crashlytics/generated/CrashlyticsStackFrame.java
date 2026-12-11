package io.flutter.plugins.firebase.crashlytics.generated;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CrashlyticsStackFrame {
    public static final Companion Companion = new Companion(null);
    private final String className;
    private final String file;
    private final String line;
    private final String method;

    public CrashlyticsStackFrame(String str, String str2, String str3, String str4) {
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.className = str;
        this.method = str2;
        this.file = str3;
        this.line = str4;
    }

    public static /* synthetic */ CrashlyticsStackFrame copy$default(CrashlyticsStackFrame crashlyticsStackFrame, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = crashlyticsStackFrame.className;
        }
        if ((i & 2) != 0) {
            str2 = crashlyticsStackFrame.method;
        }
        if ((i & 4) != 0) {
            str3 = crashlyticsStackFrame.file;
        }
        if ((i & 8) != 0) {
            str4 = crashlyticsStackFrame.line;
        }
        return crashlyticsStackFrame.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.className;
    }

    public final String component2() {
        return this.method;
    }

    public final String component3() {
        return this.file;
    }

    public final String component4() {
        return this.line;
    }

    public final CrashlyticsStackFrame copy(String str, String str2, String str3, String str4) {
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new CrashlyticsStackFrame(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(CrashlyticsStackFrame.class)) {
            if (this == obj) {
                return true;
            }
            CrashlyticsStackFrame crashlyticsStackFrame = (CrashlyticsStackFrame) obj;
            GeneratedAndroidFirebaseCrashlyticsPigeonUtils generatedAndroidFirebaseCrashlyticsPigeonUtils = GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.className, crashlyticsStackFrame.className) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.method, crashlyticsStackFrame.method) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.file, crashlyticsStackFrame.file) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.line, crashlyticsStackFrame.line)) {
                return true;
            }
        }
        return false;
    }

    public final String getClassName() {
        return this.className;
    }

    public final String getFile() {
        return this.file;
    }

    public final String getLine() {
        return this.line;
    }

    public final String getMethod() {
        return this.method;
    }

    public int hashCode() {
        int iHashCode = CrashlyticsStackFrame.class.hashCode() * 31;
        GeneratedAndroidFirebaseCrashlyticsPigeonUtils generatedAndroidFirebaseCrashlyticsPigeonUtils = GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE;
        return ((((((iHashCode + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.className)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.method)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.file)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.line);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.className, this.method, this.file, this.line);
    }

    public String toString() {
        String str = this.className;
        String str2 = this.method;
        return ba0.m1380s(vc4.m10666s("CrashlyticsStackFrame(className=", str, ", method=", str2, ", file="), this.file, ", line=", this.line, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final CrashlyticsStackFrame fromList(List<? extends Object> list) {
            list.getClass();
            String str = (String) list.get(0);
            Object obj = list.get(1);
            obj.getClass();
            Object obj2 = list.get(2);
            obj2.getClass();
            Object obj3 = list.get(3);
            obj3.getClass();
            return new CrashlyticsStackFrame(str, (String) obj, (String) obj2, (String) obj3);
        }

        private Companion() {
        }
    }

    public /* synthetic */ CrashlyticsStackFrame(String str, String str2, String str3, String str4, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str, str2, str3, str4);
    }
}
