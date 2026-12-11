package com.liskovsoft.smartyoutubetv2.tv.ui.browse;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.Gravity;
import com.liskovsoft.smartyoutubetv2.common.prefs.GeneralData;
import com.liskovsoft.smartyoutubetv2.tv.ui.widgets.time.DateTimeView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.liskovsoft.smartyoutubetv2.common.app.models.data.Video;
import com.liskovsoft.smartyoutubetv2.tv.R;
import com.liskovsoft.googlecommon.common.helpers.ServiceHelper;
import java.util.ArrayList;
import java.util.List;

final class CinemaBackdrop {
    private final FrameLayout root;
    private final ImageView image;
    private final LinearLayout hero;
    private final TextView title;
    private final TextView meta;
    private final TextView description;
    private final View content;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Video pending;
    private final Runnable update = this::load;

    CinemaBackdrop(FrameLayout root) {
        this.root = root;
        image = new ImageView(root.getContext());
        image.setBackgroundColor(0xFF0B0D12);
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ColorMatrix saturation = new ColorMatrix();
        saturation.setSaturation(0.7f);
        image.setColorFilter(new ColorMatrixColorFilter(saturation));
        root.addView(image, 0, new FrameLayout.LayoutParams(-1, -1));
        root.addView(new View(root.getContext()) {
            private final Paint paint = new Paint();
            @Override protected void onDraw(Canvas canvas) {
                canvas.drawColor(0x730B0D12);
                paint.setShader(new LinearGradient(0, 0, getWidth(), 0,
                        new int[]{0xFA0B0D12, 0xB30B0D12, 0x000B0D12},
                        new float[]{0f, 0.40f, 0.75f}, Shader.TileMode.CLAMP));
                canvas.drawRect(0, 0, getWidth(), getHeight(), paint);
                paint.setShader(new LinearGradient(0, getHeight(), 0, 0,
                        new int[]{0xFF0B0D12, 0xCC0B0D12, 0x000B0D12},
                        new float[]{0f, 0.35f, 0.65f}, Shader.TileMode.CLAMP));
                canvas.drawRect(0, 0, getWidth(), getHeight(), paint);
            }
        }, 1, new FrameLayout.LayoutParams(-1, -1));
        hero = new LinearLayout(root.getContext());
        hero.setOrientation(LinearLayout.VERTICAL);
        title = text(34, Color.WHITE, R.font.manrope_bold, 2);
        meta = text(16, 0xFFB8C0CC, R.font.manrope_medium, 1);
        description = text(14, 0xFFB8C0CC, R.font.manrope_regular, 2);
        hero.addView(title);
        hero.addView(meta);
        hero.addView(description);
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(-2, -2);
        params.leftMargin = dp(152);
        params.topMargin = dp(56);
        root.addView(hero, 2, params);
        hero.setVisibility(View.GONE);
        if (GeneralData.instance(root.getContext()).isGlobalClockEnabled()) {
            LinearLayout clock = new LinearLayout(root.getContext());
            clock.setOrientation(LinearLayout.VERTICAL);
            clock.setGravity(Gravity.END);
            DateTimeView time = new DateTimeView(root.getContext());
            time.showDate(false);
            time.onTickle();
            time.setTextSize(16);
            time.setTextColor(Color.WHITE);
            DateTimeView date = new DateTimeView(root.getContext());
            date.showTime(false);
            date.onTickle();
            date.setTextSize(12);
            date.setTextColor(0xFFB8C0CC);
            clock.addView(time);
            clock.addView(date);
            FrameLayout.LayoutParams clockParams = new FrameLayout.LayoutParams(-2, -2, Gravity.TOP | Gravity.END);
            clockParams.topMargin = dp(30);
            clockParams.rightMargin = dp(56);
            root.addView(clock, clockParams);
        }
        content = root.findViewById(R.id.browse_container_dock);
        root.addOnLayoutChangeListener((v,l,t,r,b,ol,ot,or,ob) -> {
            if (r-l != or-ol || b-t != ob-ot) resize();
        });
    }

