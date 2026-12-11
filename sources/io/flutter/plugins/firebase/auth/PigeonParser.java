package io.flutter.plugins.firebase.auth;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC1344e5;
import p000.AbstractC2744rg;
import p000.C0522cg;
import p000.C1466g5;
import p000.C1478ge;
import p000.C1508h5;
import p000.InterfaceC1378e7;
import p000.InterfaceC1426f5;
import p000.InterfaceC2792sg;
import p000.an2;
import p000.bb3;
import p000.bc3;
import p000.c93;
import p000.dw0;
import p000.hb5;
import p000.hc1;
import p000.i10;
import p000.i95;
import p000.id1;
import p000.ie1;
import p000.jg6;
import p000.jh2;
import p000.kb6;
import p000.lh0;
import p000.lq0;
import p000.m21;
import p000.rl5;
import p000.rp4;
import p000.t96;
import p000.u56;
import p000.wa3;
import p000.wc6;
import p000.wl5;
import p000.zl4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PigeonParser {
    public static final PigeonParser INSTANCE = new PigeonParser();

    private PigeonParser() {
    }

    private final InternalAdditionalUserInfo parseAdditionalUserInfo(InterfaceC1378e7 interfaceC1378e7) {
        String str = null;
        if (interfaceC1378e7 == null) {
            return null;
        }
        t96 t96Var = (t96) interfaceC1378e7;
        boolean z = t96Var.f15986d;
        C1478ge c1478ge = t96Var.f15985c;
        String str2 = t96Var.f15983a;
        if (Constants.SIGN_IN_METHOD_GITHUB.equals(str2)) {
            str = (String) c1478ge.get("login");
        } else if (Constants.SIGN_IN_METHOD_TWITTER.equals(str2)) {
            str = (String) c1478ge.get("screen_name");
        }
        return new InternalAdditionalUserInfo(z, str2, str, null, c1478ge, 8, null);
    }

    private final String parsePhotoUrl(Uri uri) {
        if (uri == null) {
            return null;
        }
        String string = uri.toString();
        string.getClass();
        if (string.equals("")) {
            return null;
        }
        return string;
    }

    private final List<Map<Object, Object>> parseUserInfoList(List<? extends rp4> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = new ArrayList(list).iterator();
            it.getClass();
            while (it.hasNext()) {
                rp4 rp4Var = (rp4) it.next();
                if (rp4Var != null && !"firebase".equals(rp4Var.mo4873g())) {
                    arrayList.add(parseUserInfoToMap(rp4Var));
                }
            }
        }
        return arrayList;
    }

    private final Map<Object, Object> parseUserInfoToMap(rp4 rp4Var) {
        c93 c93Var = new c93("displayName", rp4Var.mo4870c());
        c93 c93Var2 = new c93(Constants.EMAIL, rp4Var.mo4874h());
        c93 c93Var3 = new c93("isEmailVerified", Boolean.valueOf(rp4Var.mo4872f()));
        c93 c93Var4 = new c93("phoneNumber", rp4Var.mo4869a());
        c93 c93Var5 = new c93("photoUrl", parsePhotoUrl(rp4Var.mo4871e()));
        String uid = rp4Var.getUid();
        if (uid == null) {
            uid = "";
        }
        return jh2.m6506L(c93Var, c93Var2, c93Var3, c93Var4, c93Var5, new c93("uid", uid), new c93(Constants.PROVIDER_ID, rp4Var.mo4873g()), new c93("isAnonymous", Boolean.FALSE));
    }

    public final C1508h5 getActionCodeSettings(InternalActionCodeSettings internalActionCodeSettings) {
        internalActionCodeSettings.getClass();
        C1466g5 c1466g5 = new C1466g5();
        c1466g5.f5614d = internalActionCodeSettings.getUrl();
        if (internalActionCodeSettings.getDynamicLinkDomain() != null) {
            c1466g5.f5618h = internalActionCodeSettings.getDynamicLinkDomain();
        }
        if (internalActionCodeSettings.getLinkDomain() != null) {
            c1466g5.f5619i = internalActionCodeSettings.getLinkDomain();
        }
        c1466g5.f5613c = internalActionCodeSettings.getHandleCodeInApp();
        if (internalActionCodeSettings.getAndroidPackageName() != null) {
            String androidPackageName = internalActionCodeSettings.getAndroidPackageName();
            boolean androidInstallApp = internalActionCodeSettings.getAndroidInstallApp();
            String androidMinimumVersion = internalActionCodeSettings.getAndroidMinimumVersion();
            c1466g5.f5616f = androidPackageName;
            c1466g5.f5612b = androidInstallApp;
            c1466g5.f5617g = androidMinimumVersion;
        }
        if (internalActionCodeSettings.getIOSBundleId() != null) {
            c1466g5.f5615e = internalActionCodeSettings.getIOSBundleId();
        }
        if (((String) c1466g5.f5614d) != null) {
            return new C1508h5(c1466g5);
        }
        C0522cg.m1952l("Cannot build ActionCodeSettings with null URL. Call #setUrl(String) before calling build()");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final AbstractC2744rg getCredential(Map<String, ? extends Object> map) {
        String str;
        map.getClass();
        if (map.get(Constants.TOKEN) != null) {
            Object obj = map.get(Constants.TOKEN);
            obj.getClass();
            AbstractC2744rg abstractC2744rg = FlutterFirebaseAuthPlugin.Companion.getAuthCredentials().get(Integer.valueOf(((Number) obj).intValue()));
            if (abstractC2744rg != null) {
                return abstractC2744rg;
            }
            throw FlutterFirebaseAuthPluginException.INSTANCE.invalidCredential();
        }
        Object obj2 = map.get(Constants.SIGN_IN_METHOD);
        obj2.getClass();
        String str2 = (String) obj2;
        String str3 = (String) map.get(Constants.SECRET);
        String str4 = (String) map.get(Constants.ID_TOKEN);
        String str5 = (String) map.get(Constants.ACCESS_TOKEN);
        String str6 = (String) map.get(Constants.RAW_NONCE);
        switch (str2.hashCode()) {
            case -1830313082:
                if (str2.equals(Constants.SIGN_IN_METHOD_TWITTER)) {
                    str5.getClass();
                    str3.getClass();
                    return new zl4(str5, str3);
                }
                return null;
            case -1551433523:
                if (str2.equals(Constants.SIGN_IN_METHOD_PLAY_GAMES)) {
                    Object obj3 = map.get(Constants.SERVER_AUTH_CODE);
                    obj3.getClass();
                    return new bc3((String) obj3);
                }
                return null;
            case -1536293812:
                if (str2.equals(Constants.SIGN_IN_METHOD_GOOGLE)) {
                    return new ie1(str4, str5);
                }
                return null;
            case -364826023:
                if (str2.equals(Constants.SIGN_IN_METHOD_FACEBOOK)) {
                    str5.getClass();
                    return new dw0(str5);
                }
                return null;
            case 105516695:
                if (str2.equals(Constants.SIGN_IN_METHOD_OAUTH)) {
                    Object obj4 = map.get(Constants.PROVIDER_ID);
                    obj4.getClass();
                    String str7 = (String) obj4;
                    lh0.m7225h(str7);
                    String str8 = str5 != null ? str5 : null;
                    if (str6 == null) {
                        str4.getClass();
                        str = null;
                    } else {
                        str4.getClass();
                        str = str6;
                    }
                    lh0.m7226i(str7, "Must specify a non-empty providerId");
                    if (!TextUtils.isEmpty(str4) || !TextUtils.isEmpty(str8)) {
                        return new wl5(str7, str4, str8, null, null, null, str);
                    }
                    C0522cg.m1952l("Must specify an idToken or an accessToken.");
                    return null;
                }
                return null;
            case 106642798:
                if (str2.equals(Constants.SIGN_IN_METHOD_PHONE)) {
                    Object obj5 = map.get(Constants.VERIFICATION_ID);
                    obj5.getClass();
                    Object obj6 = map.get(Constants.SMS_CODE);
                    obj6.getClass();
                    return wa3.m10965l((String) obj5, (String) obj6);
                }
                return null;
            case 1216985755:
                if (str2.equals("password")) {
                    Object obj7 = map.get(Constants.EMAIL);
                    obj7.getClass();
                    String str9 = (String) obj7;
                    str3.getClass();
                    lh0.m7225h(str9);
                    lh0.m7225h(str3);
                    return new lq0(str9, str3, null, null, false);
                }
                return null;
            case 1985010934:
                if (str2.equals(Constants.SIGN_IN_METHOD_GITHUB)) {
                    str5.getClass();
                    return new id1(str5);
                }
                return null;
            case 2120171958:
                if (str2.equals("emailLink")) {
                    Object obj8 = map.get(Constants.EMAIL);
                    obj8.getClass();
                    Object obj9 = map.get("emailLink");
                    obj9.getClass();
                    return rl5.m9595n((String) obj8, (String) obj9);
                }
                return null;
            default:
                return null;
        }
    }

    public final List<Object> manuallyToList(InternalUserDetails internalUserDetails) {
        internalUserDetails.getClass();
        return i10.m4763p0(internalUserDetails.getUserInfo().toList(), internalUserDetails.getProviderData());
    }

    public final List<List<Object>> multiFactorInfoToMap(List<? extends an2> list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<InternalMultiFactorInfo> it = multiFactorInfoToPigeon(list).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toList());
        }
        return arrayList;
    }

    public final List<InternalMultiFactorInfo> multiFactorInfoToPigeon(List<? extends an2> list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (an2 an2Var : list) {
            if (an2Var instanceof bb3) {
                bb3 bb3Var = (bb3) an2Var;
                String str = bb3Var.f1431d;
                String str2 = bb3Var.f1429b;
                double d = bb3Var.f1430c;
                String str3 = bb3Var.f1428a;
                str3.getClass();
                arrayList.add(new InternalMultiFactorInfo(str2, d, Constants.SIGN_IN_METHOD_PHONE, str3, str));
            } else {
                String strMo421c = an2Var.mo421c();
                double dMo422i = an2Var.mo422i();
                String uid = an2Var.getUid();
                uid.getClass();
                arrayList.add(new InternalMultiFactorInfo(strMo421c, dMo422i, an2Var.mo423j(), uid, null, 16, null));
            }
        }
        return arrayList;
    }

    public final InternalActionCodeInfo parseActionCodeResult(InterfaceC1426f5 interfaceC1426f5) {
        ActionCodeInfoOperation actionCodeInfoOperation;
        InternalActionCodeInfoData internalActionCodeInfoData;
        interfaceC1426f5.getClass();
        kb6 kb6Var = (kb6) interfaceC1426f5;
        int i = kb6Var.f9085a;
        if (i == 0) {
            actionCodeInfoOperation = ActionCodeInfoOperation.PASSWORD_RESET;
        } else if (i == 1) {
            actionCodeInfoOperation = ActionCodeInfoOperation.VERIFY_EMAIL;
        } else if (i == 2) {
            actionCodeInfoOperation = ActionCodeInfoOperation.RECOVER_EMAIL;
        } else if (i == 4) {
            actionCodeInfoOperation = ActionCodeInfoOperation.EMAIL_SIGN_IN;
        } else if (i != 5) {
            actionCodeInfoOperation = i != 6 ? ActionCodeInfoOperation.UNKNOWN : ActionCodeInfoOperation.REVERT_SECOND_FACTOR_ADDITION;
        } else {
            actionCodeInfoOperation = ActionCodeInfoOperation.VERIFY_AND_CHANGE_EMAIL;
        }
        AbstractC1344e5 abstractC1344e5 = kb6Var.f9086b;
        if (abstractC1344e5 != null && (i == 1 || i == 0)) {
            internalActionCodeInfoData = new InternalActionCodeInfoData(abstractC1344e5.mo3306a(), null, 2, null);
        } else if (i == 2 || i == 5) {
            abstractC1344e5.getClass();
            u56 u56Var = (u56) abstractC1344e5;
            internalActionCodeInfoData = new InternalActionCodeInfoData(u56Var.f4074a, u56Var.f16786b);
        } else {
            internalActionCodeInfoData = new InternalActionCodeInfoData(null, null, 3, null);
        }
        return new InternalActionCodeInfo(actionCodeInfoOperation, internalActionCodeInfoData);
    }

    public final InternalAuthCredential parseAuthCredential(AbstractC2744rg abstractC2744rg) {
        if (abstractC2744rg == null) {
            return null;
        }
        int iHashCode = abstractC2744rg.hashCode();
        FlutterFirebaseAuthPlugin.Companion.getAuthCredentials().put(Integer.valueOf(iHashCode), abstractC2744rg);
        String strMo1401i = abstractC2744rg.mo1401i();
        strMo1401i.getClass();
        String strMo1402j = abstractC2744rg.mo1402j();
        strMo1402j.getClass();
        long j = iHashCode;
        wl5 wl5Var = abstractC2744rg instanceof wl5 ? (wl5) abstractC2744rg : null;
        return new InternalAuthCredential(strMo1401i, strMo1402j, j, wl5Var != null ? wl5Var.f18448c : null);
    }

    public final InternalUserCredential parseAuthResult(InterfaceC2792sg interfaceC2792sg) {
        interfaceC2792sg.getClass();
        wc6 wc6Var = (wc6) interfaceC2792sg;
        return new InternalUserCredential(parseFirebaseUser(wc6Var.f18232a), parseAdditionalUserInfo(wc6Var.f18233b), parseAuthCredential(wc6Var.f18234c));
    }

    public final InternalUserDetails parseFirebaseUser(m21 m21Var) {
        if (m21Var == null) {
            return null;
        }
        i95 i95Var = (i95) m21Var;
        hb5 hb5Var = i95Var.f7086x;
        jg6 jg6Var = i95Var.f7079b;
        String str = jg6Var.f8446c;
        String str2 = jg6Var.f8449f;
        boolean z = jg6Var.f8451w;
        boolean zMo4876j = m21Var.mo4876j();
        Long lValueOf = hb5Var != null ? Long.valueOf(hb5Var.f6493b) : null;
        Long lValueOf2 = hb5Var != null ? Long.valueOf(hb5Var.f6492a) : null;
        jg6 jg6Var2 = i95Var.f7079b;
        String str3 = jg6Var2.f8450v;
        String photoUrl = parsePhotoUrl(jg6Var2.mo4871e());
        String str4 = i95Var.f7079b.f8444a;
        str4.getClass();
        return new InternalUserDetails(new InternalUserInfo(str4, str2, str, photoUrl, str3, zMo4876j, z, null, m21Var.mo4875i(), null, lValueOf, lValueOf2, 640, null), parseUserInfoList(i95Var.f7082e));
    }

    public final InternalIdTokenResult parseTokenResult(hc1 hc1Var) {
        hc1Var.getClass();
        String str = hc1Var.f6497a;
        Map map = hc1Var.f6498b;
        Map map2 = (Map) map.get("firebase");
        String str2 = map2 != null ? (String) map2.get("sign_in_provider") : null;
        Integer num = (Integer) map.get("auth_time");
        long jLongValue = (num == null ? 0L : num.longValue()) * 1000;
        Integer num2 = (Integer) map.get("exp");
        long jLongValue2 = (num2 == null ? 0L : num2.longValue()) * 1000;
        Integer num3 = (Integer) map.get("iat");
        long jLongValue3 = (num3 != null ? num3.longValue() : 0L) * 1000;
        Map map3 = (Map) map.get("firebase");
        return new InternalIdTokenResult(str, Long.valueOf(jLongValue2), Long.valueOf(jLongValue), Long.valueOf(jLongValue3), str2, map, map3 != null ? (String) map3.get("sign_in_second_factor") : null);
    }
}
