/*
 * Copyright (c) 2015 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.liskovsoft.smartyoutubetv2.tv.presenter;

import androidx.leanback.widget.AbstractDetailsDescriptionPresenter;

import com.liskovsoft.smartyoutubetv2.common.app.models.data.Video;

public class DetailsDescriptionPresenter extends AbstractDetailsDescriptionPresenter {

    @Override
    protected void onBindDescription(ViewHolder viewHolder, Object item) {
        Video video = (Video) item;

        if (video != null) {
            if (com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData.instance(viewHolder.view.getContext()).isFamiliarLayoutEnabled()) {
                viewHolder.getTitle().setTextSize(24);
                viewHolder.getTitle().setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
                viewHolder.getTitle().setTextColor(0xFFFFFFFF);
                viewHolder.getSubtitle().setTextSize(16);
                viewHolder.getSubtitle().setTextColor(0xFFAAAAAA);
            }
            viewHolder.getTitle().setText(video.getTitle());
            viewHolder.getSubtitle().setText(video.getAuthor());
            viewHolder.getBody().setText(video.getSecondTitle());
        }
    }
}
