package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class l53 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MethodCall f9684a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f9685b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ m53 f9686c;

    public l53(m53 m53Var, MethodCall methodCall, MethodChannel.Result result) {
        this.f9686c = m53Var;
        this.f9684a = methodCall;
        this.f9685b = result;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        Object next2;
        String onesignalId;
        m53 m53Var = m53.f10350e;
        m53 m53Var2 = this.f9686c;
        m53Var2.getClass();
        MethodCall methodCall = this.f9684a;
        boolean zContentEquals = methodCall.method.contentEquals("OneSignal#setLanguage");
        MethodChannel.Result result = this.f9685b;
        if (zContentEquals) {
            String strM10582a = (String) methodCall.argument("language");
            tp4 tp4Var = (tp4) m33.m7375g();
            strM10582a.getClass();
            u52 u52Var = (u52) tp4Var.f16329e;
            wg3 wg3Var = (wg3) u52Var.f16782a.m10556a();
            if (strM10582a.length() == 0) {
                strM10582a = u52Var.f16783b.m10582a();
            }
            fm2.m3678D(wg3Var, "language", strM10582a, null, 12);
            m53Var2.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#getOnesignalId")) {
            tp4 tp4Var2 = (tp4) m33.m7375g();
            tk1 tk1Var = tk1.f16166a;
            mq1 mq1Var = tp4Var2.f16326b;
            String onesignalId2 = ((lq1) mq1Var.m10556a()).getOnesignalId();
            tk1Var.getClass();
            onesignalId = tk1.m10067b(onesignalId2) ? "" : ((lq1) mq1Var.m10556a()).getOnesignalId();
            m53Var2.m9744g(result, onesignalId.isEmpty() ? null : onesignalId);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#getExternalId")) {
            String externalId = ((lq1) ((tp4) m33.m7375g()).f16326b.m10556a()).getExternalId();
            onesignalId = externalId != null ? externalId : "";
            m53Var2.m9744g(result, onesignalId.isEmpty() ? null : onesignalId);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#addAliases")) {
            try {
                ((tp4) m33.m7375g()).m10099a((Map) methodCall.arguments);
                m53Var2.m9744g(result, null);
                return;
            } catch (ClassCastException e) {
                m53Var2.m9742e(result, "addAliases failed with error: " + e.getMessage() + "\n" + e.getStackTrace());
                return;
            }
        }
        if (methodCall.method.contentEquals("OneSignal#removeAliases")) {
            try {
                ((tp4) m33.m7375g()).m10102e((List) methodCall.arguments);
                m53Var2.m9744g(result, null);
                return;
            } catch (ClassCastException e2) {
                m53Var2.m9742e(result, "removeAliases failed with error: " + e2.getMessage() + "\n" + e2.getStackTrace());
                return;
            }
        }
        boolean zMatches = false;
        if (methodCall.method.contentEquals("OneSignal#addEmail")) {
            yp1 yp1VarM7375g = m33.m7375g();
            String str = (String) methodCall.arguments;
            tp4 tp4Var3 = (tp4) yp1VarM7375g;
            str.getClass();
            qd2.m9187b(gc2.DEBUG, "addEmail(email: " + str + ')');
            o53.f11607a.getClass();
            if (str.length() != 0) {
                Pattern patternCompile = Pattern.compile("^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$");
                patternCompile.getClass();
                zMatches = patternCompile.matcher(str).matches();
            }
            if (zMatches) {
                ((a94) tp4Var3.f16325a).m240i(p94.EMAIL, str, null);
            } else {
                qd2.m9187b(gc2.ERROR, "Cannot add invalid email address as subscription: ".concat(str));
            }
            m53Var2.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#removeEmail")) {
            yp1 yp1VarM7375g2 = m33.m7375g();
            String str2 = (String) methodCall.arguments;
            tp4 tp4Var4 = (tp4) yp1VarM7375g2;
            str2.getClass();
            qd2.m9187b(gc2.DEBUG, "removeEmail(email: " + str2 + ')');
            o53.f11607a.getClass();
            if (str2.length() != 0) {
                Pattern patternCompile2 = Pattern.compile("^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$");
                patternCompile2.getClass();
                zMatches = patternCompile2.matcher(str2).matches();
            }
            if (zMatches) {
                a94 a94Var = (a94) tp4Var4.f16325a;
                u83.f16831a.getClass();
                String strM10335a = u83.m10335a(str2);
                List list = a94Var.f169e.f16833a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof mq0) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    mq0 mq0Var = (mq0) next2;
                    if (mq0Var != null) {
                        b94 b94Var = mq0Var.f8260a;
                        if (nz1.m7903b(b94Var.getAddress(), str2) || nz1.m7903b(b94Var.getAddress(), strM10335a)) {
                            break;
                        }
                    }
                }
                mq0 mq0Var2 = (mq0) next2;
                if (mq0Var2 != null) {
                    a94Var.m242k(mq0Var2);
                }
            } else {
                qd2.m9187b(gc2.ERROR, "Cannot remove invalid email address as subscription: ".concat(str2));
            }
            m53Var2.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#addSms")) {
            yp1 yp1VarM7375g3 = m33.m7375g();
            String str3 = (String) methodCall.arguments;
            tp4 tp4Var5 = (tp4) yp1VarM7375g3;
            str3.getClass();
            qd2.m9187b(gc2.DEBUG, "addSms(sms: " + str3 + ')');
            o53.f11607a.getClass();
            if (str3.length() != 0) {
                Pattern patternCompile3 = Pattern.compile("^\\+?[1-9]\\d{1,14}$");
                patternCompile3.getClass();
                zMatches = patternCompile3.matcher(str3).matches();
            }
            if (zMatches) {
                ((a94) tp4Var5.f16325a).m240i(p94.SMS, str3, null);
            } else {
                qd2.m9187b(gc2.ERROR, "Cannot add invalid sms number as subscription: ".concat(str3));
            }
            m53Var2.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#removeSms")) {
            yp1 yp1VarM7375g4 = m33.m7375g();
            String str4 = (String) methodCall.arguments;
            tp4 tp4Var6 = (tp4) yp1VarM7375g4;
            str4.getClass();
            qd2.m9187b(gc2.DEBUG, "removeSms(sms: " + str4 + ')');
            o53.f11607a.getClass();
            if (str4.length() != 0) {
                Pattern patternCompile4 = Pattern.compile("^\\+?[1-9]\\d{1,14}$");
                patternCompile4.getClass();
                zMatches = patternCompile4.matcher(str4).matches();
            }
            if (zMatches) {
                a94 a94Var2 = (a94) tp4Var6.f16325a;
                u83.f16831a.getClass();
                String strM10335a2 = u83.m10335a(str4);
                List list2 = a94Var2.f169e.f16833a;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (obj2 instanceof d44) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    d44 d44Var = (d44) next;
                    if (d44Var != null) {
                        b94 b94Var2 = d44Var.f8260a;
                        if (nz1.m7903b(b94Var2.getAddress(), str4) || nz1.m7903b(b94Var2.getAddress(), strM10335a2)) {
                            break;
                        }
                    }
                }
                d44 d44Var2 = (d44) next;
                if (d44Var2 != null) {
                    a94Var2.m242k(d44Var2);
                }
            } else {
                qd2.m9187b(gc2.ERROR, "Cannot remove invalid sms number as subscription: ".concat(str4));
            }
            m53Var2.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#addTags")) {
            try {
                ((tp4) m33.m7375g()).m10100c((Map) methodCall.arguments);
                m53Var2.m9744g(result, null);
                return;
            } catch (ClassCastException e3) {
                m53Var2.m9742e(result, "addTags failed with error: " + e3.getMessage() + "\n" + e3.getStackTrace());
                return;
            }
        }
        if (methodCall.method.contentEquals("OneSignal#removeTags")) {
            try {
                ((tp4) m33.m7375g()).m10103f((List) methodCall.arguments);
                m53Var2.m9744g(result, null);
                return;
            } catch (ClassCastException e4) {
                m53Var2.m9742e(result, "deleteTags failed with error: " + e4.getMessage() + "\n" + e4.getStackTrace());
                return;
            }
        }
        if (methodCall.method.contentEquals("OneSignal#getTags")) {
            m53Var2.m9744g(result, jh2.m6514T(((wg3) ((tp4) m33.m7375g()).f16327c.m10556a()).getTags()));
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#lifecycleInit")) {
            ((tp4) m33.m7375g()).f16330f.m9400e(m53Var2);
            ((tp4) m33.m7375g()).f16330f.mo237d(m53Var2);
            m53Var2.m9744g(result, null);
            return;
        }
        if (!methodCall.method.contentEquals("OneSignal#trackEvent")) {
            m53Var2.m9743f(result);
            return;
        }
        String str5 = (String) methodCall.argument("name");
        Map map = (Map) methodCall.argument("properties");
        tp4 tp4Var7 = (tp4) m33.m7375g();
        str5.getClass();
        if (!im4.m4997p(str5, "trackEvent: name")) {
            z02.f20195a.getClass();
            if (z02.m11853c(map)) {
                zd0 zd0Var = (zd0) tp4Var7.f16328d;
                String appId = ((e60) zd0Var.f20443b.m10556a()).getAppId();
                mq1 mq1Var2 = zd0Var.f20442a;
                ((z53) zd0Var.f20444c).m11886d(new vj4(appId, ((lq1) mq1Var2.m10556a()).getOnesignalId(), ((lq1) mq1Var2.m10556a()).getExternalId(), System.currentTimeMillis(), str5, map != null ? z02.m11854d(map).toString() : null), false);
            } else {
                qd2.m9187b(gc2.ERROR, "Custom event properties are not JSON-serializable");
            }
        }
        m53Var2.m9744g(result, null);
    }
}
