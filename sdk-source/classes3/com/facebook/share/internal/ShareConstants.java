package com.facebook.share.internal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ShareConstants.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0010\b\n\u0002\b6\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000201X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/facebook/share/internal/ShareConstants;", "", "()V", ShareConstants.ACTION, "", ShareConstants.ACTION_TYPE, "APPLINK_URL", ShareConstants.ATTACHMENT_ID, ShareConstants.BUTTON_TITLE, ShareConstants.BUTTON_URL, "CONTENT_URL", ShareConstants.DATA_FAILURES_FATAL, "DEEPLINK_CONTEXT", ShareConstants.DESCRIPTION, "DESTINATION", "EFFECT_ARGS", "EFFECT_ID", "EFFECT_TEXTURES", "EXTRA_LIKE_COUNT_STRING_WITHOUT_LIKE", "EXTRA_LIKE_COUNT_STRING_WITH_LIKE", "EXTRA_OBJECT_ID", "EXTRA_OBJECT_IS_LIKED", "EXTRA_RESULT_POST_ID", "EXTRA_SOCIAL_SENTENCE_WITHOUT_LIKE", "EXTRA_SOCIAL_SENTENCE_WITH_LIKE", "EXTRA_UNLIKE_TOKEN", "FEED_CAPTION_PARAM", "FEED_DESCRIPTION_PARAM", "FEED_LINK_PARAM", "FEED_NAME_PARAM", "FEED_PICTURE_PARAM", "FEED_SOURCE_PARAM", "FEED_TO_PARAM", ShareConstants.HASHTAG, "IMAGE_URL", ShareConstants.ITEM_URL, "LEGACY_ACTION", "LEGACY_ACTION_TYPE", "LEGACY_DATA_FAILURES_FATAL", "LEGACY_DESCRIPTION", "LEGACY_FRIEND_TAGS", "LEGACY_IMAGE", "LEGACY_LINK", "LEGACY_PHOTOS", "LEGACY_PLACE_TAG", "LEGACY_PREVIEW_PROPERTY_NAME", "LEGACY_REF", "LEGACY_TITLE", "MAXIMUM_MEDIA_COUNT", "", "MAXIMUM_PHOTO_COUNT", ShareConstants.MEDIA, "MEDIA_EXTENSION", "MEDIA_TYPE", "MEDIA_URI", ShareConstants.MESSENGER_PLATFORM_CONTENT, "MESSENGER_URL", "MY_VIDEOS", "OBJECT_ID", "OBJECT_TYPE", ShareConstants.OPEN_GRAPH_URL, "PAGE_ID", "PEOPLE_IDS", ShareConstants.PHOTOS, "PLACE_ID", "PREVIEW_IMAGE_URL", ShareConstants.PREVIEW_PROPERTY_NAME, ShareConstants.PREVIEW_TYPE, "PROMO_CODE", "PROMO_TEXT", ShareConstants.QUOTE, ShareConstants.REF, "RESULT_POST_ID", "STORY_BG_ASSET", "STORY_DEEP_LINK_URL", "STORY_INTERACTIVE_ASSET_URI", "STORY_INTERACTIVE_COLOR_LIST", ShareConstants.SUBTITLE, ShareConstants.TARGET_DISPLAY, ShareConstants.TITLE, "VIDEO_URL", "WEB_DIALOG_PARAM_ACTION_PROPERTIES", "WEB_DIALOG_PARAM_ACTION_TYPE", "WEB_DIALOG_PARAM_DATA", "WEB_DIALOG_PARAM_DESCRIPTION", "WEB_DIALOG_PARAM_FILTERS", "WEB_DIALOG_PARAM_HASHTAG", "WEB_DIALOG_PARAM_HREF", "WEB_DIALOG_PARAM_ID", "WEB_DIALOG_PARAM_LINK", "WEB_DIALOG_PARAM_MEDIA", "WEB_DIALOG_PARAM_MESSAGE", "WEB_DIALOG_PARAM_NAME", "WEB_DIALOG_PARAM_OBJECT_ID", "WEB_DIALOG_PARAM_PICTURE", "WEB_DIALOG_PARAM_PRIVACY", "WEB_DIALOG_PARAM_QUOTE", "WEB_DIALOG_PARAM_SUGGESTIONS", "WEB_DIALOG_PARAM_TITLE", "WEB_DIALOG_PARAM_TO", "WEB_DIALOG_RESULT_PARAM_POST_ID", "WEB_DIALOG_RESULT_PARAM_REQUEST_ID", "WEB_DIALOG_RESULT_PARAM_TO_ARRAY_MEMBER", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShareConstants {

    @NotNull
    public static final String ACTION = "ACTION";

    @NotNull
    public static final String ACTION_TYPE = "ACTION_TYPE";

    @NotNull
    public static final String APPLINK_URL = "app_link_url";

    @NotNull
    public static final String ATTACHMENT_ID = "ATTACHMENT_ID";

    @NotNull
    public static final String BUTTON_TITLE = "BUTTON_TITLE";

    @NotNull
    public static final String BUTTON_URL = "BUTTON_URL";

    @NotNull
    public static final String CONTENT_URL = "LINK";

    @NotNull
    public static final String DATA_FAILURES_FATAL = "DATA_FAILURES_FATAL";

    @NotNull
    public static final String DEEPLINK_CONTEXT = "deeplink_context";

    @NotNull
    public static final String DESCRIPTION = "DESCRIPTION";

    @NotNull
    public static final String DESTINATION = "destination";

    @NotNull
    public static final String EFFECT_ARGS = "effect_arguments";

    @NotNull
    public static final String EFFECT_ID = "effect_id";

    @NotNull
    public static final String EFFECT_TEXTURES = "effect_textures";

    @NotNull
    public static final String EXTRA_LIKE_COUNT_STRING_WITHOUT_LIKE = "com.facebook.platform.extra.LIKE_COUNT_STRING_WITHOUT_LIKE";

    @NotNull
    public static final String EXTRA_LIKE_COUNT_STRING_WITH_LIKE = "com.facebook.platform.extra.LIKE_COUNT_STRING_WITH_LIKE";

    @NotNull
    public static final String EXTRA_OBJECT_ID = "com.facebook.platform.extra.OBJECT_ID";

    @NotNull
    public static final String EXTRA_OBJECT_IS_LIKED = "com.facebook.platform.extra.OBJECT_IS_LIKED";

    @NotNull
    public static final String EXTRA_RESULT_POST_ID = "com.facebook.platform.extra.POST_ID";

    @NotNull
    public static final String EXTRA_SOCIAL_SENTENCE_WITHOUT_LIKE = "com.facebook.platform.extra.SOCIAL_SENTENCE_WITHOUT_LIKE";

    @NotNull
    public static final String EXTRA_SOCIAL_SENTENCE_WITH_LIKE = "com.facebook.platform.extra.SOCIAL_SENTENCE_WITH_LIKE";

    @NotNull
    public static final String EXTRA_UNLIKE_TOKEN = "com.facebook.platform.extra.UNLIKE_TOKEN";

    @NotNull
    public static final String FEED_CAPTION_PARAM = "caption";

    @NotNull
    public static final String FEED_DESCRIPTION_PARAM = "description";

    @NotNull
    public static final String FEED_LINK_PARAM = "link";

    @NotNull
    public static final String FEED_NAME_PARAM = "name";

    @NotNull
    public static final String FEED_PICTURE_PARAM = "picture";

    @NotNull
    public static final String FEED_SOURCE_PARAM = "source";

    @NotNull
    public static final String FEED_TO_PARAM = "to";

    @NotNull
    public static final String HASHTAG = "HASHTAG";

    @NotNull
    public static final String IMAGE_URL = "IMAGE";

    @NotNull
    public static final ShareConstants INSTANCE = new ShareConstants();

    @NotNull
    public static final String ITEM_URL = "ITEM_URL";

    @NotNull
    public static final String LEGACY_ACTION = "com.facebook.platform.extra.ACTION";

    @NotNull
    public static final String LEGACY_ACTION_TYPE = "com.facebook.platform.extra.ACTION_TYPE";

    @NotNull
    public static final String LEGACY_DATA_FAILURES_FATAL = "com.facebook.platform.extra.DATA_FAILURES_FATAL";

    @NotNull
    public static final String LEGACY_DESCRIPTION = "com.facebook.platform.extra.DESCRIPTION";

    @NotNull
    public static final String LEGACY_FRIEND_TAGS = "com.facebook.platform.extra.FRIENDS";

    @NotNull
    public static final String LEGACY_IMAGE = "com.facebook.platform.extra.IMAGE";

    @NotNull
    public static final String LEGACY_LINK = "com.facebook.platform.extra.LINK";

    @NotNull
    public static final String LEGACY_PHOTOS = "com.facebook.platform.extra.PHOTOS";

    @NotNull
    public static final String LEGACY_PLACE_TAG = "com.facebook.platform.extra.PLACE";

    @NotNull
    public static final String LEGACY_PREVIEW_PROPERTY_NAME = "com.facebook.platform.extra.PREVIEW_PROPERTY_NAME";

    @NotNull
    public static final String LEGACY_REF = "com.facebook.platform.extra.REF";

    @NotNull
    public static final String LEGACY_TITLE = "com.facebook.platform.extra.TITLE";
    public static final int MAXIMUM_MEDIA_COUNT = 6;
    public static final int MAXIMUM_PHOTO_COUNT = 6;

    @NotNull
    public static final String MEDIA = "MEDIA";

    @NotNull
    public static final String MEDIA_EXTENSION = "extension";

    @NotNull
    public static final String MEDIA_TYPE = "type";

    @NotNull
    public static final String MEDIA_URI = "uri";

    @NotNull
    public static final String MESSENGER_PLATFORM_CONTENT = "MESSENGER_PLATFORM_CONTENT";

    @NotNull
    public static final String MESSENGER_URL = "MESSENGER_LINK";

    @NotNull
    public static final String MY_VIDEOS = "me/videos";

    @NotNull
    public static final String OBJECT_ID = "object_id";

    @NotNull
    public static final String OBJECT_TYPE = "object_type";

    @NotNull
    public static final String OPEN_GRAPH_URL = "OPEN_GRAPH_URL";

    @NotNull
    public static final String PAGE_ID = "PAGE";

    @NotNull
    public static final String PEOPLE_IDS = "FRIENDS";

    @NotNull
    public static final String PHOTOS = "PHOTOS";

    @NotNull
    public static final String PLACE_ID = "PLACE";

    @NotNull
    public static final String PREVIEW_IMAGE_URL = "preview_image_url";

    @NotNull
    public static final String PREVIEW_PROPERTY_NAME = "PREVIEW_PROPERTY_NAME";

    @NotNull
    public static final String PREVIEW_TYPE = "PREVIEW_TYPE";

    @NotNull
    public static final String PROMO_CODE = "promo_code";

    @NotNull
    public static final String PROMO_TEXT = "promo_text";

    @NotNull
    public static final String QUOTE = "QUOTE";

    @NotNull
    public static final String REF = "REF";

    @NotNull
    public static final String RESULT_POST_ID = "postId";

    @NotNull
    public static final String STORY_BG_ASSET = "bg_asset";

    @NotNull
    public static final String STORY_DEEP_LINK_URL = "content_url";

    @NotNull
    public static final String STORY_INTERACTIVE_ASSET_URI = "interactive_asset_uri";

    @NotNull
    public static final String STORY_INTERACTIVE_COLOR_LIST = "top_background_color_list";

    @NotNull
    public static final String SUBTITLE = "SUBTITLE";

    @NotNull
    public static final String TARGET_DISPLAY = "TARGET_DISPLAY";

    @NotNull
    public static final String TITLE = "TITLE";

    @NotNull
    public static final String VIDEO_URL = "VIDEO";

    @NotNull
    public static final String WEB_DIALOG_PARAM_ACTION_PROPERTIES = "action_properties";

    @NotNull
    public static final String WEB_DIALOG_PARAM_ACTION_TYPE = "action_type";

    @NotNull
    public static final String WEB_DIALOG_PARAM_DATA = "data";

    @NotNull
    public static final String WEB_DIALOG_PARAM_DESCRIPTION = "description";

    @NotNull
    public static final String WEB_DIALOG_PARAM_FILTERS = "filters";

    @NotNull
    public static final String WEB_DIALOG_PARAM_HASHTAG = "hashtag";

    @NotNull
    public static final String WEB_DIALOG_PARAM_HREF = "href";

    @NotNull
    public static final String WEB_DIALOG_PARAM_ID = "id";

    @NotNull
    public static final String WEB_DIALOG_PARAM_LINK = "link";

    @NotNull
    public static final String WEB_DIALOG_PARAM_MEDIA = "media";

    @NotNull
    public static final String WEB_DIALOG_PARAM_MESSAGE = "message";

    @NotNull
    public static final String WEB_DIALOG_PARAM_NAME = "name";

    @NotNull
    public static final String WEB_DIALOG_PARAM_OBJECT_ID = "object_id";

    @NotNull
    public static final String WEB_DIALOG_PARAM_PICTURE = "picture";

    @NotNull
    public static final String WEB_DIALOG_PARAM_PRIVACY = "privacy";

    @NotNull
    public static final String WEB_DIALOG_PARAM_QUOTE = "quote";

    @NotNull
    public static final String WEB_DIALOG_PARAM_SUGGESTIONS = "suggestions";

    @NotNull
    public static final String WEB_DIALOG_PARAM_TITLE = "title";

    @NotNull
    public static final String WEB_DIALOG_PARAM_TO = "to";

    @NotNull
    public static final String WEB_DIALOG_RESULT_PARAM_POST_ID = "post_id";

    @NotNull
    public static final String WEB_DIALOG_RESULT_PARAM_REQUEST_ID = "request";

    @NotNull
    public static final String WEB_DIALOG_RESULT_PARAM_TO_ARRAY_MEMBER = "to[%d]";
}
