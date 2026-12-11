package p000;

import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class am0 extends s14 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f428d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am0(br3 br3Var) {
        super(br3Var);
        this.f428d = 1;
        br3Var.getClass();
    }

    @Override // p000.s14
    /* JADX INFO: renamed from: b */
    public final String mo401b() {
        switch (this.f428d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m402d(j91 j91Var, Object obj) throws Throwable {
        int i;
        int i2;
        byte[] byteArray;
        int i3 = 3;
        switch (this.f428d) {
            case 0:
                yl0 yl0Var = (yl0) obj;
                j91Var.mo3859B(1, yl0Var.f19825a);
                String str = yl0Var.f19826b;
                if (str == null) {
                    j91Var.mo3862N(2);
                    return;
                } else {
                    j91Var.mo3859B(2, str);
                    return;
                }
            case 1:
                re3 re3Var = (re3) obj;
                j91Var.mo3859B(1, re3Var.f14719a);
                j91Var.mo3860G(2, re3Var.f14720b.longValue());
                return;
            case 2:
                jb4 jb4Var = (jb4) obj;
                String str2 = jb4Var.f8323a;
                if (str2 == null) {
                    j91Var.mo3862N(1);
                } else {
                    j91Var.mo3859B(1, str2);
                }
                j91Var.mo3860G(2, jb4Var.f8324b);
                j91Var.mo3860G(3, jb4Var.f8325c);
                return;
            case 3:
                jx4 jx4Var = (jx4) obj;
                String str3 = jx4Var.f8778a;
                if (str3 == null) {
                    j91Var.mo3862N(1);
                } else {
                    j91Var.mo3859B(1, str3);
                }
                j91Var.mo3859B(2, jx4Var.f8779b);
                return;
            case 4:
                throw new ClassCastException();
            case 5:
                tx4 tx4Var = (tx4) obj;
                String str4 = tx4Var.f16559a;
                if (str4 == null) {
                    j91Var.mo3862N(1);
                } else {
                    j91Var.mo3859B(1, str4);
                }
                j91Var.mo3860G(2, AbstractC3062yw.m11791v(tx4Var.f16560b));
                String str5 = tx4Var.f16561c;
                if (str5 == null) {
                    j91Var.mo3862N(3);
                } else {
                    j91Var.mo3859B(3, str5);
                }
                String str6 = tx4Var.f16562d;
                if (str6 == null) {
                    j91Var.mo3862N(4);
                } else {
                    j91Var.mo3859B(4, str6);
                }
                byte[] bArrM4507c = hf0.m4507c(tx4Var.f16563e);
                if (bArrM4507c == null) {
                    j91Var.mo3862N(5);
                } else {
                    j91Var.mo3861H(5, bArrM4507c);
                }
                byte[] bArrM4507c2 = hf0.m4507c(tx4Var.f16564f);
                if (bArrM4507c2 == null) {
                    j91Var.mo3862N(6);
                } else {
                    j91Var.mo3861H(6, bArrM4507c2);
                }
                j91Var.mo3860G(7, tx4Var.f16565g);
                j91Var.mo3860G(8, tx4Var.f16566h);
                j91Var.mo3860G(9, tx4Var.f16567i);
                j91Var.mo3860G(10, tx4Var.f16569k);
                int i4 = tx4Var.f16570l;
                if (i4 == 0) {
                    throw null;
                }
                int iM1357C = ba0.m1357C(i4);
                if (iM1357C == 0) {
                    i = 0;
                } else {
                    if (iM1357C != 1) {
                        C0522cg.m1945e();
                        return;
                    }
                    i = 1;
                }
                j91Var.mo3860G(11, i);
                j91Var.mo3860G(12, tx4Var.f16571m);
                j91Var.mo3860G(13, tx4Var.f16572n);
                j91Var.mo3860G(14, tx4Var.f16573o);
                j91Var.mo3860G(15, tx4Var.f16574p);
                j91Var.mo3860G(16, tx4Var.f16575q ? 1L : 0L);
                int i5 = tx4Var.f16576r;
                if (i5 == 0) {
                    throw null;
                }
                int iM1357C2 = ba0.m1357C(i5);
                if (iM1357C2 == 0) {
                    i2 = 0;
                } else {
                    if (iM1357C2 != 1) {
                        C0522cg.m1945e();
                        return;
                    }
                    i2 = 1;
                }
                j91Var.mo3860G(17, i2);
                j91Var.mo3860G(18, tx4Var.f16577s);
                j91Var.mo3860G(19, tx4Var.f16578t);
                l70 l70Var = tx4Var.f16568j;
                if (l70Var == null) {
                    j91Var.mo3862N(20);
                    j91Var.mo3862N(21);
                    j91Var.mo3862N(22);
                    j91Var.mo3862N(23);
                    j91Var.mo3862N(24);
                    j91Var.mo3862N(25);
                    j91Var.mo3862N(26);
                    j91Var.mo3862N(27);
                    return;
                }
                int i6 = l70Var.f9705a;
                if (i6 == 0) {
                    throw null;
                }
                int iM1357C3 = ba0.m1357C(i6);
                if (iM1357C3 == 0) {
                    i3 = 0;
                } else if (iM1357C3 == 1) {
                    i3 = 1;
                } else if (iM1357C3 == 2) {
                    i3 = 2;
                } else if (iM1357C3 != 3) {
                    if (iM1357C3 == 4) {
                        i3 = 4;
                    } else {
                        if (Build.VERSION.SDK_INT < 30 || i6 != 6) {
                            qg1.m9208p(n32.m7645u(i6), " to int", "Could not convert ");
                            return;
                        }
                        i3 = 5;
                    }
                }
                j91Var.mo3860G(20, i3);
                j91Var.mo3860G(21, l70Var.f9706b ? 1L : 0L);
                j91Var.mo3860G(22, l70Var.f9707c ? 1L : 0L);
                j91Var.mo3860G(23, l70Var.f9708d ? 1L : 0L);
                j91Var.mo3860G(24, l70Var.f9709e ? 1L : 0L);
                j91Var.mo3860G(25, l70Var.f9710f);
                j91Var.mo3860G(26, l70Var.f9711g);
                Set<k70> set = l70Var.f9712h;
                set.getClass();
                if (set.isEmpty()) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeInt(set.size());
                            for (k70 k70Var : set) {
                                objectOutputStream.writeUTF(k70Var.f8987a.toString());
                                objectOutputStream.writeBoolean(k70Var.f8988b);
                            }
                            Unit unit = Unit.INSTANCE;
                            objectOutputStream.close();
                            byteArrayOutputStream.close();
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArray.getClass();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC3062yw.m11776e(objectOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC3062yw.m11776e(byteArrayOutputStream, th3);
                            throw th4;
                        }
                    }
                }
                j91Var.mo3861H(27, byteArray);
                return;
            default:
                vx4 vx4Var = (vx4) obj;
                String str7 = vx4Var.f17939a;
                if (str7 == null) {
                    j91Var.mo3862N(1);
                } else {
                    j91Var.mo3859B(1, str7);
                }
                j91Var.mo3859B(2, vx4Var.f17940b);
                return;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m403e(Object obj) {
        j91 j91VarM9714a = m9714a();
        try {
            m402d(j91VarM9714a, obj);
            j91VarM9714a.f8279b.executeInsert();
        } finally {
            m9715c(j91VarM9714a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ am0(br3 br3Var, int i) {
        super(br3Var);
        this.f428d = i;
    }
}
