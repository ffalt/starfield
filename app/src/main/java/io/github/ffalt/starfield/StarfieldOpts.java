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

package io.github.ffalt.starfield;

import android.content.Context;
import android.content.SharedPreferences;

public class StarfieldOpts {
    public static final int METEOR_MAX_COUNT = 3;
    public static final float METEOR_PROBABILITY_SCALE = 10000f;
    private static final float REFERENCE_FPS = 60f;
    private static final double NANOS_PER_SECOND = 1_000_000_000.0;
    private static final float MAX_TIME_SCALE = 4f;
    public float width = 100f;
    public float height = 100f;
    public float hW = 50f;
    public float hH = 50f;
    public float initialZ = 200f;
    public float minV;
    public float maxV;
    public float starSize;
    public int numStars;
    public int starColor;
    public int trailColorStart;
    public int trailColorEnd;
    public boolean meteorsEnabled;
    public float meteorSpawnProb;
    public int meteorSpeed;
    public int meteorColorStart;
    public int meteorColorEnd;
    public boolean followScreen;
    public int followScreenIntensity;
    public int followScreenSpeed;
    public boolean followRestore;
    public boolean followSensor;
    public int followSensorIntensity;
    public int followSensorSpeed;
    public boolean trails;
    public int trailIntensity;
    public boolean circle;
    public float depth;
    public boolean batterySpeed;
    public int bgColor;
    public boolean bgGradient;
    public int bgGradientInnerColor;
    public int bgGradientRadius;
    public boolean constellationsEnabled;
    public int constellationsFrequency;
    public boolean constellationsLarge;
    public boolean constellationsLines;
    public int constellationsLinesOpacity;
    public boolean nebulaEnabled;
    public int nebulaColor;
    public int nebulaCount;
    public int nebulaOpacity;
    public int nebulaDrift;
    public int nebulaMovement;
    public int fps;
    public long frameIntervalNanos = Math.round(NANOS_PER_SECOND / REFERENCE_FPS);
    public float timeScale = 1f;

    public static int averageSecondsBetweenMeteors(int probability) {
        return Math.round(METEOR_PROBABILITY_SCALE / (probability * REFERENCE_FPS));
    }

    public void updateFPS(int newFps) {
        this.fps = Math.max(1, newFps);
        this.frameIntervalNanos = Math.round(NANOS_PER_SECOND / this.fps);
        this.timeScale = REFERENCE_FPS / this.fps;
    }

    public void updateTimeScale(long frameDeltaNanos) {
        float scale = frameDeltaNanos * REFERENCE_FPS / (float) NANOS_PER_SECOND;
        this.timeScale = scale > MAX_TIME_SCALE ? MAX_TIME_SCALE : scale;
    }

    public void updateDepth() {
        this.initialZ = Math.min(width, height) * depth;
    }

    public void updateBounds(int w, int h) {
        this.width = w;
        this.height = h;
        this.hW = w / 2f;
        this.hH = h / 2f;
        updateDepth();
    }

    private static volatile SharedPreferences sPreferences;

    public static SharedPreferences getPreferences(Context context) {
        if (sPreferences == null) {
            synchronized (StarfieldOpts.class) {
                if (sPreferences == null) {
                    Context directBootContext = context.createDeviceProtectedStorageContext();
                    sPreferences = directBootContext.getSharedPreferences(StarfieldPrefs.SHARED_PREFS_NAME, Context.MODE_PRIVATE);
                }
            }
        }
        return sPreferences;
    }
}
