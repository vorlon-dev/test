package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.auth.Constants;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class by3 implements ic5, wd5, Continuation, InterfaceC2870ue {

    /* JADX INFO: renamed from: e */
    public static by3 f1862e;

    /* JADX INFO: renamed from: a */
    public Object f1863a;

    /* JADX INFO: renamed from: b */
    public Object f1864b;

    /* JADX INFO: renamed from: c */
    public Object f1865c;

    /* JADX INFO: renamed from: d */
    public Object f1866d;

    public by3(int i) {
        switch (i) {
            case 1:
                this.f1863a = new ArrayList();
                this.f1864b = new HashMap();
                this.f1865c = new HashMap();
                break;
            case 3:
                xp0 xp0Var = xp0.f19107f;
                this.f1864b = dc0.m2973N();
                this.f1865c = dc0.m2973N();
                this.f1866d = dc0.m2973N();
                this.f1863a = xp0Var;
                break;
            case 18:
                bm0 bm0Var = new bm0(20);
                this.f1863a = bm0Var;
                lb4 lb4Var = new lb4((lb4) null, bm0Var);
                this.f1865c = lb4Var;
                this.f1864b = lb4Var.m7135u();
                gf0 gf0Var = new gf0(1);
                this.f1866d = gf0Var;
                lb4Var.m7139y("require", new jb6(gf0Var));
                gf0Var.f5838a.put("internal.platform", wo5.f18487b);
                lb4Var.m7139y("runtime.counter", new jd5(Double.valueOf(0.0d)));
                break;
            case 20:
                this.f1863a = new HashMap();
                this.f1864b = new HashMap();
                this.f1865c = new HashMap();
                this.f1866d = new HashMap();
                break;
            default:
                this.f1863a = null;
                this.f1864b = null;
                this.f1865c = null;
                this.f1866d = new ArrayDeque();
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public static jk3 m1680c(List list, Map map, Comparator comparator) {
        by3 by3Var = new by3();
        by3Var.f1863a = list;
        by3Var.f1864b = map;
        Collections.sort(list, comparator);
        ik3 ik3Var = new ik3(list.size());
        int i = ik3Var.f7278b - 1;
        int size = list.size();
        while (i >= 0) {
            boolean z = (((long) (1 << i)) & ik3Var.f7277a) == 0;
            int iPow = (int) Math.pow(2.0d, i);
            i--;
            size -= iPow;
            if (z) {
                by3Var.m1689d(2, iPow, size);
            } else {
                by3Var.m1689d(2, iPow, size);
                size -= iPow;
                by3Var.m1689d(1, iPow, size);
            }
        }
        l52 l52Var = (n52) by3Var.f1865c;
        if (l52Var == null) {
            l52Var = jc4.f8334d;
        }
        return new jk3(l52Var, comparator);
    }

    /* JADX INFO: renamed from: k */
    public static synchronized by3 m1681k() {
        try {
            if (f1862e == null) {
                f1862e = new by3(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1862e;
    }

    /* JADX INFO: renamed from: A */
    public void m1682A(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.f1863a = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: B */
    public void m1683B(Bundle bundle) {
        bt5 bt5Var = (bt5) this.f1866d;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        SharedPreferences sharedPreferencesM1640S = bt5Var.m1640S();
        gu5 gu5Var = (gu5) bt5Var.f19021a;
        SharedPreferences.Editor editorEdit = sharedPreferencesM1640S.edit();
        int size = bundle2.size();
        String str = (String) this.f1863a;
        if (size == 0) {
            editorEdit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle2.keySet()) {
                Object obj = bundle2.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        ze5.m11973a();
                        if (gu5Var.f6168d.m3630Z(null, tq5.f16368P0)) {
                            if (obj instanceof String) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", CmcdData.STREAMING_FORMAT_SS);
                            } else if (obj instanceof Long) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", CmcdData.STREAM_TYPE_LIVE);
                            } else if (obj instanceof int[]) {
                                jSONObject.put("v", Arrays.toString((int[]) obj));
                                jSONObject.put("t", "ia");
                            } else if (obj instanceof long[]) {
                                jSONObject.put("v", Arrays.toString((long[]) obj));
                                jSONObject.put("t", "la");
                            } else if (obj instanceof Double) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", "d");
                            } else {
                                cs5 cs5Var = gu5Var.f6170f;
                                gu5.m4323m(cs5Var);
                                cs5Var.f3248f.m12036b(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                            jSONArray.put(jSONObject);
                        } else {
                            jSONObject.put("v", obj.toString());
                            if (obj instanceof String) {
                                jSONObject.put("t", CmcdData.STREAMING_FORMAT_SS);
                            } else if (obj instanceof Long) {
                                jSONObject.put("t", CmcdData.STREAM_TYPE_LIVE);
                            } else if (obj instanceof Double) {
                                jSONObject.put("t", "d");
                            } else {
                                cs5 cs5Var2 = gu5Var.f6170f;
                                gu5.m4323m(cs5Var2);
                                cs5Var2.f3248f.m12036b(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                            jSONArray.put(jSONObject);
                        }
                    } catch (JSONException e) {
                        cs5 cs5Var3 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var3);
                        cs5Var3.f3248f.m12036b(e, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.f1865c = bundle2;
    }

    /* JADX INFO: renamed from: C */
    public void m1684C(if6 if6Var, Iterator it, mg6 mg6Var) {
        tg6 tg6Var = (tg6) ((HashMap) this.f1864b).get(if6Var);
        if (tg6Var != null) {
            tg6Var.m10039a(if6Var, it, mg6Var);
            return;
        }
        tg6 tg6Var2 = (tg6) this.f1866d;
        if (tg6Var2 != null && !((HashMap) this.f1863a).containsKey(if6Var)) {
            tg6Var2.m10039a(if6Var, it, mg6Var);
        } else {
            while (it.hasNext()) {
                m1709z(if6Var, it.next(), mg6Var);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public String m1685D(String str) {
        String str2;
        String string = ((SharedPreferences) this.f1865c).getString(str, null);
        if (string == null) {
            return null;
        }
        if (!string.startsWith("ENCRYPTED:")) {
            return string;
        }
        kx4 kx4VarM6979y = kx4.m6979y((Context) this.f1864b, (String) this.f1863a);
        String strSubstring = string.substring(10);
        kx4VarM6979y.getClass();
        r55 r55Var = (r55) kx4VarM6979y.f9528b;
        if (r55Var == null) {
            Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to decrypt data");
            return null;
        }
        try {
            synchronized (r55Var) {
                bm0 bm0VarM9465s = ((r55) kx4VarM6979y.f9528b).m9465s();
                q65.m9066F();
                str2 = new String(((yk5) bm0VarM9465s.m1532H(rl5.f14870c, yk5.class)).mo1339a(Base64.decode(strSubstring, 2), null), StandardCharsets.UTF_8);
            }
            return str2;
        } catch (IllegalArgumentException | GeneralSecurityException e) {
            vc4.m10669v("Exception encountered while decrypting bytes:\n", e.getMessage(), "FirebearStorageCryptoHelper");
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public void m1686E() {
        this.f1865c = 16;
    }

    /* JADX INFO: renamed from: a */
    public void m1687a(t61 t61Var) {
        if (((ArrayList) this.f1863a).contains(t61Var)) {
            a73.m202m(t61Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.f1863a)) {
            ((ArrayList) this.f1863a).add(t61Var);
        }
        t61Var.mAdded = true;
    }

    /* JADX INFO: renamed from: b */
    public l52 m1688b(int i, int i2) {
        Map map = (Map) this.f1864b;
        List list = (List) this.f1863a;
        if (i2 == 0) {
            return jc4.f8334d;
        }
        if (i2 == 1) {
            Object obj = list.get(i);
            return new k52(obj, map.get(obj), null, null);
        }
        int i3 = i2 / 2;
        int i4 = i + i3;
        l52 l52VarM1688b = m1688b(i, i3);
        l52 l52VarM1688b2 = m1688b(i4 + 1, i3);
        Object obj2 = list.get(i4);
        return new k52(obj2, map.get(obj2), l52VarM1688b, l52VarM1688b2);
    }

    @Override // p000.InterfaceC2870ue
    public ListenableFuture call() {
        C0483bl c0483bl = (C0483bl) this.f1863a;
        int i = 0;
        r86 r86Var = new r86(c0483bl, i);
        ListenableFuture listenableFuture = (ListenableFuture) this.f1864b;
        vm0 vm0Var = vm0.f17763a;
        C2505m2 c2505m2M10629g = va1.m10629g(listenableFuture, r86Var, vm0Var);
        C2505m2 c2505m2M10629g2 = va1.m10629g(c2505m2M10629g, (u46) this.f1865c, (Executor) this.f1866d);
        t86 t86Var = new t86(c0483bl, c2505m2M10629g, c2505m2M10629g2, i);
        int i2 = ad6.f221a;
        return va1.m10629g(c2505m2M10629g2, new u46(4, fb6.m3591a(), t86Var), vm0Var);
    }

    /* JADX INFO: renamed from: d */
    public void m1689d(int i, int i2, int i3) {
        l52 l52VarM1688b = m1688b(i3 + 1, i2 - 1);
        Object obj = ((List) this.f1863a).get(i3);
        Map map = (Map) this.f1864b;
        n52 m52Var = i == 1 ? new m52(obj, map.get(obj), null, l52VarM1688b) : new k52(obj, map.get(obj), null, l52VarM1688b);
        if (((n52) this.f1865c) == null) {
            this.f1865c = m52Var;
            this.f1866d = m52Var;
        } else {
            ((n52) this.f1866d).mo6685n(m52Var);
            this.f1866d = m52Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        if (r8 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r8 == r2) goto L27;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m1690e(p000.z80 r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f1866d
            tg0 r0 = (p000.tg0) r0
            boolean r1 = r8 instanceof p000.yf0
            if (r1 == 0) goto L17
            r1 = r8
            yf0 r1 = (p000.yf0) r1
            int r2 = r1.f19639c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f19639c = r2
            goto L1c
        L17:
            yf0 r1 = new yf0
            r1.<init>(r7, r8)
        L1c:
            java.lang.Object r8 = r1.f19637a
            java.lang.Object r2 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r3 = r1.f19639c
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L3b
            if (r3 == r6) goto L37
            if (r3 != r5) goto L31
            kotlin.AbstractC2425a.m6890b(r8)
            goto L5d
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            return r4
        L37:
            kotlin.AbstractC2425a.m6890b(r8)
            goto L6a
        L3b:
            kotlin.AbstractC2425a.m6890b(r8)
            java.lang.Object r8 = r7.f1865c
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L60
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L4b
            goto L60
        L4b:
            jy1 r8 = r0.m10021h()
            bg0 r3 = new bg0
            r3.<init>(r0, r7, r4)
            r1.f19639c = r5
            java.lang.Object r8 = r8.mo6644e(r3, r1)
            if (r8 != r2) goto L5d
            goto L69
        L5d:
            if0 r8 = (p000.if0) r8
            goto L6c
        L60:
            r1.f19639c = r6
            r7 = 0
            java.lang.Object r8 = p000.tg0.m10019g(r0, r7, r1)
            if (r8 != r2) goto L6a
        L69:
            return r2
        L6a:
            if0 r8 = (p000.if0) r8
        L6c:
            r55 r7 = r0.f16085h
            r7.m9462o(r8)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.by3.m1690e(z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: f */
    public t61 m1691f(String str) {
        y71 y71Var = (y71) ((HashMap) this.f1864b).get(str);
        if (y71Var != null) {
            return y71Var.f19461c;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public t61 m1692g(String str) {
        t61 t61VarFindFragmentByWho;
        for (y71 y71Var : ((HashMap) this.f1864b).values()) {
            if (y71Var != null && (t61VarFindFragmentByWho = y71Var.f19461c.findFragmentByWho(str)) != null) {
                return t61VarFindFragmentByWho;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public ArrayList m1693h() {
        ArrayList arrayList = new ArrayList();
        for (y71 y71Var : ((HashMap) this.f1864b).values()) {
            if (y71Var != null) {
                arrayList.add(y71Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public ArrayList m1694i() {
        ArrayList arrayList = new ArrayList();
        for (y71 y71Var : ((HashMap) this.f1864b).values()) {
            if (y71Var != null) {
                arrayList.add(y71Var.f19461c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public List m1695j() {
        ArrayList arrayList;
        if (((ArrayList) this.f1863a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f1863a)) {
            arrayList = new ArrayList((ArrayList) this.f1863a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public boolean m1696l(Context context) {
        if (((Boolean) this.f1865c) == null) {
            this.f1865c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.f1864b).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f1865c).booleanValue();
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public void mo224m(pb5 pb5Var) {
        qd5 qd5Var = new qd5(2, ((ue5) pb5Var).f16940b, (String) this.f1863a, (String) this.f1864b);
        sb5 sb5Var = (sb5) ((m75) this.f1866d).f10401b;
        kx4 kx4Var = new kx4(this, (va5) this.f1865c);
        sb5Var.getClass();
        jb5 jb5Var = sb5Var.f15333b;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/accounts/mfaEnrollment:withdraw", sb5Var.f15337f), qd5Var, kx4Var, new rg5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: n */
    public boolean m1697n(Context context) {
        if (((Boolean) this.f1864b) == null) {
            this.f1864b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!((Boolean) this.f1864b).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f1864b).booleanValue();
    }

    /* JADX INFO: renamed from: o */
    public void m1698o(y71 y71Var) {
        t61 t61Var = y71Var.f19461c;
        String str = t61Var.mWho;
        HashMap map = (HashMap) this.f1864b;
        if (map.get(str) != null) {
            return;
        }
        map.put(t61Var.mWho, y71Var);
        if (t61Var.mRetainInstanceChangedWhileDetached) {
            boolean z = t61Var.mRetainInstance;
            u71 u71Var = (u71) this.f1866d;
            if (z) {
                u71Var.m10324e(t61Var);
            } else {
                u71Var.m10328i(t61Var);
            }
            t61Var.mRetainInstanceChangedWhileDetached = false;
        }
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + t61Var);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m1699p(y71 y71Var) {
        HashMap map = (HashMap) this.f1864b;
        t61 t61Var = y71Var.f19461c;
        if (t61Var.mRetainInstance) {
            ((u71) this.f1866d).m10328i(t61Var);
        }
        if (map.get(t61Var.mWho) == y71Var && ((y71) map.put(t61Var.mWho, null)) != null && q71.m9101J(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + t61Var);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m1700q(j64 j64Var) {
        synchronized (this.f1863a) {
            try {
                if (((j64) this.f1865c) != null) {
                    return;
                }
                this.f1865c = j64Var;
                boolean zIsEmpty = ((HashSet) this.f1864b).isEmpty();
                if (zIsEmpty) {
                    ((eg2) this.f1866d).f4322E.mo1995b(j64Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: r */
    public Object m1701r(z80 z80Var) throws Throwable {
        ur3 ur3Var;
        fr2 fr2Var;
        dr2 dr2Var;
        Throwable th;
        dr2 dr2Var2;
        e40 e40Var = (e40) this.f1864b;
        if (z80Var instanceof ur3) {
            ur3Var = (ur3) z80Var;
            int i = ur3Var.f17147d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ur3Var.f17147d = i - Integer.MIN_VALUE;
            } else {
                ur3Var = new ur3(this, z80Var);
            }
        } else {
            ur3Var = new ur3(this, z80Var);
        }
        Object obj = ur3Var.f17145b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ur3Var.f17147d;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                if (e40Var.isCompleted()) {
                    return Unit.INSTANCE;
                }
                fr2Var = (fr2) this.f1863a;
                ur3Var.f17144a = fr2Var;
                ur3Var.f17147d = 1;
                if (fr2Var.m3855d(ur3Var) != coroutine_suspended) {
                }
                dr2Var = fr2Var;
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dr2Var2 = ur3Var.f17144a;
                try {
                    AbstractC2425a.m6890b(obj);
                    dr2Var2 = dr2Var2;
                    Unit unit = Unit.INSTANCE;
                    e40Var.m1801z(unit);
                    ((fr2) dr2Var2).m3857f(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    ((fr2) dr2Var2).m3857f(null);
                    throw th;
                }
            }
            dr2 dr2Var3 = ur3Var.f17144a;
            AbstractC2425a.m6890b(obj);
            dr2Var = dr2Var3;
            dr2Var = fr2Var;
            if (e40Var.isCompleted()) {
                Unit unit2 = Unit.INSTANCE;
                ((fr2) dr2Var).m3857f(null);
                return unit2;
            }
            ur3Var.f17144a = dr2Var;
            ur3Var.f17147d = 2;
            if (m1690e(ur3Var) != coroutine_suspended) {
                dr2Var2 = dr2Var;
                Unit unit3 = Unit.INSTANCE;
                e40Var.m1801z(unit3);
                ((fr2) dr2Var2).m3857f(null);
                return unit3;
            }
            dr2Var = fr2Var;
            return coroutine_suspended;
        } catch (Throwable th3) {
            dr2 dr2Var4 = dr2Var;
            th = th3;
            dr2Var2 = dr2Var4;
            ((fr2) dr2Var2).m3857f(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public Bundle m1702s(Bundle bundle, String str) {
        HashMap map = (HashMap) this.f1865c;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fe A[Catch: NumberFormatException | JSONException -> 0x010b, NumberFormatException | JSONException -> 0x010b, TRY_LEAVE, TryCatch #0 {NumberFormatException | JSONException -> 0x010b, blocks: (B:10:0x0031, B:24:0x0065, B:24:0x0065, B:26:0x0072, B:26:0x0072, B:28:0x0084, B:28:0x0084, B:29:0x008d, B:29:0x008d, B:51:0x00fe, B:51:0x00fe, B:33:0x009a, B:33:0x009a, B:35:0x00a7, B:35:0x00a7, B:37:0x00b9, B:37:0x00b9, B:38:0x00c2, B:38:0x00c2, B:42:0x00ce, B:42:0x00ce, B:46:0x00de, B:46:0x00de, B:50:0x00f2, B:50:0x00f2), top: B:63:0x0031, outer: #1 }] */
    /* JADX INFO: renamed from: t */
    public Bundle m1703t() {
        bt5 bt5Var = (bt5) this.f1866d;
        if (((Bundle) this.f1865c) == null) {
            String str = (String) this.f1863a;
            SharedPreferences sharedPreferencesM1640S = bt5Var.m1640S();
            gu5 gu5Var = (gu5) bt5Var.f19021a;
            String string = sharedPreferencesM1640S.getString(str, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode == 3445 && string3.equals("la")) {
                                                ze5.m11973a();
                                                if (gu5Var.f6168d.m3630Z(null, tq5.f16368P0)) {
                                                    JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                                    int length = jSONArray2.length();
                                                    long[] jArr = new long[length];
                                                    for (int i2 = 0; i2 < length; i2++) {
                                                        jArr[i2] = jSONArray2.optLong(i2);
                                                    }
                                                    bundle.putLongArray(string2, jArr);
                                                }
                                            } else {
                                                cs5 cs5Var = gu5Var.f6170f;
                                                gu5.m4323m(cs5Var);
                                                cs5Var.f3248f.m12036b(string3, "Unrecognized persisted bundle type. Type");
                                            }
                                        } else if (string3.equals("ia")) {
                                            ze5.m11973a();
                                            if (gu5Var.f6168d.m3630Z(null, tq5.f16368P0)) {
                                                JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                                int length2 = jSONArray3.length();
                                                int[] iArr = new int[length2];
                                                for (int i3 = 0; i3 < length2; i3++) {
                                                    iArr[i3] = jSONArray3.optInt(i3);
                                                }
                                                bundle.putIntArray(string2, iArr);
                                            }
                                        } else {
                                            cs5 cs5Var2 = gu5Var.f6170f;
                                            gu5.m4323m(cs5Var2);
                                            cs5Var2.f3248f.m12036b(string3, "Unrecognized persisted bundle type. Type");
                                        }
                                    } else if (string3.equals(CmcdData.STREAMING_FORMAT_SS)) {
                                        bundle.putString(string2, jSONObject.getString("v"));
                                    } else {
                                        cs5 cs5Var3 = gu5Var.f6170f;
                                        gu5.m4323m(cs5Var3);
                                        cs5Var3.f3248f.m12036b(string3, "Unrecognized persisted bundle type. Type");
                                    }
                                } else if (string3.equals(CmcdData.STREAM_TYPE_LIVE)) {
                                    bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                                } else {
                                    cs5 cs5Var4 = gu5Var.f6170f;
                                    gu5.m4323m(cs5Var4);
                                    cs5Var4.f3248f.m12036b(string3, "Unrecognized persisted bundle type. Type");
                                }
                            } else if (string3.equals("d")) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else {
                                cs5 cs5Var5 = gu5Var.f6170f;
                                gu5.m4323m(cs5Var5);
                                cs5Var5.f3248f.m12036b(string3, "Unrecognized persisted bundle type. Type");
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            cs5 cs5Var6 = gu5Var.f6170f;
                            gu5.m4323m(cs5Var6);
                            cs5Var6.f3248f.m12035a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f1865c = bundle;
                } catch (JSONException unused2) {
                    cs5 cs5Var7 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var7);
                    cs5Var7.f3248f.m12035a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.f1865c) == null) {
                this.f1865c = (Bundle) this.f1864b;
            }
        }
        Bundle bundle2 = (Bundle) this.f1865c;
        lh0.m7228k(bundle2);
        return new Bundle(bundle2);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        RecaptchaAction recaptchaAction = (RecaptchaAction) this.f1864b;
        FirebaseAuth firebaseAuth = (FirebaseAuth) this.f1865c;
        String str = (String) this.f1863a;
        f55 f55Var = (f55) this.f1866d;
        if (task.isSuccessful()) {
            return Tasks.forResult(task.getResult());
        }
        Exception exception = task.getException();
        lh0.m7228k(exception);
        SparseArray sparseArray = za5.f20401a;
        if (!(exception instanceof n01 ? ((n01) exception).f10904a.endsWith("MISSING_RECAPTCHA_TOKEN") : false)) {
            Log.e("RecaptchaCallWrapper", "Initial task failed for action " + String.valueOf(recaptchaAction) + "with exception - " + exception.getMessage());
            return Tasks.forException(exception);
        }
        if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
            Log.i("RecaptchaCallWrapper", "Falling back to recaptcha enterprise flow for action ".concat(String.valueOf(recaptchaAction)));
        }
        if (firebaseAuth.m2231u() == null) {
            C0017ab c0017ab = new C0017ab(firebaseAuth.f2655a, firebaseAuth);
            synchronized (firebaseAuth) {
                firebaseAuth.f2666l = c0017ab;
            }
        }
        C0017ab c0017abM2231u = firebaseAuth.m2231u();
        return c0017abM2231u.m294i(str, Boolean.FALSE, recaptchaAction).continueWithTask(f55Var).continueWithTask(new lb4(str, c0017abM2231u, recaptchaAction, f55Var, 15));
    }

    /* JADX INFO: renamed from: u */
    public i95 m1704u(JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        hb5 hb5VarM4470a;
        try {
            String string = jSONObject.getString("cachedTokenState");
            String string2 = jSONObject.getString("applicationName");
            boolean z = jSONObject.getBoolean("anonymous");
            String string3 = jSONObject.getString("version");
            String str = string3 != null ? string3 : "2";
            JSONArray jSONArray3 = jSONObject.getJSONArray("userInfos");
            int length = jSONArray3.length();
            if (length == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(jg6.m6500i(jSONArray3.getString(i)));
            }
            i95 i95Var = new i95(C0618a.m2197f(string2), arrayList);
            if (!TextUtils.isEmpty(string)) {
                i95Var.f7078a = ue5.m10376i(string);
            }
            if (!z) {
                i95Var.f7085w = Boolean.FALSE;
            }
            i95Var.f7084v = str;
            if (jSONObject.has("userMetadata") && (hb5VarM4470a = hb5.m4470a(jSONObject.getJSONObject("userMetadata"))) != null) {
                i95Var.f7086x = hb5VarM4470a;
            }
            if (jSONObject.has("userMultiFactorInfo") && (jSONArray2 = jSONObject.getJSONArray("userMultiFactorInfo")) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject2 = new JSONObject(jSONArray2.getString(i2));
                    String strOptString = jSONObject2.optString("factorIdKey");
                    arrayList2.add(Constants.SIGN_IN_METHOD_PHONE.equals(strOptString) ? bb3.m1397l(jSONObject2) : Objects.equals(strOptString, "totp") ? sj4.m9851l(jSONObject2) : null);
                }
                i95Var.mo4878m(arrayList2);
            }
            if (jSONObject.has("passkeyInfo") && (jSONArray = jSONObject.getJSONArray("passkeyInfo")) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    arrayList3.add(oi5.m8147i(new JSONObject(jSONArray.getString(i3))));
                }
                i95Var.f7077B = arrayList3;
            }
            return i95Var;
        } catch (g75 e) {
            e = e;
            Log.wtf(((zc2) this.f1866d).f20429a, e);
            return null;
        } catch (ArrayIndexOutOfBoundsException e2) {
            e = e2;
            Log.wtf(((zc2) this.f1866d).f20429a, e);
            return null;
        } catch (IllegalArgumentException e3) {
            e = e3;
            Log.wtf(((zc2) this.f1866d).f20429a, e);
            return null;
        } catch (JSONException e4) {
            e = e4;
            Log.wtf(((zc2) this.f1866d).f20429a, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public mi5 m1705v(lb4 lb4Var, kv5... kv5VarArr) {
        mi5 mi5VarM4977G = mi5.f10626n;
        for (kv5 kv5Var : kv5VarArr) {
            mi5VarM4977G = im4.m4977G(kv5Var);
            yk3.m11639E((lb4) this.f1865c);
            if ((mi5VarM4977G instanceof xi5) || (mi5VarM4977G instanceof ai5)) {
                mi5VarM4977G = ((bm0) this.f1863a).m1542S(lb4Var, mi5VarM4977G);
            }
        }
        return mi5VarM4977G;
    }

    /* JADX INFO: renamed from: w */
    public yo5 m1706w() throws GeneralSecurityException {
        Integer num = (Integer) this.f1863a;
        if (num == null) {
            nl5.m7797e("Key size is not set");
            return null;
        }
        if (((Integer) this.f1864b) == null) {
            nl5.m7797e("IV size is not set");
            return null;
        }
        if (((ll5) this.f1866d) == null) {
            nl5.m7797e("Variant is not set");
            return null;
        }
        if (((Integer) this.f1865c) != null) {
            return new yo5(num.intValue(), ((Integer) this.f1864b).intValue(), ((Integer) this.f1865c).intValue(), (ll5) this.f1866d);
        }
        nl5.m7797e("Tag size is not set");
        return null;
    }

    /* JADX INFO: renamed from: x */
    public void m1707x(int i) throws GeneralSecurityException {
        if (i != 12 && i != 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i)));
        }
        this.f1864b = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: y */
    public void m1708y(String str, String str2) {
        String strEncodeToString;
        kx4 kx4VarM6979y = kx4.m6979y((Context) this.f1864b, (String) this.f1863a);
        kx4VarM6979y.getClass();
        lh0.m7228k(str2);
        r55 r55Var = (r55) kx4VarM6979y.f9528b;
        String str3 = null;
        if (r55Var == null) {
            Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to encrypt data");
        } else {
            try {
                synchronized (r55Var) {
                    try {
                        bm0 bm0VarM9465s = ((r55) kx4VarM6979y.f9528b).m9465s();
                        q65.m9066F();
                        strEncodeToString = Base64.encodeToString(((yk5) bm0VarM9465s.m1532H(rl5.f14870c, yk5.class)).mo1340b(str2.getBytes(StandardCharsets.UTF_8), null), 2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                str3 = strEncodeToString;
            } catch (GeneralSecurityException e) {
                vc4.m10669v("Exception encountered while encrypting bytes:\n", e.getMessage(), "FirebearStorageCryptoHelper");
            }
        }
        if (str3 != null) {
            ((SharedPreferences) this.f1865c).edit().putString(str, "ENCRYPTED:".concat(str3)).apply();
        }
    }

    /* JADX INFO: renamed from: z */
    public void m1709z(if6 if6Var, Object obj, mg6 mg6Var) {
        rg6 rg6Var = (rg6) ((HashMap) this.f1863a).get(if6Var);
        if (rg6Var != null) {
            rg6Var.m9511a(if6Var, obj, mg6Var);
        } else {
            ((rg6) this.f1865c).m9511a(if6Var, obj, mg6Var);
        }
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String str = (String) this.f1864b;
        if (str != null) {
            jSONObject2.put("verificationCode", str);
        }
        jSONObject.put("totpVerificationInfo", jSONObject2);
        jSONObject.put("mfaPendingCredential", (String) this.f1863a);
        String str2 = (String) this.f1865c;
        if (str2 != null) {
            jSONObject.put("tenantId", str2);
        }
        String str3 = (String) this.f1866d;
        if (str3 != null) {
            jSONObject.put("mfaEnrollmentId", str3);
        }
        return jSONObject.toString();
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        ((va5) this.f1865c).mo7394a(g36.m4036w(str));
    }

    public by3(bt5 bt5Var, String str) {
        this.f1866d = bt5Var;
        lh0.m7225h(str);
        this.f1863a = str;
        this.f1864b = new Bundle();
    }

    public by3(i56 i56Var) {
        this.f1863a = new HashMap(i56Var.f6976a);
        this.f1864b = new HashMap(i56Var.f6977b);
        this.f1865c = new HashMap(i56Var.f6978c);
        this.f1866d = new HashMap(i56Var.f6979d);
    }

    public /* synthetic */ by3(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1863a = obj;
        this.f1864b = obj2;
        this.f1865c = obj3;
        this.f1866d = obj4;
    }
}
