package p000;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g26 {

    /* JADX INFO: renamed from: a */
    public final HashMap f5565a;

    public g26(Map map) {
        HashMap map2 = new HashMap();
        this.f5565a = map2;
        map2.putAll(map);
    }

    /* JADX INFO: renamed from: a */
    public final String m4008a() {
        StringBuilder sb = new StringBuilder();
        um3 um3Var = l26.f9624a;
        int i = um3Var.f17081d;
        for (int i2 = 0; i2 < i; i2++) {
            String str = (String) um3Var.get(i2);
            HashMap map = this.f5565a;
            if (map.containsKey(str)) {
                if (sb.length() > 0) {
                    sb.append(";");
                }
                sb.append(str);
                sb.append("=");
                sb.append((String) map.get(str));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m4009b() {
        HashMap map = this.f5565a;
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(map.get("gdprApplies")) && IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(map.get("EnableAdvertiserConsentMode"))) {
            String str = "denied";
            if (map.get("Version") == null) {
                if (!IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(map.get("GoogleConsent"))) {
                    return Bundle.EMPTY;
                }
                int iM4010c = m4010c();
                if (iM4010c < 0) {
                    return Bundle.EMPTY;
                }
                String str2 = (String) map.get("PurposeConsents");
                if (TextUtils.isEmpty(str2)) {
                    return Bundle.EMPTY;
                }
                Bundle bundle = new Bundle();
                if (str2.length() > 0) {
                    bundle.putString("ad_storage", str2.charAt(0) == '1' ? "granted" : "denied");
                }
                if (str2.length() > 3) {
                    bundle.putString("ad_personalization", (str2.charAt(2) == '1' && str2.charAt(3) == '1') ? "granted" : "denied");
                }
                if (str2.length() > 6 && iM4010c >= 4) {
                    if (str2.charAt(0) == '1' && str2.charAt(6) == '1') {
                        str = "granted";
                    }
                    bundle.putString("ad_user_data", str);
                }
                return bundle;
            }
            if (m4010c() >= 0) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("ad_storage", true != Objects.equals(map.get("AuthorizePurpose1"), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? "denied" : "granted");
                bundle2.putString("ad_personalization", (Objects.equals(map.get("AuthorizePurpose3"), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) && Objects.equals(map.get("AuthorizePurpose4"), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) ? "granted" : "denied");
                if (m4010c() >= 4) {
                    if (Objects.equals(map.get("AuthorizePurpose1"), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) && Objects.equals(map.get("AuthorizePurpose7"), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                        str = "granted";
                    }
                    bundle2.putString("ad_user_data", str);
                }
                return bundle2;
            }
        }
        return Bundle.EMPTY;
    }

    /* JADX INFO: renamed from: c */
    public final int m4010c() {
        try {
            String str = (String) this.f5565a.get("PolicyVersion");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g26) {
            return m4008a().equalsIgnoreCase(((g26) obj).m4008a());
        }
        return false;
    }

    public final int hashCode() {
        return m4008a().hashCode();
    }

    public final String toString() {
        return m4008a();
    }
}
