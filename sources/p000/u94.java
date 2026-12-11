package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import io.ktor.sse.ServerSentEventKt;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u94 implements lp1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f16841a;

    /* JADX INFO: renamed from: b */
    public final pn1 f16842b;

    /* JADX INFO: renamed from: c */
    public final an1 f16843c;

    public u94(ck1 ck1Var, pn1 pn1Var, an1 an1Var) {
        ck1Var.getClass();
        pn1Var.getClass();
        an1Var.getClass();
        this.f16841a = ck1Var;
        this.f16842b = pn1Var;
        this.f16843c = an1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: a */
    public final Object m10339a(yv2 yv2Var, gy1 gy1Var, int i, int i2, z80 z80Var) throws Throwable {
        s94 s94Var;
        JSONObject jSONObject;
        gy1 gy1Var2;
        int i3;
        int i4;
        SecureRandom secureRandom;
        String str;
        String str2;
        yv2 yv2Var2;
        u94 u94Var = this;
        int i5 = i;
        if (z80Var instanceof s94) {
            s94Var = (s94) z80Var;
            int i6 = s94Var.f15274B;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                s94Var.f15274B = i6 - Integer.MIN_VALUE;
            } else {
                s94Var = new s94(u94Var, z80Var);
            }
        } else {
            s94Var = new s94(u94Var, z80Var);
        }
        Object obj = s94Var.f15285z;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i7 = s94Var.f15274B;
        if (i7 == 0) {
            AbstractC2425a.m6890b(obj);
            jSONObject = yv2Var.f20036a;
            jSONObject.getClass();
            SecureRandom secureRandom2 = new SecureRandom();
            String str3 = i5 + " new messages";
            s94Var.f15275a = u94Var;
            s94Var.f15276b = yv2Var;
            gy1Var2 = gy1Var;
            s94Var.f15277c = gy1Var2;
            s94Var.f15278d = jSONObject;
            s94Var.f15279e = secureRandom2;
            s94Var.f15280f = "os_group_undefined";
            s94Var.f15281v = str3;
            s94Var.f15282w = i5;
            i3 = i2;
            s94Var.f15283x = i3;
            i4 = -718463522;
            s94Var.f15284y = -718463522;
            s94Var.f15274B = 1;
            yy2 yy2Var = (yy2) u94Var.f16842b;
            kj0 kj0Var = in0.f7320a;
            Object objM11678K = ym4.m11678K(cj0.f2297b, new cz2(-718463522, "os_group_undefined", yy2Var, null), s94Var);
            if (objM11678K != vz1.getCOROUTINE_SUSPENDED()) {
                objM11678K = Unit.INSTANCE;
            }
            if (objM11678K == coroutine_suspended) {
                return coroutine_suspended;
            }
            secureRandom = secureRandom2;
            str = str3;
            str2 = "os_group_undefined";
            yv2Var2 = yv2Var;
        } else {
            if (i7 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i8 = s94Var.f15284y;
            int i9 = s94Var.f15283x;
            i5 = s94Var.f15282w;
            str = s94Var.f15281v;
            str2 = s94Var.f15280f;
            secureRandom = s94Var.f15279e;
            jSONObject = s94Var.f15278d;
            gy1Var2 = s94Var.f15277c;
            yv2Var2 = s94Var.f15276b;
            u94 u94Var2 = s94Var.f15275a;
            AbstractC2425a.m6890b(obj);
            i4 = i8;
            i3 = i9;
            u94Var = u94Var2;
        }
        int iNextInt = secureRandom.nextInt();
        u94Var.getClass();
        Intent intentPutExtra = gy1Var2.m4348a(i4).putExtra("onesignalData", jSONObject.toString()).putExtra("summary", str2);
        intentPutExtra.getClass();
        an1 an1Var = u94Var.f16843c;
        PendingIntent activity = PendingIntent.getActivity(gy1Var2.f6234a, iNextInt, intentPutExtra, 201326592);
        int iNextInt2 = secureRandom.nextInt();
        uv2 uv2Var = (uv2) an1Var;
        Intent intentPutExtra2 = uv2Var.m10495k(0).putExtra("summary", str2);
        intentPutExtra2.getClass();
        PendingIntent pendingIntentM10496l = uv2Var.m10496l(intentPutExtra2, iNextInt2);
        bv2 bv2Var = uv2Var.m10488d(yv2Var2).f17272a;
        bv2Var.getClass();
        bv2Var.f1773g = activity;
        bv2Var.f1765A.deleteIntent = pendingIntentM10496l;
        bv2Var.f1771e = bv2.m1652b(u94Var.m10341c().getPackageManager().getApplicationLabel(u94Var.m10341c().getApplicationInfo()));
        bv2Var.f1772f = bv2.m1652b(str);
        bv2Var.f1775i = i5;
        bv2Var.f1765A.icon = uv2Var.m10493i();
        bv2Var.m1656e(uv2Var.m10499o(uv2Var.m10490f("ic_onesignal_large_icon_default")));
        bv2Var.m1655d(8, true);
        bv2Var.m1655d(16, false);
        bv2Var.f1783q = str2;
        bv2Var.f1784r = true;
        try {
            bv2Var.f1790x = i3;
        } catch (Throwable unused) {
        }
        av2 av2Var = new av2(1);
        av2Var.m1260c(str);
        bv2Var.m1658g(av2Var);
        Notification notificationM1653a = bv2Var.m1653a();
        notificationM1653a.getClass();
        new xx2(u94Var.m10341c()).m11427a(i4, notificationM1653a);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0217 A[EDGE_INSN: B:113:0x0217->B:57:0x0217 BREAK  A[LOOP:0: B:38:0x01ac->B:117:0x01ac], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0199  */
    /* JADX WARN: Code duplicated, block: B:40:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:45:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:49:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:52:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:59:0x024f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0256 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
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
    /* JADX INFO: renamed from: b */
    public final Object m10340b(yv2 yv2Var, uv2.C2892a c2892a, int i, z80 z80Var) {
        t94 t94Var;
        JSONObject jSONObject;
        String strOptString;
        PendingIntent pendingIntentM10496l;
        uv2.C2892a c2892a2;
        yv2 yv2Var2;
        int i2;
        gy1 gy1Var;
        SecureRandom secureRandom;
        u94 u94Var;
        boolean z;
        Integer num;
        String str;
        PendingIntent pendingIntent;
        gy1 gy1Var2;
        yv2 yv2Var3;
        uv2.C2892a c2892a3;
        JSONObject jSONObject2;
        gy1 gy1Var3;
        boolean z2;
        Integer num2;
        PendingIntent pendingIntent2;
        SecureRandom secureRandom2;
        uv2.C2892a c2892a4;
        String str2;
        u94 u94Var2;
        JSONObject jSONObject3;
        boolean z3;
        Object objM11812f;
        Integer num3;
        u94 u94Var3;
        yv2 yv2Var4;
        JSONObject jSONObject4;
        String str3;
        gy1 gy1Var4;
        boolean z4;
        ArrayList<SpannableString> arrayList;
        Iterator it;
        String str4;
        String strConcat;
        an1 an1Var;
        PendingIntent activity;
        Notification notificationM1653a;
        String str5;
        String strValueOf;
        String string;
        on1 on1Var;
        String str6;
        SpannableString spannableString;
        if (z80Var instanceof t94) {
            t94Var = (t94) z80Var;
            int i3 = t94Var.f15968C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                t94Var.f15968C = i3 - Integer.MIN_VALUE;
            } else {
                t94Var = new t94(this, z80Var);
            }
        } else {
            t94Var = new t94(this, z80Var);
        }
        Object obj = t94Var.f15966A;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i4 = t94Var.f15968C;
        if (i4 == 0) {
            AbstractC2425a.m6890b(obj);
            boolean z5 = yv2Var.f20038c;
            jSONObject = yv2Var.f20036a;
            jSONObject.getClass();
            gy1 gy1Var5 = new gy1(m10341c());
            strOptString = jSONObject.optString("grp", null);
            SecureRandom secureRandom3 = new SecureRandom();
            int iNextInt = secureRandom3.nextInt();
            uv2 uv2Var = (uv2) this.f16843c;
            Intent intentPutExtra = uv2Var.m10495k(0).putExtra("summary", strOptString);
            intentPutExtra.getClass();
            pendingIntentM10496l = uv2Var.m10496l(intentPutExtra, iNextInt);
            strOptString.getClass();
            t94Var.f15969a = this;
            t94Var.f15970b = yv2Var;
            c2892a2 = c2892a;
            t94Var.f15971c = c2892a2;
            t94Var.f15972d = jSONObject;
            t94Var.f15973e = gy1Var5;
            t94Var.f15974f = strOptString;
            t94Var.f15975v = secureRandom3;
            t94Var.f15976w = pendingIntentM10496l;
            t94Var.f15978y = i;
            t94Var.f15979z = z5;
            t94Var.f15968C = 1;
            Object objM11809c = ((yy2) this.f16842b).m11809c(strOptString, true, t94Var);
            if (objM11809c != coroutine_suspended) {
                yv2Var2 = yv2Var;
                i2 = i;
                gy1Var = gy1Var5;
                secureRandom = secureRandom3;
                u94Var = this;
                z = z5;
                obj = objM11809c;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            boolean z6 = t94Var.f15979z;
            i2 = t94Var.f15978y;
            PendingIntent pendingIntent3 = t94Var.f15976w;
            secureRandom = t94Var.f15975v;
            strOptString = t94Var.f15974f;
            gy1Var = t94Var.f15973e;
            JSONObject jSONObject5 = t94Var.f15972d;
            c2892a2 = t94Var.f15971c;
            yv2Var2 = t94Var.f15970b;
            u94Var = t94Var.f15969a;
            AbstractC2425a.m6890b(obj);
            pendingIntentM10496l = pendingIntent3;
            jSONObject = jSONObject5;
            z = z6;
        } else {
            if (i4 == 2) {
                boolean z7 = t94Var.f15979z;
                i2 = t94Var.f15978y;
                num2 = t94Var.f15977x;
                pendingIntent2 = t94Var.f15976w;
                secureRandom2 = t94Var.f15975v;
                str2 = t94Var.f15974f;
                gy1Var3 = t94Var.f15973e;
                jSONObject3 = t94Var.f15972d;
                c2892a4 = t94Var.f15971c;
                yv2Var3 = t94Var.f15970b;
                u94Var2 = t94Var.f15969a;
                AbstractC2425a.m6890b(obj);
                z2 = z7;
                gy1 gy1Var6 = gy1Var3;
                c2892a3 = c2892a4;
                secureRandom = secureRandom2;
                gy1Var2 = gy1Var6;
                num = num2;
                pendingIntent = pendingIntent2;
                str = str2;
                jSONObject2 = jSONObject3;
                u94Var = u94Var2;
                z3 = z2;
                pn1 pn1Var = u94Var.f16842b;
                str.getClass();
                t94Var.f15969a = u94Var;
                t94Var.f15970b = yv2Var3;
                t94Var.f15971c = c2892a3;
                t94Var.f15972d = jSONObject2;
                t94Var.f15973e = gy1Var2;
                t94Var.f15974f = str;
                t94Var.f15975v = secureRandom;
                t94Var.f15976w = pendingIntent;
                t94Var.f15977x = num;
                t94Var.f15978y = i2;
                t94Var.f15979z = z3;
                t94Var.f15968C = 3;
                objM11812f = ((yy2) pn1Var).m11812f(str, t94Var);
                if (objM11812f != coroutine_suspended) {
                    num3 = num;
                    obj = objM11812f;
                    u94Var3 = u94Var;
                    yv2Var4 = yv2Var3;
                    jSONObject4 = jSONObject2;
                    str3 = str;
                    gy1Var4 = gy1Var2;
                    z4 = z3;
                }
                return coroutine_suspended;
            }
            if (i4 != 3) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z8 = t94Var.f15979z;
            i2 = t94Var.f15978y;
            num3 = t94Var.f15977x;
            pendingIntent = t94Var.f15976w;
            secureRandom = t94Var.f15975v;
            String str7 = t94Var.f15974f;
            gy1 gy1Var7 = t94Var.f15973e;
            JSONObject jSONObject6 = t94Var.f15972d;
            c2892a3 = t94Var.f15971c;
            yv2Var4 = t94Var.f15970b;
            u94Var3 = t94Var.f15969a;
            AbstractC2425a.m6890b(obj);
            gy1Var4 = gy1Var7;
            jSONObject4 = jSONObject6;
            str3 = str7;
            z4 = z8;
        }
        arrayList = new ArrayList();
        it = ((List) obj).iterator();
        str4 = null;
        while (true) {
            it = it;
            num3 = num3;
            strConcat = "";
            if (!it.hasNext()) {
                break;
            }
            on1Var = (on1) it.next();
            secureRandom = secureRandom;
            if (z4 == 0) {
                str6 = str4;
                if (on1Var.f12789a == yv2Var4.m11760a()) {
                }
            } else {
                str6 = str4;
            }
            String str8 = on1Var.f12793e;
            strConcat = str8 != null ? str8.concat(ServerSentEventKt.SPACE) : "";
            StringBuilder sbM1381t = ba0.m1381t(strConcat);
            sbM1381t.append(on1Var.f12794f);
            spannableString = new SpannableString(sbM1381t.toString());
            if (strConcat.length() > 0) {
                spannableString.setSpan(new StyleSpan(1), 0, strConcat.length(), 0);
            }
            arrayList.add(spannableString);
            str4 = str6 == null ? on1Var.f12791c : str6;
        }
        int iNextInt2 = secureRandom.nextInt();
        num3.getClass();
        int iIntValue = num3.intValue();
        str3.getClass();
        u94Var3.getClass();
        Intent intentPutExtra2 = gy1Var4.m4348a(iIntValue).putExtra("onesignalData", jSONObject4.toString()).putExtra("summary", str3);
        intentPutExtra2.getClass();
        an1Var = u94Var3.f16843c;
        activity = PendingIntent.getActivity(gy1Var4.f6234a, iNextInt2, intentPutExtra2, 201326592);
        if ((z4 != 0 || arrayList.size() <= 1) && (z4 != 0 || arrayList.size() <= 0)) {
            c2892a3.getClass();
            bv2 bv2Var = c2892a3.f17272a;
            bv2Var.getClass();
            bv2Var.f1768b.clear();
            uv2 uv2Var2 = (uv2) an1Var;
            uv2Var2.m10485a(jSONObject4, gy1Var4, bv2Var, num3.intValue(), str3);
            bv2Var.f1773g = activity;
            bv2Var.f1765A.deleteIntent = pendingIntent;
            bv2Var.m1655d(8, z4);
            bv2Var.m1655d(16, false);
            bv2Var.f1783q = str3;
            bv2Var.f1784r = true;
            try {
                bv2Var.f1790x = i2;
            } catch (Throwable unused) {
            }
            notificationM1653a = bv2Var.m1653a();
            notificationM1653a.getClass();
            uv2Var2.m10486b(c2892a3, notificationM1653a);
        } else {
            int size = arrayList.size() + (!z4);
            String strM4190D = gk5.m4190D("grp_msg", jSONObject4);
            String strM10603Q0 = strM4190D != null ? v74.m10603Q0(strM4190D, "$[notif_count]", "" + size) : size + " new messages";
            uv2 uv2Var3 = (uv2) an1Var;
            uv2.C2892a c2892aM10488d = uv2Var3.m10488d(yv2Var4);
            ou2 ou2Var = yv2Var4.f20037b;
            bv2 bv2Var2 = c2892aM10488d.f17272a;
            if (z4 != 0) {
                bv2Var2.getClass();
                bv2Var2.m1655d(8, true);
                bv2Var2.m1654c(0);
                bv2Var2.m1657f(null);
                Notification notification = bv2Var2.f1765A;
                notification.vibrate = null;
                str5 = null;
                notification.tickerText = bv2.m1652b(null);
            } else {
                str5 = null;
            }
            bv2Var2.getClass();
            bv2Var2.f1773g = activity;
            bv2Var2.f1765A.deleteIntent = pendingIntent;
            bv2Var2.f1771e = bv2.m1652b(u94Var3.m10341c().getPackageManager().getApplicationLabel(u94Var3.m10341c().getApplicationInfo()));
            bv2Var2.f1772f = bv2.m1652b(strM10603Q0);
            bv2Var2.f1775i = size;
            bv2Var2.f1765A.icon = uv2Var3.m10493i();
            bv2Var2.m1656e(uv2Var3.m10499o(uv2Var3.m10490f("ic_onesignal_large_icon_default")));
            bv2Var2.m1655d(8, z4);
            bv2Var2.m1655d(16, false);
            bv2Var2.f1783q = str3;
            bv2Var2.f1784r = true;
            try {
                bv2Var2.f1790x = i2;
            } catch (Throwable unused2) {
            }
            if (z4 == 0) {
                bv2Var2.f1765A.tickerText = bv2.m1652b(strM10603Q0);
            }
            av2 av2Var = new av2(1);
            if (z4 == 0) {
                ou2Var.getClass();
                if (ou2Var.f12924g != null) {
                    ou2Var.getClass();
                    strValueOf = String.valueOf(ou2Var.f12924g);
                } else {
                    strValueOf = str5;
                }
                String strConcat2 = strValueOf == null ? "" : strValueOf.concat(ServerSentEventKt.SPACE);
                ou2Var.getClass();
                String str9 = ou2Var.f12925h;
                if (str9 != null && (string = str9.toString()) != null) {
                    strConcat = string;
                }
                SpannableString spannableString2 = new SpannableString(strConcat2.concat(strConcat));
                if (strConcat2.length() > 0) {
                    spannableString2.setSpan(new StyleSpan(1), 0, strConcat2.length(), 0);
                }
                ((ArrayList) av2Var.f1126b).add(bv2.m1652b(spannableString2));
            }
            for (SpannableString spannableString3 : arrayList) {
                if (spannableString3 != null) {
                    ((ArrayList) av2Var.f1126b).add(bv2.m1652b(spannableString3));
                }
            }
            av2Var.m1260c(strM10603Q0);
            bv2Var2.m1658g(av2Var);
            notificationM1653a = bv2Var2.m1653a();
            notificationM1653a.getClass();
        }
        new xx2(u94Var3.m10341c()).m11427a(num3.intValue(), notificationM1653a);
        return Unit.INSTANCE;
        num = (Integer) obj;
        if (num == null) {
            Integer num4 = new Integer(secureRandom.nextInt());
            pn1 pn1Var2 = u94Var.f16842b;
            int iIntValue2 = num4.intValue();
            strOptString.getClass();
            t94Var.f15969a = u94Var;
            t94Var.f15970b = yv2Var2;
            t94Var.f15971c = c2892a2;
            t94Var.f15972d = jSONObject;
            t94Var.f15973e = gy1Var;
            t94Var.f15974f = strOptString;
            t94Var.f15975v = secureRandom;
            t94Var.f15976w = pendingIntentM10496l;
            t94Var.f15977x = num4;
            t94Var.f15978y = i2;
            t94Var.f15979z = z;
            boolean z9 = z;
            t94Var.f15968C = 2;
            kj0 kj0Var = in0.f7320a;
            int i5 = i2;
            JSONObject jSONObject7 = jSONObject;
            Object objM11678K = ym4.m11678K(cj0.f2297b, new cz2(iIntValue2, strOptString, (yy2) pn1Var2, null), t94Var);
            if (objM11678K != vz1.getCOROUTINE_SUSPENDED()) {
                objM11678K = Unit.INSTANCE;
            }
            if (objM11678K != coroutine_suspended) {
                yv2 yv2Var5 = yv2Var2;
                gy1Var3 = gy1Var;
                yv2Var3 = yv2Var5;
                z2 = z9 ? 1 : 0;
                num2 = num4;
                pendingIntent2 = pendingIntentM10496l;
                i2 = i5;
                secureRandom2 = secureRandom;
                c2892a4 = c2892a2;
                str2 = strOptString;
                u94Var2 = u94Var;
                jSONObject3 = jSONObject7;
                gy1 gy1Var8 = gy1Var3;
                c2892a3 = c2892a4;
                secureRandom = secureRandom2;
                gy1Var2 = gy1Var8;
                num = num2;
                pendingIntent = pendingIntent2;
                str = str2;
                jSONObject2 = jSONObject3;
                u94Var = u94Var2;
                z3 = z2;
                pn1 pn1Var3 = u94Var.f16842b;
                str.getClass();
                t94Var.f15969a = u94Var;
                t94Var.f15970b = yv2Var3;
                t94Var.f15971c = c2892a3;
                t94Var.f15972d = jSONObject2;
                t94Var.f15973e = gy1Var2;
                t94Var.f15974f = str;
                t94Var.f15975v = secureRandom;
                t94Var.f15976w = pendingIntent;
                t94Var.f15977x = num;
                t94Var.f15978y = i2;
                t94Var.f15979z = z3;
                t94Var.f15968C = 3;
                objM11812f = ((yy2) pn1Var3).m11812f(str, t94Var);
                if (objM11812f != coroutine_suspended) {
                    num3 = num;
                    obj = objM11812f;
                    u94Var3 = u94Var;
                    yv2Var4 = yv2Var3;
                    jSONObject4 = jSONObject2;
                    str3 = str;
                    gy1Var4 = gy1Var2;
                    z4 = z3;
                    arrayList = new ArrayList();
                    it = ((List) obj).iterator();
                    str4 = null;
                    while (true) {
                        it = it;
                        num3 = num3;
                        strConcat = "";
                        if (!it.hasNext()) {
                            break;
                            break;
                        }
                        on1Var = (on1) it.next();
                        secureRandom = secureRandom;
                        if (z4 == 0) {
                            str6 = str4;
                            if (on1Var.f12789a == yv2Var4.m11760a()) {
                            }
                        } else {
                            str6 = str4;
                        }
                        String str10 = on1Var.f12793e;
                        if (str10 != null) {
                        }
                        StringBuilder sbM1381t2 = ba0.m1381t(strConcat);
                        sbM1381t2.append(on1Var.f12794f);
                        spannableString = new SpannableString(sbM1381t2.toString());
                        if (strConcat.length() > 0) {
                            spannableString.setSpan(new StyleSpan(1), 0, strConcat.length(), 0);
                        }
                        arrayList.add(spannableString);
                        if (str6 == null) {
                        }
                    }
                    int iNextInt3 = secureRandom.nextInt();
                    num3.getClass();
                    int iIntValue3 = num3.intValue();
                    str3.getClass();
                    u94Var3.getClass();
                    Intent intentPutExtra3 = gy1Var4.m4348a(iIntValue3).putExtra("onesignalData", jSONObject4.toString()).putExtra("summary", str3);
                    intentPutExtra3.getClass();
                    an1Var = u94Var3.f16843c;
                    activity = PendingIntent.getActivity(gy1Var4.f6234a, iNextInt3, intentPutExtra3, 201326592);
                    if (z4 != 0) {
                        c2892a3.getClass();
                        bv2 bv2Var3 = c2892a3.f17272a;
                        bv2Var3.getClass();
                        bv2Var3.f1768b.clear();
                        uv2 uv2Var4 = (uv2) an1Var;
                        uv2Var4.m10485a(jSONObject4, gy1Var4, bv2Var3, num3.intValue(), str3);
                        bv2Var3.f1773g = activity;
                        bv2Var3.f1765A.deleteIntent = pendingIntent;
                        bv2Var3.m1655d(8, z4);
                        bv2Var3.m1655d(16, false);
                        bv2Var3.f1783q = str3;
                        bv2Var3.f1784r = true;
                        bv2Var3.f1790x = i2;
                        notificationM1653a = bv2Var3.m1653a();
                        notificationM1653a.getClass();
                        uv2Var4.m10486b(c2892a3, notificationM1653a);
                    } else {
                        c2892a3.getClass();
                        bv2 bv2Var4 = c2892a3.f17272a;
                        bv2Var4.getClass();
                        bv2Var4.f1768b.clear();
                        uv2 uv2Var5 = (uv2) an1Var;
                        uv2Var5.m10485a(jSONObject4, gy1Var4, bv2Var4, num3.intValue(), str3);
                        bv2Var4.f1773g = activity;
                        bv2Var4.f1765A.deleteIntent = pendingIntent;
                        bv2Var4.m1655d(8, z4);
                        bv2Var4.m1655d(16, false);
                        bv2Var4.f1783q = str3;
                        bv2Var4.f1784r = true;
                        bv2Var4.f1790x = i2;
                        notificationM1653a = bv2Var4.m1653a();
                        notificationM1653a.getClass();
                        uv2Var5.m10486b(c2892a3, notificationM1653a);
                    }
                    new xx2(u94Var3.m10341c()).m11427a(num3.intValue(), notificationM1653a);
                    return Unit.INSTANCE;
                }
            }
        } else {
            JSONObject jSONObject8 = jSONObject;
            str = strOptString;
            pendingIntent = pendingIntentM10496l;
            gy1Var2 = gy1Var;
            yv2Var3 = yv2Var2;
            c2892a3 = c2892a2;
            jSONObject2 = jSONObject8;
            z3 = z;
            pn1 pn1Var4 = u94Var.f16842b;
            str.getClass();
            t94Var.f15969a = u94Var;
            t94Var.f15970b = yv2Var3;
            t94Var.f15971c = c2892a3;
            t94Var.f15972d = jSONObject2;
            t94Var.f15973e = gy1Var2;
            t94Var.f15974f = str;
            t94Var.f15975v = secureRandom;
            t94Var.f15976w = pendingIntent;
            t94Var.f15977x = num;
            t94Var.f15978y = i2;
            t94Var.f15979z = z3;
            t94Var.f15968C = 3;
            objM11812f = ((yy2) pn1Var4).m11812f(str, t94Var);
            if (objM11812f != coroutine_suspended) {
                num3 = num;
                obj = objM11812f;
                u94Var3 = u94Var;
                yv2Var4 = yv2Var3;
                jSONObject4 = jSONObject2;
                str3 = str;
                gy1Var4 = gy1Var2;
                z4 = z3;
                arrayList = new ArrayList();
                it = ((List) obj).iterator();
                str4 = null;
                while (true) {
                    it = it;
                    num3 = num3;
                    strConcat = "";
                    if (!it.hasNext()) {
                        break;
                        break;
                    }
                    on1Var = (on1) it.next();
                    secureRandom = secureRandom;
                    if (z4 == 0) {
                        str6 = str4;
                        if (on1Var.f12789a == yv2Var4.m11760a()) {
                        }
                    } else {
                        str6 = str4;
                    }
                    String str11 = on1Var.f12793e;
                    if (str11 != null) {
                    }
                    StringBuilder sbM1381t3 = ba0.m1381t(strConcat);
                    sbM1381t3.append(on1Var.f12794f);
                    spannableString = new SpannableString(sbM1381t3.toString());
                    if (strConcat.length() > 0) {
                        spannableString.setSpan(new StyleSpan(1), 0, strConcat.length(), 0);
                    }
                    arrayList.add(spannableString);
                    if (str6 == null) {
                    }
                }
                int iNextInt4 = secureRandom.nextInt();
                num3.getClass();
                int iIntValue4 = num3.intValue();
                str3.getClass();
                u94Var3.getClass();
                Intent intentPutExtra4 = gy1Var4.m4348a(iIntValue4).putExtra("onesignalData", jSONObject4.toString()).putExtra("summary", str3);
                intentPutExtra4.getClass();
                an1Var = u94Var3.f16843c;
                activity = PendingIntent.getActivity(gy1Var4.f6234a, iNextInt4, intentPutExtra4, 201326592);
                if (z4 != 0) {
                    c2892a3.getClass();
                    bv2 bv2Var5 = c2892a3.f17272a;
                    bv2Var5.getClass();
                    bv2Var5.f1768b.clear();
                    uv2 uv2Var6 = (uv2) an1Var;
                    uv2Var6.m10485a(jSONObject4, gy1Var4, bv2Var5, num3.intValue(), str3);
                    bv2Var5.f1773g = activity;
                    bv2Var5.f1765A.deleteIntent = pendingIntent;
                    bv2Var5.m1655d(8, z4);
                    bv2Var5.m1655d(16, false);
                    bv2Var5.f1783q = str3;
                    bv2Var5.f1784r = true;
                    bv2Var5.f1790x = i2;
                    notificationM1653a = bv2Var5.m1653a();
                    notificationM1653a.getClass();
                    uv2Var6.m10486b(c2892a3, notificationM1653a);
                } else {
                    c2892a3.getClass();
                    bv2 bv2Var6 = c2892a3.f17272a;
                    bv2Var6.getClass();
                    bv2Var6.f1768b.clear();
                    uv2 uv2Var7 = (uv2) an1Var;
                    uv2Var7.m10485a(jSONObject4, gy1Var4, bv2Var6, num3.intValue(), str3);
                    bv2Var6.f1773g = activity;
                    bv2Var6.f1765A.deleteIntent = pendingIntent;
                    bv2Var6.m1655d(8, z4);
                    bv2Var6.m1655d(16, false);
                    bv2Var6.f1783q = str3;
                    bv2Var6.f1784r = true;
                    bv2Var6.f1790x = i2;
                    notificationM1653a = bv2Var6.m1653a();
                    notificationM1653a.getClass();
                    uv2Var7.m10486b(c2892a3, notificationM1653a);
                }
                new xx2(u94Var3.m10341c()).m11427a(num3.intValue(), notificationM1653a);
                return Unit.INSTANCE;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: c */
    public final Context m10341c() {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f16841a).f3046e;
        context.getClass();
        return context;
    }
}
