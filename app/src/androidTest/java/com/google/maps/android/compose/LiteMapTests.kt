package com.google.maps.android.compose

import com.google.android.gms.maps.GoogleMapOptions

// Copyright 2024 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//      http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class LiteMapTests {
    @get:Rule
    val composeTestRule = createComposeRule()

    private fun initMap(
        content: @Composable () -> Unit = {}
    ) {
        composeTestRule.setContent {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                googleMapOptionsFactory = { GoogleMapOptions().liteMode(true) }
            ) {
                content.invoke()
            }
        }
    }

    @Test
    fun testLiteModeInitializedProperly() {
        initMap()
    }
}
