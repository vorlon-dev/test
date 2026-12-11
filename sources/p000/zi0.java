package p000;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zi0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20548a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ aj0 f20549b;

    public /* synthetic */ zi0(aj0 aj0Var, int i) {
        this.f20548a = i;
        this.f20549b = aj0Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.f20548a) {
            case 0:
                aj0 aj0Var = this.f20549b;
                synchronized (aj0Var) {
                    try {
                        og1 og1Var = (og1) aj0Var.f380a.get();
                        ArrayList arrayListM8127a = og1Var.m8127a();
                        synchronized (og1Var) {
                            og1Var.f11808a.m1767a(new C2440ky(og1Var));
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < arrayListM8127a.size(); i++) {
                            C1534hl c1534hl = (C1534hl) arrayListM8127a.get(i);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", c1534hl.f6688a);
                            jSONObject.put("dates", new JSONArray((Collection) c1534hl.f6689b));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString("UTF-8");
                            } catch (Throwable th) {
                                try {
                                    gZIPOutputStream.close();
                                    break;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                base64OutputStream.close();
                                break;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return string;
            default:
                aj0 aj0Var2 = this.f20549b;
                synchronized (aj0Var2) {
                    og1 og1Var2 = (og1) aj0Var2.f380a.get();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strM6526a = ((jk0) aj0Var2.f382c.get()).m6526a();
                    synchronized (og1Var2) {
                        String strM8124b = og1.m8124b(jCurrentTimeMillis);
                        strM6526a.getClass();
                        og1Var2.f11808a.m1767a(new mg1(og1Var2, strM8124b, strM6526a, new xe3(strM6526a)));
                    }
                }
                return null;
        }
    }
}