    private TextView text(int size, int color, int font, int lines) {
        TextView view = new TextView(root.getContext());
        view.setTextSize(size);
        view.setTextColor(color);
        view.setTypeface(ResourcesCompat.getFont(root.getContext(), font));
        view.setMaxLines(lines);
        view.setEllipsize(TextUtils.TruncateAt.END);
        return view;
    }

    private int dp(int value) {
        return Math.round(value * root.getResources().getDisplayMetrics().density);
    }

    private void resize() {
        ViewGroup.LayoutParams heroParams = hero.getLayoutParams();
        heroParams.width = Math.round(root.getWidth() * .55f);
        hero.setLayoutParams(heroParams);
        ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) content.getLayoutParams();
        int top = pending == null ? 0 : Math.max(0, Math.round(root.getHeight() * .52f) - dp(70));
        if (params.topMargin != top) {
            params.topMargin = top;
            content.setLayoutParams(params);
        }
    }

    void show(Video video) {
        if (pending == video || (pending != null && video != null &&
                TextUtils.equals(pending.videoId, video.videoId) &&
                TextUtils.equals(pending.cardImageUrl, video.cardImageUrl) &&
                TextUtils.equals(pending.getTitle(), video.getTitle()))) return;
        pending = video;
        handler.removeCallbacks(update);
        resize();
        if (video == null) {
            hero.setVisibility(View.GONE);
            clearImages();
        } else {
            handler.postDelayed(update, 250);
        }
    }

    private void load() {
        Video video = pending;
        if (video == null) return;
        title.setText(TextUtils.isEmpty(video.getTitle()) ? video.getGroupTitle() : video.getTitle());
        meta.setText(formatMetadata(video));
        description.setText(video.description);
        description.setVisibility(TextUtils.isEmpty(video.description) ? View.GONE : View.VISIBLE);
        hero.setVisibility(View.VISIBLE);
        hero.setAlpha(0);
        hero.setTranslationY(dp(8));
        hero.animate().alpha(1).translationY(0).setDuration(150).start();
        String url = video.bgImageUrl != null ? video.bgImageUrl : video.cardImageUrl;
        if (url == null) {
            clearImages();
            return;
        }

        String highRes = url.replaceFirst("/(?:hqdefault|mqdefault|sddefault|default|hq720)\\.", "/maxresdefault.");
        Glide.with(image).load(highRes).centerCrop()
                .thumbnail(Glide.with(image).load(url).centerCrop()
                        .transition(DrawableTransitionOptions.withCrossFade(300)))
                .transition(DrawableTransitionOptions.withCrossFade(300))
                .error(Glide.with(image).load(url).centerCrop()
                        .error(Glide.with(image).load(video.cardImageUrl).centerCrop()))
                .into(image);
    }

    static String formatMetadata(Video video) {
        CharSequence details = video.getSecondTitleFull();
        if (TextUtils.isEmpty(details)) details = video.getAuthor();

        List<String> parts = new ArrayList<>();
        String channel = video.getAuthor();
        boolean hasChannelName = false;
        if (!TextUtils.isEmpty(details)) {
            String[] tokens = details.toString().split("[•·]");
            for (String token : tokens) {
                String part = token.trim();
                if (part.isEmpty()) continue;
                if (!TextUtils.isEmpty(channel) && !channel.startsWith("@")
                        && part.equalsIgnoreCase(channel.trim())) {
                    hasChannelName = true;
                }
                parts.add(part);
            }
        }

        for (int i = parts.size() - 1; i >= 0; i--) {
            String part = parts.get(i);
            if (part.startsWith("@") && (hasChannelName || (i > 0 &&
                    part.substring(1).equalsIgnoreCase(parts.get(i - 1).replace(" ", ""))))) {
                parts.remove(i);
            }
        }

        String duration = video.badge;
        if (TextUtils.isEmpty(duration) && video.getDurationMs() > 0) {
            duration = ServiceHelper.millisToTimeText(video.getDurationMs());
        }
        if (!TextUtils.isEmpty(duration) && !parts.contains(duration.trim())) {
            parts.add(duration.trim());
        }
        return TextUtils.join(" · ", parts);
    }

    private void clearImages() {
        Glide.with(image).clear(image);
        image.setImageDrawable(null);
    }

    void close() {
        handler.removeCallbacks(update);
        clearImages();
        hero.animate().cancel();
    }
}
