package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalUserInfo {
    public static final Companion Companion = new Companion(null);
    private final Long creationTimestamp;
    private final String displayName;
    private final String email;
    private final boolean isAnonymous;
    private final boolean isEmailVerified;
    private final Long lastSignInTimestamp;
    private final String phoneNumber;
    private final String photoUrl;
    private final String providerId;
    private final String refreshToken;
    private final String tenantId;
    private final String uid;

    public /* synthetic */ InternalUserInfo(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, String str6, String str7, String str8, Long l, Long l2, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, z, z2, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : l, (i & 2048) != 0 ? null : l2);
    }

    public static /* synthetic */ InternalUserInfo copy$default(InternalUserInfo internalUserInfo, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, String str6, String str7, String str8, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalUserInfo.uid;
        }
        if ((i & 2) != 0) {
            str2 = internalUserInfo.email;
        }
        if ((i & 4) != 0) {
            str3 = internalUserInfo.displayName;
        }
        if ((i & 8) != 0) {
            str4 = internalUserInfo.photoUrl;
        }
        if ((i & 16) != 0) {
            str5 = internalUserInfo.phoneNumber;
        }
        if ((i & 32) != 0) {
            z = internalUserInfo.isAnonymous;
        }
        if ((i & 64) != 0) {
            z2 = internalUserInfo.isEmailVerified;
        }
        if ((i & 128) != 0) {
            str6 = internalUserInfo.providerId;
        }
        if ((i & 256) != 0) {
            str7 = internalUserInfo.tenantId;
        }
        if ((i & 512) != 0) {
            str8 = internalUserInfo.refreshToken;
        }
        if ((i & 1024) != 0) {
            l = internalUserInfo.creationTimestamp;
        }
        if ((i & 2048) != 0) {
            l2 = internalUserInfo.lastSignInTimestamp;
        }
        Long l3 = l;
        Long l4 = l2;
        String str9 = str7;
        String str10 = str8;
        boolean z3 = z2;
        String str11 = str6;
        String str12 = str5;
        boolean z4 = z;
        return internalUserInfo.copy(str, str2, str3, str4, str12, z4, z3, str11, str9, str10, l3, l4);
    }

    public final String component1() {
        return this.uid;
    }

    public final String component10() {
        return this.refreshToken;
    }

    public final Long component11() {
        return this.creationTimestamp;
    }

    public final Long component12() {
        return this.lastSignInTimestamp;
    }

    public final String component2() {
        return this.email;
    }

    public final String component3() {
        return this.displayName;
    }

    public final String component4() {
        return this.photoUrl;
    }

    public final String component5() {
        return this.phoneNumber;
    }

    public final boolean component6() {
        return this.isAnonymous;
    }

    public final boolean component7() {
        return this.isEmailVerified;
    }

    public final String component8() {
        return this.providerId;
    }

    public final String component9() {
        return this.tenantId;
    }

    public final InternalUserInfo copy(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, String str6, String str7, String str8, Long l, Long l2) {
        str.getClass();
        return new InternalUserInfo(str, str2, str3, str4, str5, z, z2, str6, str7, str8, l, l2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalUserInfo.class)) {
            if (this == obj) {
                return true;
            }
            InternalUserInfo internalUserInfo = (InternalUserInfo) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.uid, internalUserInfo.uid) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.email, internalUserInfo.email) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.displayName, internalUserInfo.displayName) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.photoUrl, internalUserInfo.photoUrl) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.phoneNumber, internalUserInfo.phoneNumber) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Boolean.valueOf(this.isAnonymous), Boolean.valueOf(internalUserInfo.isAnonymous)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Boolean.valueOf(this.isEmailVerified), Boolean.valueOf(internalUserInfo.isEmailVerified)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.providerId, internalUserInfo.providerId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.tenantId, internalUserInfo.tenantId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.refreshToken, internalUserInfo.refreshToken) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.creationTimestamp, internalUserInfo.creationTimestamp) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.lastSignInTimestamp, internalUserInfo.lastSignInTimestamp)) {
                return true;
            }
        }
        return false;
    }

    public final Long getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getEmail() {
        return this.email;
    }

    public final Long getLastSignInTimestamp() {
        return this.lastSignInTimestamp;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getTenantId() {
        return this.tenantId;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        int iHashCode = InternalUserInfo.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((((((((((((((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.uid)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.email)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.displayName)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.photoUrl)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.phoneNumber)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Boolean.valueOf(this.isAnonymous))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Boolean.valueOf(this.isEmailVerified))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.providerId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.tenantId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.refreshToken)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.creationTimestamp)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.lastSignInTimestamp);
    }

    public final boolean isAnonymous() {
        return this.isAnonymous;
    }

    public final boolean isEmailVerified() {
        return this.isEmailVerified;
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.uid, this.email, this.displayName, this.photoUrl, this.phoneNumber, Boolean.valueOf(this.isAnonymous), Boolean.valueOf(this.isEmailVerified), this.providerId, this.tenantId, this.refreshToken, this.creationTimestamp, this.lastSignInTimestamp);
    }

    public String toString() {
        String str = this.uid;
        String str2 = this.email;
        String str3 = this.displayName;
        String str4 = this.photoUrl;
        String str5 = this.phoneNumber;
        boolean z = this.isAnonymous;
        boolean z2 = this.isEmailVerified;
        String str6 = this.providerId;
        String str7 = this.tenantId;
        String str8 = this.refreshToken;
        Long l = this.creationTimestamp;
        Long l2 = this.lastSignInTimestamp;
        StringBuilder sbM10666s = vc4.m10666s("InternalUserInfo(uid=", str, ", email=", str2, ", displayName=");
        ba0.m1356B(sbM10666s, str3, ", photoUrl=", str4, ", phoneNumber=");
        sbM10666s.append(str5);
        sbM10666s.append(", isAnonymous=");
        sbM10666s.append(z);
        sbM10666s.append(", isEmailVerified=");
        sbM10666s.append(z2);
        sbM10666s.append(", providerId=");
        sbM10666s.append(str6);
        sbM10666s.append(", tenantId=");
        ba0.m1356B(sbM10666s, str7, ", refreshToken=", str8, ", creationTimestamp=");
        sbM10666s.append(l);
        sbM10666s.append(", lastSignInTimestamp=");
        sbM10666s.append(l2);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalUserInfo fromList(List<? extends Object> list) {
            String str = (String) ba0.m1368g(0, list);
            String str2 = (String) list.get(1);
            String str3 = (String) list.get(2);
            String str4 = (String) list.get(3);
            String str5 = (String) list.get(4);
            Object obj = list.get(5);
            obj.getClass();
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(6);
            obj2.getClass();
            return new InternalUserInfo(str, str2, str3, str4, str5, zBooleanValue, ((Boolean) obj2).booleanValue(), (String) list.get(7), (String) list.get(8), (String) list.get(9), (Long) list.get(10), (Long) list.get(11));
        }

        private Companion() {
        }
    }

    public InternalUserInfo(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, String str6, String str7, String str8, Long l, Long l2) {
        str.getClass();
        this.uid = str;
        this.email = str2;
        this.displayName = str3;
        this.photoUrl = str4;
        this.phoneNumber = str5;
        this.isAnonymous = z;
        this.isEmailVerified = z2;
        this.providerId = str6;
        this.tenantId = str7;
        this.refreshToken = str8;
        this.creationTimestamp = l;
        this.lastSignInTimestamp = l2;
    }
}
