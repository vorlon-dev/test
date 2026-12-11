package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalActionCodeSettings {
    public static final Companion Companion = new Companion(null);
    private final boolean androidInstallApp;
    private final String androidMinimumVersion;
    private final String androidPackageName;
    private final String dynamicLinkDomain;
    private final boolean handleCodeInApp;
    private final String iOSBundleId;
    private final String linkDomain;
    private final String url;

    public /* synthetic */ InternalActionCodeSettings(String str, String str2, boolean z, String str3, String str4, boolean z2, String str5, String str6, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? null : str2, z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, z2, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6);
    }

    public static /* synthetic */ InternalActionCodeSettings copy$default(InternalActionCodeSettings internalActionCodeSettings, String str, String str2, boolean z, String str3, String str4, boolean z2, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalActionCodeSettings.url;
        }
        if ((i & 2) != 0) {
            str2 = internalActionCodeSettings.dynamicLinkDomain;
        }
        if ((i & 4) != 0) {
            z = internalActionCodeSettings.handleCodeInApp;
        }
        if ((i & 8) != 0) {
            str3 = internalActionCodeSettings.iOSBundleId;
        }
        if ((i & 16) != 0) {
            str4 = internalActionCodeSettings.androidPackageName;
        }
        if ((i & 32) != 0) {
            z2 = internalActionCodeSettings.androidInstallApp;
        }
        if ((i & 64) != 0) {
            str5 = internalActionCodeSettings.androidMinimumVersion;
        }
        if ((i & 128) != 0) {
            str6 = internalActionCodeSettings.linkDomain;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        boolean z3 = z2;
        return internalActionCodeSettings.copy(str, str2, z, str3, str9, z3, str7, str8);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.dynamicLinkDomain;
    }

    public final boolean component3() {
        return this.handleCodeInApp;
    }

    public final String component4() {
        return this.iOSBundleId;
    }

    public final String component5() {
        return this.androidPackageName;
    }

    public final boolean component6() {
        return this.androidInstallApp;
    }

    public final String component7() {
        return this.androidMinimumVersion;
    }

    public final String component8() {
        return this.linkDomain;
    }

    public final InternalActionCodeSettings copy(String str, String str2, boolean z, String str3, String str4, boolean z2, String str5, String str6) {
        str.getClass();
        return new InternalActionCodeSettings(str, str2, z, str3, str4, z2, str5, str6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalActionCodeSettings.class)) {
            if (this == obj) {
                return true;
            }
            InternalActionCodeSettings internalActionCodeSettings = (InternalActionCodeSettings) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.url, internalActionCodeSettings.url) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.dynamicLinkDomain, internalActionCodeSettings.dynamicLinkDomain) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Boolean.valueOf(this.handleCodeInApp), Boolean.valueOf(internalActionCodeSettings.handleCodeInApp)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.iOSBundleId, internalActionCodeSettings.iOSBundleId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.androidPackageName, internalActionCodeSettings.androidPackageName) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Boolean.valueOf(this.androidInstallApp), Boolean.valueOf(internalActionCodeSettings.androidInstallApp)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.androidMinimumVersion, internalActionCodeSettings.androidMinimumVersion) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.linkDomain, internalActionCodeSettings.linkDomain)) {
                return true;
            }
        }
        return false;
    }

    public final boolean getAndroidInstallApp() {
        return this.androidInstallApp;
    }

    public final String getAndroidMinimumVersion() {
        return this.androidMinimumVersion;
    }

    public final String getAndroidPackageName() {
        return this.androidPackageName;
    }

    public final String getDynamicLinkDomain() {
        return this.dynamicLinkDomain;
    }

    public final boolean getHandleCodeInApp() {
        return this.handleCodeInApp;
    }

    public final String getIOSBundleId() {
        return this.iOSBundleId;
    }

    public final String getLinkDomain() {
        return this.linkDomain;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = InternalActionCodeSettings.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((((((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.url)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.dynamicLinkDomain)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Boolean.valueOf(this.handleCodeInApp))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.iOSBundleId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.androidPackageName)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Boolean.valueOf(this.androidInstallApp))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.androidMinimumVersion)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.linkDomain);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.url, this.dynamicLinkDomain, Boolean.valueOf(this.handleCodeInApp), this.iOSBundleId, this.androidPackageName, Boolean.valueOf(this.androidInstallApp), this.androidMinimumVersion, this.linkDomain);
    }

    public String toString() {
        String str = this.url;
        String str2 = this.dynamicLinkDomain;
        boolean z = this.handleCodeInApp;
        String str3 = this.iOSBundleId;
        String str4 = this.androidPackageName;
        boolean z2 = this.androidInstallApp;
        String str5 = this.androidMinimumVersion;
        String str6 = this.linkDomain;
        StringBuilder sbM10666s = vc4.m10666s("InternalActionCodeSettings(url=", str, ", dynamicLinkDomain=", str2, ", handleCodeInApp=");
        sbM10666s.append(z);
        sbM10666s.append(", iOSBundleId=");
        sbM10666s.append(str3);
        sbM10666s.append(", androidPackageName=");
        sbM10666s.append(str4);
        sbM10666s.append(", androidInstallApp=");
        sbM10666s.append(z2);
        sbM10666s.append(", androidMinimumVersion=");
        return ba0.m1380s(sbM10666s, str5, ", linkDomain=", str6, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalActionCodeSettings fromList(List<? extends Object> list) {
            String str = (String) ba0.m1368g(0, list);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            obj.getClass();
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            String str3 = (String) list.get(3);
            String str4 = (String) list.get(4);
            Object obj2 = list.get(5);
            obj2.getClass();
            return new InternalActionCodeSettings(str, str2, zBooleanValue, str3, str4, ((Boolean) obj2).booleanValue(), (String) list.get(6), (String) list.get(7));
        }

        private Companion() {
        }
    }

    public InternalActionCodeSettings(String str, String str2, boolean z, String str3, String str4, boolean z2, String str5, String str6) {
        str.getClass();
        this.url = str;
        this.dynamicLinkDomain = str2;
        this.handleCodeInApp = z;
        this.iOSBundleId = str3;
        this.androidPackageName = str4;
        this.androidInstallApp = z2;
        this.androidMinimumVersion = str5;
        this.linkDomain = str6;
    }
}
