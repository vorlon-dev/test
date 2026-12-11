package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class fm2 implements al1 {

    /* JADX INFO: renamed from: a */
    public fm2 f5134a;

    /* JADX INFO: renamed from: b */
    public final String f5135b;

    /* JADX INFO: renamed from: c */
    public final Map f5136c;

    /* JADX INFO: renamed from: d */
    public final qt0 f5137d;

    public fm2(fm2 fm2Var, String str) throws Exception {
        this.f5134a = fm2Var;
        this.f5135b = str;
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        mapSynchronizedMap.getClass();
        this.f5136c = mapSynchronizedMap;
        this.f5137d = new qt0();
        fm2 fm2Var2 = this.f5134a;
        if (fm2Var2 != null && str == null) {
            throw new Exception("If parent model is set, parent property must also be set.");
        }
        if (fm2Var2 == null && str != null) {
            throw new Exception("If parent property is set, parent model must also be set.");
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m3676B(fm2 fm2Var, String str, Boolean bool) {
        fm2Var.m3700z(str, bool, "NORMAL", false);
    }

    /* JADX INFO: renamed from: C */
    public static void m3677C(wg3 wg3Var, String str, Double d) {
        wg3Var.m3700z(str, d, "NORMAL", false);
    }

    /* JADX INFO: renamed from: D */
    public static void m3678D(fm2 fm2Var, String str, String str2, String str3, int i) {
        if ((i & 4) != 0) {
            str3 = "NORMAL";
        }
        fm2Var.getClass();
        str.getClass();
        fm2Var.m3700z(str, str2, str3, false);
    }

    /* JADX INFO: renamed from: E */
    public static void m3679E(fm2 fm2Var, String str, String str2, int i) {
        String str3 = (i & 4) != 0 ? "NORMAL" : "HYDRATE";
        fm2Var.getClass();
        str.getClass();
        str2.getClass();
        fm2Var.m3700z(str, str2, str3, false);
    }

    /* JADX INFO: renamed from: e */
    public static BigDecimal m3680e(fm2 fm2Var, String str) {
        BigDecimal bigDecimal = null;
        Object objM3693k = fm2Var.m3693k(str, null);
        if (objM3693k != null) {
            if (objM3693k instanceof Integer) {
                bigDecimal = new BigDecimal(((Number) objM3693k).intValue());
            } else if (objM3693k instanceof Long) {
                bigDecimal = new BigDecimal(((Number) objM3693k).longValue());
            } else if (objM3693k instanceof Float) {
                bigDecimal = new BigDecimal(((Number) objM3693k).floatValue());
            } else if (objM3693k instanceof Double) {
                bigDecimal = new BigDecimal(((Number) objM3693k).doubleValue());
            } else {
                bigDecimal = objM3693k instanceof String ? new BigDecimal((String) objM3693k) : (BigDecimal) objM3693k;
            }
        }
        bigDecimal.getClass();
        return bigDecimal;
    }

    /* JADX INFO: renamed from: l */
    public static Boolean m3681l(fm2 fm2Var, String str) {
        return (Boolean) fm2Var.m3693k(str, null);
    }

    /* JADX INFO: renamed from: m */
    public static Double m3682m(wg3 wg3Var, String str) {
        Object objM3693k = wg3Var.m3693k(str, null);
        if (objM3693k == null) {
            return null;
        }
        if (objM3693k instanceof Double) {
            return (Double) objM3693k;
        }
        if (objM3693k instanceof Float) {
            return Double.valueOf(((Number) objM3693k).floatValue());
        }
        if (objM3693k instanceof Integer) {
            return Double.valueOf(((Number) objM3693k).intValue());
        }
        return objM3693k instanceof Long ? Double.valueOf(((Number) objM3693k).longValue()) : (Double) objM3693k;
    }

    /* JADX INFO: renamed from: t */
    public static void m3683t(fm2 fm2Var, String str, String str2, int i) {
        boolean z = (i & 8) == 0;
        str2.getClass();
        fm2Var.m3700z(str, str2, "NORMAL", z);
    }

    /* JADX INFO: renamed from: u */
    public static void m3684u(fm2 fm2Var, String str, BigDecimal bigDecimal) {
        fm2Var.m3700z(str, bigDecimal.toString(), "NORMAL", false);
    }

    /* JADX INFO: renamed from: v */
    public static void m3685v(fm2 fm2Var, String str, boolean z, int i) {
        String str2 = (i & 4) != 0 ? "NORMAL" : "HYDRATE";
        boolean z2 = (i & 8) == 0;
        fm2Var.getClass();
        fm2Var.m3700z(str, Boolean.valueOf(z), str2, z2);
    }

    /* JADX INFO: renamed from: w */
    public static void m3686w(fm2 fm2Var, String str, int i, String str2, int i2) {
        if ((i2 & 4) != 0) {
            str2 = "NORMAL";
        }
        fm2Var.m3700z(str, Integer.valueOf(i), str2, false);
    }

    /* JADX INFO: renamed from: x */
    public static void m3687x(fm2 fm2Var, String str, List list, int i) {
        fm2Var.m3700z(str, list, (i & 4) != 0 ? "NORMAL" : "REMOTE_FEATURE_FLAGS", false);
    }

    /* JADX INFO: renamed from: y */
    public static void m3688y(fm2 fm2Var, String str, long j) {
        fm2Var.getClass();
        fm2Var.m3700z(str, Long.valueOf(j), "NORMAL", false);
    }

    /* JADX INFO: renamed from: F */
    public final JSONObject m3689F() {
        JSONObject jSONObject = new JSONObject();
        synchronized (this.f5136c) {
            try {
                for (Map.Entry entry : this.f5136c.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof fm2) {
                        jSONObject.put((String) entry.getKey(), ((fm2) value).m3689F());
                    } else if (value instanceof List) {
                        JSONArray jSONArray = new JSONArray();
                        for (Object obj : (List) value) {
                            if (obj instanceof fm2) {
                                jSONArray.put(((fm2) obj).m3689F());
                            } else {
                                jSONArray.put(obj);
                            }
                        }
                        jSONObject.put((String) entry.getKey(), jSONArray);
                    } else {
                        jSONObject.put((String) entry.getKey(), value);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public List mo3319a(JSONArray jSONArray, String str) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public fm2 mo3320b(String str, JSONObject jSONObject) {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3690f(String str, l91 l91Var) {
        Boolean bool = (Boolean) m3693k(str, l91Var);
        bool.getClass();
        return bool.booleanValue();
    }

    public final Map<String, Object> getData() {
        return this.f5136c;
    }

    public boolean getHasSubscribers() {
        return h10.m4393w0(this.f5137d.f14378a);
    }

    public final String getId() {
        String str = (String) m3693k(TtmlNode.ATTR_ID, null);
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: i */
    public final int m3691i(String str, l91 l91Var) {
        Integer numM3694n = m3694n(str, l91Var);
        numM3694n.getClass();
        return numM3694n.intValue();
    }

    /* JADX INFO: renamed from: j */
    public final long m3692j(String str, l91 l91Var) {
        Long lM3695o = m3695o(str, l91Var);
        lM3695o.getClass();
        return lM3695o.longValue();
    }

    /* JADX INFO: renamed from: k */
    public final Object m3693k(String str, l91 l91Var) {
        Object objInvoke;
        str.getClass();
        synchronized (this.f5136c) {
            try {
                if (this.f5136c.containsKey(str) || l91Var == null) {
                    objInvoke = this.f5136c.get(str);
                } else {
                    objInvoke = l91Var.invoke();
                    this.f5136c.put(str, objInvoke);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objInvoke;
    }

    /* JADX INFO: renamed from: n */
    public final Integer m3694n(String str, l91 l91Var) {
        Object objM3693k = m3693k(str, l91Var);
        if (objM3693k == null) {
            return null;
        }
        if (objM3693k instanceof Integer) {
            return (Integer) objM3693k;
        }
        if (objM3693k instanceof Long) {
            return Integer.valueOf((int) ((Number) objM3693k).longValue());
        }
        if (objM3693k instanceof Float) {
            return Integer.valueOf((int) ((Number) objM3693k).floatValue());
        }
        return objM3693k instanceof Double ? Integer.valueOf((int) ((Number) objM3693k).doubleValue()) : (Integer) objM3693k;
    }

    /* JADX INFO: renamed from: o */
    public final Long m3695o(String str, l91 l91Var) {
        Object objM3693k = m3693k(str, l91Var);
        if (objM3693k == null) {
            return null;
        }
        if (objM3693k instanceof Long) {
            return (Long) objM3693k;
        }
        if (objM3693k instanceof Integer) {
            return Long.valueOf(((Number) objM3693k).intValue());
        }
        if (objM3693k instanceof Float) {
            return Long.valueOf((long) ((Number) objM3693k).floatValue());
        }
        return objM3693k instanceof Double ? Long.valueOf((long) ((Number) objM3693k).doubleValue()) : (Long) objM3693k;
    }

    /* JADX INFO: renamed from: p */
    public final String m3696p(String str, l91 l91Var) {
        String str2 = (String) m3693k(str, l91Var);
        str2.getClass();
        return str2;
    }

    /* JADX INFO: renamed from: q */
    public final void m3697q(JSONObject jSONObject) {
        boolean zM7903b;
        Method method;
        jSONObject.getClass();
        synchronized (this.f5136c) {
            try {
                this.f5136c.clear();
                Iterator<String> itKeys = jSONObject.keys();
                itKeys.getClass();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    if (obj instanceof JSONObject) {
                        next.getClass();
                        fm2 fm2VarMo3320b = mo3320b(next, (JSONObject) obj);
                        if (fm2VarMo3320b != null) {
                            this.f5136c.put(next, fm2VarMo3320b);
                        }
                    } else if (obj instanceof JSONArray) {
                        next.getClass();
                        List listMo3319a = mo3319a((JSONArray) obj, next);
                        if (listMo3319a != null) {
                            this.f5136c.put(next, listMo3319a);
                        }
                    } else {
                        Method[] methods = getClass().getMethods();
                        methods.getClass();
                        int length = methods.length;
                        int i = 0;
                        while (true) {
                            zM7903b = true;
                            if (i >= length) {
                                method = null;
                                break;
                            }
                            method = methods[i];
                            if (!nz1.m7903b(method.getReturnType(), Void.class)) {
                                if (v74.m10599M0(method.getName(), "get" + next, true)) {
                                    break;
                                }
                            }
                            i++;
                        }
                        Class<?> returnType = method != null ? method.getReturnType() : null;
                        if (nz1.m7903b(returnType, Double.TYPE) ? true : nz1.m7903b(returnType, Double.class)) {
                            Map map = this.f5136c;
                            next.getClass();
                            map.put(next, Double.valueOf(jSONObject.getDouble(next)));
                        } else {
                            if (nz1.m7903b(returnType, Long.TYPE) ? true : nz1.m7903b(returnType, Long.class)) {
                                Map map2 = this.f5136c;
                                next.getClass();
                                map2.put(next, Long.valueOf(jSONObject.getLong(next)));
                            } else {
                                if (nz1.m7903b(returnType, Float.TYPE) ? true : nz1.m7903b(returnType, Float.class)) {
                                    Map map3 = this.f5136c;
                                    next.getClass();
                                    map3.put(next, Float.valueOf((float) jSONObject.getDouble(next)));
                                } else {
                                    if (nz1.m7903b(returnType, Integer.TYPE) ? true : nz1.m7903b(returnType, Integer.class)) {
                                        Map map4 = this.f5136c;
                                        next.getClass();
                                        map4.put(next, Integer.valueOf(jSONObject.getInt(next)));
                                    } else {
                                        if (nz1.m7903b(returnType, Boolean.TYPE) ? true : nz1.m7903b(returnType, Boolean.class)) {
                                            Map map5 = this.f5136c;
                                            next.getClass();
                                            map5.put(next, Boolean.valueOf(jSONObject.getBoolean(next)));
                                        } else {
                                            if (!nz1.m7903b(returnType, String.class)) {
                                                zM7903b = nz1.m7903b(returnType, String.class);
                                            }
                                            Map map6 = this.f5136c;
                                            if (zM7903b) {
                                                next.getClass();
                                                map6.put(next, jSONObject.getString(next));
                                            } else {
                                                next.getClass();
                                                map6.put(next, jSONObject.get(next));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m3698r(fm2 fm2Var, String str) {
        Map mapM6514T;
        fm2Var.getClass();
        synchronized (fm2Var.f5136c) {
            mapM6514T = jh2.m6514T(fm2Var.f5136c);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapM6514T.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof fm2) {
                ((fm2) value).f5134a = this;
                linkedHashMap.put(str2, value);
            } else {
                linkedHashMap.put(str2, value);
            }
        }
        if (str != null) {
            linkedHashMap.put(TtmlNode.ATTR_ID, str);
        }
        synchronized (this.f5136c) {
            this.f5136c.clear();
            this.f5136c.putAll(linkedHashMap);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m3699s(String str, String str2, String str3, Object obj, Object obj2) {
        this.f5137d.m9398a(new em2(new gm2(this, str, str2, obj, obj2), str3));
        if (this.f5134a != null) {
            String str4 = this.f5135b + '.' + str;
            fm2 fm2Var = this.f5134a;
            fm2Var.getClass();
            fm2Var.m3699s(str4, str2, str3, obj, obj2);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m3700z(String str, Object obj, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        Object obj2 = this.f5136c.get(str);
        synchronized (this.f5136c) {
            try {
                if (!nz1.m7903b(obj2, obj) || z) {
                    Map map = this.f5136c;
                    if (obj != null) {
                        map.put(str, obj);
                    } else if (map.containsKey(str)) {
                        this.f5136c.remove(str);
                    }
                    Unit unit = Unit.INSTANCE;
                    m3699s(str, str, str2, obj2, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fm2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ fm2(fm2 fm2Var, String str, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : fm2Var, (i & 2) != 0 ? null : str);
    }
}
