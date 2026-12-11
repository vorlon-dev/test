package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalMultiFactorInfo {
    public static final Companion Companion = new Companion(null);
    private final String displayName;
    private final double enrollmentTimestamp;
    private final String factorId;
    private final String phoneNumber;
    private final String uid;

    public /* synthetic */ InternalMultiFactorInfo(String str, double d, String str2, String str3, String str4, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str, d, (i & 4) != 0 ? null : str2, str3, (i & 16) != 0 ? null : str4);
    }

    public static /* synthetic */ InternalMultiFactorInfo copy$default(InternalMultiFactorInfo internalMultiFactorInfo, String str, double d, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalMultiFactorInfo.displayName;
        }
        if ((i & 2) != 0) {
            d = internalMultiFactorInfo.enrollmentTimestamp;
        }
        if ((i & 4) != 0) {
            str2 = internalMultiFactorInfo.factorId;
        }
        if ((i & 8) != 0) {
            str3 = internalMultiFactorInfo.uid;
        }
        if ((i & 16) != 0) {
            str4 = internalMultiFactorInfo.phoneNumber;
        }
        String str5 = str4;
        String str6 = str2;
        return internalMultiFactorInfo.copy(str, d, str6, str3, str5);
    }

    public final String component1() {
        return this.displayName;
    }

    public final double component2() {
        return this.enrollmentTimestamp;
    }

    public final String component3() {
        return this.factorId;
    }

    public final String component4() {
        return this.uid;
    }

    public final String component5() {
        return this.phoneNumber;
    }

    public final InternalMultiFactorInfo copy(String str, double d, String str2, String str3, String str4) {
        str3.getClass();
        return new InternalMultiFactorInfo(str, d, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalMultiFactorInfo.class)) {
            if (this == obj) {
                return true;
            }
            InternalMultiFactorInfo internalMultiFactorInfo = (InternalMultiFactorInfo) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.displayName, internalMultiFactorInfo.displayName) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Double.valueOf(this.enrollmentTimestamp), Double.valueOf(internalMultiFactorInfo.enrollmentTimestamp)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.factorId, internalMultiFactorInfo.factorId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.uid, internalMultiFactorInfo.uid) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.phoneNumber, internalMultiFactorInfo.phoneNumber)) {
                return true;
            }
        }
        return false;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final double getEnrollmentTimestamp() {
        return this.enrollmentTimestamp;
    }

    public final String getFactorId() {
        return this.factorId;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        int iHashCode = InternalMultiFactorInfo.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.displayName)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Double.valueOf(this.enrollmentTimestamp))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.factorId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.uid)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.phoneNumber);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.displayName, Double.valueOf(this.enrollmentTimestamp), this.factorId, this.uid, this.phoneNumber);
    }

    public String toString() {
        String str = this.displayName;
        double d = this.enrollmentTimestamp;
        String str2 = this.factorId;
        String str3 = this.uid;
        String str4 = this.phoneNumber;
        StringBuilder sb = new StringBuilder("InternalMultiFactorInfo(displayName=");
        sb.append(str);
        sb.append(", enrollmentTimestamp=");
        sb.append(d);
        ba0.m1356B(sb, ", factorId=", str2, ", uid=", str3);
        return n32.m7636l(sb, ", phoneNumber=", str4, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalMultiFactorInfo fromList(List<? extends Object> list) {
            list.getClass();
            String str = (String) list.get(0);
            Object obj = list.get(1);
            obj.getClass();
            double dDoubleValue = ((Double) obj).doubleValue();
            String str2 = (String) list.get(2);
            Object obj2 = list.get(3);
            obj2.getClass();
            return new InternalMultiFactorInfo(str, dDoubleValue, str2, (String) obj2, (String) list.get(4));
        }

        private Companion() {
        }
    }

    public InternalMultiFactorInfo(String str, double d, String str2, String str3, String str4) {
        str3.getClass();
        this.displayName = str;
        this.enrollmentTimestamp = d;
        this.factorId = str2;
        this.uid = str3;
        this.phoneNumber = str4;
    }
}
