package p000;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c26 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1982a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1983b;

    public /* synthetic */ c26(Object obj, int i) {
        this.f1982a = i;
        this.f1983b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        ComponentName componentName = null;
        switch (this.f1982a) {
            case 0:
                int i = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
                    sb.append("Received response to request: ");
                    sb.append(i);
                    Log.d("MessengerIpcClient", sb.toString());
                }
                s36 s36Var = (s36) this.f1983b;
                synchronized (s36Var) {
                    try {
                        SparseArray sparseArray = s36Var.f15176e;
                        v56 v56Var = (v56) sparseArray.get(i);
                        if (v56Var != null) {
                            sparseArray.remove(i);
                            s36Var.m9737d();
                            Bundle data = message.getData();
                            if (!data.getBoolean("unsupported", false)) {
                                switch (v56Var.f17481e) {
                                    case 0:
                                        if (!data.getBoolean("ack", false)) {
                                            v56Var.m10586c(new ow3("Invalid response to one way request", (Throwable) null));
                                        } else {
                                            v56Var.m10585b(null);
                                        }
                                        break;
                                    default:
                                        Bundle bundle = data.getBundle("data");
                                        if (bundle == null) {
                                            bundle = Bundle.EMPTY;
                                        }
                                        v56Var.m10585b(bundle);
                                        break;
                                }
                            } else {
                                v56Var.m10586c(new ow3("Not supported by GmsCore", (Throwable) null));
                            }
                        } else {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                            sb2.append("Received response for unknown request: ");
                            sb2.append(i);
                            Log.w("MessengerIpcClient", sb2.toString());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return true;
            default:
                int i2 = message.what;
                if (i2 == 0) {
                    q46 q46Var = (q46) this.f1983b;
                    synchronized (q46Var.f13845a) {
                        try {
                            i06 i06Var = (i06) message.obj;
                            z16 z16Var = (z16) q46Var.f13845a.get(i06Var);
                            if (z16Var != null && z16Var.f20216a.isEmpty()) {
                                if (z16Var.f20218c) {
                                    i06 i06Var2 = z16Var.f20220e;
                                    q46 q46Var2 = z16Var.f20222v;
                                    q46Var2.f13847c.removeMessages(1, i06Var2);
                                    q46Var2.f13848d.m9468c(q46Var2.f13846b, z16Var);
                                    z16Var.f20218c = false;
                                    z16Var.f20217b = 2;
                                }
                                q46Var.f13845a.remove(i06Var);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return true;
                }
                if (i2 != 1) {
                    return false;
                }
                q46 q46Var3 = (q46) this.f1983b;
                synchronized (q46Var3.f13845a) {
                    try {
                        i06 i06Var3 = (i06) message.obj;
                        z16 z16Var2 = (z16) q46Var3.f13845a.get(i06Var3);
                        if (z16Var2 != null && z16Var2.f20217b == 3) {
                            String strValueOf = String.valueOf(i06Var3);
                            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 47);
                            sb3.append("Timeout waiting for ServiceConnection callback ");
                            sb3.append(strValueOf);
                            Log.e("GmsClientSupervisor", sb3.toString(), new Exception());
                            ComponentName componentName2 = z16Var2.f20221f;
                            if (componentName2 == null) {
                                i06Var3.getClass();
                            } else {
                                componentName = componentName2;
                            }
                            if (componentName == null) {
                                String str = i06Var3.f6900b;
                                lh0.m7228k(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            z16Var2.onServiceDisconnected(componentName);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return true;
        }
    }
}
