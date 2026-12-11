package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.MissingFormatArgumentException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.KeyAgreement;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kd1 implements ka1, m06, ij2, dk2, qj2, SuccessContinuation, fu2, fw0, InterfaceC0460b6, sy1, fw3, InterfaceC2779s5, gn3, ic5 {

    /* JADX INFO: renamed from: c */
    public static volatile kd1 f9106c;

    /* JADX INFO: renamed from: d */
    public static final byte[] f9107d = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 110, 4, 34, 4, 32};

    /* JADX INFO: renamed from: e */
    public static final byte[] f9108e = {48, 42, 48, 5, 6, 3, 43, 101, 110, 3, 33, 0};

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9109a;

    /* JADX INFO: renamed from: b */
    public final Object f9110b;

    public kd1(Context context) {
        boolean zIsEmpty;
        this.f9109a = 21;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f9110b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    zIsEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (zIsEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                synchronized (this) {
                    sharedPreferences.edit().clear().commit();
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m6732n(a91 a91Var) {
        SQLiteDatabase sQLiteDatabase = a91Var.f158a;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
    }

    /* JADX INFO: renamed from: t */
    public static boolean m6733t(Bundle bundle) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(bundle.getString("gcm.n.e")) || IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    /* JADX INFO: renamed from: u */
    public static C1469g7 m6734u(a91 a91Var) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new tb4(1, "work_spec_id", "TEXT", null, true, 1));
        map.put("prerequisite_id", new tb4(2, "prerequisite_id", "TEXT", null, true, 1));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new vb4("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(TtmlNode.ATTR_ID)));
        hashSet.add(new vb4("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList(TtmlNode.ATTR_ID)));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new yb4("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new yb4("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        zb4 zb4Var = new zb4("Dependency", map, hashSet, hashSet2);
        zb4 zb4VarM11912a = zb4.m11912a(a91Var, "Dependency");
        if (!zb4Var.equals(zb4VarM11912a)) {
            return new C1469g7(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + zb4Var + "\n Found:\n" + zb4VarM11912a);
        }
        HashMap map2 = new HashMap(27);
        map2.put(TtmlNode.ATTR_ID, new tb4(1, TtmlNode.ATTR_ID, "TEXT", null, true, 1));
        map2.put("state", new tb4(0, "state", "INTEGER", null, true, 1));
        map2.put("worker_class_name", new tb4(0, "worker_class_name", "TEXT", null, true, 1));
        map2.put("input_merger_class_name", new tb4(0, "input_merger_class_name", "TEXT", null, false, 1));
        map2.put("input", new tb4(0, "input", "BLOB", null, true, 1));
        map2.put("output", new tb4(0, "output", "BLOB", null, true, 1));
        map2.put("initial_delay", new tb4(0, "initial_delay", "INTEGER", null, true, 1));
        map2.put("interval_duration", new tb4(0, "interval_duration", "INTEGER", null, true, 1));
        map2.put("flex_duration", new tb4(0, "flex_duration", "INTEGER", null, true, 1));
        map2.put("run_attempt_count", new tb4(0, "run_attempt_count", "INTEGER", null, true, 1));
        map2.put("backoff_policy", new tb4(0, "backoff_policy", "INTEGER", null, true, 1));
        map2.put("backoff_delay_duration", new tb4(0, "backoff_delay_duration", "INTEGER", null, true, 1));
        map2.put("last_enqueue_time", new tb4(0, "last_enqueue_time", "INTEGER", null, true, 1));
        map2.put("minimum_retention_duration", new tb4(0, "minimum_retention_duration", "INTEGER", null, true, 1));
        map2.put("schedule_requested_at", new tb4(0, "schedule_requested_at", "INTEGER", null, true, 1));
        map2.put("run_in_foreground", new tb4(0, "run_in_foreground", "INTEGER", null, true, 1));
        map2.put("out_of_quota_policy", new tb4(0, "out_of_quota_policy", "INTEGER", null, true, 1));
        map2.put("period_count", new tb4(0, "period_count", "INTEGER", SessionDescription.SUPPORTED_SDP_VERSION, true, 1));
        map2.put("generation", new tb4(0, "generation", "INTEGER", SessionDescription.SUPPORTED_SDP_VERSION, true, 1));
        map2.put("required_network_type", new tb4(0, "required_network_type", "INTEGER", null, true, 1));
        map2.put("requires_charging", new tb4(0, "requires_charging", "INTEGER", null, true, 1));
        map2.put("requires_device_idle", new tb4(0, "requires_device_idle", "INTEGER", null, true, 1));
        map2.put("requires_battery_not_low", new tb4(0, "requires_battery_not_low", "INTEGER", null, true, 1));
        map2.put("requires_storage_not_low", new tb4(0, "requires_storage_not_low", "INTEGER", null, true, 1));
        map2.put("trigger_content_update_delay", new tb4(0, "trigger_content_update_delay", "INTEGER", null, true, 1));
        map2.put("trigger_max_content_delay", new tb4(0, "trigger_max_content_delay", "INTEGER", null, true, 1));
        map2.put("content_uri_triggers", new tb4(0, "content_uri_triggers", "BLOB", null, true, 1));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new yb4("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new yb4("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        zb4 zb4Var2 = new zb4("WorkSpec", map2, hashSet3, hashSet4);
        zb4 zb4VarM11912a2 = zb4.m11912a(a91Var, "WorkSpec");
        if (!zb4Var2.equals(zb4VarM11912a2)) {
            return new C1469g7(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + zb4Var2 + "\n Found:\n" + zb4VarM11912a2);
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new tb4(1, "tag", "TEXT", null, true, 1));
        map3.put("work_spec_id", new tb4(2, "work_spec_id", "TEXT", null, true, 1));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new vb4("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(TtmlNode.ATTR_ID)));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new yb4("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        zb4 zb4Var3 = new zb4("WorkTag", map3, hashSet5, hashSet6);
        zb4 zb4VarM11912a3 = zb4.m11912a(a91Var, "WorkTag");
        if (!zb4Var3.equals(zb4VarM11912a3)) {
            return new C1469g7(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + zb4Var3 + "\n Found:\n" + zb4VarM11912a3);
        }
        HashMap map4 = new HashMap(3);
        map4.put("work_spec_id", new tb4(1, "work_spec_id", "TEXT", null, true, 1));
        map4.put("generation", new tb4(2, "generation", "INTEGER", SessionDescription.SUPPORTED_SDP_VERSION, true, 1));
        map4.put("system_id", new tb4(0, "system_id", "INTEGER", null, true, 1));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new vb4("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(TtmlNode.ATTR_ID)));
        zb4 zb4Var4 = new zb4("SystemIdInfo", map4, hashSet7, new HashSet(0));
        zb4 zb4VarM11912a4 = zb4.m11912a(a91Var, "SystemIdInfo");
        if (!zb4Var4.equals(zb4VarM11912a4)) {
            return new C1469g7(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + zb4Var4 + "\n Found:\n" + zb4VarM11912a4);
        }
        HashMap map5 = new HashMap(2);
        map5.put("name", new tb4(1, "name", "TEXT", null, true, 1));
        map5.put("work_spec_id", new tb4(2, "work_spec_id", "TEXT", null, true, 1));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new vb4("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(TtmlNode.ATTR_ID)));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new yb4("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        zb4 zb4Var5 = new zb4("WorkName", map5, hashSet8, hashSet9);
        zb4 zb4VarM11912a5 = zb4.m11912a(a91Var, "WorkName");
        if (!zb4Var5.equals(zb4VarM11912a5)) {
            return new C1469g7(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + zb4Var5 + "\n Found:\n" + zb4VarM11912a5);
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new tb4(1, "work_spec_id", "TEXT", null, true, 1));
        map6.put("progress", new tb4(0, "progress", "BLOB", null, true, 1));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new vb4("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(TtmlNode.ATTR_ID)));
        zb4 zb4Var6 = new zb4("WorkProgress", map6, hashSet10, new HashSet(0));
        zb4 zb4VarM11912a6 = zb4.m11912a(a91Var, "WorkProgress");
        if (!zb4Var6.equals(zb4VarM11912a6)) {
            return new C1469g7(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + zb4Var6 + "\n Found:\n" + zb4VarM11912a6);
        }
        HashMap map7 = new HashMap(2);
        map7.put(Constants.KEY, new tb4(1, Constants.KEY, "TEXT", null, true, 1));
        map7.put("long_value", new tb4(0, "long_value", "INTEGER", null, false, 1));
        zb4 zb4Var7 = new zb4("Preference", map7, new HashSet(0), new HashSet(0));
        zb4 zb4VarM11912a7 = zb4.m11912a(a91Var, "Preference");
        if (zb4Var7.equals(zb4VarM11912a7)) {
            return new C1469g7(true, null);
        }
        return new C1469g7(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + zb4Var7 + "\n Found:\n" + zb4VarM11912a7);
    }

    /* JADX INFO: renamed from: w */
    public static String m6735w(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    @Override // p000.m06
    /* JADX INFO: renamed from: a */
    public byte[] mo6736a(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        Provider provider = (Provider) this.f9110b;
        KeyFactory keyFactory = KeyFactory.getInstance("XDH", provider);
        if (bArr.length != 32) {
            throw new InvalidKeyException("Invalid X25519 private key");
        }
        PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(vx5.m10754D(f9107d, bArr)));
        if (bArr2.length != 32) {
            throw new InvalidKeyException("Invalid X25519 public key");
        }
        PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(vx5.m10754D(f9108e, bArr2)));
        KeyAgreement keyAgreement = KeyAgreement.getInstance("XDH", provider);
        keyAgreement.init(privateKeyGeneratePrivate);
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        return keyAgreement.generateSecret();
    }

    @Override // p000.gn3
    public void accept(Object obj, Object obj2) {
        int i = this.f9109a;
        Object obj3 = this.f9110b;
        switch (i) {
            case 26:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                m45 m45Var = (m45) ((e35) obj).m11717m();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(m45Var.f9617c);
                int i2 = v35.f17451a;
                parcelObtain.writeInt(1);
                ((d35) obj3).writeToParcel(parcelObtain, 0);
                try {
                    m45Var.f9616b.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            default:
                d55 d55Var = new d55(0, (TaskCompletionSource) obj2);
                b55 b55Var = (b55) ((w55) obj).m11717m();
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(b55Var.f9617c);
                int i3 = k55.f8962a;
                parcelObtain2.writeStrongBinder(d55Var);
                k55.m6689c(parcelObtain2, (at3) obj3);
                b55Var.m7050u(parcelObtain2, 2);
                return;
        }
    }

    @Override // p000.ka1
    public Object apply() {
        t61 t61Var = (t61) this.f9110b;
        Object obj = t61Var.mHost;
        return obj instanceof InterfaceC2731r6 ? ((InterfaceC2731r6) obj).getActivityResultRegistry() : t61Var.requireActivity().getActivityResultRegistry();
    }

    @Override // p000.sy1
    /* JADX INFO: renamed from: b */
    public int mo6737b(char[] cArr, int i, int i2) {
        return ((C2500ly) this.f9110b).m7348a(cArr, i, i2);
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: c */
    public void mo3127c(kj2 kj2Var, boolean z) {
        ((LayoutInflaterFactory2C3039ya) this.f9110b).m11562s(kj2Var);
    }

    @Override // p000.InterfaceC0460b6
    /* JADX INFO: renamed from: d */
    public void mo1332d(Object obj) {
        C0010a6 c0010a6 = (C0010a6) obj;
        q71 q71Var = (q71) this.f9110b;
        m71 m71Var = (m71) q71Var.f13917E.pollLast();
        if (m71Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = m71Var.f10388a;
        int i = m71Var.f10389b;
        t61 t61VarM1692g = q71Var.f13930c.m1692g(str);
        if (t61VarM1692g != null) {
            t61VarM1692g.onActivityResult(i, c0010a6.f104a, c0010a6.f105b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // p000.qj2
    /* JADX INFO: renamed from: e */
    public void mo1988e(kj2 kj2Var, MenuItem menuItem) {
        ((ViewOnKeyListenerC0448aw) this.f9110b).f1146f.removeCallbacksAndMessages(kj2Var);
    }

    @Override // p000.ij2
    /* JADX INFO: renamed from: f */
    public void mo3956f(kj2 kj2Var) {
        ij2 ij2Var = ((ActionMenuView) this.f9110b).f551K;
        if (ij2Var != null) {
            ij2Var.mo3956f(kj2Var);
        }
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: g */
    public boolean mo3128g(kj2 kj2Var) {
        Window.Callback callback = ((LayoutInflaterFactory2C3039ya) this.f9110b).f19497A.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, kj2Var);
        return true;
    }

    @Override // p000.th3
    public Object get() {
        String packageName = ((Context) ((th3) this.f9110b).get()).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        C0522cg.m1954n("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    @Override // p000.qj2
    /* JADX INFO: renamed from: h */
    public void mo1989h(kj2 kj2Var, rj2 rj2Var) {
        ViewOnKeyListenerC0448aw viewOnKeyListenerC0448aw = (ViewOnKeyListenerC0448aw) this.f9110b;
        Handler handler = viewOnKeyListenerC0448aw.f1146f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC0448aw.f1148w;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (kj2Var == ((C3109zv) arrayList.get(i)).f20760b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new RunnableC2679q(this, i2 < arrayList.size() ? (C3109zv) arrayList.get(i2) : null, rj2Var, kj2Var, 1), kj2Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // p000.fu2
    /* JADX INFO: renamed from: i */
    public void mo3897i(yt2 yt2Var, int i) {
        char c;
        StringBuilder sb = (StringBuilder) this.f9110b;
        if (yt2Var instanceof wc4) {
            gq0.m4241F(sb, (wc4) yt2Var);
            return;
        }
        if (yt2Var instanceof gq0) {
            gq0 gq0Var = (gq0) yt2Var;
            if (sb.length() > 0) {
                if (!gq0Var.m4251N() && !gq0Var.m11747o("br")) {
                    if (!gq0Var.f6074d.m4899c(1024) || gq0Var.f6075e.size() <= 0) {
                        return;
                    }
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    yt2 yt2VarM11744g = gq0Var;
                    int i2 = 0;
                    while (yt2VarM11744g != null) {
                        char c2 = 1;
                        if (!(yt2VarM11744g instanceof wc4) || j74.m6347f(((wc4) yt2VarM11744g).m6322D())) {
                            c = 1;
                        } else {
                            atomicBoolean.set(true);
                            c = 5;
                        }
                        if (c == 5) {
                            break;
                        }
                        if (c != 1 || yt2VarM11744g.mo4256h() <= 0) {
                            while (yt2VarM11744g.m11749q() == null && i2 > 0) {
                                if (c == 1 || c == 2) {
                                    c = 1;
                                }
                                gq0 gq0Var2 = yt2VarM11744g.f20004a;
                                i2--;
                                if (c == 4) {
                                    yt2VarM11744g.m11752z();
                                }
                                c = 1;
                                yt2VarM11744g = gq0Var2;
                            }
                            if (c != 1 && c != 2) {
                                c2 = c;
                            }
                            if (yt2VarM11744g == gq0Var) {
                                break;
                            }
                            yt2 yt2VarM11749q = yt2VarM11744g.m11749q();
                            if (c2 == 4) {
                                yt2VarM11744g.m11752z();
                            }
                            yt2VarM11744g = yt2VarM11749q;
                        } else {
                            yt2VarM11744g = yt2VarM11744g.m11744g(0);
                            i2++;
                        }
                    }
                    if (!atomicBoolean.get()) {
                        return;
                    }
                }
                if (wc4.m10979G(sb)) {
                    return;
                }
                sb.append(' ');
            }
        }
    }

    @Override // p000.fu2
    /* JADX INFO: renamed from: j */
    public void mo3898j(yt2 yt2Var, int i) {
        StringBuilder sb = (StringBuilder) this.f9110b;
        if (yt2Var instanceof gq0) {
            gq0 gq0Var = (gq0) yt2Var;
            ic4 ic4Var = gq0Var.f6074d;
            yt2 yt2VarM11749q = yt2Var.m11749q();
            if (!ic4Var.m4899c(1024) && (ic4Var.f7132d & 4) == 0) {
                for (int i2 = 0; i2 < gq0Var.f6075e.size(); i2++) {
                    yt2 yt2VarM11744g = gq0Var.m11744g(i2);
                    if (!(yt2VarM11744g instanceof gq0) || !((gq0) yt2VarM11744g).m4251N()) {
                    }
                }
                return;
            }
            if (((yt2VarM11749q instanceof wc4) || ((yt2VarM11749q instanceof gq0) && (((gq0) yt2VarM11749q).f6074d.f7132d & 4) == 0)) && !wc4.m10979G(sb)) {
                sb.append(' ');
            }
        }
    }

    @Override // p000.ij2
    /* JADX INFO: renamed from: k */
    public boolean mo3961k(kj2 kj2Var, MenuItem menuItem) {
        boolean zOnMenuItemSelected;
        InterfaceC2779s5 interfaceC2779s5 = ((ActionMenuView) this.f9110b).f556P;
        if (interfaceC2779s5 != null) {
            Toolbar toolbar = (Toolbar) ((kd1) interfaceC2779s5).f9110b;
            if (toolbar.f592V.m8908a(menuItem)) {
                zOnMenuItemSelected = true;
            } else {
                dj4 dj4Var = toolbar.f595a0;
                zOnMenuItemSelected = dj4Var != null ? ((fj4) ((kl5) dj4Var).f9339b).f5090b.onMenuItemSelected(0, menuItem) : false;
            }
            if (zOnMenuItemSelected) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public void mo224m(pb5 pb5Var) {
        ((tc5) this.f9110b).zzb(((nf5) pb5Var).f11136a);
    }

    /* JADX INFO: renamed from: o */
    public boolean m6738o(String str) {
        String strM6742s = m6742s(str);
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(strM6742s) || Boolean.parseBoolean(strM6742s);
    }

    /* JADX INFO: renamed from: p */
    public Integer m6739p(String str) {
        String strM6742s = m6742s(str);
        if (TextUtils.isEmpty(strM6742s)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strM6742s));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m6735w(str) + "(" + strM6742s + ") into an int");
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public JSONArray m6740q(String str) {
        String strM6742s = m6742s(str);
        if (TextUtils.isEmpty(strM6742s)) {
            return null;
        }
        try {
            return new JSONArray(strM6742s);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + m6735w(str) + ": " + strM6742s + ", falling back to default");
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public String m6741r(Resources resources, String str, String str2) {
        String[] strArr;
        String strM6742s = m6742s(str2);
        if (!TextUtils.isEmpty(strM6742s)) {
            return strM6742s;
        }
        String strM6742s2 = m6742s(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(strM6742s2)) {
            return null;
        }
        int identifier = resources.getIdentifier(strM6742s2, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", m6735w(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        JSONArray jSONArrayM6740q = m6740q(str2.concat("_loc_args"));
        if (jSONArrayM6740q == null) {
            strArr = null;
        } else {
            int length = jSONArrayM6740q.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = jSONArrayM6740q.optString(i);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + m6735w(str2) + ": " + Arrays.toString(strArr) + " Default value will be used.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public String m6742s(String str) {
        Bundle bundle = (Bundle) this.f9110b;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String strReplace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(strReplace)) {
                str = strReplace;
            }
        }
        return bundle.getString(str);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        d04 d04Var = (d04) obj;
        bm0 bm0Var = (bm0) this.f9110b;
        if (d04Var == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        mb0 mb0Var = (mb0) bm0Var.f1637c;
        mb0.m7437b(mb0Var);
        mb0Var.f10451m.m3493h(null, mb0Var.f10443e.f5782a);
        mb0Var.f10456r.trySetResult(null);
        return Tasks.forResult(null);
    }

    /* JADX INFO: renamed from: v */
    public Bundle m6743v() {
        Bundle bundle = (Bundle) this.f9110b;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: x */
    public p06 m6744x() {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("XDH", (Provider) this.f9110b);
        keyPairGenerator.initialize(255);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        byte[] encoded = keyPairGenerateKeyPair.getPrivate().getEncoded();
        if (encoded.length != 48) {
            nl5.m7797e("Invalid encoded private key length");
            return null;
        }
        if (!m56.m7388b(f9107d, encoded)) {
            nl5.m7797e("Invalid encoded private key prefix");
            return null;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(encoded, 16, encoded.length);
        byte[] encoded2 = keyPairGenerateKeyPair.getPublic().getEncoded();
        if (encoded2.length != 44) {
            nl5.m7797e("Invalid encoded public key length");
            return null;
        }
        if (m56.m7388b(f9108e, encoded2)) {
            return new p06(bArrCopyOfRange, Arrays.copyOfRange(encoded2, 12, encoded2.length));
        }
        nl5.m7797e("Invalid encoded public key prefix");
        return null;
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        ((tc5) this.f9110b).mo7394a(g36.m4036w(str));
    }

    public /* synthetic */ kd1(e55 e55Var, at3 at3Var) {
        this.f9109a = 27;
        this.f9110b = at3Var;
    }

    public kd1(m75 m75Var, tc5 tc5Var) {
        this.f9109a = 29;
        this.f9110b = tc5Var;
        Objects.requireNonNull(m75Var);
    }

    public kd1(int i) {
        this.f9109a = i;
        switch (i) {
            case 14:
                this.f9110b = new LinkedHashMap(0, 0.75f, true);
                break;
            case 18:
                this.f9110b = new AtomicLong();
                break;
            default:
                this.f9110b = new HashSet();
                break;
        }
    }

    public /* synthetic */ kd1(Object obj, int i) {
        this.f9109a = i;
        this.f9110b = obj;
    }

    public kd1(Bundle bundle) {
        this.f9109a = 16;
        this.f9110b = new Bundle(bundle);
    }

    public kd1(TextView textView) {
        this.f9109a = 9;
        this.f9110b = new dr0(textView);
    }

    public kd1(InputStream inputStream) {
        this.f9109a = 12;
        this.f9110b = new C2500ly(inputStream, C2542my.f10865b);
    }

    public kd1(BottomSheetBehavior bottomSheetBehavior) {
        this.f9109a = 5;
        this.f9110b = bottomSheetBehavior;
        new RunnableC0022af(this, 2);
    }
}
