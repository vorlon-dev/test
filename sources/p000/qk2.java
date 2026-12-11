package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qk2 {

    /* JADX INFO: renamed from: a */
    public static final char[] f14224a;

    static {
        char[] cArr = new char[80];
        f14224a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m9288a(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(f14224a, 0, i2);
            i -= i2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m9289b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m9289b(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m9289b(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m9288a(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            C1454fu c1454fu = C1454fu.f5401c;
            sb.append(ym4.m11697l(new C1454fu(((String) obj).getBytes(ly1.f10266a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof C1454fu) {
            sb.append(": \"");
            sb.append(ym4.m11697l((C1454fu) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof kb1) {
            sb.append(" {");
            m9290c((kb1) obj, sb, i + 2);
            sb.append("\n");
            m9288a(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i3 = i + 2;
        m9289b(sb, i3, Constants.KEY, entry.getKey());
        m9289b(sb, i3, "value", entry.getValue());
        sb.append("\n");
        m9288a(i, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0194  */
    /* JADX WARN: Code duplicated, block: B:76:0x0196  */
    /* JADX INFO: renamed from: c */
    public static void m9290c(kb1 kb1Var, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = kb1Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method2.getReturnType().equals(List.class)) {
                    m9289b(sb, i, strSubstring.substring(0, strSubstring.length() - 4), kb1.m6708e(method2, kb1Var, new Object[0]));
                }
                i2 = i3;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m9289b(sb, i, strSubstring.substring(0, strSubstring.length() - 3), kb1.m6708e(method, kb1Var, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM6708e = kb1.m6708e(method4, kb1Var, new Object[0]);
                    if (method5 == null) {
                        zBooleanValue = true;
                        if (objM6708e instanceof Boolean) {
                            zEquals = !((Boolean) objM6708e).booleanValue();
                        } else if (objM6708e instanceof Integer) {
                            if (((Integer) objM6708e).intValue() == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM6708e instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM6708e).floatValue()) == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM6708e instanceof Double) {
                            if (Double.doubleToRawLongBits(((Double) objM6708e).doubleValue()) == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM6708e instanceof String) {
                            zEquals = objM6708e.equals("");
                        } else if (objM6708e instanceof C1454fu) {
                            zEquals = objM6708e.equals(C1454fu.f5401c);
                        } else if (!(objM6708e instanceof AbstractC2817t1) ? !((objM6708e instanceof Enum) && ((Enum) objM6708e).ordinal() == 0) : objM6708e != ((kb1) ((kb1) ((AbstractC2817t1) objM6708e)).mo3380c(6))) {
                            zEquals = false;
                        } else {
                            zEquals = true;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        }
                    } else {
                        zBooleanValue = ((Boolean) kb1.m6708e(method5, kb1Var, new Object[0])).booleanValue();
                    }
                    if (zBooleanValue) {
                        m9289b(sb, i, strSubstring, objM6708e);
                    }
                }
            }
            i2 = i3;
        }
        jo4 jo4Var = kb1Var.unknownFields;
        if (jo4Var != null) {
            for (int i5 = 0; i5 < jo4Var.f8593a; i5++) {
                m9289b(sb, i, String.valueOf(jo4Var.f8594b[i5] >>> 3), jo4Var.f8595c[i5]);
            }
        }
    }
}
