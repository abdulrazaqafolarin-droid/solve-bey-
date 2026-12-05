package com.unity3d.ads.core.domain;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.data.model.AdObject;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SendDiagnosticEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010Jj\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000bH¦\u0002¢\u0006\u0002\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "", "invoke", "", "event", "", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", "tags", "", "intTags", "", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "tokenNumber", "(Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;)V", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface SendDiagnosticEvent {

    @NotNull
    public static final String APP_ACTIVE = "app_active";

    @NotNull
    public static final String ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT = "attempt_insert_null_diagnostic_event";

    @NotNull
    public static final String AWAITED_INIT = "awaited_init";

    @NotNull
    public static final String BANNER_DESTROYED = "native_banner_destroyed";

    @NotNull
    public static final String BRIDGE_SEND_EVENT_FAILED = "bridge_send_event_failed";

    @NotNull
    public static final String CACHE_SOURCE = "cache_source";

    @NotNull
    public static final String COMPLETE_STATE = "complete_state";

    @NotNull
    public static final String COROUTINE_NAME = "coroutine_name";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String EXTRAS_EXCEEDED_SIZE = "native_extras_exceeded_size";

    @NotNull
    public static final String GAME_ID = "game_id";

    @NotNull
    public static final String HB_FAILURE = "native_gateway_token_failure_time";

    @NotNull
    public static final String HB_STARTED = "native_gateway_token_started";

    @NotNull
    public static final String HB_SUCCESS = "native_gateway_token_success_time";

    @NotNull
    public static final String IMPRESSION_OPPORTUNITY_ID = "impressionOpportunityId";

    @NotNull
    public static final String INIT_CLEAN_ASSETS = "native_clean_assets_task_success_time";

    @NotNull
    public static final String INIT_COMPLETED_FAILURE = "native_initialization_completed_event_request_failure_time";

    @NotNull
    public static final String INIT_COMPLETED_STARTED = "native_initialization_completed_event_request_started";

    @NotNull
    public static final String INIT_COMPLETED_SUCCESS = "native_initialization_completed_event_request_success_time";

    @NotNull
    public static final String INIT_FAILURE = "native_initialize_task_failure_time";

    @NotNull
    public static final String INIT_GAME_ID_CHANGED = "native_initialize_game_id_changed";

    @NotNull
    public static final String INIT_GAME_ID_SAME = "native_initialize_game_id_same";

    @NotNull
    public static final String INIT_MISSED_NATIVE_PARSING = "native_initialize_missed_native_parsing";

    @NotNull
    public static final String INIT_STARTED = "native_initialization_started";

    @NotNull
    public static final String INIT_SUCCESS = "native_initialize_task_success_time";

    @NotNull
    public static final String INIT_TEST_MODE_CHANGED = "native_initialize_test_mode_changed";

    @NotNull
    public static final String INIT_TEST_MODE_SAME = "native_initialize_test_mode_same";

    @NotNull
    public static final String INSTALL_REFERRAL_FETCH_COMPLETED = "install_referral_fetch_completed";

    @NotNull
    public static final String INSTALL_REFERRAL_FETCH_FAILED = "install_referral_fetch_failed";

    @NotNull
    public static final String INSTALL_REFERRAL_FETCH_TIMED_OUT = "install_referral_fetch_timed_out";

    @NotNull
    public static final String IS_RETRY = "is_retry";

    @NotNull
    public static final String KOTLIN_VERSION = "kotlin_version";

    @NotNull
    public static final String LOAD_CACHE_FAILURE = "native_load_cache_failure_time";

    @NotNull
    public static final String LOAD_CACHE_SUCCESS = "native_load_cache_success_time";

    @NotNull
    public static final String LOAD_CONFIG_FAILURE_TIME = "native_load_config_failure_time";

    @NotNull
    public static final String LOAD_CONFIG_SUCCESS_TIME = "native_load_config_success_time";

    @NotNull
    public static final String LOAD_CREATE_AD_OBJECT_FAILURE = "native_create_ad_object_failure_time";

    @NotNull
    public static final String LOAD_CREATE_AD_OBJECT_SUCCESS = "native_create_ad_object_success_time";

    @NotNull
    public static final String LOAD_FAILURE = "native_load_failure_time";

    @NotNull
    public static final String LOAD_FILE_FAILURE_TIME = "native_load_file_task_failure_time";

    @NotNull
    public static final String LOAD_FILE_SUCCESS_TIME = "native_load_file_task_success_time";

    @NotNull
    public static final String LOAD_STARTED = "native_load_started";

    @NotNull
    public static final String LOAD_STARTED_AD_VIEWER = "native_load_started_ad_viewer";

    @NotNull
    public static final String LOAD_SUCCESS = "native_load_success_time";

    @NotNull
    public static final String LOAD_WEBVIEW_FAILURE = "native_webview_failure_time";

    @NotNull
    public static final String LOAD_WEBVIEW_SUCCESS = "native_webview_success_time";

    @NotNull
    public static final String NETWORK_CLIENT = "network_client";

    @NotNull
    public static final String NETWORK_FAILURE = "native_network_failure_time";

    @NotNull
    public static final String NETWORK_PARSE = "native_network_parse_failure";

    @NotNull
    public static final String NETWORK_SUCCESS = "native_network_success_time";

    @NotNull
    public static final String NEW_API = "new_api";

    @NotNull
    public static final String NULL_DIAGNOSTIC_EVENT = "null_diagnostic_event";

    @NotNull
    public static final String OM_ACTIVATE_FAILURE = "om_activate_failure_time";

    @NotNull
    public static final String OM_ACTIVATE_STARTED = "om_activate_started";

    @NotNull
    public static final String OM_ACTIVATE_SUCCESS = "om_activate_success_time";

    @NotNull
    public static final String OM_IMPRESSION_OCCURRED_FAILURE = "om_impression_occurred_failure";

    @NotNull
    public static final String OM_IMPRESSION_OCCURRED_SUCCESS = "om_impression_occurred_success";

    @NotNull
    public static final String OM_SESSION_FINISH_FAILURE = "om_session_finish_failure";

    @NotNull
    public static final String OM_SESSION_FINISH_SUCCESS = "om_session_finish_success";

    @NotNull
    public static final String OM_SESSION_START_FAILURE = "om_session_start_failure";

    @NotNull
    public static final String OM_SESSION_START_SUCCESS = "om_session_start_success";

    @NotNull
    public static final String OPERATION = "operation";

    @NotNull
    public static final String PREVIOUS_GAME_ID = "previous_game_id";

    @NotNull
    public static final String PREVIOUS_TEST_MODE = "previous_test_mode";

    @NotNull
    public static final String PROTOCOL = "protocol";

    @NotNull
    public static final String REASON = "reason";

    @NotNull
    public static final String REASON_AD_MARKUP_PARSE = "invalid_admarkup";

    @NotNull
    public static final String REASON_AD_OBJECT_EXPIRED = "ad_object_expired";

    @NotNull
    public static final String REASON_AD_OBJECT_NOT_FOUND = "ad_object_not_found";

    @NotNull
    public static final String REASON_AD_PLAYER_SCOPE = "ad_player_scope_not_active";

    @NotNull
    public static final String REASON_AD_VIEWER = "adviewer";

    @NotNull
    public static final String REASON_ALREADY_SHOWING = "already_showing";

    @NotNull
    public static final String REASON_CODE = "reason_code";

    @NotNull
    public static final String REASON_DEBUG = "reason_debug";

    @NotNull
    public static final String REASON_GATEWAY = "gateway";

    @NotNull
    public static final String REASON_INVALID_ENTRY_POINT = "invalid_url";

    @NotNull
    public static final String REASON_INVALID_GAME_ID = "invalid_game_id";

    @NotNull
    public static final String REASON_LISTENER_NULL = "listener_null";

    @NotNull
    public static final String REASON_NETWORK = "network";

    @NotNull
    public static final String REASON_NOT_INITIALIZED = "not_initialized";

    @NotNull
    public static final String REASON_NO_FILL = "no_fill";

    @NotNull
    public static final String REASON_NO_WEBVIEW_ENTRY_POINT = "no_webview_entry_point";

    @NotNull
    public static final String REASON_OM_ALREADY_ACTIVE = "om_already_active";

    @NotNull
    public static final String REASON_OM_CREATIVE_TYPE_INVALID = "om_creative_type_invalid";

    @NotNull
    public static final String REASON_OM_CREATIVE_TYPE_NULL = "om_creative_type_null";

    @NotNull
    public static final String REASON_OM_NOT_ACTIVE = "om_not_active";

    @NotNull
    public static final String REASON_OM_SESSION_ALREADY_EXISTS = "om_session_already_exists";

    @NotNull
    public static final String REASON_OM_SESSION_NOT_FOUND = "om_session_not_found";

    @NotNull
    public static final String REASON_OPPORTUNITY_ID = "no_opportunity_id";

    @NotNull
    public static final String REASON_OPPORTUNITY_USED = "opportunity_id_used";

    @NotNull
    public static final String REASON_PLACEMENT_NOT_LOADED = "placement_not_loaded";

    @NotNull
    public static final String REASON_PLACEMENT_NULL = "placement_null";

    @NotNull
    public static final String REASON_PLACEMENT_VALIDATION = "placement_validation";

    @NotNull
    public static final String REASON_PROTOBUF_PARSING = "protobuf_parsing";

    @NotNull
    public static final String REASON_TIMEOUT = "timeout";

    @NotNull
    public static final String REASON_TIMEOUT_INITIALIZATION = "timeout_initialization";

    @NotNull
    public static final String REASON_UNCAUGHT_EXCEPTION = "uncaught_exception";

    @NotNull
    public static final String REASON_UNKNOWN = "unknown";

    @NotNull
    public static final String RETRIES = "retries";

    @NotNull
    public static final String SAME_SESSION = "same_session";

    @NotNull
    public static final String SCAR_SIGNALS_COLLECTION_FAILURE = "native_scar_signals_collection_failure_time";

    @NotNull
    public static final String SCAR_SIGNALS_COLLECTION_STARTED = "native_scar_signals_collection_started";

    @NotNull
    public static final String SCAR_SIGNALS_COLLECTION_SUCCESS = "native_scar_signals_collection_success_time";

    @NotNull
    public static final String SCAR_SIGNALS_UPLOAD_FAILURE = "native_scar_signals_upload_failure_time";

    @NotNull
    public static final String SCAR_SIGNALS_UPLOAD_STARTED = "native_scar_signals_upload_started";

    @NotNull
    public static final String SCAR_SIGNALS_UPLOAD_SUCCESS = "native_scar_signals_upload_success_time";

    @NotNull
    public static final String SCAR_VIDEO_LENGTH_IN_SEC = "native_scar_video_length_in_sec";

    @NotNull
    public static final String SHOW_ACTIVITY_NOT_AVAILABLE = "native_show_activity_not_available";

    @NotNull
    public static final String SHOW_AD_VIEWER_FULLSCREEN = "native_show_ad_viewer_fullscreen";

    @NotNull
    public static final String SHOW_CANCEL_TIMEOUT = "native_show_cancel_timeout";

    @NotNull
    public static final String SHOW_CLICKED = "native_show_clicked";

    @NotNull
    public static final String SHOW_FAILURE = "native_show_failure_time";

    @NotNull
    public static final String SHOW_IS_FILE_CACHED_FAILURE = "native_show_is_file_cached_failure_time";

    @NotNull
    public static final String SHOW_IS_FILE_CACHED_SUCCESS = "native_show_is_file_cached_success_time";

    @NotNull
    public static final String SHOW_LEFT_APPLICATION = "native_show_left_app";

    @NotNull
    public static final String SHOW_REWARDED = "native_show_rewarded";

    @NotNull
    public static final String SHOW_STARTED = "native_show_started";

    @NotNull
    public static final String SHOW_STARTED_AD_VIEWER = "native_show_started_ad_viewer";

    @NotNull
    public static final String SHOW_SUCCESS = "native_show_success_time";

    @NotNull
    public static final String SHOW_WV_STARTED = "native_show_wv_started";

    @NotNull
    public static final String SIZE_KB = "size_kb";

    @NotNull
    public static final String SOURCE = "source";

    @NotNull
    public static final String SOURCE_GET_TOKEN_API = "get_token";

    @NotNull
    public static final String SOURCE_INIT_API = "init";

    @NotNull
    public static final String SOURCE_LOAD_API = "load";

    @NotNull
    public static final String SOURCE_PUBLIC_API = "api";

    @NotNull
    public static final String SOURCE_SHOW_API = "show";

    @NotNull
    public static final String STATE = "state";

    @NotNull
    public static final String SYNC = "sync";

    @NotNull
    public static final String SYSTEM_CRONET_ENGINE_ERROR = "native_cronet_engine_error";

    @NotNull
    public static final String SYSTEM_CRONET_FAILURE = "native_cronet_failure_time";

    @NotNull
    public static final String SYSTEM_CRONET_INSTALL_ERROR = "native_cronet_install_error";

    @NotNull
    public static final String SYSTEM_CRONET_SUCCESS = "native_cronet_success_time";

    @NotNull
    public static final String SYSTEM_CRONET_TIMEOUT = "native_cronet_timeout";

    @NotNull
    public static final String TEST_MODE = "test_mode";

    @NotNull
    public static final String URL = "url";

    @NotNull
    public static final String WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL = "webview_could_not_handle_intercepted_url";

    @NotNull
    public static final String WEBVIEW_ERROR = "webview_error";

    @NotNull
    public static final String WEBVIEW_ERROR_CODE = "webview_error_code";

    @NotNull
    public static final String WEBVIEW_INVOCATION = "webview_invocation";

    @NotNull
    public static final String WEBVIEW_INVOCATION_ERROR = "native_webview_invocation_error";

    @NotNull
    public static final String WEBVIEW_URL = "webview_url";

    /* JADX INFO: compiled from: SendDiagnosticEvent.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0003\b\u008d\u0001\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0091\u0001"}, d2 = {"Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;", "", "()V", "APP_ACTIVE", "", "ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT", "AWAITED_INIT", "BANNER_DESTROYED", "BRIDGE_SEND_EVENT_FAILED", "CACHE_SOURCE", "COMPLETE_STATE", "COROUTINE_NAME", "EXTRAS_EXCEEDED_SIZE", "GAME_ID", "HB_FAILURE", "HB_STARTED", "HB_SUCCESS", "IMPRESSION_OPPORTUNITY_ID", "INIT_CLEAN_ASSETS", "INIT_COMPLETED_FAILURE", "INIT_COMPLETED_STARTED", "INIT_COMPLETED_SUCCESS", "INIT_FAILURE", "INIT_GAME_ID_CHANGED", "INIT_GAME_ID_SAME", "INIT_MISSED_NATIVE_PARSING", "INIT_STARTED", "INIT_SUCCESS", "INIT_TEST_MODE_CHANGED", "INIT_TEST_MODE_SAME", "INSTALL_REFERRAL_FETCH_COMPLETED", "INSTALL_REFERRAL_FETCH_FAILED", "INSTALL_REFERRAL_FETCH_TIMED_OUT", "IS_RETRY", "KOTLIN_VERSION", "LOAD_CACHE_FAILURE", "LOAD_CACHE_SUCCESS", "LOAD_CONFIG_FAILURE_TIME", "LOAD_CONFIG_SUCCESS_TIME", "LOAD_CREATE_AD_OBJECT_FAILURE", "LOAD_CREATE_AD_OBJECT_SUCCESS", "LOAD_FAILURE", "LOAD_FILE_FAILURE_TIME", "LOAD_FILE_SUCCESS_TIME", "LOAD_STARTED", "LOAD_STARTED_AD_VIEWER", "LOAD_SUCCESS", "LOAD_WEBVIEW_FAILURE", "LOAD_WEBVIEW_SUCCESS", "NETWORK_CLIENT", "NETWORK_FAILURE", "NETWORK_PARSE", "NETWORK_SUCCESS", "NEW_API", "NULL_DIAGNOSTIC_EVENT", "OM_ACTIVATE_FAILURE", "OM_ACTIVATE_STARTED", "OM_ACTIVATE_SUCCESS", "OM_IMPRESSION_OCCURRED_FAILURE", "OM_IMPRESSION_OCCURRED_SUCCESS", "OM_SESSION_FINISH_FAILURE", "OM_SESSION_FINISH_SUCCESS", "OM_SESSION_START_FAILURE", "OM_SESSION_START_SUCCESS", "OPERATION", "PREVIOUS_GAME_ID", "PREVIOUS_TEST_MODE", "PROTOCOL", "REASON", "REASON_AD_MARKUP_PARSE", "REASON_AD_OBJECT_EXPIRED", "REASON_AD_OBJECT_NOT_FOUND", "REASON_AD_PLAYER_SCOPE", "REASON_AD_VIEWER", "REASON_ALREADY_SHOWING", "REASON_CODE", "REASON_DEBUG", "REASON_GATEWAY", "REASON_INVALID_ENTRY_POINT", "REASON_INVALID_GAME_ID", "REASON_LISTENER_NULL", "REASON_NETWORK", "REASON_NOT_INITIALIZED", "REASON_NO_FILL", "REASON_NO_WEBVIEW_ENTRY_POINT", "REASON_OM_ALREADY_ACTIVE", "REASON_OM_CREATIVE_TYPE_INVALID", "REASON_OM_CREATIVE_TYPE_NULL", "REASON_OM_NOT_ACTIVE", "REASON_OM_SESSION_ALREADY_EXISTS", "REASON_OM_SESSION_NOT_FOUND", "REASON_OPPORTUNITY_ID", "REASON_OPPORTUNITY_USED", "REASON_PLACEMENT_NOT_LOADED", "REASON_PLACEMENT_NULL", "REASON_PLACEMENT_VALIDATION", "REASON_PROTOBUF_PARSING", "REASON_TIMEOUT", "REASON_TIMEOUT_INITIALIZATION", "REASON_UNCAUGHT_EXCEPTION", "REASON_UNKNOWN", "RETRIES", "SAME_SESSION", "SCAR_SIGNALS_COLLECTION_FAILURE", "SCAR_SIGNALS_COLLECTION_STARTED", "SCAR_SIGNALS_COLLECTION_SUCCESS", "SCAR_SIGNALS_UPLOAD_FAILURE", "SCAR_SIGNALS_UPLOAD_STARTED", "SCAR_SIGNALS_UPLOAD_SUCCESS", "SCAR_VIDEO_LENGTH_IN_SEC", "SHOW_ACTIVITY_NOT_AVAILABLE", "SHOW_AD_VIEWER_FULLSCREEN", "SHOW_CANCEL_TIMEOUT", "SHOW_CLICKED", "SHOW_FAILURE", "SHOW_IS_FILE_CACHED_FAILURE", "SHOW_IS_FILE_CACHED_SUCCESS", "SHOW_LEFT_APPLICATION", "SHOW_REWARDED", "SHOW_STARTED", "SHOW_STARTED_AD_VIEWER", "SHOW_SUCCESS", "SHOW_WV_STARTED", "SIZE_KB", "SOURCE", "SOURCE_GET_TOKEN_API", "SOURCE_INIT_API", "SOURCE_LOAD_API", "SOURCE_PUBLIC_API", "SOURCE_SHOW_API", "STATE", "SYNC", "SYSTEM_CRONET_ENGINE_ERROR", "SYSTEM_CRONET_FAILURE", "SYSTEM_CRONET_INSTALL_ERROR", "SYSTEM_CRONET_SUCCESS", "SYSTEM_CRONET_TIMEOUT", "TEST_MODE", "URL", "WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL", "WEBVIEW_ERROR", "WEBVIEW_ERROR_CODE", "WEBVIEW_INVOCATION", "WEBVIEW_INVOCATION_ERROR", "WEBVIEW_URL", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String APP_ACTIVE = "app_active";

        @NotNull
        public static final String ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT = "attempt_insert_null_diagnostic_event";

        @NotNull
        public static final String AWAITED_INIT = "awaited_init";

        @NotNull
        public static final String BANNER_DESTROYED = "native_banner_destroyed";

        @NotNull
        public static final String BRIDGE_SEND_EVENT_FAILED = "bridge_send_event_failed";

        @NotNull
        public static final String CACHE_SOURCE = "cache_source";

        @NotNull
        public static final String COMPLETE_STATE = "complete_state";

        @NotNull
        public static final String COROUTINE_NAME = "coroutine_name";

        @NotNull
        public static final String EXTRAS_EXCEEDED_SIZE = "native_extras_exceeded_size";

        @NotNull
        public static final String GAME_ID = "game_id";

        @NotNull
        public static final String HB_FAILURE = "native_gateway_token_failure_time";

        @NotNull
        public static final String HB_STARTED = "native_gateway_token_started";

        @NotNull
        public static final String HB_SUCCESS = "native_gateway_token_success_time";

        @NotNull
        public static final String IMPRESSION_OPPORTUNITY_ID = "impressionOpportunityId";

        @NotNull
        public static final String INIT_CLEAN_ASSETS = "native_clean_assets_task_success_time";

        @NotNull
        public static final String INIT_COMPLETED_FAILURE = "native_initialization_completed_event_request_failure_time";

        @NotNull
        public static final String INIT_COMPLETED_STARTED = "native_initialization_completed_event_request_started";

        @NotNull
        public static final String INIT_COMPLETED_SUCCESS = "native_initialization_completed_event_request_success_time";

        @NotNull
        public static final String INIT_FAILURE = "native_initialize_task_failure_time";

        @NotNull
        public static final String INIT_GAME_ID_CHANGED = "native_initialize_game_id_changed";

        @NotNull
        public static final String INIT_GAME_ID_SAME = "native_initialize_game_id_same";

        @NotNull
        public static final String INIT_MISSED_NATIVE_PARSING = "native_initialize_missed_native_parsing";

        @NotNull
        public static final String INIT_STARTED = "native_initialization_started";

        @NotNull
        public static final String INIT_SUCCESS = "native_initialize_task_success_time";

        @NotNull
        public static final String INIT_TEST_MODE_CHANGED = "native_initialize_test_mode_changed";

        @NotNull
        public static final String INIT_TEST_MODE_SAME = "native_initialize_test_mode_same";

        @NotNull
        public static final String INSTALL_REFERRAL_FETCH_COMPLETED = "install_referral_fetch_completed";

        @NotNull
        public static final String INSTALL_REFERRAL_FETCH_FAILED = "install_referral_fetch_failed";

        @NotNull
        public static final String INSTALL_REFERRAL_FETCH_TIMED_OUT = "install_referral_fetch_timed_out";

        @NotNull
        public static final String IS_RETRY = "is_retry";

        @NotNull
        public static final String KOTLIN_VERSION = "kotlin_version";

        @NotNull
        public static final String LOAD_CACHE_FAILURE = "native_load_cache_failure_time";

        @NotNull
        public static final String LOAD_CACHE_SUCCESS = "native_load_cache_success_time";

        @NotNull
        public static final String LOAD_CONFIG_FAILURE_TIME = "native_load_config_failure_time";

        @NotNull
        public static final String LOAD_CONFIG_SUCCESS_TIME = "native_load_config_success_time";

        @NotNull
        public static final String LOAD_CREATE_AD_OBJECT_FAILURE = "native_create_ad_object_failure_time";

        @NotNull
        public static final String LOAD_CREATE_AD_OBJECT_SUCCESS = "native_create_ad_object_success_time";

        @NotNull
        public static final String LOAD_FAILURE = "native_load_failure_time";

        @NotNull
        public static final String LOAD_FILE_FAILURE_TIME = "native_load_file_task_failure_time";

        @NotNull
        public static final String LOAD_FILE_SUCCESS_TIME = "native_load_file_task_success_time";

        @NotNull
        public static final String LOAD_STARTED = "native_load_started";

        @NotNull
        public static final String LOAD_STARTED_AD_VIEWER = "native_load_started_ad_viewer";

        @NotNull
        public static final String LOAD_SUCCESS = "native_load_success_time";

        @NotNull
        public static final String LOAD_WEBVIEW_FAILURE = "native_webview_failure_time";

        @NotNull
        public static final String LOAD_WEBVIEW_SUCCESS = "native_webview_success_time";

        @NotNull
        public static final String NETWORK_CLIENT = "network_client";

        @NotNull
        public static final String NETWORK_FAILURE = "native_network_failure_time";

        @NotNull
        public static final String NETWORK_PARSE = "native_network_parse_failure";

        @NotNull
        public static final String NETWORK_SUCCESS = "native_network_success_time";

        @NotNull
        public static final String NEW_API = "new_api";

        @NotNull
        public static final String NULL_DIAGNOSTIC_EVENT = "null_diagnostic_event";

        @NotNull
        public static final String OM_ACTIVATE_FAILURE = "om_activate_failure_time";

        @NotNull
        public static final String OM_ACTIVATE_STARTED = "om_activate_started";

        @NotNull
        public static final String OM_ACTIVATE_SUCCESS = "om_activate_success_time";

        @NotNull
        public static final String OM_IMPRESSION_OCCURRED_FAILURE = "om_impression_occurred_failure";

        @NotNull
        public static final String OM_IMPRESSION_OCCURRED_SUCCESS = "om_impression_occurred_success";

        @NotNull
        public static final String OM_SESSION_FINISH_FAILURE = "om_session_finish_failure";

        @NotNull
        public static final String OM_SESSION_FINISH_SUCCESS = "om_session_finish_success";

        @NotNull
        public static final String OM_SESSION_START_FAILURE = "om_session_start_failure";

        @NotNull
        public static final String OM_SESSION_START_SUCCESS = "om_session_start_success";

        @NotNull
        public static final String OPERATION = "operation";

        @NotNull
        public static final String PREVIOUS_GAME_ID = "previous_game_id";

        @NotNull
        public static final String PREVIOUS_TEST_MODE = "previous_test_mode";

        @NotNull
        public static final String PROTOCOL = "protocol";

        @NotNull
        public static final String REASON = "reason";

        @NotNull
        public static final String REASON_AD_MARKUP_PARSE = "invalid_admarkup";

        @NotNull
        public static final String REASON_AD_OBJECT_EXPIRED = "ad_object_expired";

        @NotNull
        public static final String REASON_AD_OBJECT_NOT_FOUND = "ad_object_not_found";

        @NotNull
        public static final String REASON_AD_PLAYER_SCOPE = "ad_player_scope_not_active";

        @NotNull
        public static final String REASON_AD_VIEWER = "adviewer";

        @NotNull
        public static final String REASON_ALREADY_SHOWING = "already_showing";

        @NotNull
        public static final String REASON_CODE = "reason_code";

        @NotNull
        public static final String REASON_DEBUG = "reason_debug";

        @NotNull
        public static final String REASON_GATEWAY = "gateway";

        @NotNull
        public static final String REASON_INVALID_ENTRY_POINT = "invalid_url";

        @NotNull
        public static final String REASON_INVALID_GAME_ID = "invalid_game_id";

        @NotNull
        public static final String REASON_LISTENER_NULL = "listener_null";

        @NotNull
        public static final String REASON_NETWORK = "network";

        @NotNull
        public static final String REASON_NOT_INITIALIZED = "not_initialized";

        @NotNull
        public static final String REASON_NO_FILL = "no_fill";

        @NotNull
        public static final String REASON_NO_WEBVIEW_ENTRY_POINT = "no_webview_entry_point";

        @NotNull
        public static final String REASON_OM_ALREADY_ACTIVE = "om_already_active";

        @NotNull
        public static final String REASON_OM_CREATIVE_TYPE_INVALID = "om_creative_type_invalid";

        @NotNull
        public static final String REASON_OM_CREATIVE_TYPE_NULL = "om_creative_type_null";

        @NotNull
        public static final String REASON_OM_NOT_ACTIVE = "om_not_active";

        @NotNull
        public static final String REASON_OM_SESSION_ALREADY_EXISTS = "om_session_already_exists";

        @NotNull
        public static final String REASON_OM_SESSION_NOT_FOUND = "om_session_not_found";

        @NotNull
        public static final String REASON_OPPORTUNITY_ID = "no_opportunity_id";

        @NotNull
        public static final String REASON_OPPORTUNITY_USED = "opportunity_id_used";

        @NotNull
        public static final String REASON_PLACEMENT_NOT_LOADED = "placement_not_loaded";

        @NotNull
        public static final String REASON_PLACEMENT_NULL = "placement_null";

        @NotNull
        public static final String REASON_PLACEMENT_VALIDATION = "placement_validation";

        @NotNull
        public static final String REASON_PROTOBUF_PARSING = "protobuf_parsing";

        @NotNull
        public static final String REASON_TIMEOUT = "timeout";

        @NotNull
        public static final String REASON_TIMEOUT_INITIALIZATION = "timeout_initialization";

        @NotNull
        public static final String REASON_UNCAUGHT_EXCEPTION = "uncaught_exception";

        @NotNull
        public static final String REASON_UNKNOWN = "unknown";

        @NotNull
        public static final String RETRIES = "retries";

        @NotNull
        public static final String SAME_SESSION = "same_session";

        @NotNull
        public static final String SCAR_SIGNALS_COLLECTION_FAILURE = "native_scar_signals_collection_failure_time";

        @NotNull
        public static final String SCAR_SIGNALS_COLLECTION_STARTED = "native_scar_signals_collection_started";

        @NotNull
        public static final String SCAR_SIGNALS_COLLECTION_SUCCESS = "native_scar_signals_collection_success_time";

        @NotNull
        public static final String SCAR_SIGNALS_UPLOAD_FAILURE = "native_scar_signals_upload_failure_time";

        @NotNull
        public static final String SCAR_SIGNALS_UPLOAD_STARTED = "native_scar_signals_upload_started";

        @NotNull
        public static final String SCAR_SIGNALS_UPLOAD_SUCCESS = "native_scar_signals_upload_success_time";

        @NotNull
        public static final String SCAR_VIDEO_LENGTH_IN_SEC = "native_scar_video_length_in_sec";

        @NotNull
        public static final String SHOW_ACTIVITY_NOT_AVAILABLE = "native_show_activity_not_available";

        @NotNull
        public static final String SHOW_AD_VIEWER_FULLSCREEN = "native_show_ad_viewer_fullscreen";

        @NotNull
        public static final String SHOW_CANCEL_TIMEOUT = "native_show_cancel_timeout";

        @NotNull
        public static final String SHOW_CLICKED = "native_show_clicked";

        @NotNull
        public static final String SHOW_FAILURE = "native_show_failure_time";

        @NotNull
        public static final String SHOW_IS_FILE_CACHED_FAILURE = "native_show_is_file_cached_failure_time";

        @NotNull
        public static final String SHOW_IS_FILE_CACHED_SUCCESS = "native_show_is_file_cached_success_time";

        @NotNull
        public static final String SHOW_LEFT_APPLICATION = "native_show_left_app";

        @NotNull
        public static final String SHOW_REWARDED = "native_show_rewarded";

        @NotNull
        public static final String SHOW_STARTED = "native_show_started";

        @NotNull
        public static final String SHOW_STARTED_AD_VIEWER = "native_show_started_ad_viewer";

        @NotNull
        public static final String SHOW_SUCCESS = "native_show_success_time";

        @NotNull
        public static final String SHOW_WV_STARTED = "native_show_wv_started";

        @NotNull
        public static final String SIZE_KB = "size_kb";

        @NotNull
        public static final String SOURCE = "source";

        @NotNull
        public static final String SOURCE_GET_TOKEN_API = "get_token";

        @NotNull
        public static final String SOURCE_INIT_API = "init";

        @NotNull
        public static final String SOURCE_LOAD_API = "load";

        @NotNull
        public static final String SOURCE_PUBLIC_API = "api";

        @NotNull
        public static final String SOURCE_SHOW_API = "show";

        @NotNull
        public static final String STATE = "state";

        @NotNull
        public static final String SYNC = "sync";

        @NotNull
        public static final String SYSTEM_CRONET_ENGINE_ERROR = "native_cronet_engine_error";

        @NotNull
        public static final String SYSTEM_CRONET_FAILURE = "native_cronet_failure_time";

        @NotNull
        public static final String SYSTEM_CRONET_INSTALL_ERROR = "native_cronet_install_error";

        @NotNull
        public static final String SYSTEM_CRONET_SUCCESS = "native_cronet_success_time";

        @NotNull
        public static final String SYSTEM_CRONET_TIMEOUT = "native_cronet_timeout";

        @NotNull
        public static final String TEST_MODE = "test_mode";

        @NotNull
        public static final String URL = "url";

        @NotNull
        public static final String WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL = "webview_could_not_handle_intercepted_url";

        @NotNull
        public static final String WEBVIEW_ERROR = "webview_error";

        @NotNull
        public static final String WEBVIEW_ERROR_CODE = "webview_error_code";

        @NotNull
        public static final String WEBVIEW_INVOCATION = "webview_invocation";

        @NotNull
        public static final String WEBVIEW_INVOCATION_ERROR = "native_webview_invocation_error";

        @NotNull
        public static final String WEBVIEW_URL = "webview_url";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SendDiagnosticEvent.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void invoke$default(SendDiagnosticEvent sendDiagnosticEvent, String str, Double d, Map map, Map map2, AdObject adObject, Integer num, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            sendDiagnosticEvent.invoke(str, (i & 2) != 0 ? null : d, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : map2, (i & 16) != 0 ? null : adObject, (i & 32) == 0 ? num : null);
        }
    }

    void invoke(@NotNull String event, @Nullable Double value, @Nullable Map<String, String> tags, @Nullable Map<String, Integer> intTags, @Nullable AdObject adObject, @Nullable Integer tokenNumber);
}
