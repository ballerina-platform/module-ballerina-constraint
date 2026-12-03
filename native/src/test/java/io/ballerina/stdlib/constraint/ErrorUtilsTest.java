/*
 * Copyright (c) 2026, WSO2 LLC. (https://www.wso2.com).
 *
 * WSO2 LLC. licenses this file to you under the Apache License,
 * Version 2.0 (the "License"); you may not use this file except
 * in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package io.ballerina.stdlib.constraint;

import io.ballerina.runtime.api.creators.ErrorCreator;
import io.ballerina.runtime.api.utils.StringUtils;
import io.ballerina.runtime.api.values.BError;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests for creating errors when the ballerina/constraint module is not initialized, as happens when a library
 * calls the native validation API without importing the module.
 */
public class ErrorUtilsTest {

    @Test
    public void testCreateErrorWithoutInitializedModule() {
        Assert.assertNull(ModuleUtils.getModule());

        Assert.assertEquals(ErrorUtils.createError("validation failed").getMessage(), "validation failed");
        Assert.assertEquals(ErrorUtils.createGenericError("generic failure").getMessage(), "generic failure");
    }

    @Test
    public void testTypeConversionErrorWithoutInitializedModule() {
        Assert.assertNull(ModuleUtils.getModule());
        BError cause = ErrorCreator.createError(StringUtils.fromString("value mismatch"));

        BError error = ErrorUtils.buildTypeConversionError(cause);

        Assert.assertEquals(error.getMessage(), "Type conversion failed due to typedesc and value mismatch.");
        Assert.assertEquals(error.getCause().getMessage(), cause.getMessage());
    }
}
