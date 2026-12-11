package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalFirebaseAuthSettings {
    public static final Companion Companion = new Companion(null);
    private final boolean appVerificationDisabledForTesting;
    private final Boolean forceRecaptchaFlow;
    private final boolean migrateCurrentUser;
    private final String phoneNumber;
    private final String smsCode;
    private final String userAccessGroup;

    public /* synthetic */ InternalFirebaseAuthSettings(boolean z, String str, boolean z2, String str2, String str3, Boolean bool, int i, si0 si0Var) {
        this(z, (i & 2) != 0 ? null : str, z2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : bool);
    }

    public static /* synthetic */ InternalFirebaseAuthSettings copy$default(InternalFirebaseAuthSettings internalFirebaseAuthSettings, boolean z, String str, boolean z2, String str2, String str3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = internalFirebaseAuthSettings.appVerificationDisabledForTesting;
        }
        if ((i & 2) != 0) {
            str = internalFirebaseAuthSettings.userAccessGroup;
        }
        if ((i & 4) != 0) {
            z2 = internalFirebaseAuthSettings.migrateCurrentUser;
        }
        if ((i & 8) != 0) {
            str2 = internalFirebaseAuthSettings.phoneNumber;
        }
        if ((i & 16) != 0) {
            str3 = internalFirebaseAuthSettings.smsCode;
        }
        if ((i & 32) != 0) {
            bool = internalFirebaseAuthSettings.forceRecaptchaFlow;
        }
        String str4 = str3;
        Boolean bool2 = bool;
        return internalFirebaseAuthSettings.copy(z, str, z2, str2, str4, bool2);
    }

    public final boolean component1() {
        return this.appVerificationDisabledForTesting;
    }

    public final String component2() {
        return this.userAccessGroup;
    }

    public final boolean component3() {
        return this.migrateCurrentUser;
    }

    public final String component4() {
        return this.phoneNumber;
    }

    public final String component5() {
        return this.smsCode;
    }

    public final Boolean component6() {
        return this.forceRecaptchaFlow;
    }

    public final InternalFirebaseAuthSettings copy(boolean z, String str, boolean z2, String str2, String str3, Boolean bool) {
        return new InternalFirebaseAuthSettings(z, str, z2, str2, str3, bool);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalFirebaseAuthSettings.class)) {
            if (this == obj) {
                return true;
            }
            InternalFirebaseAuthSettings internalFirebaseAuthSettings = (InternalFirebaseAuthSettings) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Boolean.valueOf(this.appVerificationDisabledForTesting), Boolean.valueOf(internalFirebaseAuthSettings.appVerificationDisabledForTesting)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.userAccessGroup, internalFirebaseAuthSettings.userAccessGroup) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Boolean.valueOf(this.migrateCurrentUser), Boolean.valueOf(internalFirebaseAuthSettings.migrateCurrentUser)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.phoneNumber, internalFirebaseAuthSettings.phoneNumber) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.smsCode, internalFirebaseAuthSettings.smsCode) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.forceRecaptchaFlow, internalFirebaseAuthSettings.forceRecaptchaFlow)) {
                return true;
            }
        }
        return false;
    }

    public final boolean getAppVerificationDisabledForTesting() {
        return this.appVerificationDisabledForTesting;
    }

    public final Boolean getForceRecaptchaFlow() {
        return this.forceRecaptchaFlow;
    }

    public final boolean getMigrateCurrentUser() {
        return this.migrateCurrentUser;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getSmsCode() {
        return this.smsCode;
    }

    public final String getUserAccessGroup() {
        return this.userAccessGroup;
    }

    public int hashCode() {
        int iHashCode = InternalFirebaseAuthSettings.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Boolean.valueOf(this.appVerificationDisabledForTesting))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.userAccessGroup)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Boolean.valueOf(this.migrateCurrentUser))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.phoneNumber)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.smsCode)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.forceRecaptchaFlow);
    }

    public final List<Object> toList() {
        return i10.m4763p0(Boolean.valueOf(this.appVerificationDisabledForTesting), this.userAccessGroup, Boolean.valueOf(this.migrateCurrentUser), this.phoneNumber, this.smsCode, this.forceRecaptchaFlow);
    }

    public String toString() {
        return "InternalFirebaseAuthSettings(appVerificationDisabledForTesting=" + this.appVerificationDisabledForTesting + ", userAccessGroup=" + this.userAccessGroup + ", migrateCurrentUser=" + this.migrateCurrentUser + ", phoneNumber=" + this.phoneNumber + ", smsCode=" + this.smsCode + ", forceRecaptchaFlow=" + this.forceRecaptchaFlow + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalFirebaseAuthSettings fromList(List<? extends Object> list) {
            boolean zBooleanValue = ((Boolean) ba0.m1368g(0, list)).booleanValue();
            String str = (String) list.get(1);
            Object obj = list.get(2);
            obj.getClass();
            return new InternalFirebaseAuthSettings(zBooleanValue, str, ((Boolean) obj).booleanValue(), (String) list.get(3), (String) list.get(4), (Boolean) list.get(5));
        }

        private Companion() {
        }
    }

    public InternalFirebaseAuthSettings(boolean z, String str, boolean z2, String str2, String str3, Boolean bool) {
        this.appVerificationDisabledForTesting = z;
        this.userAccessGroup = str;
        this.migrateCurrentUser = z2;
        this.phoneNumber = str2;
        this.smsCode = str3;
        this.forceRecaptchaFlow = bool;
    }
}
