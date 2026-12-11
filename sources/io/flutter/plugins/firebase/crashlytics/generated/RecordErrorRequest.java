package io.flutter.plugins.firebase.crashlytics.generated;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RecordErrorRequest {
    public static final Companion Companion = new Companion(null);
    private final String buildId;
    private final String exception;
    private final boolean fatal;
    private final String information;
    private final List<String> loadingUnits;
    private final String reason;
    private final List<CrashlyticsStackFrame> stackTraceElements;

    public RecordErrorRequest(String str, String str2, String str3, boolean z, String str4, List<String> list, List<CrashlyticsStackFrame> list2) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        list.getClass();
        list2.getClass();
        this.exception = str;
        this.information = str2;
        this.reason = str3;
        this.fatal = z;
        this.buildId = str4;
        this.loadingUnits = list;
        this.stackTraceElements = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecordErrorRequest copy$default(RecordErrorRequest recordErrorRequest, String str, String str2, String str3, boolean z, String str4, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recordErrorRequest.exception;
        }
        if ((i & 2) != 0) {
            str2 = recordErrorRequest.information;
        }
        if ((i & 4) != 0) {
            str3 = recordErrorRequest.reason;
        }
        if ((i & 8) != 0) {
            z = recordErrorRequest.fatal;
        }
        if ((i & 16) != 0) {
            str4 = recordErrorRequest.buildId;
        }
        if ((i & 32) != 0) {
            list = recordErrorRequest.loadingUnits;
        }
        if ((i & 64) != 0) {
            list2 = recordErrorRequest.stackTraceElements;
        }
        List list3 = list;
        List list4 = list2;
        String str5 = str4;
        String str6 = str3;
        return recordErrorRequest.copy(str, str2, str6, z, str5, list3, list4);
    }

    public final String component1() {
        return this.exception;
    }

    public final String component2() {
        return this.information;
    }

    public final String component3() {
        return this.reason;
    }

    public final boolean component4() {
        return this.fatal;
    }

    public final String component5() {
        return this.buildId;
    }

    public final List<String> component6() {
        return this.loadingUnits;
    }

    public final List<CrashlyticsStackFrame> component7() {
        return this.stackTraceElements;
    }

    public final RecordErrorRequest copy(String str, String str2, String str3, boolean z, String str4, List<String> list, List<CrashlyticsStackFrame> list2) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        list.getClass();
        list2.getClass();
        return new RecordErrorRequest(str, str2, str3, z, str4, list, list2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(RecordErrorRequest.class)) {
            if (this == obj) {
                return true;
            }
            RecordErrorRequest recordErrorRequest = (RecordErrorRequest) obj;
            GeneratedAndroidFirebaseCrashlyticsPigeonUtils generatedAndroidFirebaseCrashlyticsPigeonUtils = GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.exception, recordErrorRequest.exception) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.information, recordErrorRequest.information) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.reason, recordErrorRequest.reason) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(Boolean.valueOf(this.fatal), Boolean.valueOf(recordErrorRequest.fatal)) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.buildId, recordErrorRequest.buildId) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.loadingUnits, recordErrorRequest.loadingUnits) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.stackTraceElements, recordErrorRequest.stackTraceElements)) {
                return true;
            }
        }
        return false;
    }

    public final String getBuildId() {
        return this.buildId;
    }

    public final String getException() {
        return this.exception;
    }

    public final boolean getFatal() {
        return this.fatal;
    }

    public final String getInformation() {
        return this.information;
    }

    public final List<String> getLoadingUnits() {
        return this.loadingUnits;
    }

    public final String getReason() {
        return this.reason;
    }

    public final List<CrashlyticsStackFrame> getStackTraceElements() {
        return this.stackTraceElements;
    }

    public int hashCode() {
        int iHashCode = RecordErrorRequest.class.hashCode() * 31;
        GeneratedAndroidFirebaseCrashlyticsPigeonUtils generatedAndroidFirebaseCrashlyticsPigeonUtils = GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE;
        return ((((((((((((iHashCode + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.exception)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.information)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.reason)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(Boolean.valueOf(this.fatal))) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.buildId)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.loadingUnits)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.stackTraceElements);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.exception, this.information, this.reason, Boolean.valueOf(this.fatal), this.buildId, this.loadingUnits, this.stackTraceElements);
    }

    public String toString() {
        String str = this.exception;
        String str2 = this.information;
        String str3 = this.reason;
        boolean z = this.fatal;
        String str4 = this.buildId;
        List<String> list = this.loadingUnits;
        List<CrashlyticsStackFrame> list2 = this.stackTraceElements;
        StringBuilder sbM10666s = vc4.m10666s("RecordErrorRequest(exception=", str, ", information=", str2, ", reason=");
        sbM10666s.append(str3);
        sbM10666s.append(", fatal=");
        sbM10666s.append(z);
        sbM10666s.append(", buildId=");
        sbM10666s.append(str4);
        sbM10666s.append(", loadingUnits=");
        sbM10666s.append(list);
        sbM10666s.append(", stackTraceElements=");
        sbM10666s.append(list2);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final RecordErrorRequest fromList(List<? extends Object> list) {
            String str = (String) ba0.m1368g(0, list);
            Object obj = list.get(1);
            obj.getClass();
            String str2 = (String) obj;
            String str3 = (String) list.get(2);
            Object obj2 = list.get(3);
            obj2.getClass();
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            Object obj3 = list.get(4);
            obj3.getClass();
            String str4 = (String) obj3;
            Object obj4 = list.get(5);
            obj4.getClass();
            List list2 = (List) obj4;
            Object obj5 = list.get(6);
            obj5.getClass();
            return new RecordErrorRequest(str, str2, str3, zBooleanValue, str4, list2, (List) obj5);
        }

        private Companion() {
        }
    }

    public /* synthetic */ RecordErrorRequest(String str, String str2, String str3, boolean z, String str4, List list, List list2, int i, si0 si0Var) {
        this(str, str2, (i & 4) != 0 ? null : str3, z, str4, list, list2);
    }
}
