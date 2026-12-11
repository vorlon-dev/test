package p000;

import android.net.Uri;
import java.util.Set;

/* JADX INFO: renamed from: i5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1557i5 {

    /* JADX INFO: renamed from: d */
    public static final bj5 f6963d;

    /* JADX INFO: renamed from: a */
    public final String f6964a;

    /* JADX INFO: renamed from: b */
    public final String f6965b;

    /* JADX INFO: renamed from: c */
    public final String f6966c;

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r7v3 ??, r7v8 ??, r7v4 ??, r7v12 ??, r7v5 ??, r7v6 ??, r7v7 ??, r7v13 ??, r7v9 ??, r7v11 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:818)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        */
    static {
        /*
            Method dump skipped, instruction units count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1557i5.<clinit>():void");
    }

    public C1557i5(String str) {
        String strM4813a = m4813a(str, "apiKey");
        String strM4813a2 = m4813a(str, "oobCode");
        String strM4813a3 = m4813a(str, "mode");
        if (strM4813a == null || strM4813a2 == null || strM4813a3 == null) {
            C0522cg.m1952l("apiKey, oobCode and mode are required in a valid action code URL");
            throw null;
        }
        lh0.m7225h(strM4813a);
        lh0.m7225h(strM4813a2);
        this.f6964a = strM4813a2;
        lh0.m7225h(strM4813a3);
        this.f6965b = strM4813a3;
        m4813a(str, "continueUrl");
        m4813a(str, "lang");
        this.f6966c = m4813a(str, "tenantId");
    }

    /* JADX INFO: renamed from: a */
    public static String m4813a(String str, String str2) {
        Uri uri = Uri.parse(str);
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames.contains(str2)) {
                return uri.getQueryParameter(str2);
            }
            if (!queryParameterNames.contains("link")) {
                return null;
            }
            String queryParameter = uri.getQueryParameter("link");
            lh0.m7225h(queryParameter);
            return Uri.parse(queryParameter).getQueryParameter(str2);
        } catch (NullPointerException | UnsupportedOperationException unused) {
            return null;
        }
    }
}
