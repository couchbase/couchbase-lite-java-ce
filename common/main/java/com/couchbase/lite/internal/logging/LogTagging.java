//
// Copyright (c) 2026 Couchbase, Inc All rights reserved.
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
// http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.
//
package com.couchbase.lite.internal.logging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;


/**
 * Community Edition has no log redaction, so nothing is ever tagged.
 */
public final class LogTagging {
    private LogTagging() { } // Utility class

    public static boolean isTagged(@NonNull LogTagCategory category) { return false; }

    // Nothing is tagged: the value is logged as it is, with no wrapper
    @Nullable
    public static Object ud(@Nullable Object value) { return value; }

    @Nullable
    public static Object sd(@Nullable Object value) { return value; }

    @Nullable
    public static Object md(@Nullable Object value) { return value; }
}
