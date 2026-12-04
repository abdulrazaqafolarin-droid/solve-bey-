package com.mathsolvenow.panda;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.databinding.ActivityAboutMeBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityAnimatedVideoFullscreenBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityAppWebBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityCalculatorBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityChartFullscreenBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityEmailLinkLoginBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityEmailLoginBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityFeedbackBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityGraphBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityHomeHistoryChatBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityImageGalleryFullscreenBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityLoginBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityMainBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityMultiPhotoBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityOcrBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityQrLoginBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityQuestionVideoFullscreenBindingImpl;
import com.mathsolvenow.panda.databinding.ActivitySelectGuideBindingImpl;
import com.mathsolvenow.panda.databinding.ActivitySolveAskBindingImpl;
import com.mathsolvenow.panda.databinding.ActivitySolveyDetailBindingImpl;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailBindingImpl;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9BindingImpl;
import com.mathsolvenow.panda.databinding.ActivityTableFullscreenBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityVipBuyHostBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityVipBuySuccessBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityVipModeContrastBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityVipMoreAiBuyBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityVipPurchasedBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityVisualAnnotationFullscreenBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityWebHostBindingImpl;
import com.mathsolvenow.panda.databinding.ActivityWelcomeBindingImpl;
import com.mathsolvenow.panda.databinding.FragmentAiTutorBindingImpl;
import com.mathsolvenow.panda.databinding.FragmentHistoryBindingImpl;
import com.mathsolvenow.panda.databinding.FragmentMathKeyboardBindingImpl;
import com.mathsolvenow.panda.databinding.FragmentMeBindingImpl;
import com.mathsolvenow.panda.databinding.FragmentPlaceholderBindingImpl;
import com.mathsolvenow.panda.databinding.FragmentScanBindingImpl;
import com.mathsolvenow.panda.databinding.ItemImageGalleryFullscreenBindingImpl;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderBindingImpl;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderV9BindingImpl;
import com.mathsolvenow.panda.databinding.ViewAnnotationEntryBindingImpl;
import com.mathsolvenow.panda.databinding.ViewCalResultBindingImpl;
import com.mathsolvenow.panda.databinding.ViewLoginButtonBindingImpl;
import com.mathsolvenow.panda.databinding.ViewMathKeyboardBindingImpl;
import com.mathsolvenow.panda.databinding.ViewSolveModelSelectorEntryBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    public static final SparseIntArray a;

    public static class InnerBrLookup {
        public static final SparseArray<String> a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            a = sparseArray;
            sparseArray.put(0, "_all");
        }
    }

    public static class InnerLayoutIdLookup {
        public static final HashMap<String, Integer> a;

        static {
            HashMap<String, Integer> map = new HashMap<>(45);
            a = map;
            map.put("layout/activity_about_me_0", Integer.valueOf(R.layout.activity_about_me));
            map.put("layout/activity_animated_video_fullscreen_0", Integer.valueOf(R.layout.activity_animated_video_fullscreen));
            map.put("layout/activity_app_web_0", Integer.valueOf(R.layout.activity_app_web));
            map.put("layout/activity_calculator_0", Integer.valueOf(R.layout.activity_calculator));
            map.put("layout/activity_chart_fullscreen_0", Integer.valueOf(R.layout.activity_chart_fullscreen));
            map.put("layout/activity_email_link_login_0", Integer.valueOf(R.layout.activity_email_link_login));
            map.put("layout/activity_email_login_0", Integer.valueOf(R.layout.activity_email_login));
            map.put("layout/activity_feedback_0", Integer.valueOf(R.layout.activity_feedback));
            map.put("layout/activity_graph_0", Integer.valueOf(R.layout.activity_graph));
            map.put("layout/activity_home_history_chat_0", Integer.valueOf(R.layout.activity_home_history_chat));
            map.put("layout/activity_image_gallery_fullscreen_0", Integer.valueOf(R.layout.activity_image_gallery_fullscreen));
            map.put("layout/activity_login_0", Integer.valueOf(R.layout.activity_login));
            map.put("layout/activity_main_0", Integer.valueOf(R.layout.activity_main));
            map.put("layout/activity_multi_photo_0", Integer.valueOf(R.layout.activity_multi_photo));
            map.put("layout/activity_ocr_0", Integer.valueOf(R.layout.activity_ocr));
            map.put("layout/activity_qr_login_0", Integer.valueOf(R.layout.activity_qr_login));
            map.put("layout/activity_question_video_fullscreen_0", Integer.valueOf(R.layout.activity_question_video_fullscreen));
            map.put("layout/activity_select_guide_0", Integer.valueOf(R.layout.activity_select_guide));
            map.put("layout/activity_solve_ask_0", Integer.valueOf(R.layout.activity_solve_ask));
            map.put("layout/activity_solvey_detail_0", Integer.valueOf(R.layout.activity_solvey_detail));
            map.put("layout/activity_solvey_stream_detail_0", Integer.valueOf(R.layout.activity_solvey_stream_detail));
            map.put("layout/activity_solvey_stream_detail_v9_0", Integer.valueOf(R.layout.activity_solvey_stream_detail_v9));
            map.put("layout/activity_table_fullscreen_0", Integer.valueOf(R.layout.activity_table_fullscreen));
            map.put("layout/activity_vip_buy_host_0", Integer.valueOf(R.layout.activity_vip_buy_host));
            map.put("layout/activity_vip_buy_success_0", Integer.valueOf(R.layout.activity_vip_buy_success));
            map.put("layout/activity_vip_mode_contrast_0", Integer.valueOf(R.layout.activity_vip_mode_contrast));
            map.put("layout/activity_vip_more_ai_buy_0", Integer.valueOf(R.layout.activity_vip_more_ai_buy));
            map.put("layout/activity_vip_purchased_0", Integer.valueOf(R.layout.activity_vip_purchased));
            map.put("layout/activity_visual_annotation_fullscreen_0", Integer.valueOf(R.layout.activity_visual_annotation_fullscreen));
            map.put("layout/activity_web_host_0", Integer.valueOf(R.layout.activity_web_host));
            map.put("layout/activity_welcome_0", Integer.valueOf(R.layout.activity_welcome));
            map.put("layout/fragment_ai_tutor_0", Integer.valueOf(R.layout.fragment_ai_tutor));
            map.put("layout/fragment_history_0", Integer.valueOf(R.layout.fragment_history));
            map.put("layout/fragment_math_keyboard_0", Integer.valueOf(R.layout.fragment_math_keyboard));
            map.put("layout/fragment_me_0", Integer.valueOf(R.layout.fragment_me));
            map.put("layout/fragment_placeholder_0", Integer.valueOf(R.layout.fragment_placeholder));
            map.put("layout/fragment_scan_0", Integer.valueOf(R.layout.fragment_scan));
            map.put("layout/item_image_gallery_fullscreen_0", Integer.valueOf(R.layout.item_image_gallery_fullscreen));
            map.put("layout/layout_answer_attempt_placeholder_0", Integer.valueOf(R.layout.layout_answer_attempt_placeholder));
            map.put("layout/layout_answer_attempt_placeholder_v9_0", Integer.valueOf(R.layout.layout_answer_attempt_placeholder_v9));
            map.put("layout/view_annotation_entry_0", Integer.valueOf(R.layout.view_annotation_entry));
            map.put("layout/view_cal_result_0", Integer.valueOf(R.layout.view_cal_result));
            map.put("layout/view_login_button_0", Integer.valueOf(R.layout.view_login_button));
            map.put("layout/view_math_keyboard_0", Integer.valueOf(R.layout.view_math_keyboard));
            map.put("layout/view_solve_model_selector_entry_0", Integer.valueOf(R.layout.view_solve_model_selector_entry));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(45);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_about_me, 1);
        sparseIntArray.put(R.layout.activity_animated_video_fullscreen, 2);
        sparseIntArray.put(R.layout.activity_app_web, 3);
        sparseIntArray.put(R.layout.activity_calculator, 4);
        sparseIntArray.put(R.layout.activity_chart_fullscreen, 5);
        sparseIntArray.put(R.layout.activity_email_link_login, 6);
        sparseIntArray.put(R.layout.activity_email_login, 7);
        sparseIntArray.put(R.layout.activity_feedback, 8);
        sparseIntArray.put(R.layout.activity_graph, 9);
        sparseIntArray.put(R.layout.activity_home_history_chat, 10);
        sparseIntArray.put(R.layout.activity_image_gallery_fullscreen, 11);
        sparseIntArray.put(R.layout.activity_login, 12);
        sparseIntArray.put(R.layout.activity_main, 13);
        sparseIntArray.put(R.layout.activity_multi_photo, 14);
        sparseIntArray.put(R.layout.activity_ocr, 15);
        sparseIntArray.put(R.layout.activity_qr_login, 16);
        sparseIntArray.put(R.layout.activity_question_video_fullscreen, 17);
        sparseIntArray.put(R.layout.activity_select_guide, 18);
        sparseIntArray.put(R.layout.activity_solve_ask, 19);
        sparseIntArray.put(R.layout.activity_solvey_detail, 20);
        sparseIntArray.put(R.layout.activity_solvey_stream_detail, 21);
        sparseIntArray.put(R.layout.activity_solvey_stream_detail_v9, 22);
        sparseIntArray.put(R.layout.activity_table_fullscreen, 23);
        sparseIntArray.put(R.layout.activity_vip_buy_host, 24);
        sparseIntArray.put(R.layout.activity_vip_buy_success, 25);
        sparseIntArray.put(R.layout.activity_vip_mode_contrast, 26);
        sparseIntArray.put(R.layout.activity_vip_more_ai_buy, 27);
        sparseIntArray.put(R.layout.activity_vip_purchased, 28);
        sparseIntArray.put(R.layout.activity_visual_annotation_fullscreen, 29);
        sparseIntArray.put(R.layout.activity_web_host, 30);
        sparseIntArray.put(R.layout.activity_welcome, 31);
        sparseIntArray.put(R.layout.fragment_ai_tutor, 32);
        sparseIntArray.put(R.layout.fragment_history, 33);
        sparseIntArray.put(R.layout.fragment_math_keyboard, 34);
        sparseIntArray.put(R.layout.fragment_me, 35);
        sparseIntArray.put(R.layout.fragment_placeholder, 36);
        sparseIntArray.put(R.layout.fragment_scan, 37);
        sparseIntArray.put(R.layout.item_image_gallery_fullscreen, 38);
        sparseIntArray.put(R.layout.layout_answer_attempt_placeholder, 39);
        sparseIntArray.put(R.layout.layout_answer_attempt_placeholder_v9, 40);
        sparseIntArray.put(R.layout.view_annotation_entry, 41);
        sparseIntArray.put(R.layout.view_cal_result, 42);
        sparseIntArray.put(R.layout.view_login_button, 43);
        sparseIntArray.put(R.layout.view_math_keyboard, 44);
        sparseIntArray.put(R.layout.view_solve_model_selector_entry, 45);
    }

    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.mathsolvenow.libbase.DataBinderMapperImpl());
        return arrayList;
    }

    public String convertBrIdToString(int i) {
        return InnerBrLookup.a.get(i);
    }

    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = a.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i2) {
            case 1:
                if ("layout/activity_about_me_0".equals(tag)) {
                    return new ActivityAboutMeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_about_me is invalid. Received: " + tag);
            case 2:
                if ("layout/activity_animated_video_fullscreen_0".equals(tag)) {
                    return new ActivityAnimatedVideoFullscreenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_animated_video_fullscreen is invalid. Received: " + tag);
            case 3:
                if ("layout/activity_app_web_0".equals(tag)) {
                    return new ActivityAppWebBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_app_web is invalid. Received: " + tag);
            case 4:
                if ("layout/activity_calculator_0".equals(tag)) {
                    return new ActivityCalculatorBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_calculator is invalid. Received: " + tag);
            case 5:
                if ("layout/activity_chart_fullscreen_0".equals(tag)) {
                    return new ActivityChartFullscreenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_chart_fullscreen is invalid. Received: " + tag);
            case 6:
                if ("layout/activity_email_link_login_0".equals(tag)) {
                    return new ActivityEmailLinkLoginBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_email_link_login is invalid. Received: " + tag);
            case 7:
                if ("layout/activity_email_login_0".equals(tag)) {
                    return new ActivityEmailLoginBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_email_login is invalid. Received: " + tag);
            case 8:
                if ("layout/activity_feedback_0".equals(tag)) {
                    return new ActivityFeedbackBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_feedback is invalid. Received: " + tag);
            case 9:
                if ("layout/activity_graph_0".equals(tag)) {
                    return new ActivityGraphBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_graph is invalid. Received: " + tag);
            case 10:
                if ("layout/activity_home_history_chat_0".equals(tag)) {
                    return new ActivityHomeHistoryChatBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_home_history_chat is invalid. Received: " + tag);
            case 11:
                if ("layout/activity_image_gallery_fullscreen_0".equals(tag)) {
                    return new ActivityImageGalleryFullscreenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_image_gallery_fullscreen is invalid. Received: " + tag);
            case 12:
                if ("layout/activity_login_0".equals(tag)) {
                    return new ActivityLoginBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_login is invalid. Received: " + tag);
            case 13:
                if ("layout/activity_main_0".equals(tag)) {
                    return new ActivityMainBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_main is invalid. Received: " + tag);
            case 14:
                if ("layout/activity_multi_photo_0".equals(tag)) {
                    return new ActivityMultiPhotoBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_multi_photo is invalid. Received: " + tag);
            case 15:
                if ("layout/activity_ocr_0".equals(tag)) {
                    return new ActivityOcrBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_ocr is invalid. Received: " + tag);
            case 16:
                if ("layout/activity_qr_login_0".equals(tag)) {
                    return new ActivityQrLoginBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_qr_login is invalid. Received: " + tag);
            case 17:
                if ("layout/activity_question_video_fullscreen_0".equals(tag)) {
                    return new ActivityQuestionVideoFullscreenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_question_video_fullscreen is invalid. Received: " + tag);
            case 18:
                if ("layout/activity_select_guide_0".equals(tag)) {
                    return new ActivitySelectGuideBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_select_guide is invalid. Received: " + tag);
            case 19:
                if ("layout/activity_solve_ask_0".equals(tag)) {
                    return new ActivitySolveAskBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_solve_ask is invalid. Received: " + tag);
            case 20:
                if ("layout/activity_solvey_detail_0".equals(tag)) {
                    return new ActivitySolveyDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_solvey_detail is invalid. Received: " + tag);
            case 21:
                if ("layout/activity_solvey_stream_detail_0".equals(tag)) {
                    return new ActivitySolveyStreamDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_solvey_stream_detail is invalid. Received: " + tag);
            case 22:
                if ("layout/activity_solvey_stream_detail_v9_0".equals(tag)) {
                    return new ActivitySolveyStreamDetailV9BindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_solvey_stream_detail_v9 is invalid. Received: " + tag);
            case 23:
                if ("layout/activity_table_fullscreen_0".equals(tag)) {
                    return new ActivityTableFullscreenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_table_fullscreen is invalid. Received: " + tag);
            case 24:
                if ("layout/activity_vip_buy_host_0".equals(tag)) {
                    return new ActivityVipBuyHostBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_vip_buy_host is invalid. Received: " + tag);
            case 25:
                if ("layout/activity_vip_buy_success_0".equals(tag)) {
                    return new ActivityVipBuySuccessBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_vip_buy_success is invalid. Received: " + tag);
            case 26:
                if ("layout/activity_vip_mode_contrast_0".equals(tag)) {
                    return new ActivityVipModeContrastBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_vip_mode_contrast is invalid. Received: " + tag);
            case 27:
                if ("layout/activity_vip_more_ai_buy_0".equals(tag)) {
                    return new ActivityVipMoreAiBuyBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_vip_more_ai_buy is invalid. Received: " + tag);
            case 28:
                if ("layout/activity_vip_purchased_0".equals(tag)) {
                    return new ActivityVipPurchasedBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_vip_purchased is invalid. Received: " + tag);
            case 29:
                if ("layout/activity_visual_annotation_fullscreen_0".equals(tag)) {
                    return new ActivityVisualAnnotationFullscreenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_visual_annotation_fullscreen is invalid. Received: " + tag);
            case 30:
                if ("layout/activity_web_host_0".equals(tag)) {
                    return new ActivityWebHostBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_web_host is invalid. Received: " + tag);
            case 31:
                if ("layout/activity_welcome_0".equals(tag)) {
                    return new ActivityWelcomeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_welcome is invalid. Received: " + tag);
            case 32:
                if ("layout/fragment_ai_tutor_0".equals(tag)) {
                    return new FragmentAiTutorBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_ai_tutor is invalid. Received: " + tag);
            case 33:
                if ("layout/fragment_history_0".equals(tag)) {
                    return new FragmentHistoryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_history is invalid. Received: " + tag);
            case 34:
                if ("layout/fragment_math_keyboard_0".equals(tag)) {
                    return new FragmentMathKeyboardBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_math_keyboard is invalid. Received: " + tag);
            case 35:
                if ("layout/fragment_me_0".equals(tag)) {
                    return new FragmentMeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_me is invalid. Received: " + tag);
            case 36:
                if ("layout/fragment_placeholder_0".equals(tag)) {
                    return new FragmentPlaceholderBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_placeholder is invalid. Received: " + tag);
            case 37:
                if ("layout/fragment_scan_0".equals(tag)) {
                    return new FragmentScanBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_scan is invalid. Received: " + tag);
            case 38:
                if ("layout/item_image_gallery_fullscreen_0".equals(tag)) {
                    return new ItemImageGalleryFullscreenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_image_gallery_fullscreen is invalid. Received: " + tag);
            case 39:
                if ("layout/layout_answer_attempt_placeholder_0".equals(tag)) {
                    return new LayoutAnswerAttemptPlaceholderBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_answer_attempt_placeholder is invalid. Received: " + tag);
            case 40:
                if ("layout/layout_answer_attempt_placeholder_v9_0".equals(tag)) {
                    return new LayoutAnswerAttemptPlaceholderV9BindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_answer_attempt_placeholder_v9 is invalid. Received: " + tag);
            case 41:
                if ("layout/view_annotation_entry_0".equals(tag)) {
                    return new ViewAnnotationEntryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_annotation_entry is invalid. Received: " + tag);
            case 42:
                if ("layout/view_cal_result_0".equals(tag)) {
                    return new ViewCalResultBindingImpl(dataBindingComponent, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for view_cal_result is invalid. Received: " + tag);
            case 43:
                if ("layout/view_login_button_0".equals(tag)) {
                    return new ViewLoginButtonBindingImpl(dataBindingComponent, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for view_login_button is invalid. Received: " + tag);
            case 44:
                if ("layout/view_math_keyboard_0".equals(tag)) {
                    return new ViewMathKeyboardBindingImpl(dataBindingComponent, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for view_math_keyboard is invalid. Received: " + tag);
            case 45:
                if ("layout/view_solve_model_selector_entry_0".equals(tag)) {
                    return new ViewSolveModelSelectorEntryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_solve_model_selector_entry is invalid. Received: " + tag);
            default:
                return null;
        }
    }

    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2;
        if (viewArr != null && viewArr.length != 0 && (i2 = a.get(i)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag != null) {
                switch (i2) {
                    case 42:
                        if ("layout/view_cal_result_0".equals(tag)) {
                            return new ViewCalResultBindingImpl(dataBindingComponent, viewArr);
                        }
                        throw new IllegalArgumentException("The tag for view_cal_result is invalid. Received: " + tag);
                    case 43:
                        if ("layout/view_login_button_0".equals(tag)) {
                            return new ViewLoginButtonBindingImpl(dataBindingComponent, viewArr);
                        }
                        throw new IllegalArgumentException("The tag for view_login_button is invalid. Received: " + tag);
                    case 44:
                        if ("layout/view_math_keyboard_0".equals(tag)) {
                            return new ViewMathKeyboardBindingImpl(dataBindingComponent, viewArr);
                        }
                        throw new IllegalArgumentException("The tag for view_math_keyboard is invalid. Received: " + tag);
                }
            }
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }
}
