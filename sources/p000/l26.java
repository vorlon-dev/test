package p000;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.SessionDescription;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l26 {

    /* JADX INFO: renamed from: a */
    public static final um3 f9624a = ir1.m5740r("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    /* JADX INFO: renamed from: a */
    public static String m7052a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m7053b(h85 h85Var, zm3 zm3Var, zm3 zm3Var2, s34 s34Var, char[] cArr, int i, int i2, int i3, String str, String str2, String str3, boolean z, boolean z2) {
        i26 i26Var;
        char c;
        int iM7054c = m7054c(h85Var);
        if (iM7054c > 0 && (i2 != 1 || i != 1)) {
            cArr[iM7054c] = '2';
        }
        if (m7058g(h85Var, zm3Var2) == i85.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c = '3';
        } else {
            if (h85Var == h85.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && i3 == 1 && s34Var.f15166d.equals(str)) {
                if (iM7054c > 0 && cArr[iM7054c] != '2') {
                    cArr[iM7054c] = '1';
                }
                return true;
            }
            if (zm3Var.containsKey(h85Var) && (i26Var = (i26) zm3Var.get(h85Var)) != null) {
                int iOrdinal = i26Var.ordinal();
                i85 i85Var = i85.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                if (iOrdinal != 0) {
                    i85 i85Var2 = i85.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return m7058g(h85Var, zm3Var2) == i85Var ? m7057f(h85Var, cArr, str3, z2) : m7056e(h85Var, cArr, str2, z);
                        }
                        if (iOrdinal == 3) {
                            return m7058g(h85Var, zm3Var2) == i85Var2 ? m7056e(h85Var, cArr, str2, z) : m7057f(h85Var, cArr, str3, z2);
                        }
                        c = '0';
                    } else if (m7058g(h85Var, zm3Var2) != i85Var2) {
                        return m7057f(h85Var, cArr, str3, z2);
                    }
                } else if (m7058g(h85Var, zm3Var2) != i85Var) {
                    return m7056e(h85Var, cArr, str2, z);
                }
                c = '8';
            } else {
                c = '0';
            }
        }
        if (iM7054c <= 0 || cArr[iM7054c] == '2') {
            return false;
        }
        cArr[iM7054c] = c;
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static final int m7054c(h85 h85Var) {
        if (h85Var == h85.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (h85Var == h85.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (h85Var == h85.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return h85Var == h85.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    /* JADX INFO: renamed from: d */
    public static final String m7055d(h85 h85Var, String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String strValueOf = SessionDescription.SUPPORTED_SDP_VERSION;
        String strValueOf2 = (zIsEmpty || str.length() < h85Var.zza()) ? SessionDescription.SUPPORTED_SDP_VERSION : String.valueOf(str.charAt(h85Var.zza() - 1));
        if (!TextUtils.isEmpty(str2) && str2.length() >= h85Var.zza()) {
            strValueOf = String.valueOf(str2.charAt(h85Var.zza() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m7056e(h85 h85Var, char[] cArr, String str, boolean z) {
        char c;
        int iM7054c = m7054c(h85Var);
        if (!z) {
            c = '4';
        } else {
            if (str.length() >= h85Var.zza()) {
                char cCharAt = str.charAt(h85Var.zza() - 1);
                boolean z2 = cCharAt == '1';
                if (iM7054c > 0 && cArr[iM7054c] != '2') {
                    cArr[iM7054c] = cCharAt != '1' ? '6' : '1';
                }
                return z2;
            }
            c = '0';
        }
        if (iM7054c > 0 && cArr[iM7054c] != '2') {
            cArr[iM7054c] = c;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m7057f(h85 h85Var, char[] cArr, String str, boolean z) {
        char c;
        int iM7054c = m7054c(h85Var);
        if (!z) {
            c = '5';
        } else {
            if (str.length() >= h85Var.zza()) {
                char cCharAt = str.charAt(h85Var.zza() - 1);
                boolean z2 = cCharAt == '1';
                if (iM7054c > 0 && cArr[iM7054c] != '2') {
                    cArr[iM7054c] = cCharAt != '1' ? '7' : '1';
                }
                return z2;
            }
            c = '0';
        }
        if (iM7054c > 0 && cArr[iM7054c] != '2') {
            cArr[iM7054c] = c;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final i85 m7058g(h85 h85Var, zm3 zm3Var) {
        Object obj = zm3Var.get(h85Var);
        if (obj == null) {
            obj = i85.PURPOSE_RESTRICTION_UNDEFINED;
        }
        return (i85) obj;
    }
}
