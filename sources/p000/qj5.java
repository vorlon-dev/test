package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.measurement.internal.C0538b;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qj5 extends i36 {

    /* JADX INFO: renamed from: d */
    public final nj5 f14212d;

    /* JADX INFO: renamed from: e */
    public final C2562nf f14213e;

    /* JADX INFO: renamed from: f */
    public static final String[] f14206f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: v */
    public static final String[] f14207v = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* JADX INFO: renamed from: w */
    public static final String[] f14208w = {TtmlNode.ATTR_TTS_ORIGIN, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: x */
    public static final String[] f14209x = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;", "last_diagnostics_signal_upload_timestamp", "ALTER TABLE apps ADD COLUMN last_diagnostics_signal_upload_timestamp INTEGER;"};

    /* JADX INFO: renamed from: y */
    public static final String[] f14210y = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;", "elapsed_time", "ALTER TABLE raw_events ADD COLUMN elapsed_time INTEGER;"};

    /* JADX INFO: renamed from: z */
    public static final String[] f14211z = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: A */
    public static final String[] f14201A = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: B */
    public static final String[] f14202B = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: C */
    public static final String[] f14203C = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: D */
    public static final String[] f14204D = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* JADX INFO: renamed from: E */
    public static final String[] f14205E = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    public qj5(C0538b c0538b) {
        super(c0538b);
        this.f14213e = new C2562nf(((gu5) this.f19021a).f6175z);
        ((gu5) this.f19021a).getClass();
        this.f14212d = new nj5(this, ((gu5) this.f19021a).f6165a);
    }

    /* JADX INFO: renamed from: B0 */
    public static final void m9229B0(ContentValues contentValues, Object obj) {
        lh0.m7225h("value");
        lh0.m7228k(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
            return;
        }
        if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            C0522cg.m1952l("Invalid value type");
        }
    }

    /* JADX INFO: renamed from: t0 */
    public static final String m9230t0(List list) {
        return list.isEmpty() ? "" : n32.m7633i(" AND (upload_type IN (", TextUtils.join(", ", list), "))");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ef A[Catch: all -> 0x0079, SQLiteException -> 0x007c, TryCatch #4 {all -> 0x0079, blocks: (B:3:0x0017, B:8:0x002b, B:14:0x0049, B:15:0x0065, B:18:0x006d, B:19:0x0071, B:40:0x00c9, B:42:0x00ef, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012b, B:60:0x0159, B:63:0x0161, B:64:0x016c, B:66:0x018c, B:67:0x019a, B:68:0x01a4, B:73:0x01e2, B:72:0x01d2, B:76:0x01e9, B:53:0x0146, B:78:0x01fb, B:82:0x020e, B:11:0x003d, B:29:0x0088, B:31:0x008e, B:35:0x009d, B:38:0x00c1, B:32:0x0093), top: B:89:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0101 A[Catch: all -> 0x0079, SQLiteException -> 0x007c, TRY_LEAVE, TryCatch #4 {all -> 0x0079, blocks: (B:3:0x0017, B:8:0x002b, B:14:0x0049, B:15:0x0065, B:18:0x006d, B:19:0x0071, B:40:0x00c9, B:42:0x00ef, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012b, B:60:0x0159, B:63:0x0161, B:64:0x016c, B:66:0x018c, B:67:0x019a, B:68:0x01a4, B:73:0x01e2, B:72:0x01d2, B:76:0x01e9, B:53:0x0146, B:78:0x01fb, B:82:0x020e, B:11:0x003d, B:29:0x0088, B:31:0x008e, B:35:0x009d, B:38:0x00c1, B:32:0x0093), top: B:89:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x011b A[Catch: all -> 0x0079, SQLiteException -> 0x007c, TryCatch #4 {all -> 0x0079, blocks: (B:3:0x0017, B:8:0x002b, B:14:0x0049, B:15:0x0065, B:18:0x006d, B:19:0x0071, B:40:0x00c9, B:42:0x00ef, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012b, B:60:0x0159, B:63:0x0161, B:64:0x016c, B:66:0x018c, B:67:0x019a, B:68:0x01a4, B:73:0x01e2, B:72:0x01d2, B:76:0x01e9, B:53:0x0146, B:78:0x01fb, B:82:0x020e, B:11:0x003d, B:29:0x0088, B:31:0x008e, B:35:0x009d, B:38:0x00c1, B:32:0x0093), top: B:89:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0140  */
    /* JADX WARN: Code duplicated, block: B:52:0x0144  */
    /* JADX WARN: Code duplicated, block: B:53:0x0146 A[Catch: all -> 0x0079, SQLiteException -> 0x007c, TryCatch #4 {all -> 0x0079, blocks: (B:3:0x0017, B:8:0x002b, B:14:0x0049, B:15:0x0065, B:18:0x006d, B:19:0x0071, B:40:0x00c9, B:42:0x00ef, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012b, B:60:0x0159, B:63:0x0161, B:64:0x016c, B:66:0x018c, B:67:0x019a, B:68:0x01a4, B:73:0x01e2, B:72:0x01d2, B:76:0x01e9, B:53:0x0146, B:78:0x01fb, B:82:0x020e, B:11:0x003d, B:29:0x0088, B:31:0x008e, B:35:0x009d, B:38:0x00c1, B:32:0x0093), top: B:89:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x014f  */
    /* JADX WARN: Code duplicated, block: B:61:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0160  */
    /* JADX WARN: Code duplicated, block: B:66:0x018c A[Catch: all -> 0x0079, SQLiteException -> 0x007c, LOOP:0: B:66:0x018c->B:101:?, LOOP_START, TRY_LEAVE, TryCatch #4 {all -> 0x0079, blocks: (B:3:0x0017, B:8:0x002b, B:14:0x0049, B:15:0x0065, B:18:0x006d, B:19:0x0071, B:40:0x00c9, B:42:0x00ef, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012b, B:60:0x0159, B:63:0x0161, B:64:0x016c, B:66:0x018c, B:67:0x019a, B:68:0x01a4, B:73:0x01e2, B:72:0x01d2, B:76:0x01e9, B:53:0x0146, B:78:0x01fb, B:82:0x020e, B:11:0x003d, B:29:0x0088, B:31:0x008e, B:35:0x009d, B:38:0x00c1, B:32:0x0093), top: B:89:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01e2 A[Catch: all -> 0x0079, SQLiteException -> 0x007c, TryCatch #4 {all -> 0x0079, blocks: (B:3:0x0017, B:8:0x002b, B:14:0x0049, B:15:0x0065, B:18:0x006d, B:19:0x0071, B:40:0x00c9, B:42:0x00ef, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012b, B:60:0x0159, B:63:0x0161, B:64:0x016c, B:66:0x018c, B:67:0x019a, B:68:0x01a4, B:73:0x01e2, B:72:0x01d2, B:76:0x01e9, B:53:0x0146, B:78:0x01fb, B:82:0x020e, B:11:0x003d, B:29:0x0088, B:31:0x008e, B:35:0x009d, B:38:0x00c1, B:32:0x0093), top: B:89:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01e9 A[Catch: all -> 0x0079, SQLiteException -> 0x007c, TryCatch #4 {all -> 0x0079, blocks: (B:3:0x0017, B:8:0x002b, B:14:0x0049, B:15:0x0065, B:18:0x006d, B:19:0x0071, B:40:0x00c9, B:42:0x00ef, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012b, B:60:0x0159, B:63:0x0161, B:64:0x016c, B:66:0x018c, B:67:0x019a, B:68:0x01a4, B:73:0x01e2, B:72:0x01d2, B:76:0x01e9, B:53:0x0146, B:78:0x01fb, B:82:0x020e, B:11:0x003d, B:29:0x0088, B:31:0x008e, B:35:0x009d, B:38:0x00c1, B:32:0x0093), top: B:89:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX INFO: renamed from: A0 */
    public final void m9231A0(String str, long j, long j2, ys5 ys5Var) {
        ?? IsEmpty;
        ?? string;
        String str2;
        String[] strArr;
        String string2;
        ?? r3;
        long jM9273l0;
        long j3;
        String[] strArr2;
        String str3;
        long j4;
        nt5 nt5Var;
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        m4804P();
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
                IsEmpty = TextUtils.isEmpty(str);
                String str4 = "";
                if (IsEmpty != 0) {
                    String[] strArr3 = j2 != -1 ? new String[]{String.valueOf(j2), String.valueOf(j)} : new String[]{String.valueOf(j)};
                    str4 = j2 != -1 ? "rowid <= ? and " : "";
                    StringBuilder sb = new StringBuilder(str4.length() + 148);
                    sb.append("select app_id, metadata_fingerprint from raw_events where ");
                    sb.append(str4);
                    sb.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                    cursorRawQuery = sQLiteDatabaseM9235F0.rawQuery(sb.toString(), strArr3);
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            string = cursorRawQuery.getString(0);
                            try {
                                string2 = cursorRawQuery.getString(1);
                                cursorRawQuery.close();
                                r3 = string;
                                cursorRawQuery = sQLiteDatabaseM9235F0.query("raw_events_metadata", new String[]{TtmlNode.TAG_METADATA}, "app_id = ? and metadata_fingerprint = ?", new String[]{r3, string2}, null, null, "rowid", "2");
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        hu5 hu5Var = (hu5) ((fu5) d46.m2886z0(hu5.m4567Y(), cursorRawQuery.getBlob(0))).m11222e();
                                        if (cursorRawQuery.moveToNext()) {
                                            cs5 cs5Var = gu5Var.f6170f;
                                            gu5.m4323m(cs5Var);
                                            cs5Var.f3251x.m12036b(cs5.m2778W(r3), "Get multiple raw event metadata records, expected one. appId");
                                        }
                                        cursorRawQuery.close();
                                        ys5Var.f19990b = hu5Var;
                                        jM9273l0 = m9273l0("select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r3, string2}, -1L);
                                        if (j2 == -1) {
                                            if (jM9273l0 != -1) {
                                                j3 = -1;
                                            } else {
                                                str3 = "app_id = ? and metadata_fingerprint = ?";
                                                strArr2 = new String[]{r3, string2};
                                            }
                                            cursorRawQuery = sQLiteDatabaseM9235F0.query("raw_events", new String[]{"rowid", "name", Constants.TIMESTAMP, "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                            if (cursorRawQuery.moveToFirst()) {
                                                do {
                                                    j4 = cursorRawQuery.getLong(0);
                                                    byte[] blob = cursorRawQuery.getBlob(3);
                                                    long j5 = cursorRawQuery.getLong(4);
                                                    try {
                                                        nt5Var = (nt5) d46.m2886z0(ot5.m8651J(), blob);
                                                        nt5Var.m7835o(cursorRawQuery.getString(1));
                                                        long j6 = cursorRawQuery.getLong(2);
                                                        nt5Var.m11220c();
                                                        ((ot5) nt5Var.f18811b).m8667Q(j6);
                                                        nt5Var.m11220c();
                                                        ((ot5) nt5Var.f18811b).m8671t(j5);
                                                        if (!ys5Var.m11740a(j4, (ot5) nt5Var.m11222e())) {
                                                            break;
                                                        }
                                                    } catch (IOException e) {
                                                        cs5 cs5Var2 = gu5Var.f6170f;
                                                        gu5.m4323m(cs5Var2);
                                                        cs5Var2.f3248f.m12037c(cs5.m2778W(r3), e, "Data loss. Failed to merge raw event. appId");
                                                    }
                                                } while (cursorRawQuery.moveToNext());
                                            } else {
                                                cs5 cs5Var3 = gu5Var.f6170f;
                                                gu5.m4323m(cs5Var3);
                                                cs5Var3.f3251x.m12036b(cs5.m2778W(r3), "Raw event data disappeared while in transaction. appId");
                                            }
                                        } else {
                                            j3 = j2;
                                        }
                                        if (j3 == -1 && jM9273l0 != -1) {
                                            jM9273l0 = Math.min(j3, jM9273l0);
                                        } else if (j3 != -1) {
                                            jM9273l0 = j3;
                                        }
                                        str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        strArr2 = new String[]{r3, string2, String.valueOf(jM9273l0)};
                                        cursorRawQuery = sQLiteDatabaseM9235F0.query("raw_events", new String[]{"rowid", "name", Constants.TIMESTAMP, "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                        if (cursorRawQuery.moveToFirst()) {
                                            do {
                                                j4 = cursorRawQuery.getLong(0);
                                                byte[] blob2 = cursorRawQuery.getBlob(3);
                                                long j7 = cursorRawQuery.getLong(4);
                                                nt5Var = (nt5) d46.m2886z0(ot5.m8651J(), blob2);
                                                nt5Var.m7835o(cursorRawQuery.getString(1));
                                                long j8 = cursorRawQuery.getLong(2);
                                                nt5Var.m11220c();
                                                ((ot5) nt5Var.f18811b).m8667Q(j8);
                                                nt5Var.m11220c();
                                                ((ot5) nt5Var.f18811b).m8671t(j7);
                                                if (!ys5Var.m11740a(j4, (ot5) nt5Var.m11222e())) {
                                                    break;
                                                    break;
                                                }
                                            } while (cursorRawQuery.moveToNext());
                                        } else {
                                            cs5 cs5Var4 = gu5Var.f6170f;
                                            gu5.m4323m(cs5Var4);
                                            cs5Var4.f3251x.m12036b(cs5.m2778W(r3), "Raw event data disappeared while in transaction. appId");
                                        }
                                    } catch (IOException e2) {
                                        cs5 cs5Var5 = gu5Var.f6170f;
                                        gu5.m4323m(cs5Var5);
                                        cs5Var5.f3248f.m12037c(cs5.m2778W(r3), e2, "Data loss. Failed to merge raw event metadata. appId");
                                    }
                                } else {
                                    cs5 cs5Var6 = gu5Var.f6170f;
                                    gu5.m4323m(cs5Var6);
                                    cs5Var6.f3248f.m12036b(cs5.m2778W(r3), "Raw event metadata record is missing. appId");
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                cs5 cs5Var7 = gu5Var.f6170f;
                                gu5.m4323m(cs5Var7);
                                cs5Var7.f3248f.m12037c(cs5.m2778W(string), e, "Data loss. Error selecting raw event. appId");
                            }
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        string = str;
                    }
                } else {
                    try {
                        if (j2 != -1) {
                            String str5 = str;
                            strArr = new String[]{str5, String.valueOf(j2)};
                            IsEmpty = str5;
                        } else {
                            str2 = str;
                            strArr = new String[]{str2};
                        }
                        if (j2 != -1) {
                            IsEmpty = str2;
                            str4 = " and rowid <= ?";
                        }
                        IsEmpty = str2;
                        StringBuilder sb2 = new StringBuilder(str4.length() + 84);
                        sb2.append("select metadata_fingerprint from raw_events where app_id = ?");
                        sb2.append(str4);
                        sb2.append(" order by rowid limit 1;");
                        cursorRawQuery = sQLiteDatabaseM9235F0.rawQuery(sb2.toString(), strArr);
                        if (cursorRawQuery.moveToFirst()) {
                            string2 = cursorRawQuery.getString(0);
                            cursorRawQuery.close();
                            r3 = IsEmpty;
                            cursorRawQuery = sQLiteDatabaseM9235F0.query("raw_events_metadata", new String[]{TtmlNode.TAG_METADATA}, "app_id = ? and metadata_fingerprint = ?", new String[]{r3, string2}, null, null, "rowid", "2");
                            if (cursorRawQuery.moveToFirst()) {
                                cs5 cs5Var8 = gu5Var.f6170f;
                                gu5.m4323m(cs5Var8);
                                cs5Var8.f3248f.m12036b(cs5.m2778W(r3), "Raw event metadata record is missing. appId");
                            } else {
                                hu5 hu5Var2 = (hu5) ((fu5) d46.m2886z0(hu5.m4567Y(), cursorRawQuery.getBlob(0))).m11222e();
                                if (cursorRawQuery.moveToNext()) {
                                    cs5 cs5Var9 = gu5Var.f6170f;
                                    gu5.m4323m(cs5Var9);
                                    cs5Var9.f3251x.m12036b(cs5.m2778W(r3), "Get multiple raw event metadata records, expected one. appId");
                                }
                                cursorRawQuery.close();
                                ys5Var.f19990b = hu5Var2;
                                jM9273l0 = m9273l0("select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r3, string2}, -1L);
                                if (j2 == -1) {
                                    if (jM9273l0 != -1) {
                                        j3 = -1;
                                    } else {
                                        str3 = "app_id = ? and metadata_fingerprint = ?";
                                        strArr2 = new String[]{r3, string2};
                                    }
                                    cursorRawQuery = sQLiteDatabaseM9235F0.query("raw_events", new String[]{"rowid", "name", Constants.TIMESTAMP, "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                    if (cursorRawQuery.moveToFirst()) {
                                        do {
                                            j4 = cursorRawQuery.getLong(0);
                                            byte[] blob3 = cursorRawQuery.getBlob(3);
                                            long j9 = cursorRawQuery.getLong(4);
                                            nt5Var = (nt5) d46.m2886z0(ot5.m8651J(), blob3);
                                            nt5Var.m7835o(cursorRawQuery.getString(1));
                                            long j10 = cursorRawQuery.getLong(2);
                                            nt5Var.m11220c();
                                            ((ot5) nt5Var.f18811b).m8667Q(j10);
                                            nt5Var.m11220c();
                                            ((ot5) nt5Var.f18811b).m8671t(j9);
                                            if (!ys5Var.m11740a(j4, (ot5) nt5Var.m11222e())) {
                                                break;
                                                break;
                                            }
                                        } while (cursorRawQuery.moveToNext());
                                    } else {
                                        cs5 cs5Var10 = gu5Var.f6170f;
                                        gu5.m4323m(cs5Var10);
                                        cs5Var10.f3251x.m12036b(cs5.m2778W(r3), "Raw event data disappeared while in transaction. appId");
                                    }
                                } else {
                                    j3 = j2;
                                }
                                if (j3 == -1) {
                                    if (j3 != -1) {
                                        jM9273l0 = j3;
                                    }
                                } else if (j3 != -1) {
                                    jM9273l0 = j3;
                                }
                                str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                strArr2 = new String[]{r3, string2, String.valueOf(jM9273l0)};
                                cursorRawQuery = sQLiteDatabaseM9235F0.query("raw_events", new String[]{"rowid", "name", Constants.TIMESTAMP, "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        j4 = cursorRawQuery.getLong(0);
                                        byte[] blob4 = cursorRawQuery.getBlob(3);
                                        long j11 = cursorRawQuery.getLong(4);
                                        nt5Var = (nt5) d46.m2886z0(ot5.m8651J(), blob4);
                                        nt5Var.m7835o(cursorRawQuery.getString(1));
                                        long j12 = cursorRawQuery.getLong(2);
                                        nt5Var.m11220c();
                                        ((ot5) nt5Var.f18811b).m8667Q(j12);
                                        nt5Var.m11220c();
                                        ((ot5) nt5Var.f18811b).m8671t(j11);
                                        if (!ys5Var.m11740a(j4, (ot5) nt5Var.m11222e())) {
                                            break;
                                            break;
                                        }
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    cs5 cs5Var11 = gu5Var.f6170f;
                                    gu5.m4323m(cs5Var11);
                                    cs5Var11.f3251x.m12036b(cs5.m2778W(r3), "Raw event data disappeared while in transaction. appId");
                                }
                            }
                        }
                    } catch (SQLiteException e5) {
                        e = e5;
                        string = IsEmpty;
                        cs5 cs5Var12 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var12);
                        cs5Var12.f3248f.m12037c(cs5.m2778W(string), e, "Data loss. Error selecting raw event. appId");
                    }
                }
            } catch (SQLiteException e6) {
                e = e6;
                IsEmpty = str;
            }
        } finally {
            if (0 != 0) {
                cursorRawQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m9232C0() {
        m4804P();
        m9235F0().beginTransaction();
    }

    /* JADX INFO: renamed from: D0 */
    public final void m9233D0() {
        m4804P();
        m9235F0().setTransactionSuccessful();
    }

    /* JADX INFO: renamed from: E0 */
    public final void m9234E0() {
        m4804P();
        m9235F0().endTransaction();
    }

    /* JADX INFO: renamed from: F0 */
    public final SQLiteDatabase m9235F0() {
        mo1242N();
        try {
            return this.f14212d.getWritableDatabase();
        } catch (SQLiteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(e, "Error opening database");
            throw e;
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m9236G0(String str) {
        nk5 nk5VarM9276o0;
        m9278q0("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m9235F0().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string != null && (nk5VarM9276o0 = m9276o0("events", str, string)) != null) {
                            m9277p0("events_snapshot", nk5VarM9276o0);
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e) {
                cs5 cs5Var = ((gu5) this.f19021a).f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12037c(cs5.m2778W(str), e, "Error creating snapshot. appId");
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0054  */
    /* JADX WARN: Code duplicated, block: B:9:0x005b  */
    /* JADX INFO: renamed from: H0 */
    public final void m9237H0(String str) throws Throwable {
        boolean z;
        nk5 nk5VarM9276o0;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        nk5 nk5VarM9276o1 = m9276o0("events", str, "_f");
        nk5 nk5VarM9276o2 = m9276o0("events", str, "_v");
        m9278q0("events", str);
        Cursor cursorQuery = null;
        boolean z2 = false;
        try {
            cursorQuery = m9235F0().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                boolean z3 = false;
                z = false;
                do {
                    try {
                        String string = cursorQuery.getString(0);
                        if (cursorQuery.getLong(1) >= 1) {
                            if ("_f".equals(string)) {
                                z3 = true;
                            } else if ("_v".equals(string)) {
                                z = true;
                            }
                        }
                        if (string != null && (nk5VarM9276o0 = m9276o0("events_snapshot", str, string)) != null) {
                            m9277p0("events", nk5VarM9276o0);
                        }
                    } catch (SQLiteException e) {
                        e = e;
                        z2 = z3;
                        try {
                            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3248f.m12037c(cs5.m2778W(str), e, "Error querying snapshot. appId");
                            z3 = z2;
                        } catch (Throwable th) {
                            th = th;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (z2 && nk5VarM9276o1 != null) {
                                m9277p0("events", nk5VarM9276o1);
                            } else if (!z && nk5VarM9276o2 != null) {
                                m9277p0("events", nk5VarM9276o2);
                            }
                            m9278q0("events_snapshot", str);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z2 = z3;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z2) {
                            if (!z) {
                                m9277p0("events", nk5VarM9276o2);
                            }
                        } else if (!z) {
                            m9277p0("events", nk5VarM9276o2);
                        }
                        m9278q0("events_snapshot", str);
                        throw th;
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (!z3 && nk5VarM9276o1 != null) {
                    m9277p0("events", nk5VarM9276o1);
                } else if (!z && nk5VarM9276o2 != null) {
                    m9277p0("events", nk5VarM9276o2);
                }
            } else {
                cursorQuery.close();
                if (nk5VarM9276o1 != null) {
                    m9277p0("events", nk5VarM9276o1);
                } else if (nk5VarM9276o2 != null) {
                    m9277p0("events", nk5VarM9276o2);
                }
            }
        } catch (SQLiteException e2) {
            e = e2;
            z = false;
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
        m9278q0("events_snapshot", str);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m9238I0(String str, String str2) {
        lh0.m7225h(str);
        lh0.m7225h(str2);
        mo1242N();
        m4804P();
        try {
            m9235F0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            gu5 gu5Var = (gu5) this.f19021a;
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12038d("Error deleting user property. appId", cs5.m2778W(str), gu5Var.f6174y.m9902c(str2), e);
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m9239J0(h46 h46Var) {
        gu5 gu5Var = (gu5) this.f19021a;
        String str = h46Var.f6350b;
        mo1242N();
        m4804P();
        String str2 = h46Var.f6349a;
        String str3 = h46Var.f6351c;
        if (m9240K0(str2, str3) == null) {
            if (j46.m6250P0(str3)) {
                if (m9272k0("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str2}) >= Math.max(Math.min(gu5Var.f6168d.m3628X(str2, tq5.f16379V), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str3)) {
                long jM9272k0 = m9272k0("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str2, str});
                gu5Var.getClass();
                if (jM9272k0 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str2);
        contentValues.put(TtmlNode.ATTR_TTS_ORIGIN, str);
        contentValues.put("name", str3);
        contentValues.put("set_timestamp", Long.valueOf(h46Var.f6352d));
        m9229B0(contentValues, h46Var.f6353e);
        try {
            if (m9235F0().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(cs5.m2778W(str2), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12037c(cs5.m2778W(str2), e, "Error storing user property. appId");
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: K0 */
    public final h46 m9240K0(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7225h(str);
        lh0.m7225h(str2);
        mo1242N();
        m4804P();
        Cursor cursor = null;
        try {
            cursorQuery = m9235F0().query("user_attributes", new String[]{"set_timestamp", "value", TtmlNode.ATTR_TTS_ORIGIN}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(0);
                        Object objM9263b0 = m9263b0(1, cursorQuery);
                        if (objM9263b0 != null) {
                            str3 = str;
                            str4 = str2;
                            try {
                                h46 h46Var = new h46(str3, cursorQuery.getString(2), str4, j, objM9263b0);
                                if (cursorQuery.moveToNext()) {
                                    cs5 cs5Var = gu5Var.f6170f;
                                    gu5.m4323m(cs5Var);
                                    cs5Var.f3248f.m12036b(cs5.m2778W(str3), "Got multiple records for user property, expected one. appId");
                                }
                                cursorQuery.close();
                                return h46Var;
                            } catch (SQLiteException e) {
                                e = e;
                            }
                        }
                        sQLiteException = e;
                        cs5 cs5Var2 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3248f.m12038d("Error querying user property. appId", cs5.m2778W(str3), gu5Var.f6174y.m9902c(str4), sQLiteException);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                str3 = str;
                str4 = str2;
            }
        } catch (SQLiteException e3) {
            str3 = str;
            str4 = str2;
            sQLiteException = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX INFO: renamed from: L0 */
    public final List m9241L0(String str) {
        String str2;
        SQLiteException sQLiteException;
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7225h(str);
        mo1242N();
        m4804P();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                gu5Var.getClass();
                cursorQuery = m9235F0().query("user_attributes", new String[]{"name", TtmlNode.ATTR_TTS_ORIGIN, "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    while (true) {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str3 = string2;
                        long j = cursorQuery.getLong(2);
                        Object objM9263b0 = m9263b0(3, cursorQuery);
                        if (objM9263b0 == null) {
                            try {
                                cs5 cs5Var = gu5Var.f6170f;
                                gu5.m4323m(cs5Var);
                                cs5Var.f3248f.m12036b(cs5.m2778W(str), "Read invalid user property value, ignoring it. appId");
                                str2 = str;
                            } catch (SQLiteException e) {
                                sQLiteException = e;
                                str2 = str;
                                cs5 cs5Var2 = gu5Var.f6170f;
                                gu5.m4323m(cs5Var2);
                                cs5Var2.f3248f.m12037c(cs5.m2778W(str2), sQLiteException, "Error querying user properties. appId");
                                arrayList = Collections.EMPTY_LIST;
                            }
                        } else {
                            str2 = str;
                            arrayList.add(new h46(str2, str3, string, j, objM9263b0));
                        }
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            str = str2;
                        } catch (SQLiteException e2) {
                            e = e2;
                            sQLiteException = e;
                            cs5 cs5Var3 = gu5Var.f6170f;
                            gu5.m4323m(cs5Var3);
                            cs5Var3.f3248f.m12037c(cs5.m2778W(str2), sQLiteException, "Error querying user properties. appId");
                            arrayList = Collections.EMPTY_LIST;
                        }
                    }
                }
            } finally {
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
        } catch (SQLiteException e3) {
            e = e3;
            str2 = str;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX INFO: renamed from: M0 */
    public final List m9242M0(String str, String str2, String str3) throws Throwable {
        Cursor cursor;
        String str4;
        Cursor cursorQuery;
        String str5;
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7225h(str);
        mo1242N();
        m4804P();
        ?? arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList(3);
            String str6 = str;
            arrayList2.add(str6);
            StringBuilder sb = new StringBuilder("app_id=?");
            if (!TextUtils.isEmpty(str2)) {
                arrayList2.add(str2);
                sb.append(" and origin=?");
            }
            if (!TextUtils.isEmpty(str3)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1);
                sb2.append(str3);
                sb2.append(ProxyConfig.MATCH_ALL_SCHEMES);
                arrayList2.add(sb2.toString());
                sb.append(" and name glob ?");
            }
            String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
            String[] strArr2 = {"name", "set_timestamp", "value", TtmlNode.ATTR_TTS_ORIGIN};
            String string = sb.toString();
            gu5Var.getClass();
            cs5 cs5Var = gu5Var.f6170f;
            cursorQuery = sQLiteDatabaseM9235F0.query("user_attributes", strArr2, string, strArr, null, null, "rowid", "1001");
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        str4 = str2;
                        while (true) {
                            try {
                                if (arrayList.size() >= 1000) {
                                    gu5.m4323m(cs5Var);
                                    cs5Var.f3248f.m12036b(1000, "Read more than the max allowed user properties, ignoring excess");
                                    break;
                                }
                                String string2 = cursorQuery.getString(0);
                                long j = cursorQuery.getLong(1);
                                Object objM9263b0 = m9263b0(2, cursorQuery);
                                String string3 = cursorQuery.getString(3);
                                if (objM9263b0 == null) {
                                    try {
                                        gu5.m4323m(cs5Var);
                                        cs5Var.f3248f.m12038d("(2)Read invalid user property value, ignoring it", cs5.m2778W(str6), string3, str3);
                                        str5 = string3;
                                    } catch (SQLiteException e) {
                                        e = e;
                                        str5 = string3;
                                        cursor = cursorQuery;
                                        str4 = str5;
                                        try {
                                            cs5 cs5Var2 = gu5Var.f6170f;
                                            gu5.m4323m(cs5Var2);
                                            cs5Var2.f3248f.m12038d("(2)Error querying user properties", cs5.m2778W(str), str4, e);
                                            arrayList = Collections.EMPTY_LIST;
                                            cursorQuery = cursor;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            return arrayList;
                                        } catch (Throwable th) {
                                            th = th;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            throw th;
                                        }
                                    }
                                } else {
                                    str5 = string3;
                                    arrayList.add(new h46(str, str5, string2, j, objM9263b0));
                                }
                                try {
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    str6 = str;
                                    str4 = str5;
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    cursor = cursorQuery;
                                    str4 = str5;
                                    cs5 cs5Var3 = gu5Var.f6170f;
                                    gu5.m4323m(cs5Var3);
                                    cs5Var3.f3248f.m12038d("(2)Error querying user properties", cs5.m2778W(str), str4, e);
                                    arrayList = Collections.EMPTY_LIST;
                                    cursorQuery = cursor;
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                cursor = cursorQuery;
                                cs5 cs5Var4 = gu5Var.f6170f;
                                gu5.m4323m(cs5Var4);
                                cs5Var4.f3248f.m12038d("(2)Error querying user properties", cs5.m2778W(str), str4, e);
                                arrayList = Collections.EMPTY_LIST;
                                cursorQuery = cursor;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return arrayList;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e4) {
                e = e4;
                str4 = str2;
            }
        } catch (SQLiteException e5) {
            e = e5;
            str4 = str2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m9243N0(kd5 kd5Var) {
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        m4804P();
        String str = kd5Var.f9119a;
        lh0.m7228k(str);
        if (m9240K0(str, kd5Var.f9121c.f4816b) == null) {
            long jM9272k0 = m9272k0("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            gu5Var.getClass();
            if (jM9272k0 >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(TtmlNode.ATTR_TTS_ORIGIN, kd5Var.f9120b);
        contentValues.put("name", kd5Var.f9121c.f4816b);
        Object objM3542i = kd5Var.f9121c.m3542i();
        lh0.m7228k(objM3542i);
        m9229B0(contentValues, objM3542i);
        contentValues.put("active", Boolean.valueOf(kd5Var.f9123e));
        contentValues.put("trigger_event_name", kd5Var.f9124f);
        contentValues.put("trigger_timeout", Long.valueOf(kd5Var.f9126w));
        rk5 rk5Var = kd5Var.f9125v;
        j46 j46Var = gu5Var.f6173x;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4321k(j46Var);
        contentValues.put("timed_out_event", j46.m6263y0(rk5Var));
        contentValues.put("creation_timestamp", Long.valueOf(kd5Var.f9122d));
        gu5.m4321k(j46Var);
        contentValues.put("triggered_event", j46.m6263y0(kd5Var.f9127x));
        contentValues.put("triggered_timestamp", Long.valueOf(kd5Var.f9121c.f4817c));
        contentValues.put("time_to_live", Long.valueOf(kd5Var.f9128y));
        contentValues.put("expired_event", j46.m6263y0(kd5Var.f9129z));
        try {
            if (m9235F0().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(cs5.m2778W(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e) {
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12037c(cs5.m2778W(str), e, "Error storing conditional user property");
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0110  */
    /* JADX WARN: Code duplicated, block: B:39:0x0116  */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00f0: MOVE (r7 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:241), block:B:29:0x00f0 */
    /* JADX INFO: renamed from: O0 */
    public final kd5 m9244O0(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        Cursor cursor;
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7225h(str);
        lh0.m7225h(str2);
        mo1242N();
        m4804P();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = m9235F0().query("conditional_properties", new String[]{TtmlNode.ATTR_TTS_ORIGIN, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objM9263b0 = m9263b0(1, cursorQuery);
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j = cursorQuery.getLong(4);
                    d46 d46Var = this.f17438b.f2489v;
                    C0538b.m2059U(d46Var);
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<rk5> creator = rk5.CREATOR;
                    rk5 rk5Var = (rk5) d46Var.m2897r0(blob, creator);
                    long j2 = cursorQuery.getLong(6);
                    C0538b.m2059U(d46Var);
                    rk5 rk5Var2 = (rk5) d46Var.m2897r0(cursorQuery.getBlob(7), creator);
                    long j3 = cursorQuery.getLong(8);
                    long j4 = cursorQuery.getLong(9);
                    C0538b.m2059U(d46Var);
                    str3 = str2;
                    try {
                        kd5 kd5Var = new kd5(str, str4, new f46(j3, objM9263b0, str3, str4), j2, z, string2, rk5Var, j, rk5Var2, j4, (rk5) d46Var.m2897r0(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            cs5 cs5Var = gu5Var.f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3248f.m12037c(cs5.m2778W(str), gu5Var.f6174y.m9902c(str3), "Got multiple records for conditional property, expected one");
                        }
                        cursorQuery.close();
                        return kd5Var;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str2;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        cs5 cs5Var2 = gu5Var.f6170f;
        gu5.m4323m(cs5Var2);
        cs5Var2.f3248f.m12038d("Error querying conditional property", cs5.m2778W(str), gu5Var.f6174y.m9902c(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m9245P0(String str, String str2) {
        lh0.m7225h(str);
        lh0.m7225h(str2);
        mo1242N();
        m4804P();
        try {
            m9235F0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            gu5 gu5Var = (gu5) this.f19021a;
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12038d("Error deleting conditional property", cs5.m2778W(str), gu5Var.f6174y.m9902c(str2), e);
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final List m9246Q0(String str, String str2, String str3) {
        lh0.m7225h(str);
        mo1242N();
        m4804P();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat(ProxyConfig.MATCH_ALL_SCHEMES));
            sb.append(" and name glob ?");
        }
        return m9247R0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // p000.i36
    /* JADX INFO: renamed from: R */
    public final void mo2853R() {
        gu5 gu5Var = (gu5) this.f19021a;
        if (gu5Var.f6168d.m3630Z(null, tq5.f16403e1)) {
            au5 au5Var = gu5Var.f6171v;
            gu5.m4323m(au5Var);
            au5Var.m1249X(new k35(this, 5));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX INFO: renamed from: R0 */
    public final List m9247R0(String str, String[] strArr) {
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        m4804P();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
                String[] strArr2 = {"app_id", TtmlNode.ATTR_TTS_ORIGIN, "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};
                gu5Var.getClass();
                cursorQuery = sQLiteDatabaseM9235F0.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
                if (cursorQuery.moveToFirst()) {
                    do {
                        if (arrayList.size() >= 1000) {
                            cs5 cs5Var = gu5Var.f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3248f.m12036b(1000, "Read more than the max allowed conditional properties, ignoring extra");
                            break;
                        }
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        String string3 = cursorQuery.getString(2);
                        Object objM9263b0 = m9263b0(3, cursorQuery);
                        boolean z = cursorQuery.getInt(4) != 0;
                        String string4 = cursorQuery.getString(5);
                        long j = cursorQuery.getLong(6);
                        d46 d46Var = this.f17438b.f2489v;
                        C0538b.m2059U(d46Var);
                        byte[] blob = cursorQuery.getBlob(7);
                        Parcelable.Creator<rk5> creator = rk5.CREATOR;
                        rk5 rk5Var = (rk5) d46Var.m2897r0(blob, creator);
                        long j2 = cursorQuery.getLong(8);
                        C0538b.m2059U(d46Var);
                        rk5 rk5Var2 = (rk5) d46Var.m2897r0(cursorQuery.getBlob(9), creator);
                        long j3 = cursorQuery.getLong(10);
                        long j4 = cursorQuery.getLong(11);
                        C0538b.m2059U(d46Var);
                        arrayList.add(new kd5(string, string2, new f46(j3, objM9263b0, string3, string2), j2, z, string4, rk5Var, j, rk5Var2, j4, (rk5) d46Var.m2897r0(cursorQuery.getBlob(12), creator)));
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e) {
                cs5 cs5Var2 = gu5Var.f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12036b(e, "Error querying conditional user property value");
                arrayList = Collections.EMPTY_LIST;
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final long m9248S(String str, eu5 eu5Var, String str2, Map map, ny5 ny5Var, Long l) {
        int iDelete;
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        m4804P();
        lh0.m7228k(eu5Var);
        lh0.m7225h(str);
        mo1242N();
        m4804P();
        if (m9286z0()) {
            C0538b c0538b = this.f17438b;
            long jM11090a = c0538b.f2491x.f3382f.m11090a();
            jc4 jc4Var = gu5Var.f6175z;
            cs5 cs5Var = gu5Var.f6170f;
            jc4Var.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jM11090a) > ((Long) tq5.f16361M.m9898a(null)).longValue()) {
                c0538b.f2491x.f3382f.m11091b(jElapsedRealtime);
                mo1242N();
                m4804P();
                if (m9286z0() && (iDelete = m9235F0().delete("upload_queue", m9280s0(), new String[0])) > 0) {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3244C.m12036b(Integer.valueOf(iDelete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                }
                lh0.m7225h(str);
                mo1242N();
                m4804P();
                try {
                    int iM3628X = gu5Var.f6168d.m3628X(str, tq5.f16337A);
                    if (iM3628X > 0) {
                        m9235F0().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iM3628X)});
                    }
                } catch (SQLiteException e) {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3248f.m12037c(cs5.m2778W(str), e, "Error deleting over the limit queued batches. appId");
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str4).length());
            sb.append(str3);
            sb.append("=");
            sb.append(str4);
            arrayList.add(sb.toString());
        }
        byte[] bArrM8008a = eu5Var.m8008a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", bArrM8008a);
        contentValues.put("upload_uri", str2);
        contentValues.put("upload_headers", TextUtils.join(ServerSentEventKt.END_OF_LINE, arrayList));
        contentValues.put("upload_type", Integer.valueOf(ny5Var.f11474a));
        jc4 jc4Var2 = gu5Var.f6175z;
        cs5 cs5Var2 = gu5Var.f6170f;
        jc4Var2.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l != null) {
            contentValues.put("associated_row_id", l);
        }
        try {
            long jInsert = m9235F0().insert("upload_queue", null, contentValues);
            if (jInsert != -1) {
                return jInsert;
            }
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12036b(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
            return -1L;
        } catch (SQLiteException e2) {
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12037c(str, e2, "Error storing MeasurementBatch to upload_queue. appId");
            return -1L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0407  */
    /* JADX INFO: renamed from: S0 */
    public final ps5 m9249S0(String str) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        String string;
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7225h(str);
        mo1242N();
        m4804P();
        Cursor cursor = null;
        try {
            cursorQuery = m9235F0().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info", "client_upload_eligibility", "last_diagnostics_signal_upload_timestamp"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        C0538b c0538b = this.f17438b;
                        ps5 ps5Var = new ps5(c0538b.f2458A, str);
                        gu5 gu5Var2 = ps5Var.f13633a;
                        vv5 vv5VarM2090f = c0538b.m2090f(str);
                        tv5 tv5Var = tv5.ANALYTICS_STORAGE;
                        if (vv5VarM2090f.m10746i(tv5Var)) {
                            ps5Var.m8947G(cursorQuery.getString(0));
                        }
                        boolean z = true;
                        ps5Var.m8949I(cursorQuery.getString(1));
                        if (c0538b.m2090f(str).m10746i(tv5.AD_STORAGE)) {
                            ps5Var.m8950J(cursorQuery.getString(2));
                        }
                        ps5Var.m8965e(cursorQuery.getLong(3));
                        ps5Var.m8953M(cursorQuery.getLong(4));
                        ps5Var.m8954N(cursorQuery.getLong(5));
                        ps5Var.m8956P(cursorQuery.getString(6));
                        ps5Var.m8959S(cursorQuery.getString(7));
                        ps5Var.m8960T(cursorQuery.getLong(8));
                        ps5Var.m8961a(cursorQuery.getLong(9));
                        ps5Var.m8964d(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                        ps5Var.m8969i(cursorQuery.getLong(11));
                        ps5Var.m8970j(cursorQuery.getLong(12));
                        ps5Var.m8971k(cursorQuery.getLong(13));
                        ps5Var.m8972l(cursorQuery.getLong(14));
                        ps5Var.m8966f(cursorQuery.getLong(15));
                        ps5Var.m8967g(cursorQuery.getLong(16));
                        ps5Var.m8958R(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                        ps5Var.m8952L(cursorQuery.getString(18));
                        ps5Var.m8974n(cursorQuery.getLong(19));
                        ps5Var.m8973m(cursorQuery.getLong(20));
                        ps5Var.m8983w(cursorQuery.getString(21));
                        boolean z2 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                        au5 au5Var = gu5Var2.f6171v;
                        gu5.m4323m(au5Var);
                        au5Var.mo1242N();
                        ps5Var.f13630R |= ps5Var.f13648p != z2;
                        ps5Var.f13648p = z2;
                        ps5Var.m8963c(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                        if (!cursorQuery.isNull(26)) {
                            ps5Var.m8985y(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                        }
                        if (c0538b.m2090f(str).m10746i(tv5Var)) {
                            String string2 = cursorQuery.getString(28);
                            au5 au5Var2 = gu5Var2.f6171v;
                            gu5.m4323m(au5Var2);
                            au5Var2.mo1242N();
                            ps5Var.f13630R |= !Objects.equals(ps5Var.f13652t, string2);
                            ps5Var.f13652t = string2;
                        }
                        boolean z3 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                        au5 au5Var3 = gu5Var2.f6171v;
                        gu5.m4323m(au5Var3);
                        au5Var3.mo1242N();
                        ps5Var.f13630R |= ps5Var.f13653u != z3;
                        ps5Var.f13653u = z3;
                        ps5Var.m8978r(cursorQuery.getLong(39));
                        String string3 = cursorQuery.getString(36);
                        au5 au5Var4 = gu5Var2.f6171v;
                        gu5.m4323m(au5Var4);
                        au5Var4.mo1242N();
                        ps5Var.f13630R |= ps5Var.f13615C != string3;
                        ps5Var.f13615C = string3;
                        ps5Var.m8941A(cursorQuery.getLong(30));
                        ps5Var.m8942B(cursorQuery.getLong(31));
                        ze5.m11973a();
                        if (gu5Var.f6168d.m3630Z(str, tq5.f16366O0)) {
                            int i = cursorQuery.getInt(32);
                            au5 au5Var5 = gu5Var2.f6171v;
                            gu5.m4323m(au5Var5);
                            au5Var5.mo1242N();
                            ps5Var.f13630R |= ps5Var.f13656x != i;
                            ps5Var.f13656x = i;
                            ps5Var.m8943C(cursorQuery.getLong(35));
                        }
                        boolean z4 = (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true;
                        au5 au5Var6 = gu5Var2.f6171v;
                        gu5.m4323m(au5Var6);
                        au5Var6.mo1242N();
                        ps5Var.f13630R |= ps5Var.f13657y != z4;
                        ps5Var.f13657y = z4;
                        if (cursorQuery.isNull(34)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                        }
                        au5 au5Var7 = gu5Var2.f6171v;
                        gu5.m4323m(au5Var7);
                        au5Var7.mo1242N();
                        ps5Var.f13630R |= !Objects.equals(ps5Var.f13649q, boolValueOf);
                        ps5Var.f13649q = boolValueOf;
                        ps5Var.m8976p(cursorQuery.getInt(37));
                        ps5Var.m8977q(cursorQuery.getInt(38));
                        if (cursorQuery.isNull(40)) {
                            string = "";
                        } else {
                            string = cursorQuery.getString(40);
                            lh0.m7228k(string);
                        }
                        au5 au5Var8 = gu5Var2.f6171v;
                        gu5.m4323m(au5Var8);
                        au5Var8.mo1242N();
                        ps5Var.f13630R |= ps5Var.f13619G != string;
                        ps5Var.f13619G = string;
                        if (!cursorQuery.isNull(41)) {
                            Long lValueOf = Long.valueOf(cursorQuery.getLong(41));
                            au5 au5Var9 = gu5Var2.f6171v;
                            gu5.m4323m(au5Var9);
                            au5Var9.mo1242N();
                            ps5Var.f13630R |= !Objects.equals(ps5Var.f13658z, lValueOf);
                            ps5Var.f13658z = lValueOf;
                        }
                        if (!cursorQuery.isNull(42)) {
                            Long lValueOf2 = Long.valueOf(cursorQuery.getLong(42));
                            au5 au5Var10 = gu5Var2.f6171v;
                            gu5.m4323m(au5Var10);
                            au5Var10.mo1242N();
                            ps5Var.f13630R |= !Objects.equals(ps5Var.f13613A, lValueOf2);
                            ps5Var.f13613A = lValueOf2;
                        }
                        byte[] blob = cursorQuery.getBlob(43);
                        au5 au5Var11 = gu5Var2.f6171v;
                        gu5.m4323m(au5Var11);
                        au5Var11.mo1242N();
                        ps5Var.f13630R |= ps5Var.f13620H != blob;
                        ps5Var.f13620H = blob;
                        if (!cursorQuery.isNull(44)) {
                            int i2 = cursorQuery.getInt(44);
                            au5 au5Var12 = gu5Var2.f6171v;
                            gu5.m4323m(au5Var12);
                            au5Var12.mo1242N();
                            boolean z5 = ps5Var.f13630R;
                            if (ps5Var.f13621I == i2) {
                                z = false;
                            }
                            ps5Var.f13630R = z | z5;
                            ps5Var.f13621I = i2;
                        }
                        if (gu5Var.f6168d.m3630Z(str, tq5.f16418j1) && !cursorQuery.isNull(45)) {
                            ps5Var.m8981u(cursorQuery.getLong(45));
                        }
                        au5 au5Var13 = gu5Var2.f6171v;
                        gu5.m4323m(au5Var13);
                        au5Var13.mo1242N();
                        ps5Var.f13630R = false;
                        if (cursorQuery.moveToNext()) {
                            cs5 cs5Var = gu5Var.f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3248f.m12036b(cs5.m2778W(str), "Got multiple records for app, expected one. appId");
                        }
                        cursorQuery.close();
                        return ps5Var;
                    }
                } catch (SQLiteException e) {
                    e = e;
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12037c(cs5.m2778W(str), e, "Error querying app. appId");
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: T */
    public final List m9250T(String str, c36 c36Var, int i) {
        ?? arrayList;
        lh0.m7225h(str);
        mo1242N();
        m4804P();
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
            String[] strArr = {"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"};
            String strM9230t0 = m9230t0(c36Var.f2028a);
            String strM9280s0 = m9280s0();
            StringBuilder sb = new StringBuilder(strM9230t0.length() + 17 + strM9280s0.length());
            sb.append("app_id=?");
            sb.append(strM9230t0);
            sb.append(" AND NOT ");
            sb.append(strM9280s0);
            cursorQuery = sQLiteDatabaseM9235F0.query("upload_queue", strArr, sb.toString(), new String[]{str}, null, null, "creation_timestamp ASC", i > 0 ? String.valueOf(i) : null);
            arrayList = new ArrayList();
            while (cursorQuery.moveToNext()) {
                b46 b46VarM9279r0 = m9279r0(str, cursorQuery.getLong(0), cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                if (b46VarM9279r0 != null) {
                    arrayList.add(b46VarM9279r0);
                }
            }
        } catch (SQLiteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12037c(str, e, "Error to querying MeasurementBatch from upload_queue. appId");
            arrayList = Collections.EMPTY_LIST;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m9251T0(ps5 ps5Var, boolean z) {
        gu5 gu5Var = (gu5) this.f19021a;
        gu5 gu5Var2 = ps5Var.f13633a;
        mo1242N();
        m4804P();
        String strM8945E = ps5Var.m8945E();
        lh0.m7228k(strM8945E);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strM8945E);
        tv5 tv5Var = tv5.ANALYTICS_STORAGE;
        C0538b c0538b = this.f17438b;
        if (z) {
            contentValues.put("app_instance_id", (String) null);
        } else if (c0538b.m2090f(strM8945E).m10746i(tv5Var)) {
            contentValues.put("app_instance_id", ps5Var.m8946F());
        }
        contentValues.put("gmp_app_id", ps5Var.m8948H());
        if (c0538b.m2090f(strM8945E).m10746i(tv5.AD_STORAGE)) {
            au5 au5Var = gu5Var2.f6171v;
            gu5.m4323m(au5Var);
            au5Var.mo1242N();
            contentValues.put("resettable_device_id_hash", ps5Var.f13637e);
        }
        au5 au5Var2 = gu5Var2.f6171v;
        gu5.m4323m(au5Var2);
        au5Var2.mo1242N();
        contentValues.put("last_bundle_index", Long.valueOf(ps5Var.f13639g));
        au5 au5Var3 = gu5Var2.f6171v;
        gu5.m4323m(au5Var3);
        au5Var3.mo1242N();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(ps5Var.f13640h));
        au5 au5Var4 = gu5Var2.f6171v;
        gu5.m4323m(au5Var4);
        au5Var4.mo1242N();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(ps5Var.f13641i));
        contentValues.put("app_version", ps5Var.m8955O());
        au5 au5Var5 = gu5Var2.f6171v;
        gu5.m4323m(au5Var5);
        au5Var5.mo1242N();
        contentValues.put("app_store", ps5Var.f13644l);
        au5 au5Var6 = gu5Var2.f6171v;
        gu5.m4323m(au5Var6);
        au5Var6.mo1242N();
        contentValues.put("gmp_version", Long.valueOf(ps5Var.f13645m));
        au5 au5Var7 = gu5Var2.f6171v;
        gu5.m4323m(au5Var7);
        au5Var7.mo1242N();
        contentValues.put("dev_cert_hash", Long.valueOf(ps5Var.f13646n));
        au5 au5Var8 = gu5Var2.f6171v;
        gu5.m4323m(au5Var8);
        au5Var8.mo1242N();
        contentValues.put("measurement_enabled", Boolean.valueOf(ps5Var.f13647o));
        au5 au5Var9 = gu5Var2.f6171v;
        au5 au5Var10 = gu5Var2.f6171v;
        gu5.m4323m(au5Var9);
        au5Var9.mo1242N();
        contentValues.put("day", Long.valueOf(ps5Var.f13623K));
        gu5.m4323m(au5Var10);
        au5Var10.mo1242N();
        contentValues.put("daily_public_events_count", Long.valueOf(ps5Var.f13624L));
        gu5.m4323m(au5Var10);
        au5Var10.mo1242N();
        contentValues.put("daily_events_count", Long.valueOf(ps5Var.f13625M));
        gu5.m4323m(au5Var10);
        au5Var10.mo1242N();
        contentValues.put("daily_conversions_count", Long.valueOf(ps5Var.f13626N));
        au5 au5Var11 = gu5Var2.f6171v;
        gu5.m4323m(au5Var11);
        au5Var11.mo1242N();
        contentValues.put("config_fetched_time", Long.valueOf(ps5Var.f13631S));
        au5 au5Var12 = gu5Var2.f6171v;
        gu5.m4323m(au5Var12);
        au5Var12.mo1242N();
        contentValues.put("failed_config_fetch_time", Long.valueOf(ps5Var.f13632T));
        contentValues.put("app_version_int", Long.valueOf(ps5Var.m8957Q()));
        contentValues.put("firebase_instance_id", ps5Var.m8951K());
        gu5.m4323m(au5Var10);
        au5Var10.mo1242N();
        contentValues.put("daily_error_events_count", Long.valueOf(ps5Var.f13627O));
        gu5.m4323m(au5Var10);
        au5Var10.mo1242N();
        contentValues.put("daily_realtime_events_count", Long.valueOf(ps5Var.f13628P));
        gu5.m4323m(au5Var10);
        au5Var10.mo1242N();
        contentValues.put("health_monitor_sample", ps5Var.f13629Q);
        contentValues.put("android_id", (Long) 0L);
        au5 au5Var13 = gu5Var2.f6171v;
        gu5.m4323m(au5Var13);
        au5Var13.mo1242N();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(ps5Var.f13648p));
        contentValues.put("dynamite_version", Long.valueOf(ps5Var.m8962b()));
        if (c0538b.m2090f(strM8945E).m10746i(tv5Var)) {
            au5 au5Var14 = gu5Var2.f6171v;
            gu5.m4323m(au5Var14);
            au5Var14.mo1242N();
            contentValues.put("session_stitching_token", ps5Var.f13652t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(ps5Var.m8986z()));
        au5 au5Var15 = gu5Var2.f6171v;
        gu5.m4323m(au5Var15);
        au5Var15.mo1242N();
        contentValues.put("target_os_version", Long.valueOf(ps5Var.f13654v));
        au5 au5Var16 = gu5Var2.f6171v;
        gu5.m4323m(au5Var16);
        au5Var16.mo1242N();
        contentValues.put("session_stitching_token_hash", Long.valueOf(ps5Var.f13655w));
        ze5.m11973a();
        fh5 fh5Var = gu5Var.f6168d;
        cs5 cs5Var = gu5Var.f6170f;
        if (fh5Var.m3630Z(strM8945E, tq5.f16366O0)) {
            au5 au5Var17 = gu5Var2.f6171v;
            gu5.m4323m(au5Var17);
            au5Var17.mo1242N();
            contentValues.put("ad_services_version", Integer.valueOf(ps5Var.f13656x));
            au5 au5Var18 = gu5Var2.f6171v;
            gu5.m4323m(au5Var18);
            au5Var18.mo1242N();
            contentValues.put("attribution_eligibility_status", Long.valueOf(ps5Var.f13614B));
        }
        au5 au5Var19 = gu5Var2.f6171v;
        gu5.m4323m(au5Var19);
        au5Var19.mo1242N();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(ps5Var.f13657y));
        contentValues.put("npa_metadata_value", ps5Var.m8984x());
        au5 au5Var20 = gu5Var2.f6171v;
        gu5.m4323m(au5Var20);
        au5Var20.mo1242N();
        contentValues.put("bundle_delivery_index", Long.valueOf(ps5Var.f13618F));
        contentValues.put("sgtm_preview_key", ps5Var.m8944D());
        gu5.m4323m(au5Var10);
        au5Var10.mo1242N();
        contentValues.put("dma_consent_state", Integer.valueOf(ps5Var.f13616D));
        gu5.m4323m(au5Var10);
        au5Var10.mo1242N();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(ps5Var.f13617E));
        contentValues.put("serialized_npa_metadata", ps5Var.m8979s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(ps5Var.m8980t()));
        au5 au5Var21 = gu5Var2.f6171v;
        gu5.m4323m(au5Var21);
        au5Var21.mo1242N();
        ArrayList arrayList = ps5Var.f13651s;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12036b(strM8945E, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        if (fh5Var.m3630Z(null, tq5.f16358K0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        au5 au5Var22 = gu5Var2.f6171v;
        gu5.m4323m(au5Var22);
        au5Var22.mo1242N();
        contentValues.put("unmatched_pfo", ps5Var.f13658z);
        au5 au5Var23 = gu5Var2.f6171v;
        gu5.m4323m(au5Var23);
        au5Var23.mo1242N();
        contentValues.put("unmatched_uwa", ps5Var.f13613A);
        au5 au5Var24 = gu5Var2.f6171v;
        gu5.m4323m(au5Var24);
        au5Var24.mo1242N();
        contentValues.put("ad_campaign_info", ps5Var.f13620H);
        if (fh5Var.m3630Z(strM8945E, tq5.f16418j1)) {
            au5 au5Var25 = gu5Var2.f6171v;
            gu5.m4323m(au5Var25);
            au5Var25.mo1242N();
            contentValues.put("last_diagnostics_signal_upload_timestamp", Long.valueOf(ps5Var.f13622J));
        }
        try {
            SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
            if (sQLiteDatabaseM9235F0.update("apps", contentValues, "app_id = ?", new String[]{strM8945E}) == 0 && sQLiteDatabaseM9235F0.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12036b(cs5.m2778W(strM8945E), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e) {
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12037c(cs5.m2778W(strM8945E), e, "Error storing app. appId");
        }
    }

    /* JADX INFO: renamed from: U */
    public final boolean m9252U(String str) {
        ny5[] ny5VarArr = {ny5.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(ny5VarArr[0].f11474a));
        String strM9230t0 = m9230t0(arrayList);
        String strM9280s0 = m9280s0();
        return m9272k0(ba0.m1380s(new StringBuilder((strM9230t0.length() + 61) + strM9280s0.length()), "SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?", strM9230t0, " AND NOT ", strM9280s0), new String[]{str}) != 0;
    }

    /* JADX INFO: renamed from: U0 */
    public final cj5 m9253U0(long j, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        return m9255V0(j, str, 1L, false, false, z, false, z2, z3, z4);
    }

    /* JADX INFO: renamed from: V */
    public final void m9254V(Long l) {
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        m4804P();
        try {
            if (m9235F0().delete("upload_queue", "rowid=?", new String[]{l.toString()}) != 1) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12035a("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12036b(e, "Failed to delete a MeasurementBatch in a upload_queue table");
            throw e;
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final cj5 m9255V0(long j, String str, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7225h(str);
        mo1242N();
        m4804P();
        String[] strArr = {str};
        cj5 cj5Var = new cj5();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
                cursorQuery = sQLiteDatabaseM9235F0.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    if (cursorQuery.getLong(0) == j) {
                        cj5Var.f2306b = cursorQuery.getLong(1);
                        cj5Var.f2305a = cursorQuery.getLong(2);
                        cj5Var.f2307c = cursorQuery.getLong(3);
                        cj5Var.f2308d = cursorQuery.getLong(4);
                        cj5Var.f2309e = cursorQuery.getLong(5);
                        cj5Var.f2310f = cursorQuery.getLong(6);
                        cj5Var.f2311g = cursorQuery.getLong(7);
                    }
                    if (z) {
                        cj5Var.f2306b += j2;
                    }
                    if (z2) {
                        cj5Var.f2305a += j2;
                    }
                    if (z3) {
                        cj5Var.f2307c += j2;
                    }
                    if (z4) {
                        cj5Var.f2308d += j2;
                    }
                    if (z5) {
                        cj5Var.f2309e += j2;
                    }
                    if (z6) {
                        cj5Var.f2310f += j2;
                    }
                    if (z7) {
                        cj5Var.f2311g += j2;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j));
                    contentValues.put("daily_public_events_count", Long.valueOf(cj5Var.f2305a));
                    contentValues.put("daily_events_count", Long.valueOf(cj5Var.f2306b));
                    contentValues.put("daily_conversions_count", Long.valueOf(cj5Var.f2307c));
                    contentValues.put("daily_error_events_count", Long.valueOf(cj5Var.f2308d));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(cj5Var.f2309e));
                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(cj5Var.f2310f));
                    contentValues.put("daily_registered_triggers_count", Long.valueOf(cj5Var.f2311g));
                    sQLiteDatabaseM9235F0.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    cs5 cs5Var = gu5Var.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3251x.m12036b(cs5.m2778W(str), "Not updating daily counts, app is not known. appId");
                }
            } catch (SQLiteException e) {
                cs5 cs5Var2 = gu5Var.f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12037c(cs5.m2778W(str), e, "Error updating daily counts. appId");
            }
            return cj5Var;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX INFO: renamed from: W */
    public final String m9256W() throws Throwable {
        SQLiteException e;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
        ?? r1 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseM9235F0.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    cs5 cs5Var = ((gu5) this.f19021a).f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3248f.m12036b(e, "Database error getting next bundle app id");
                }
            } catch (Throwable th) {
                th = th;
                r1 = sQLiteDatabaseM9235F0;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX INFO: renamed from: W0 */
    public final jf4 m9257W0(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7225h(str);
        mo1242N();
        m4804P();
        ?? r2 = 0;
        try {
            try {
                cursorQuery = m9235F0().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        byte[] blob = cursorQuery.getBlob(0);
                        String string = cursorQuery.getString(1);
                        String string2 = cursorQuery.getString(2);
                        if (cursorQuery.moveToNext()) {
                            cs5 cs5Var = gu5Var.f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3248f.m12036b(cs5.m2778W(str), "Got multiple records for app config, expected one. appId");
                        }
                        if (blob != null) {
                            jf4 jf4Var = new jf4(blob, string, string2, 19);
                            cursorQuery.close();
                            return jf4Var;
                        }
                    }
                } catch (SQLiteException e) {
                    e = e;
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12037c(cs5.m2778W(str), e, "Error querying remote config. appId");
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = this;
                if (r2 != 0) {
                    throw th;
                }
                r2.close();
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r2 != 0) {
                throw th;
            }
            r2.close();
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    public final void m9258X(long j) {
        mo1242N();
        m4804P();
        try {
            if (m9235F0().delete("queue", "rowid=?", new String[]{String.valueOf(j)}) == 1) {
            } else {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(e, "Failed to delete a bundle in a queue table");
            throw e;
        }
    }

    /* JADX INFO: renamed from: X0 */
    public final void m9259X0(hu5 hu5Var, boolean z) {
        mo1242N();
        m4804P();
        lh0.m7225h(hu5Var.m4702t());
        lh0.m7230m(hu5Var.m4665g2());
        m9260Y();
        gu5 gu5Var = (gu5) this.f19021a;
        jc4 jc4Var = gu5Var.f6175z;
        cs5 cs5Var = gu5Var.f6170f;
        jc4Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM4668h2 = hu5Var.m4668h2();
        sq5 sq5Var = tq5.f16371R;
        if (jM4668h2 < jCurrentTimeMillis - ((Long) sq5Var.m9898a(null)).longValue() || hu5Var.m4668h2() > ((Long) sq5Var.m9898a(null)).longValue() + jCurrentTimeMillis) {
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12038d("Storing bundle outside of the max uploading time span. appId, now, timestamp", cs5.m2778W(hu5Var.m4702t()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(hu5Var.m4668h2()));
        }
        byte[] bArrM8008a = hu5Var.m8008a();
        try {
            d46 d46Var = this.f17438b.f2489v;
            C0538b.m2059U(d46Var);
            byte[] bArrM2901y0 = d46Var.m2901y0(bArrM8008a);
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12036b(Integer.valueOf(bArrM2901y0.length), "Saving bundle, size");
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", hu5Var.m4702t());
            contentValues.put("bundle_end_timestamp", Long.valueOf(hu5Var.m4668h2()));
            contentValues.put("data", bArrM2901y0);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (hu5Var.m4703t0()) {
                contentValues.put("retry_count", Integer.valueOf(hu5Var.m4706u0()));
            }
            try {
                if (m9235F0().insert("queue", null, contentValues) == -1) {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3248f.m12036b(cs5.m2778W(hu5Var.m4702t()), "Failed to insert bundle (got -1). appId");
                }
            } catch (SQLiteException e) {
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12037c(cs5.m2778W(hu5Var.m4702t()), e, "Error storing bundle. appId");
            }
        } catch (IOException e2) {
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12037c(cs5.m2778W(hu5Var.m4702t()), e2, "Data loss. Failed to serialize bundle. appId");
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m9260Y() {
        mo1242N();
        m4804P();
        if (m9286z0()) {
            C0538b c0538b = this.f17438b;
            long jM11090a = c0538b.f2491x.f3381e.m11090a();
            gu5 gu5Var = (gu5) this.f19021a;
            gu5Var.f6175z.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jM11090a) > ((Long) tq5.f16361M.m9898a(null)).longValue()) {
                c0538b.f2491x.f3381e.m11091b(jElapsedRealtime);
                mo1242N();
                m4804P();
                if (m9286z0()) {
                    SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
                    gu5Var.f6175z.getClass();
                    int iDelete = sQLiteDatabaseM9235F0.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) tq5.f16371R.m9898a(null)).longValue())});
                    if (iDelete > 0) {
                        cs5 cs5Var = gu5Var.f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3244C.m12036b(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m9261Z(ArrayList arrayList) {
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        m4804P();
        lh0.m7228k(arrayList);
        if (arrayList.size() == 0) {
            C0522cg.m1952l("Given Integer is zero");
            return;
        }
        if (m9286z0()) {
            String strJoin = TextUtils.join(",", arrayList);
            String strM7636l = n32.m7636l(new StringBuilder(String.valueOf(strJoin).length() + 2), "(", strJoin, ")");
            if (m9272k0(n32.m7636l(new StringBuilder(strM7636l.length() + 80), "SELECT COUNT(1) FROM queue WHERE rowid IN ", strM7636l, " AND retry_count =  2147483647 LIMIT 1"), null) > 0) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12035a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
                StringBuilder sb = new StringBuilder(strM7636l.length() + 127);
                sb.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb.append(strM7636l);
                sb.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                sQLiteDatabaseM9235F0.execSQL(sb.toString());
            } catch (SQLiteException e) {
                cs5 cs5Var2 = gu5Var.f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12036b(e, "Error incrementing retry count. error");
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m9262a0(Long l) {
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        m4804P();
        if (m9286z0()) {
            StringBuilder sb = new StringBuilder(l.toString().length() + 86);
            sb.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb.append(l);
            sb.append(" AND retry_count =  2147483647 LIMIT 1");
            if (m9272k0(sb.toString(), null) > 0) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12035a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
                gu5Var.f6175z.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder(String.valueOf(jCurrentTimeMillis).length() + 60);
                sb2.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb2.append(jCurrentTimeMillis);
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder(string.length() + 34 + l.toString().length() + 29);
                sb3.append("UPDATE upload_queue");
                sb3.append(string);
                sb3.append(" WHERE rowid = ");
                sb3.append(l);
                sb3.append(" AND retry_count < 2147483647");
                sQLiteDatabaseM9235F0.execSQL(sb3.toString());
            } catch (SQLiteException e) {
                cs5 cs5Var2 = gu5Var.f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12036b(e, "Error incrementing retry count. error");
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final Object m9263b0(int i, Cursor cursor) {
        gu5 gu5Var = (gu5) this.f19021a;
        int type = cursor.getType(i);
        if (type == 0) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i));
        }
        if (type == 3) {
            return cursor.getString(i);
        }
        if (type != 4) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12036b(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
            return null;
        }
        cs5 cs5Var3 = gu5Var.f6170f;
        gu5.m4323m(cs5Var3);
        cs5Var3.f3248f.m12035a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0093 A[Catch: all -> 0x006d, SQLiteException -> 0x00a4, TryCatch #0 {SQLiteException -> 0x00a4, blocks: (B:15:0x0072, B:17:0x0093, B:20:0x00a6), top: B:30:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00a6 A[Catch: all -> 0x006d, SQLiteException -> 0x00a4, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x00a4, blocks: (B:15:0x0072, B:17:0x0093, B:20:0x00a6), top: B:30:0x0072 }] */
    /* JADX INFO: renamed from: c0 */
    public final long m9264c0(String str) {
        long j;
        ContentValues contentValues;
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7225h(str);
        lh0.m7225h("first_open_count");
        mo1242N();
        m4804P();
        SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
        sQLiteDatabaseM9235F0.beginTransaction();
        long j2 = 0;
        try {
            try {
                StringBuilder sb = new StringBuilder(48);
                sb.append("select first_open_count from app2 where app_id=?");
                j = -1;
                long jM9273l0 = m9273l0(sb.toString(), new String[]{str}, -1L);
                if (jM9273l0 == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseM9235F0.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        cs5 cs5Var = gu5Var.f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3248f.m12037c(cs5.m2778W(str), "first_open_count", "Failed to insert column (got -1). appId");
                    } else {
                        jM9273l0 = 0;
                        try {
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str);
                            contentValues.put("first_open_count", Long.valueOf(1 + jM9273l0));
                            if (sQLiteDatabaseM9235F0.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                                cs5 cs5Var2 = gu5Var.f6170f;
                                gu5.m4323m(cs5Var2);
                                cs5Var2.f3248f.m12037c(cs5.m2778W(str), "first_open_count", "Failed to update column (got 0). appId");
                            } else {
                                sQLiteDatabaseM9235F0.setTransactionSuccessful();
                                j = jM9273l0;
                            }
                        } catch (SQLiteException e) {
                            e = e;
                            j2 = jM9273l0;
                            cs5 cs5Var3 = gu5Var.f6170f;
                            gu5.m4323m(cs5Var3);
                            cs5Var3.f3248f.m12038d("Error inserting column. appId", cs5.m2778W(str), "first_open_count", e);
                            j = j2;
                        }
                    }
                } else {
                    contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", Long.valueOf(1 + jM9273l0));
                    if (sQLiteDatabaseM9235F0.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                        cs5 cs5Var4 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var4);
                        cs5Var4.f3248f.m12037c(cs5.m2778W(str), "first_open_count", "Failed to update column (got 0). appId");
                    } else {
                        sQLiteDatabaseM9235F0.setTransactionSuccessful();
                        j = jM9273l0;
                    }
                }
            } catch (SQLiteException e2) {
                e = e2;
            }
            return j;
        } finally {
            sQLiteDatabaseM9235F0.endTransaction();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m9265d0(String str, String str2) {
        return m9272k0("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m9266e0(List list) {
        lh0.m7228k(list);
        mo1242N();
        m4804P();
        StringBuilder sb = new StringBuilder("rowid in (");
        for (int i = 0; i < list.size(); i++) {
            if (i != 0) {
                sb.append(",");
            }
            sb.append(((Long) list.get(i)).longValue());
        }
        sb.append(")");
        int iDelete = m9235F0().delete("raw_events", sb.toString(), null);
        if (iDelete != list.size()) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12037c(Integer.valueOf(iDelete), Integer.valueOf(list.size()), "Deleted fewer rows from raw events table than expected");
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final long m9267f0(String str) {
        lh0.m7225h(str);
        return m9273l0("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m9268g0(String str, Long l, long j, ot5 ot5Var) {
        mo1242N();
        m4804P();
        lh0.m7228k(ot5Var);
        lh0.m7225h(str);
        gu5 gu5Var = (gu5) this.f19021a;
        byte[] bArrM8008a = ot5Var.m8008a();
        cs5 cs5Var = gu5Var.f6170f;
        cs5 cs5Var2 = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12037c(gu5Var.f6174y.m9900a(str), Integer.valueOf(bArrM8008a.length), "Saving complex main event, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", bArrM8008a);
        try {
            if (m9235F0().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12036b(cs5.m2778W(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e) {
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12037c(cs5.m2778W(str), e, "Error storing complex main event. appId");
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[LOOP:2: B:51:0x00fd->B:127:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX INFO: renamed from: h0 */
    public final void m9269h0(String str, Long l, String str2, Bundle bundle) throws Throwable {
        cs5 cs5Var;
        Bundle bundle2;
        long j;
        String str3;
        ContentValues contentValues;
        cs5 cs5Var2;
        hu5 hu5Var;
        Iterator it;
        qj5 qj5Var = this;
        String str4 = str;
        gu5 gu5Var = (gu5) qj5Var.f19021a;
        lh0.m7228k(bundle);
        qj5Var.mo1242N();
        qj5Var.m4804P();
        t64 t64Var = l != null ? new t64(qj5Var, str4, l.longValue()) : new t64(qj5Var, str4);
        List<ij5> listM9952c = t64Var.m9952c();
        while (!listM9952c.isEmpty()) {
            for (ij5 ij5Var : listM9952c) {
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        Cursor cursor = null;
                        hu5 hu5Var2 = null;
                        Cursor cursor2 = null;
                        try {
                            try {
                                Cursor cursorQuery = qj5Var.m9235F0().query("raw_events_metadata", new String[]{TtmlNode.TAG_METADATA}, "app_id = ? and metadata_fingerprint = ?", new String[]{str4, Long.toString(ij5Var.f7264b)}, null, null, "rowid", "2");
                                try {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            try {
                                                hu5Var = (hu5) ((fu5) d46.m2886z0(hu5.m4567Y(), cursorQuery.getBlob(0))).m11222e();
                                                try {
                                                    if (cursorQuery.moveToNext()) {
                                                        cs5 cs5Var3 = gu5Var.f6170f;
                                                        gu5.m4323m(cs5Var3);
                                                        cs5Var3.f3251x.m12036b(cs5.m2778W(str4), "Get multiple raw event metadata records, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    cursorQuery.close();
                                                } catch (SQLiteException e) {
                                                    e = e;
                                                    cursor = cursorQuery;
                                                    cs5 cs5Var4 = gu5Var.f6170f;
                                                    gu5.m4323m(cs5Var4);
                                                    cs5Var4.f3248f.m12037c(cs5.m2778W(str4), e, "Data loss. Error selecting raw event. appId");
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                }
                                                hu5Var2 = hu5Var;
                                            } catch (IOException e2) {
                                                cs5 cs5Var5 = gu5Var.f6170f;
                                                gu5.m4323m(cs5Var5);
                                                cs5Var5.f3248f.m12037c(cs5.m2778W(str4), e2, "Data loss. Failed to merge raw event metadata. appId");
                                                cursorQuery.close();
                                            }
                                            if (hu5Var2 != null) {
                                                it = hu5Var2.m4644Z1().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((xu5) it.next()).m11409v().equals(str2)) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            cs5 cs5Var6 = gu5Var.f6170f;
                                            gu5.m4323m(cs5Var6);
                                            cs5Var6.f3248f.m12036b(cs5.m2778W(str4), "Raw event metadata record is missing. appId");
                                        }
                                        cursorQuery.close();
                                    } catch (SQLiteException e3) {
                                        e = e3;
                                        hu5Var = null;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    cursor2 = cursorQuery;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            hu5Var = null;
                        }
                        if (hu5Var2 != null) {
                            it = hu5Var2.m4644Z1().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((xu5) it.next()).m11409v().equals(str2)) {
                                    }
                                }
                            }
                        }
                    }
                    long jUpdate = m9235F0().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j)});
                    if (jUpdate != 1) {
                        gu5.m4323m(cs5Var);
                        cs5Var2 = cs5Var;
                        try {
                            cs5Var2.f3248f.m12037c(cs5.m2778W(str3), Long.valueOf(jUpdate), "Failed to update raw event. appId, updatedRows");
                        } catch (SQLiteException e5) {
                            e = e5;
                            gu5.m4323m(cs5Var2);
                            cs5Var2.f3248f.m12037c(cs5.m2778W(str3), e, "Error updating raw event. appId");
                        }
                    }
                } catch (SQLiteException e6) {
                    e = e6;
                    cs5Var2 = cs5Var;
                }
                C0538b c0538b = qj5Var.f17438b;
                d46 d46Var = c0538b.f2489v;
                C0538b.m2059U(d46Var);
                ot5 ot5Var = ij5Var.f7266d;
                Bundle bundle3 = new Bundle();
                for (tt5 tt5Var : ot5Var.m8673v()) {
                    if (tt5Var.m10133B()) {
                        bundle3.putDouble(tt5Var.m10148u(), tt5Var.m10134C());
                    } else if (tt5Var.m10153z()) {
                        bundle3.putFloat(tt5Var.m10148u(), tt5Var.m10132A());
                    } else if (tt5Var.m10151x()) {
                        bundle3.putLong(tt5Var.m10148u(), tt5Var.m10152y());
                    } else if (tt5Var.m10149v()) {
                        bundle3.putString(tt5Var.m10148u(), tt5Var.m10150w());
                    } else if (tt5Var.m10135D().isEmpty()) {
                        cs5 cs5Var7 = ((gu5) d46Var.f19021a).f6170f;
                        gu5.m4323m(cs5Var7);
                        cs5Var7.f3248f.m12036b(tt5Var, "Unexpected parameter type for parameter");
                    } else {
                        bundle3.putParcelableArray(tt5Var.m10148u(), d46.m2866B0(tt5Var.m10135D()));
                    }
                }
                String string = bundle3.getString("_o");
                bundle3.remove("_o");
                String strM8676y = ot5Var.m8676y();
                if (string == null) {
                    string = "";
                }
                j46 j46Var = gu5Var.f6173x;
                cs5Var = gu5Var.f6170f;
                gu5.m4321k(j46Var);
                if (strM8676y.equals("_cmp")) {
                    bundle2 = new Bundle(bundle);
                    for (String str5 : bundle.keySet()) {
                        ij5 ij5Var2 = ij5Var;
                        if (str5.startsWith("gad_")) {
                            bundle2.remove(str5);
                        }
                        ij5Var = ij5Var2;
                    }
                } else {
                    bundle2 = bundle;
                }
                ij5 ij5Var3 = ij5Var;
                j46Var.m6294b0(bundle3, bundle2);
                lk5 lk5Var = new lk5((gu5) qj5Var.f19021a, string, str4, ot5Var.m8676y(), ot5Var.m8652A(), ot5Var.m8660I(), ot5Var.m8654C(), bundle3);
                j = ij5Var3.f7263a;
                long j2 = ij5Var3.f7264b;
                boolean z = ij5Var3.f7265c;
                mo1242N();
                m4804P();
                str3 = lk5Var.f10031a;
                lh0.m7225h(str3);
                d46 d46Var2 = c0538b.f2489v;
                C0538b.m2059U(d46Var2);
                byte[] bArrM8008a = d46Var2.m2894o0(lk5Var).m8008a();
                contentValues = new ContentValues();
                contentValues.put("app_id", str3);
                contentValues.put("name", lk5Var.f10032b);
                contentValues.put(Constants.TIMESTAMP, Long.valueOf(lk5Var.f10034d));
                contentValues.put("metadata_fingerprint", Long.valueOf(j2));
                contentValues.put("data", bArrM8008a);
                contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
                contentValues.put("elapsed_time", Long.valueOf(lk5Var.f10035e));
                qj5Var = this;
                str4 = str;
            }
            listM9952c = t64Var.m9952c();
            qj5Var = this;
            str4 = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v0, types: [i36, qj5, xj0] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.database.Cursor] */
    /* JADX INFO: renamed from: i0 */
    public final vv5 m9270i0(String str) {
        Throwable th;
        SQLiteException e;
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7228k(str);
        mo1242N();
        m4804P();
        ?? r2 = 0;
        vv5VarM10739c = null;
        vv5VarM10739c = null;
        vv5 vv5VarM10739c = null;
        try {
            try {
                this = m9235F0().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str});
                try {
                    if (this.moveToFirst()) {
                        vv5VarM10739c = vv5.m10739c(this.getInt(1), this.getString(0));
                    } else {
                        cs5 cs5Var = gu5Var.f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3244C.m12035a("No data found");
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12036b(e, "Error querying database.");
                    if (this != 0) {
                    }
                    if (vv5VarM10739c == null) {
                        return vv5.f17896c;
                    }
                    return vv5VarM10739c;
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = this;
                if (r2 != 0) {
                    r2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            this = 0;
        } catch (Throwable th3) {
            th = th3;
            if (r2 != 0) {
                r2.close();
            }
            throw th;
        }
        this.close();
        if (vv5VarM10739c == null) {
            return vv5.f17896c;
        }
        return vv5VarM10739c;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m9271j0(String str, o26 o26Var) {
        mo1242N();
        m4804P();
        lh0.m7225h(str);
        gu5 gu5Var = (gu5) this.f19021a;
        jc4 jc4Var = gu5Var.f6175z;
        cs5 cs5Var = gu5Var.f6170f;
        jc4Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        sq5 sq5Var = tq5.f16440u0;
        long jLongValue = jCurrentTimeMillis - ((Long) sq5Var.m9898a(null)).longValue();
        long j = o26Var.f11560b;
        if (j < jLongValue || j > ((Long) sq5Var.m9898a(null)).longValue() + jCurrentTimeMillis) {
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12038d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", cs5.m2778W(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j));
        }
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12035a("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", o26Var.f11559a);
        contentValues.put("source", Integer.valueOf(o26Var.f11561c));
        contentValues.put("timestamp_millis", Long.valueOf(j));
        try {
            if (m9235F0().insert("trigger_uris", null, contentValues) == -1) {
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12036b(cs5.m2778W(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e) {
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12037c(cs5.m2778W(str), e, "Error storing trigger URI. appId");
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final long m9272k0(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = m9235F0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                cs5 cs5Var = ((gu5) this.f19021a).f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12037c(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final long m9273l0(String str, String[] strArr, long j) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m9235F0().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j = cursorRawQuery.getLong(0);
                }
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                cs5 cs5Var = ((gu5) this.f19021a).f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12037c(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX INFO: renamed from: m0 */
    public final String m9274m0(String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m9235F0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e) {
                cs5 cs5Var = ((gu5) this.f19021a).f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12037c(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m9275n0(ContentValues contentValues) {
        gu5 gu5Var = (gu5) this.f19021a;
        try {
            SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3250w.m12036b(cs5.m2778W("app_id"), "Value of the primary key is not set.");
                return;
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append("app_id = ?");
            if (sQLiteDatabaseM9235F0.update("consent_settings", contentValues, sb.toString(), new String[]{asString}) == 0 && sQLiteDatabaseM9235F0.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                cs5 cs5Var2 = gu5Var.f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12037c(cs5.m2778W("consent_settings"), cs5.m2778W("app_id"), "Failed to insert/update table (got -1). key");
            }
        } catch (SQLiteException e) {
            cs5 cs5Var3 = gu5Var.f6170f;
            gu5.m4323m(cs5Var3);
            cs5Var3.f3248f.m12038d("Error storing into table. key", cs5.m2778W("consent_settings"), cs5.m2778W("app_id"), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0129  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX INFO: renamed from: o0 */
    public final nk5 m9276o0(String str, String str2, String str3) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7225h(str2);
        lh0.m7225h(str3);
        mo1242N();
        m4804P();
        ArrayList arrayList = new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count"));
        ?? r3 = 0;
        try {
            try {
                cursorQuery = m9235F0().query(str, (String[]) arrayList.toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(0);
                        long j2 = cursorQuery.getLong(1);
                        long j3 = cursorQuery.getLong(2);
                        long j4 = 0;
                        long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                        Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                        Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                        Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                        if (cursorQuery.isNull(7)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                        }
                        if (!cursorQuery.isNull(8)) {
                            j4 = cursorQuery.getLong(8);
                        }
                        nk5 nk5Var = new nk5(str2, str3, j, j2, j4, j3, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                        if (cursorQuery.moveToNext()) {
                            cs5 cs5Var = gu5Var.f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3248f.m12036b(cs5.m2778W(str2), "Got multiple records for event aggregates, expected one. appId");
                        }
                        cursorQuery.close();
                        return nk5Var;
                    }
                } catch (SQLiteException e) {
                    e = e;
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12038d("Error querying events. appId", cs5.m2778W(str2), gu5Var.f6174y.m9900a(str3), e);
                }
            } catch (Throwable th) {
                th = th;
                r3 = arrayList;
                if (r3 != 0) {
                    r3.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r3 != 0) {
                r3.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m9277p0(String str, nk5 nk5Var) {
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7228k(nk5Var);
        mo1242N();
        m4804P();
        ContentValues contentValues = new ContentValues();
        String str2 = nk5Var.f11234a;
        contentValues.put("app_id", str2);
        contentValues.put("name", nk5Var.f11235b);
        contentValues.put("lifetime_count", Long.valueOf(nk5Var.f11236c));
        contentValues.put("current_bundle_count", Long.valueOf(nk5Var.f11237d));
        contentValues.put("last_fire_timestamp", Long.valueOf(nk5Var.f11239f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(nk5Var.f11240g));
        contentValues.put("last_bundled_day", nk5Var.f11241h);
        contentValues.put("last_sampled_complex_event_id", nk5Var.f11242i);
        contentValues.put("last_sampling_rate", nk5Var.f11243j);
        contentValues.put("current_session_count", Long.valueOf(nk5Var.f11238e));
        Boolean bool = nk5Var.f11244k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (m9235F0().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12036b(cs5.m2778W(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12037c(cs5.m2778W(str2), e, "Error storing event aggregates. appId");
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m9278q0(String str, String str2) {
        lh0.m7225h(str2);
        mo1242N();
        m4804P();
        try {
            m9235F0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12037c(cs5.m2778W(str2), e, "Error deleting snapshot. appId");
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final b46 m9279r0(String str, long j, byte[] bArr, String str2, String str3, int i, int i2, long j2, long j3, long j4) {
        ny5 ny5Var;
        gu5 gu5Var = (gu5) this.f19021a;
        if (TextUtils.isEmpty(str2)) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3243B.m12035a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            zt5 zt5Var = (zt5) d46.m2886z0(eu5.m3451A(), bArr);
            ny5[] ny5VarArrValues = ny5.values();
            int length = ny5VarArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    ny5Var = ny5.UNKNOWN;
                    break;
                }
                ny5Var = ny5VarArrValues[i3];
                if (ny5Var.f11474a == i) {
                    break;
                }
                i3++;
            }
            if (ny5Var != ny5.GOOGLE_SIGNAL && ny5Var != ny5.GOOGLE_SIGNAL_PENDING && i2 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((eu5) zt5Var.f18811b).m3460t()).iterator();
                while (it.hasNext()) {
                    fu5 fu5Var = (fu5) ((hu5) it.next()).m282k();
                    fu5Var.m11220c();
                    ((hu5) fu5Var.f18811b).m4639X0(i2);
                    arrayList.add((hu5) fu5Var.m11222e());
                }
                zt5Var.m11220c();
                ((eu5) zt5Var.f18811b).m3456F();
                zt5Var.m11220c();
                ((eu5) zt5Var.f18811b).m3455E(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                for (String str4 : str3.split(ServerSentEventKt.END_OF_LINE)) {
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit = str4.split("=", 2);
                    if (strArrSplit.length != 2) {
                        cs5 cs5Var2 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3248f.m12036b(str4, "Invalid upload header: ");
                        break;
                    }
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            return new b46(j, (eu5) zt5Var.m11222e(), str2, map, ny5Var, j2, j3, j4, i2);
        } catch (IOException e) {
            cs5 cs5Var3 = gu5Var.f6170f;
            gu5.m4323m(cs5Var3);
            cs5Var3.f3248f.m12037c(str, e, "Failed to queued MeasurementBatch from upload_queue. appId");
            return null;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final String m9280s0() {
        ((gu5) this.f19021a).f6175z.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        Long l = (Long) tq5.f16373S.m9898a(null);
        l.getClass();
        String str = "(upload_type = 1 AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + l + ")";
        String strM7635k = n32.m7635k(n32.m7640p(jCurrentTimeMillis, "(upload_type != 1 AND ABS(creation_timestamp - ", ") > "), ((Long) tq5.f16371R.m9898a(null)).longValue(), ")");
        StringBuilder sb = new StringBuilder(str.length() + 5 + strM7635k.length() + 1);
        ba0.m1356B(sb, "(", str, " OR ", strM7635k);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u0 */
    public final void m9281u0(String str, vv5 vv5Var) {
        lh0.m7228k(str);
        lh0.m7228k(vv5Var);
        mo1242N();
        m4804P();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", vv5Var.m10745g());
        contentValues.put("consent_source", Integer.valueOf(vv5Var.f17898b));
        m9275n0(contentValues);
    }

    /* JADX INFO: renamed from: v0 */
    public final List m9282v0(String str) {
        List list;
        String string;
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        m4804P();
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabaseM9235F0 = m9235F0();
            sQLiteDatabaseM9235F0.beginTransaction();
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = sQLiteDatabaseM9235F0.query("diagnostic_signals", new String[]{"signal_name", TtmlNode.TAG_METADATA, "count"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                    if (cursorQuery.moveToFirst()) {
                        boolean zIsEmpty = str.isEmpty();
                        do {
                            String string2 = cursorQuery.getString(0);
                            if (cursorQuery.isNull(1)) {
                                string = "";
                            } else {
                                string = cursorQuery.getString(1);
                                lh0.m7228k(string);
                            }
                            if (string2 == null) {
                                cs5 cs5Var = gu5Var.f6170f;
                                gu5.m4323m(cs5Var);
                                cs5Var.f3248f.m12036b(cs5.m2778W(str), "Read null value from diagnostic signals table, ignoring it. appId");
                            } else {
                                long j = cursorQuery.getLong(2);
                                vp5 vp5VarM11362t = xp5.m11362t();
                                vp5VarM11362t.m11220c();
                                ((xp5) vp5VarM11362t.f18811b).m11363u(string2);
                                vp5VarM11362t.m11220c();
                                ((xp5) vp5VarM11362t.f18811b).m11366x(j);
                                vp5VarM11362t.m11220c();
                                ((xp5) vp5VarM11362t.f18811b).m11365w(string);
                                if (zIsEmpty) {
                                    vp5VarM11362t.m11220c();
                                    ((xp5) vp5VarM11362t.f18811b).m11364v();
                                }
                                arrayList.add((xp5) vp5VarM11362t.m11222e());
                            }
                        } while (cursorQuery.moveToNext());
                        sQLiteDatabaseM9235F0.delete("diagnostic_signals", "app_id=?", new String[]{str});
                        sQLiteDatabaseM9235F0.setTransactionSuccessful();
                        list = arrayList;
                    } else {
                        sQLiteDatabaseM9235F0.setTransactionSuccessful();
                    }
                } catch (SQLiteException e) {
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12037c(cs5.m2778W(str), e, "Error querying or deleting diagnostic signals. appId");
                    list = Collections.EMPTY_LIST;
                }
                if (cursorQuery != null) {
                    list = arrayList;
                    cursorQuery.close();
                }
                list = arrayList;
                sQLiteDatabaseM9235F0.endTransaction();
                return list;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursorQuery.close();
                }
                sQLiteDatabaseM9235F0.endTransaction();
                throw th;
            }
        } catch (SQLiteException e2) {
            cs5 cs5Var3 = gu5Var.f6170f;
            gu5.m4323m(cs5Var3);
            cs5Var3.f3248f.m12037c(cs5.m2778W(str), e2, "Error opening database for diagnostic signals. appId");
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m9283w0(String str, vv5 vv5Var) {
        lh0.m7228k(str);
        mo1242N();
        m4804P();
        m9281u0(str, m9270i0(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", vv5Var.m10745g());
        m9275n0(contentValues);
    }

    /* JADX INFO: renamed from: x0 */
    public final vv5 m9284x0(String str) {
        lh0.m7228k(str);
        mo1242N();
        m4804P();
        return vv5.m10739c(100, m9274m0("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    /* JADX INFO: renamed from: y0 */
    public final nk5 m9285y0(String str, ot5 ot5Var, String str2) {
        nk5 nk5VarM9276o0 = m9276o0("events", str, ot5Var.m8676y());
        if (nk5VarM9276o0 != null) {
            long j = nk5VarM9276o0.f11238e + 1;
            long j2 = nk5VarM9276o0.f11237d + 1;
            return new nk5(nk5VarM9276o0.f11234a, nk5VarM9276o0.f11235b, nk5VarM9276o0.f11236c + 1, j2, j, nk5VarM9276o0.f11239f, nk5VarM9276o0.f11240g, nk5VarM9276o0.f11241h, nk5VarM9276o0.f11242i, nk5VarM9276o0.f11243j, nk5VarM9276o0.f11244k);
        }
        gu5 gu5Var = (gu5) this.f19021a;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3251x.m12037c(cs5.m2778W(str), gu5Var.f6174y.m9900a(str2), "Event aggregate wasn't created during raw event logging. appId, event");
        return new nk5(str, ot5Var.m8676y(), 1L, 1L, 1L, ot5Var.m8652A(), 0L, null, null, null, null);
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m9286z0() {
        return ((gu5) this.f19021a).f6165a.getDatabasePath("google_app_measurement.db").exists();
    }
}
