/*
 * Starfield - Android Live Wallpaper
 * Copyright (C) 2024 https://github.com/ffalt
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 * --
 *
 * The license text is available at: http://www.gnu.org/licenses/gpl-3.0.html
 *
 * If you use Starfield in your own project or redistribute a modified version,
 * ffalt would be happy to hear about it, but this is not required.
 *
 * If you would like to use Starfield under different terms, for example in a
 * closed-source application, contact ffalt at
 * https://github.com/ffalt/starfield
 */

package io.github.ffalt.starfield.service;

import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;

import io.github.ffalt.starfield.painting.StarfieldScene;

public class StarfieldService extends WallpaperService {
    @Override
    public Engine onCreateEngine() {
        return new StarFieldEngine();
    }

    class StarFieldEngine extends Engine {
        private final StarfieldScene scene = new StarfieldScene() {
            @Override
            public SurfaceHolder getSurface() {
                return getSurfaceHolder();
            }
        };
        private float screenXOffset = -1f;
        private float screenDesired = 0;

        StarFieldEngine() {
            setOffsetNotificationsEnabled(true);
            scene.onCreate(StarfieldService.this);
        }

        @Override
        public void onVisibilityChanged(boolean visible) {
            scene.onVisibilityChanged(visible);
        }

        @Override
        public void onSurfaceCreated(SurfaceHolder holder) {
            super.onSurfaceCreated(holder);
            this.updateDesired();
        }

        @Override
        public void onSurfaceChanged(SurfaceHolder holder, int format, int width, int height) {
            super.onSurfaceChanged(holder, format, width, height);
            scene.onUpdateSize(width, height);
            this.updateDesired();
        }

        public void updateDesired() {
            float desired = getDesiredMinimumWidth();
            screenDesired = desired > 0 ? desired : scene.opts.width;
        }

        @Override
        public void onSurfaceDestroyed(SurfaceHolder holder) {
            scene.onSurfaceDestroyed();
            super.onSurfaceDestroyed(holder);
        }

        @Override
        public void onDestroy() {
            scene.onDestroy(StarfieldService.this);
            super.onDestroy();
        }

        @Override
        public void onOffsetsChanged(float xOffset, float yOffset,
                                     float xStep, float yStep, int xPixels, int yPixels) {
            super.onOffsetsChanged(xOffset, yOffset, xStep, yStep, xPixels, yPixels);
            if (screenXOffset >= 0f && scene.visible && scene.opts.followScreen) {
                float diff = (screenXOffset - xOffset) * (screenDesired / 4);
                scene.onUpdateOffset(-diff, 0);
            }
            screenXOffset = xOffset;
        }
    }
}
